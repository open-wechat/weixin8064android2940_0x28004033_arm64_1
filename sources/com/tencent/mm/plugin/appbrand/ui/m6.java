package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes6.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppBrandPreLoadingUI f84632d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(AppBrandPreLoadingUI appBrandPreLoadingUI) {
        super(0);
        this.f84632d = appBrandPreLoadingUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f84632d.getIntent().getIntExtra("MicroMsg.AppBrandPreLoadingLogic.splashFlavor", 5));
    }
}
