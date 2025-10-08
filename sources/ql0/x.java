package ql0;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes13.dex */
public abstract class x implements b0 {

    /* renamed from: d */
    public final int f337966d;

    /* renamed from: e */
    public HandlerThread f337967e;

    /* renamed from: f */
    public Handler f337968f;

    /* renamed from: g */
    public lm0.c f337969g;

    /* renamed from: h */
    public SurfaceTexture f337970h;

    /* renamed from: i */
    public Surface f337971i;

    /* renamed from: m */
    public final am0.k f337972m;

    /* renamed from: n */
    public final cm0.p f337973n;

    /* renamed from: o */
    public um0.h f337974o;

    /* renamed from: p */
    public x0 f337975p;

    /* renamed from: q */
    public Continuation f337976q;

    /* renamed from: r */
    public final c0 f337977r;

    /* renamed from: s */
    public boolean f337978s;

    /* renamed from: t */
    public boolean f337979t;

    /* renamed from: u */
    public boolean f337980u;

    /* renamed from: v */
    public boolean f337981v;

    /* renamed from: w */
    public boolean f337982w;

    /* renamed from: x */
    public i2 f337983x;

    /* renamed from: y */
    public int f337984y;

    /* renamed from: z */
    public final di5.l f337985z;

    public x(int i16) {
        this.f337966d = i16;
        am0.k kVar = new am0.k(null, null, null, 0, false, 31, null);
        this.f337972m = kVar;
        this.f337973n = new cm0.p(i16, kVar);
        this.f337977r = new c0(m.f337944d);
        this.f337982w = true;
        this.f337984y = 3;
        m2.j("MicroMsg.Camera.GLEnvBuilder", "setUpGLEnv hash:" + hashCode(), null);
        int i17 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("CameraKit-GLThread", 10);
        this.f337967e = handlerThreadA;
        handlerThreadA.start();
        Handler handler = new Handler(handlerThreadA.getLooper());
        this.f337968f = handler;
        this.f337975p = y0.a(yk5.e.b(handler, null, 1, null));
        l(new r(this, null));
        this.f337985z = new e(this);
    }

    public Object i(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        m2.j("MicroMsg.Camera.GLEnvBuilder", "jumpNextFrame", null);
        l(new l(this, nVar, null));
        Object objA = nVar.a();
        return objA == uh5.a.f373049d ? objA : f0.f319900a;
    }

    public Object j(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        StringBuilder sb6 = new StringBuilder("makeSureEnvSetup valid:");
        sb6.append(this.f337974o != null);
        sb6.append(" screenSize:");
        sb6.append(this.f337972m.f4314a);
        m2.j("MicroMsg.Camera.GLEnvBuilder", sb6.toString(), null);
        boolean z16 = this.f337974o != null;
        f0 f0Var = f0.f319900a;
        if (!z16 || this.f337972m.f4314a.f4312a <= 0) {
            this.f337976q = nVar;
        } else {
            nVar.resumeWith(Result.m311constructorimpl(f0Var));
        }
        Object objA = nVar.a();
        return objA == uh5.a.f373049d ? objA : f0Var;
    }

    public Object k(Continuation continuation) {
        return m("camera-render", new n(this, null), continuation);
    }

    public final void l(di5.p block) {
        kotlin.jvm.internal.o.g(block, "block");
        x0 x0Var = this.f337975p;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, block, 3, null);
        }
    }

    public final Object m(String str, di5.p pVar, Continuation continuation) {
        Handler handler = this.f337968f;
        if (handler != null) {
            int i16 = yk5.e.f437521a;
            return kotlinx.coroutines.l.g(new yk5.a(handler, str, false), pVar, continuation);
        }
        m2.j("MicroMsg.Camera.GLEnvBuilder", "renderHandler already release,name:" + str + " will not execute", null);
        return null;
    }

    public Object o(Continuation continuation) {
        return m("camera-render", new o(this, null), continuation);
    }

    @Override // ql0.b0
    public void setCustomRender(c cVar) {
        l(new q(this, cVar, null));
    }
}
