package com.tencent.mm.ui.chatting;

import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceStateEvent;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.event.IEvent;
import wq4.qh5;
import wq4.y44;
import wq4.z44;

/* loaded from: classes8.dex */
public final class d7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IEvent f188463d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChattingSendDataToDeviceUI f188464e;

    public d7(IEvent iEvent, ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f188463d = iEvent;
        this.f188464e = chattingSendDataToDeviceUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z44 z44Var;
        y44 y44Var;
        IEvent iEvent = this.f188463d;
        kotlin.jvm.internal.o.e(iEvent, "null cannot be cast to non-null type com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceStateEvent");
        ExDeviceSendDataToNetworkDeviceStateEvent exDeviceSendDataToNetworkDeviceStateEvent = (ExDeviceSendDataToNetworkDeviceStateEvent) iEvent;
        dl.b7 b7Var = exDeviceSendDataToNetworkDeviceStateEvent.f51513g;
        String str = b7Var.f212381a;
        String str2 = b7Var.f212383c;
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f188464e;
        String str3 = chattingSendDataToDeviceUI.f186594e;
        Integer numValueOf = Integer.valueOf(b7Var.f212382b);
        dl.b7 b7Var2 = exDeviceSendDataToNetworkDeviceStateEvent.f51513g;
        com.tencent.mm.sdk.platformtools.m2.j(str3, "sendDataState %s deviceId %s progress %d ", str, str2, numValueOf, b7Var2.f212384d);
        NetworkDeviceInfo networkDeviceInfo = chattingSendDataToDeviceUI.f186615u1;
        if (networkDeviceInfo != null && kotlin.jvm.internal.o.b(networkDeviceInfo.f62743d, str2)) {
            if (b7Var2.f212384d != null) {
                com.tencent.mm.sdk.platformtools.m2.j(chattingSendDataToDeviceUI.f186594e, "event.data.msg != null", null);
                z44 z44Var2 = new z44();
                z44Var2.parseFrom(b7Var2.f212384d);
                z44Var = z44Var2;
            } else {
                z44Var = null;
            }
            if (b7Var2.f212385e != null) {
                y44Var = new y44();
                y44Var.parseFrom(b7Var2.f212385e);
            } else {
                y44Var = null;
            }
            if (b7Var2.f212386f != null) {
                chattingSendDataToDeviceUI.f186607q1 = new qh5();
                qh5 qh5Var = chattingSendDataToDeviceUI.f186607q1;
                if (qh5Var != null) {
                    qh5Var.parseFrom(b7Var2.f212386f);
                }
                String str4 = chattingSendDataToDeviceUI.f186594e;
                Object[] objArr = new Object[5];
                qh5 qh5Var2 = chattingSendDataToDeviceUI.f186607q1;
                objArr[0] = qh5Var2 != null ? qh5Var2.f408280h : null;
                objArr[1] = qh5Var2 != null ? qh5Var2.f408276d : null;
                objArr[2] = qh5Var2 != null ? qh5Var2.f408277e : null;
                objArr[3] = qh5Var2 != null ? qh5Var2.f408278f : null;
                objArr[4] = qh5Var2 != null ? qh5Var2.f408279g : null;
                com.tencent.mm.sdk.platformtools.m2.j(str4, "ssvInfo: icon_url: %s wording: %s app_id: %s app_path: %s extra_data: %s", objArr);
            }
            ChattingSendDataToDeviceUI chattingSendDataToDeviceUI2 = this.f188464e;
            kotlin.jvm.internal.o.d(str);
            ChattingSendDataToDeviceUI.S6(chattingSendDataToDeviceUI2, str, y44Var, z44Var, null, 8, null);
        }
    }
}
