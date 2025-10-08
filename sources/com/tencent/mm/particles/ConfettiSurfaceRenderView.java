package com.tencent.mm.particles;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import fy0.e;
import fy0.m;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import wd5.f;
import wd5.i;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0005\u001a\u00020\u0004H\u0002\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/particles/ConfettiSurfaceRenderView;", "Landroid/view/SurfaceView;", "Landroid/view/SurfaceHolder$Callback;", "Lfy0/m;", "Landroid/os/Looper;", "getLooper", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "particles-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class ConfettiSurfaceRenderView extends SurfaceView implements SurfaceHolder.Callback, m {

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f68179d;

    /* renamed from: e, reason: collision with root package name */
    public SurfaceHolder f68180e;

    /* renamed from: f, reason: collision with root package name */
    public HandlerThread f68181f;

    /* renamed from: g, reason: collision with root package name */
    public e f68182g;

    public ConfettiSurfaceRenderView(Context context) {
        super(context);
        this.f68180e = getHolder();
        setZOrderMediaOverlay(true);
        SurfaceHolder surfaceHolder = this.f68180e;
        if (surfaceHolder != null) {
            surfaceHolder.setFormat(-2);
        }
        SurfaceHolder surfaceHolder2 = this.f68180e;
        if (surfaceHolder2 != null) {
            surfaceHolder2.addCallback(this);
        }
    }

    private final Looper getLooper() {
        HandlerThread handlerThread = this.f68181f;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.f68181f = null;
        int i16 = i.f391268b;
        HandlerThread handlerThreadA = f.a("ConfettiRenderThread", 5);
        this.f68181f = handlerThreadA;
        handlerThreadA.start();
        HandlerThread handlerThread2 = this.f68181f;
        o.d(handlerThread2);
        Looper looper = handlerThread2.getLooper();
        o.f(looper, "getLooper(...)");
        return looper;
    }

    @Override // fy0.m
    public void a() {
        Canvas canvasB;
        SurfaceHolder surfaceHolder;
        SurfaceHolder surfaceHolder2;
        SurfaceHolder surfaceHolder3;
        if (this.f68179d) {
            if (getVisibility() != 0) {
                canvasB = b();
                try {
                    if (canvasB != null) {
                        try {
                            try {
                                canvasB.drawColor(0, PorterDuff.Mode.CLEAR);
                                surfaceHolder3 = this.f68180e;
                            } catch (Exception e16) {
                                e16.toString();
                                surfaceHolder3 = this.f68180e;
                                if (surfaceHolder3 != null) {
                                }
                            }
                            if (surfaceHolder3 != null) {
                                surfaceHolder3.unlockCanvasAndPost(canvasB);
                            }
                        } finally {
                            try {
                                surfaceHolder = this.f68180e;
                                if (surfaceHolder != null) {
                                    surfaceHolder.unlockCanvasAndPost(canvasB);
                                }
                            } catch (Exception unused) {
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
                e eVar = this.f68182g;
                if (eVar != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 3;
                    eVar.sendMessage(messageObtain);
                    return;
                }
                return;
            }
            canvasB = b();
            try {
                if (canvasB != null) {
                    try {
                        try {
                            canvasB.drawColor(0, PorterDuff.Mode.CLEAR);
                            e eVar2 = this.f68182g;
                            if (eVar2 != null) {
                                eVar2.a(canvasB);
                            }
                            if (!this.f68179d || (surfaceHolder2 = this.f68180e) == null) {
                                return;
                            }
                        } catch (Throwable th6) {
                            try {
                                if (this.f68179d && surfaceHolder != null) {
                                }
                            } catch (Exception e17) {
                                e17.toString();
                            }
                            throw th6;
                        }
                    } catch (Exception e18) {
                        e18.toString();
                        if (!this.f68179d || (surfaceHolder2 = this.f68180e) == null) {
                            return;
                        }
                    }
                    surfaceHolder2.unlockCanvasAndPost(canvasB);
                }
            } catch (Exception e19) {
                e19.toString();
            }
        }
    }

    public final Canvas b() {
        if (Build.VERSION.SDK_INT >= 26) {
            SurfaceHolder surfaceHolder = this.f68180e;
            if (surfaceHolder != null) {
                return surfaceHolder.lockHardwareCanvas();
            }
            return null;
        }
        SurfaceHolder surfaceHolder2 = this.f68180e;
        if (surfaceHolder2 != null) {
            return surfaceHolder2.lockCanvas();
        }
        return null;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i16, int i17, int i18) {
        o.g(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        o.g(holder, "holder");
        this.f68179d = true;
        Canvas canvasB = b();
        if (canvasB != null) {
            canvasB.drawColor(0);
            SurfaceHolder surfaceHolder = this.f68180e;
            if (surfaceHolder != null) {
                surfaceHolder.unlockCanvasAndPost(canvasB);
            }
        }
        if (this.f68182g == null) {
            this.f68182g = new e(getLooper(), this);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        o.g(holder, "holder");
        this.f68179d = false;
        HandlerThread handlerThread = this.f68181f;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        e eVar = this.f68182g;
        if (eVar != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            eVar.sendMessage(messageObtain);
        }
    }

    public ConfettiSurfaceRenderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f68180e = getHolder();
        setZOrderMediaOverlay(true);
        SurfaceHolder surfaceHolder = this.f68180e;
        if (surfaceHolder != null) {
            surfaceHolder.setFormat(-2);
        }
        SurfaceHolder surfaceHolder2 = this.f68180e;
        if (surfaceHolder2 != null) {
            surfaceHolder2.addCallback(this);
        }
    }
}
