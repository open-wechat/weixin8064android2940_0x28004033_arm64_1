package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class j1 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151687d;

    public j1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151687d = colorfulSelfQRCodeUI;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) {
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f151687d;
        if (!colorfulSelfQRCodeUI.A.e()) {
            colorfulSelfQRCodeUI.A.d();
        }
        colorfulSelfQRCodeUI.A.c(1000L, 1000L);
    }
}
