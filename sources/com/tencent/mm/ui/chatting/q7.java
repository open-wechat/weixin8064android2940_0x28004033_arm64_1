package com.tencent.mm.ui.chatting;

/* loaded from: classes10.dex */
public final class q7 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a */
    public final /* synthetic */ ChattingSendDataToDeviceUI f190065a;

    public q7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f190065a = chattingSendDataToDeviceUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f190065a;
        chattingSendDataToDeviceUI.I = null;
        if (z16) {
            chattingSendDataToDeviceUI.finish();
        }
    }
}
