package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class d5 implements i90.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SettingManageFindMoreDetailUI f151478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f151479b;

    public d5(SettingManageFindMoreDetailUI settingManageFindMoreDetailUI, boolean z16) {
        this.f151478a = settingManageFindMoreDetailUI;
        this.f151479b = z16;
    }

    @Override // i90.s0
    public void a() {
        SettingManageFindMoreDetailUI.L6(this.f151478a, !this.f151479b);
    }

    @Override // i90.s0
    public void onSuccess() {
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).da();
    }
}
