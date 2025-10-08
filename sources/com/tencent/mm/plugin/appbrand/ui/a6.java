package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes7.dex */
public class a6 implements nt0.y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandOpenWeRunSettingUI f84279a;

    public a6(AppBrandOpenWeRunSettingUI appBrandOpenWeRunSettingUI) {
        this.f84279a = appBrandOpenWeRunSettingUI;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandOpenWeRunSettingUI", "getContactCallBack, suc = %b,user %s", Boolean.valueOf(z16), str);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_43f2581f6fd6", true);
        AppBrandOpenWeRunSettingUI appBrandOpenWeRunSettingUI = this.f84279a;
        appBrandOpenWeRunSettingUI.f84152m = d3VarN;
        appBrandOpenWeRunSettingUI.K6();
        appBrandOpenWeRunSettingUI.f84153n.dismiss();
    }
}
