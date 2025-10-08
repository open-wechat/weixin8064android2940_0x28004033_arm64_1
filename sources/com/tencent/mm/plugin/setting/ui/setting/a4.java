package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class a4 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f151374d;

    public a4(SelfQRCodeUI selfQRCodeUI) {
        this.f151374d = selfQRCodeUI;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        SelfQRCodeUI selfQRCodeUI = this.f151374d;
        if (!selfQRCodeUI.B.e()) {
            selfQRCodeUI.B.d();
        }
        selfQRCodeUI.B.c(1000L, 1000L);
    }
}
