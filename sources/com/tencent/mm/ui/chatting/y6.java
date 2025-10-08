package com.tencent.mm.ui.chatting;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;

/* loaded from: classes10.dex */
public final class y6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NetworkDeviceInfo f193318d;

    /* renamed from: e */
    public final /* synthetic */ ChattingSendDataToDeviceForOpenMsgUI f193319e;

    public y6(NetworkDeviceInfo networkDeviceInfo, ChattingSendDataToDeviceForOpenMsgUI chattingSendDataToDeviceForOpenMsgUI) {
        this.f193318d = networkDeviceInfo;
        this.f193319e = chattingSendDataToDeviceForOpenMsgUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkDeviceInfo networkDeviceInfo = this.f193318d;
        boolean z16 = networkDeviceInfo.f62751o;
        ChattingSendDataToDeviceForOpenMsgUI chattingSendDataToDeviceForOpenMsgUI = this.f193319e;
        if (z16 && kotlin.jvm.internal.o.b(networkDeviceInfo.f62743d, chattingSendDataToDeviceForOpenMsgUI.J1)) {
            chattingSendDataToDeviceForOpenMsgUI.O6();
        } else {
            chattingSendDataToDeviceForOpenMsgUI.N6(networkDeviceInfo);
        }
    }
}
