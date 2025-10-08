package vd4;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class n0 extends o {

    /* renamed from: w */
    public static final d0 f381055w = new d0(null);

    /* renamed from: t */
    public boolean f381056t;

    /* renamed from: u */
    public di5.l f381057u;

    /* renamed from: v */
    public gd4.b f381058v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(di5.p scope) {
        super(false, f381055w.hashCode(), scope);
        kotlin.jvm.internal.o.g(scope, "scope");
    }

    @Override // vd4.o
    public void b(di5.l lVar, c0 c0Var, boolean z16) {
        this.f381057u = lVar;
        m(false);
    }

    @Override // vd4.o
    public void d(final di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f381062c.invoke("DECODE", new Runnable(callback) { // from class: vd4.k0

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f381039d;

            {
                kotlin.jvm.internal.o.g(callback, "function");
                this.f381039d = callback;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f381039d.invoke();
            }
        });
    }

    @Override // vd4.o
    public void h() {
        d(new j0(this));
    }

    @Override // vd4.o
    public void l(Size renderSize) {
        kotlin.jvm.internal.o.g(renderSize, "renderSize");
        super.l(renderSize);
        r1 r1Var = this.f381071l;
        if (r1Var != null) {
            r1Var.w(renderSize.getWidth(), renderSize.getHeight());
        }
        yc4.v.aa().f269436p = renderSize;
    }

    public void m(boolean z16) {
        if (this.f381056t) {
            return;
        }
        m2.o("MicroMsg.RemoteWindowSurfaceRenderer", "createEGLContext", new Object[0]);
        d(new g0(this));
        this.f381056t = true;
        this.f381058v = new gd4.b();
    }
}
