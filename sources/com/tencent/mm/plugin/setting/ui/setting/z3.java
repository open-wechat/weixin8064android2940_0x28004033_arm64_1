package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public class z3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f152251d;

    public z3(SelfQRCodeUI selfQRCodeUI) {
        this.f152251d = selfQRCodeUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        String str = SelfQRCodeUI.D;
        this.f152251d.O6();
        return false;
    }
}
