package com.tencent.mm.plugin.multitalk.model;

import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Size;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;

/* loaded from: classes13.dex */
public final class s0 implements pd4.d {

    /* renamed from: d */
    public HandlerThread f141310d;

    /* renamed from: e */
    public com.tencent.mm.sdk.platformtools.q3 f141311e;

    /* renamed from: f */
    public um0.h f141312f;

    /* renamed from: g */
    public lm0.c f141313g;

    /* renamed from: h */
    public z f141314h;

    /* renamed from: i */
    public long f141315i;

    /* renamed from: m */
    public r2 f141316m;

    /* renamed from: n */
    public final kotlinx.coroutines.x0 f141317n;

    /* renamed from: o */
    public SurfaceTexture f141318o;

    /* renamed from: p */
    public lm0.c f141319p;

    /* renamed from: q */
    public volatile Size f141320q;

    /* renamed from: r */
    public volatile boolean f141321r;

    /* renamed from: s */
    public final com.tencent.mm.app.p2 f141322s;

    /* renamed from: t */
    public boolean f141323t;

    /* renamed from: u */
    public final h0 f141324u;

    /* renamed from: v */
    public final oh5.g f141325v;

    public s0() {
        Object objA = kotlinx.coroutines.r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f141317n = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
        this.f141320q = new Size(0, 0);
        this.f141321r = true;
        this.f141322s = new n0(this);
        this.f141323t = r83.j.g();
        this.f141324u = new h0();
        this.f141325v = oh5.h.a(r0.f141281d);
    }

    public static void h(s0 s0Var, boolean z16, int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.q3 q3Var;
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        s0Var.getClass();
        boolean zG = r83.j.g();
        s0Var.f141323t = zG;
        if (zG) {
            kotlinx.coroutines.l.d(s0Var.f141317n, null, null, new p0(s0Var, z16, null), 3, null);
            return;
        }
        q0 q0Var = new q0(s0Var, z16);
        String str = "MultiTalkCameraManager_Thread" + s0Var.hashCode();
        int i17 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, 5);
        s0Var.f141310d = handlerThreadA;
        handlerThreadA.start();
        HandlerThread handlerThread = s0Var.f141310d;
        s0Var.f141311e = new com.tencent.mm.sdk.platformtools.q3(handlerThread != null ? handlerThread.getLooper() : null);
        final i0 i0Var = new i0(s0Var, q0Var);
        HandlerThread handlerThread2 = s0Var.f141310d;
        if (!(handlerThread2 != null && handlerThread2.isAlive()) || (q3Var = s0Var.f141311e) == null) {
            return;
        }
        q3Var.post(new Runnable(i0Var) { // from class: com.tencent.mm.plugin.multitalk.model.m0

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f141242d;

            {
                kotlin.jvm.internal.o.g(i0Var, "function");
                this.f141242d = i0Var;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f141242d.invoke();
            }
        });
    }

    public static /* synthetic */ void j(s0 s0Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        s0Var.i(z16);
    }

    @Override // pd4.d
    public void Z(int i16, int i17) {
        this.f141320q = new Size(i16, i17);
        if (this.f141323t) {
            a2 a2VarN = e3.sa().n();
            if (a2VarN != null) {
                a2VarN.g(i16, i17);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkCameraManager", "camera preview size applye is " + i16 + " and " + i17, null);
        }
    }

    public final void a() {
        this.f141315i = 0L;
        this.f141320q = new Size(0, 0);
        r2 r2Var = this.f141316m;
        if (r2Var != null) {
            if (pd4.e.f326674a.f335694b < 2) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.CaptureRender", "ExchangeCapture...gCameraNum= " + pd4.e.f326674a.f335694b, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.CaptureRender", "ExchangeCapture start, gCameraNum= " + pd4.e.f326674a.f335694b, null);
                r2Var.e();
                r2Var.b(r2Var.f141293i, r2Var.f141285a ^ true);
                r2Var.d();
                yc4.v.fa().J(r2Var.f141287c);
            }
        }
        v0 v0VarSa = e3.sa();
        r2 r2Var2 = this.f141316m;
        v0VarSa.f141356i = r2Var2 != null ? r2Var2.f141285a : true;
    }

    public final boolean b() {
        long j16 = this.f141315i;
        if (j16 == 0) {
            return false;
        }
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 <= ((Number) ((oh5.n) this.f141325v).getValue()).longValue()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkCameraManager", "current camera is open but has no video ", null);
        return true;
    }

    public final boolean c() {
        return this.f141316m != null;
    }

    public final boolean e() {
        r2 r2Var = this.f141316m;
        if (r2Var != null) {
            return r2Var.f141285a;
        }
        return true;
    }

    public final void f() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkCameraManager", "release", null);
        this.f141315i = 0L;
        if (this.f141323t) {
            r2 r2Var = this.f141316m;
            if (r2Var != null) {
                r2Var.e();
            }
            this.f141316m = null;
            this.f141318o = null;
        } else {
            SurfaceTexture surfaceTexture = this.f141318o;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            this.f141318o = null;
            lm0.c cVar = this.f141313g;
            if (cVar != null) {
                cVar.close();
            }
            this.f141313g = null;
            um0.h hVar = this.f141312f;
            if (hVar != null) {
                um0.i.f374260a.s(hVar);
            }
            r2 r2Var2 = this.f141316m;
            if (r2Var2 != null) {
                r2Var2.e();
            }
            this.f141316m = null;
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f141311e;
            if (q3Var != null) {
                q3Var.quitSafely();
            }
            this.f141311e = null;
            HandlerThread handlerThread = this.f141310d;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        }
        h0 h0Var = this.f141324u;
        h0Var.getClass();
        h0Var.getClass();
        h0Var.getClass();
    }

    public final void g() {
        r2 r2Var = this.f141316m;
        if (r2Var != null) {
            r2Var.e();
        }
        r2 r2Var2 = new r2(640, 480);
        this.f141316m = r2Var2;
        r2Var2.f141304t = !this.f141323t;
        r2Var2.b(this, e3.sa().f141356i);
        r2 r2Var3 = this.f141316m;
        if (r2Var3 != null) {
            r2Var3.f141302r = this.f141318o;
        }
        if (r2Var3 != null) {
            r2Var3.d();
        }
        Object[] objArr = new Object[3];
        r2 r2Var4 = this.f141316m;
        objArr[0] = r2Var4 != null ? Boolean.valueOf(r2Var4.f141285a) : null;
        r2 r2Var5 = this.f141316m;
        objArr[1] = r2Var5 != null ? r2Var5.f141286b : null;
        objArr[2] = this.f141318o;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkCameraManager", "captureRender.mIsCurrentFaceCamera=%b captureRender.mIsCameraRemote180=%b, texture %s", objArr);
    }

    public final void i(boolean z16) {
        if (z16) {
            com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
            com.tencent.mm.app.p2 p2Var = this.f141322s;
            synchronized (xVar.f51245m) {
                ((HashSet) xVar.f51245m).remove(p2Var);
            }
        }
        a2 a2VarN = e3.sa().n();
        if (a2VarN != null) {
            a2VarN.c();
        }
        f();
        e3.sa().Z(1, e3.sa().f141358m);
    }

    @Override // pd4.d
    public void r() {
        z zVar = this.f141314h;
        if (zVar != null) {
            zVar.w4();
        }
    }

    @Override // pd4.d
    public void w(byte[] bArr, long j16, int i16, int i17, int i18, int i19, double d16) {
        if (e3.sa().y()) {
            return;
        }
        i(true);
    }
}
