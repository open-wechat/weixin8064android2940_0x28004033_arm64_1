package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes8.dex */
public final class h6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppBrandPreLoadingUI f84536d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(AppBrandPreLoadingUI appBrandPreLoadingUI) {
        super(0);
        this.f84536d = appBrandPreLoadingUI;
    }

    @Override // di5.a
    public Object invoke() {
        AppBrandPreLoadingUI appBrandPreLoadingUI = this.f84536d;
        appBrandPreLoadingUI.f84163q = true;
        appBrandPreLoadingUI.W6();
        appBrandPreLoadingUI.finish();
        return oh5.f0.f319900a;
    }
}
