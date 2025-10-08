package com.tencent.mm.dynamicbackground.view;

import android.content.Context;
import android.os.Message;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGLContext;
import kp.h;
import lp.l;
import lp.m;
import lp.n;
import lp.o;
import lp.p;
import lp.s;
import lp.t;
import lp.u;
import lp.w;
import lp.x;

/* loaded from: classes9.dex */
public class GameGLSurfaceView extends SurfaceView implements SurfaceHolder.Callback2 {

    /* renamed from: s */
    public static final t f61783s = new t(null);

    /* renamed from: d */
    public final AtomicBoolean f61784d;

    /* renamed from: e */
    public final WeakReference f61785e;

    /* renamed from: f */
    public s f61786f;

    /* renamed from: g */
    public w f61787g;

    /* renamed from: h */
    public boolean f61788h;

    /* renamed from: i */
    public n f61789i;

    /* renamed from: m */
    public o f61790m;

    /* renamed from: n */
    public p f61791n;

    /* renamed from: o */
    public boolean f61792o;

    /* renamed from: p */
    public int f61793p;

    /* renamed from: q */
    public int f61794q;

    /* renamed from: r */
    public boolean f61795r;

    public GameGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f61784d = new AtomicBoolean(false);
        this.f61785e = new WeakReference(this);
        this.f61792o = false;
        getHolder().addCallback(this);
    }

    public final void a() {
        if (this.f61786f != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    public void b() {
        s sVar = this.f61786f;
        h.b("MicroMsg.GLThread", "onPause before ui lock tid=" + sVar.getId(), new Object[0]);
        synchronized (sVar.A) {
            h.b("MicroMsg.GLThread", "onPause ui lock tid=" + sVar.getId(), new Object[0]);
            sVar.f298994i = true;
        }
        h.b("MicroMsg.GLThread", "onPause send command tid=" + sVar.getId(), new Object[0]);
        if (sVar.f298991f.isAlive()) {
            sVar.f298992g.sendEmptyMessage(2);
        }
    }

    public int getDebugFlags() {
        return this.f61793p;
    }

    public EGLContext getEGLContext() {
        return this.f61786f.B.f298986g;
    }

    public long getEGLContextNativeHandle() {
        return this.f61786f.B.f298980a;
    }

    public boolean getIsSwapNow() {
        return this.f61792o;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f61795r;
    }

    public int getRenderMode() {
        int i16;
        s sVar = this.f61786f;
        sVar.getClass();
        synchronized (f61783s) {
            i16 = sVar.f299004v;
        }
        return i16;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        int i16;
        super.onAttachedToWindow();
        h.b("MicroMsg.GameGLSurfaceView", "onAttachedToWindow reattach =" + this.f61788h, new Object[0]);
        if (this.f61788h && this.f61787g != null) {
            s sVar = this.f61786f;
            if (sVar != null) {
                synchronized (f61783s) {
                    i16 = sVar.f299004v;
                }
            } else {
                i16 = 1;
            }
            s sVar2 = new s(this.f61785e);
            this.f61786f = sVar2;
            if (i16 != 1) {
                if (i16 < 0 || i16 > 1) {
                    throw new IllegalArgumentException("renderMode");
                }
                t tVar = f61783s;
                synchronized (tVar) {
                    sVar2.f299004v = i16;
                    tVar.notifyAll();
                }
            }
            this.f61786f.start();
        }
        this.f61788h = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        h.b("MicroMsg.GameGLSurfaceView", "onDetachedFromWindow", new Object[0]);
        s sVar = this.f61786f;
        if (sVar != null && sVar.f298991f.isAlive()) {
            sVar.f298992g.sendEmptyMessage(5);
        }
        this.f61788h = true;
        super.onDetachedFromWindow();
    }

    public void setDebugFlags(int i16) {
        this.f61793p = i16;
    }

    public void setEGLConfigChooser(n nVar) {
        a();
        this.f61789i = nVar;
    }

    public void setEGLContextClientVersion(int i16) {
        a();
        this.f61794q = i16;
    }

    public void setEGLContextFactory(o oVar) {
        a();
        this.f61790m = oVar;
    }

    public void setEGLWindowSurfaceFactory(p pVar) {
        a();
        this.f61791n = pVar;
    }

    public void setFps(int i16) {
    }

    public void setGLWrapper(u uVar) {
    }

    public void setPreserveEGLContextOnPause(boolean z16) {
        this.f61795r = z16;
    }

    public void setRenderMode(int i16) {
        s sVar = this.f61786f;
        sVar.getClass();
        if (i16 < 0 || i16 > 1) {
            throw new IllegalArgumentException("renderMode");
        }
        t tVar = f61783s;
        synchronized (tVar) {
            sVar.f299004v = i16;
            tVar.notifyAll();
        }
    }

    public void setRenderer(w wVar) {
        a();
        if (this.f61789i == null) {
            this.f61789i = new x(this, true);
        }
        if (this.f61790m == null) {
            this.f61790m = new l(this, null);
        }
        if (this.f61791n == null) {
            this.f61791n = new m(null);
        }
        this.f61787g = wVar;
    }

    public void setSwapNow(boolean z16) {
        this.f61792o = z16;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i16, int i17, int i18) {
        s sVar = this.f61786f;
        if (sVar.f298991f.isAlive()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.arg1 = i17;
            messageObtain.arg2 = i18;
            sVar.f298992g.sendMessage(messageObtain);
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        h.b("MicroMsg.GameGLSurfaceView", "alvinluo GameGLSurfaceView surfaceCreated", new Object[0]);
        s sVar = this.f61786f;
        if (sVar.f298991f.isAlive()) {
            sVar.f298992g.sendEmptyMessage(0);
        }
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        s sVar = this.f61786f;
        if (sVar.f298991f.isAlive()) {
            sVar.f298992g.sendEmptyMessage(1);
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        h.b("MicroMsg.GameGLSurfaceView", "surfaceRedrawNeeded", new Object[0]);
        s sVar = this.f61786f;
        if (sVar == null || !sVar.f298991f.isAlive()) {
            return;
        }
        sVar.f298992g.sendEmptyMessage(6);
    }

    public void setEGLConfigChooser(boolean z16) {
        setEGLConfigChooser(new x(this, z16));
    }

    public GameGLSurfaceView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f61784d = new AtomicBoolean(false);
        this.f61785e = new WeakReference(this);
        this.f61792o = false;
        getHolder().addCallback(this);
    }
}
