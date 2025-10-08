package com.tencent.mm.ui.chatting;

/* loaded from: classes10.dex */
public final class o7 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ ChattingSendDataToDeviceUI f189813a;

    public o7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f189813a = chattingSendDataToDeviceUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f189813a;
        if (z16) {
            chattingSendDataToDeviceUI.finish();
        }
        chattingSendDataToDeviceUI.f186593J = null;
    }
}
