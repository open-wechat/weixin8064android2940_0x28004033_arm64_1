package com.tencent.mm.plugin.topstory.ui.home;

/* loaded from: classes9.dex */
public class f2 implements tb0.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g2 f164988a;

    public f2(g2 g2Var) {
        this.f164988a = g2Var;
    }

    @Override // tb0.r0
    public void a(boolean z16) {
        this.f164988a.f164995d.f164951y.clearFocus();
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "commentEt clearFocus", null);
        ti4.k0.a(2L, 2L, 3L);
    }

    @Override // tb0.r0
    public void b() {
        this.f164988a.f164995d.f164951y.requestFocus();
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "commentEt onPosition", null);
        ti4.k0.a(1L, 2L, 3L);
    }
}
