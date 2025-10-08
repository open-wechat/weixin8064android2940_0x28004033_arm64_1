package com.tencent.mm.plugin.setting.ui.setting;

/* loaded from: classes9.dex */
public final class w1 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152143d;

    public w1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f152143d = colorfulSelfQRCodeUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        int i16 = ColorfulSelfQRCodeUI.D;
        this.f152143d.Q6();
        return false;
    }
}
