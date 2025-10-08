package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes6.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppBrandPreLoadingUI f84578d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(AppBrandPreLoadingUI appBrandPreLoadingUI) {
        super(0);
        this.f84578d = appBrandPreLoadingUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f84578d.getIntent().getIntExtra("MicroMsg.AppBrandPreLoadingLogic.scene", 1000));
    }
}
