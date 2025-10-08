package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* loaded from: classes8.dex */
public final class z implements rt.g0 {

    /* renamed from: a */
    public final /* synthetic */ rt.h0 f75338a;

    /* renamed from: b */
    public final /* synthetic */ b0 f75339b;

    /* renamed from: c */
    public final /* synthetic */ String f75340c;

    public z(rt.h0 h0Var, b0 b0Var, String str) {
        this.f75338a = h0Var;
        this.f75339b = b0Var;
        this.f75340c = str;
    }

    @Override // rt.g0
    public final int a(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j(c0.f74956b, "GetHDHeadImg errType=%d  errCode=%d", Integer.valueOf(i16), Integer.valueOf(i17));
        ((com.tencent.mm.modelavatar.l0) this.f75338a).c();
        b0 b0Var = this.f75339b;
        if (b0Var != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            b0Var.a(com.tencent.mm.modelavatar.b1.da().g(this.f75340c, false));
        }
        return 0;
    }
}
