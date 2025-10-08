package cj2;

import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import g32.d3;
import g32.r2;
import g32.t2;
import pp2.z8;
import wq4.mo3;
import wq4.xo2;

/* loaded from: classes2.dex */
public final class r0 implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f24161a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f24162b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24163c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f24165e;

    public r0(boolean z16, d0 d0Var, int i16, i1 i1Var, d3 d3Var) {
        this.f24161a = z16;
        this.f24162b = d0Var;
        this.f24163c = i16;
        this.f24164d = i1Var;
        this.f24165e = d3Var;
    }

    @Override // g32.t2
    public boolean a(int i16, int i17, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        return false;
    }

    @Override // g32.t2
    public void b(r2 request) {
        kotlin.jvm.internal.o.g(request, "request");
        if (this.f24161a) {
            request.set(10, 0);
        } else {
            request.set(10, 1);
        }
        d0 d0Var = d0.f24051n;
        d0 d0Var2 = this.f24162b;
        if (d0Var2 != d0Var) {
            g.a(g.f24080a, this.f24163c, 0, 1, 0, request.getLong(12) != 0, 0, false, 106, null);
        }
        boolean z16 = d0Var2 == d0.f24049i || d0Var2 == d0.f24052o || d0Var2 == d0.f24047g;
        xo2 xo2Var = new xo2();
        z8 z8VarKe = ((w6) bv4.n0.c(w6.class)).ke();
        if (z16) {
            xo2Var.set(3, Boolean.valueOf(z8VarKe.I0("TLRecommendTab") != null));
            xo2Var.set(2, Boolean.valueOf(z8VarKe.I0("TLFollow") != null));
            xo2Var.set(1, Boolean.valueOf(z8VarKe.I0("finder_tl_hot_tab") != null));
            xo2Var.set(6, Integer.valueOf(this.f24165e.f235402d));
        } else {
            xo2Var.set(0, Boolean.valueOf(z8VarKe.I0("FinderEntrance") != null));
            xo2Var.set(6, 0);
        }
        request.set(30, xo2Var);
        String str = this.f24164d.f24096c;
        StringBuilder sb6 = new StringBuilder("preload: onBuildRequest scene_status = ");
        xo2 xo2Var2 = (xo2) request.getCustom(30);
        sb6.append(xo2Var2 != null ? ah0.b0.b(xo2Var2) : null);
        m2.j(str, sb6.toString(), null);
    }

    @Override // g32.t2
    public boolean c() {
        return false;
    }

    @Override // g32.t2
    public void d() {
    }
}
