package com.tencent.mm.plugin.topstory.ui.home;

/* loaded from: classes9.dex */
public class c2 implements tb0.r0 {

    /* renamed from: a */
    public final /* synthetic */ TopStoryUploadUI f164964a;

    public c2(TopStoryUploadUI topStoryUploadUI) {
        this.f164964a = topStoryUploadUI;
    }

    @Override // tb0.r0
    public void a(boolean z16) {
        ti4.k0.a(2L, 1L, 3L);
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "dismiss", null);
        wu0.g gVar = TopStoryUploadUI.E;
        this.f164964a.L6();
    }

    @Override // tb0.r0
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("micromsg.topstory.TopStoryUploadUI", "onPosition", null);
        ti4.k0.a(1L, 1L, 3L);
    }
}
