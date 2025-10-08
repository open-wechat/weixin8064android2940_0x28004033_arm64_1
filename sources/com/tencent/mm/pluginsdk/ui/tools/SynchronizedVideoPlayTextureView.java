package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;

/* loaded from: classes13.dex */
public class SynchronizedVideoPlayTextureView extends VideoPlayerTextureView {
    public final Object K;

    public SynchronizedVideoPlayTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.K = new Object();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
    public void F(SurfaceTexture surfaceTexture, int i16, int i17) {
        u3 u3Var;
        synchronized (this.K) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SynchronizedVideoPlayTextureView", "%d surface[%d] available [%d, %d] pauseByDestroyed[%b]", Integer.valueOf(hashCode()), Integer.valueOf(surfaceTexture.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(this.D));
            try {
                C();
                I(this.f181015t);
                Surface surface = new Surface(surfaceTexture);
                this.f181015t = surface;
                h63.j jVar = this.f181008m;
                if (jVar == null || !this.f181012q) {
                    H();
                } else {
                    jVar.b(surface);
                    if (eo.h.c(23)) {
                        if (this.D) {
                            this.f181008m.n();
                        } else {
                            this.E = true;
                            this.f181016u = 0L;
                            this.f181008m.k(true);
                            this.f181008m.n();
                        }
                    } else if (this.D) {
                        a(this.f181008m.c(), true);
                    } else {
                        a(this.f181008m.c(), false);
                    }
                    this.D = false;
                }
                J();
                u3Var = this.f181021z;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SynchronizedVideoPlayTextureView", e16, "onSurfaceTextureAvailable failed", new Object[0]);
            }
            if (u3Var != null) {
                u3Var.l();
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
    public void G(SurfaceTexture surfaceTexture) {
        synchronized (this.K) {
            if (eo.h.c(23) && this.E && this.f181016u > 0) {
                h63.j jVar = this.f181008m;
                if (jVar != null) {
                    jVar.f();
                    this.f181008m.k(this.f181013r);
                }
                this.E = false;
            }
            if (this.f181016u > 0 && this.f181019x != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SynchronizedVideoPlayTextureView", "%d notify surface update", Integer.valueOf(hashCode()));
                this.f181019x.q();
                this.f181019x = null;
            }
            this.f181016u = System.currentTimeMillis();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SynchronizedVideoPlayTextureView", "%d open video [%s]", Integer.valueOf(hashCode()), this.f181007i);
        synchronized (this.K) {
            h63.j jVar = this.f181008m;
            if (jVar != null) {
                jVar.f259376g = null;
                jVar.o();
                this.f181008m.h();
                this.f181008m = null;
            }
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f181007i)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SynchronizedVideoPlayTextureView", "%d open video but path is null.", Integer.valueOf(hashCode()));
                return;
            }
            try {
                this.f181012q = false;
                h63.j jVar2 = new h63.j(Looper.getMainLooper(), false, getBusinessType());
                this.f181008m = jVar2;
                jVar2.m(this.f181007i);
                h63.j jVar3 = this.f181008m;
                h63.b bVar = this.A;
                if (bVar != null) {
                    h63.n nVar = jVar3.f259375f;
                    if (nVar != null) {
                        nVar.f259396l.f259354g = bVar;
                    }
                } else {
                    jVar3.getClass();
                }
                this.f181008m.l(this.B);
                this.f181008m.j(this.C);
                h63.j jVar4 = this.f181008m;
                jVar4.f259376g = this.H;
                Surface surface = this.f181015t;
                if (surface != null) {
                    h63.n nVar2 = jVar4.f259375f;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPlayerImpl", "%s set surface[%d] ", nVar2.a(), Integer.valueOf(surface.hashCode()));
                    nVar2.f259396l.f259403w = surface;
                }
                this.f181008m.f259375f.f259396l.getClass();
                if (this.f181015t != null || this.f181017v) {
                    this.f181008m.g();
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SynchronizedVideoPlayTextureView", e16, "prepare async error %s", e16.getMessage());
                r3 r3Var = this.f181018w;
                if (r3Var != null) {
                    r3Var.onError(-1, -1);
                }
            }
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void f(double d16) {
        synchronized (this.K) {
            a(d16, true);
        }
    }

    public int getBusinessType() {
        return 0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void pause() {
        synchronized (this.K) {
            super.pause();
            this.f181014s = false;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void setMute(boolean z16) {
        synchronized (this.K) {
            super.setMute(z16);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void setVideoPath(String str) {
        synchronized (this.K) {
            super.setVideoPath(str);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public boolean start() {
        boolean zStart;
        synchronized (this.K) {
            this.f181014s = true;
            zStart = super.start();
        }
        return zStart;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView, com.tencent.mm.pluginsdk.ui.tools.w3
    public void stop() {
        synchronized (this.K) {
            super.stop();
        }
    }

    public SynchronizedVideoPlayTextureView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = new Object();
    }

    public SynchronizedVideoPlayTextureView(Context context) {
        super(context, null);
        this.K = new Object();
    }
}
