package com.tencent.mm.ui.chatting;

import com.tencent.mm.autogen.events.ExDeviceScanNetworkDeviceResultEvent;
import com.tencent.mm.autogen.events.ExDeviceSendDataToNetworkDeviceStateEvent;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.sdk.event.IEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class e7 {

    /* renamed from: a */
    public final /* synthetic */ ChattingSendDataToDeviceUI f188501a;

    public e7(ChattingSendDataToDeviceUI chattingSendDataToDeviceUI) {
        this.f188501a = chattingSendDataToDeviceUI;
    }

    public final boolean a(IEvent iEvent) {
        boolean z16 = iEvent instanceof ExDeviceScanNetworkDeviceResultEvent;
        ChattingSendDataToDeviceUI chattingSendDataToDeviceUI = this.f188501a;
        if (!z16) {
            if (iEvent instanceof ExDeviceSendDataToNetworkDeviceStateEvent) {
                chattingSendDataToDeviceUI.runOnUiThread(new d7(iEvent, chattingSendDataToDeviceUI));
            }
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j(chattingSendDataToDeviceUI.f186594e, "on scan event", null);
        kotlin.jvm.internal.o.e(iEvent, "null cannot be cast to non-null type com.tencent.mm.autogen.events.ExDeviceScanNetworkDeviceResultEvent");
        List list = ((ExDeviceScanNetworkDeviceResultEvent) iEvent).f51506g.f214212a;
        kotlin.jvm.internal.o.e(list, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>?>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size();
        for (int i16 = 0; i16 < size; i16++) {
            NetworkDeviceInfo networkDeviceInfo = new NetworkDeviceInfo();
            Object obj = arrayList2.get(i16);
            kotlin.jvm.internal.o.d(obj);
            networkDeviceInfo.f62744e = (String) ((Map) obj).get("deviceType");
            Object obj2 = arrayList2.get(i16);
            kotlin.jvm.internal.o.d(obj2);
            networkDeviceInfo.f62743d = (String) ((Map) obj2).get("deviceID");
            Object obj3 = arrayList2.get(i16);
            kotlin.jvm.internal.o.d(obj3);
            networkDeviceInfo.f62745f = (String) ((Map) obj3).get("displayName");
            Object obj4 = arrayList2.get(i16);
            kotlin.jvm.internal.o.d(obj4);
            networkDeviceInfo.f62746g = (String) ((Map) obj4).get("iconUrl");
            Object obj5 = arrayList2.get(i16);
            kotlin.jvm.internal.o.d(obj5);
            networkDeviceInfo.f62747h = (String) ((Map) obj5).get("ability");
            Object obj6 = arrayList2.get(i16);
            kotlin.jvm.internal.o.d(obj6);
            networkDeviceInfo.f62748i = (String) ((Map) obj6).get("abilityInf");
            networkDeviceInfo.f62749m = chattingSendDataToDeviceUI.f186627z1;
            if ((chattingSendDataToDeviceUI.N && chattingSendDataToDeviceUI.M6(networkDeviceInfo, chattingSendDataToDeviceUI.Q)) || (!chattingSendDataToDeviceUI.N && chattingSendDataToDeviceUI.L6(networkDeviceInfo))) {
                arrayList.add(networkDeviceInfo);
            }
        }
        if (chattingSendDataToDeviceUI.T.size() != arrayList.size()) {
            chattingSendDataToDeviceUI.runOnUiThread(new c7(chattingSendDataToDeviceUI, arrayList));
            if (chattingSendDataToDeviceUI.f186625y1) {
                chattingSendDataToDeviceUI.Q6();
            }
        }
        return true;
    }
}
