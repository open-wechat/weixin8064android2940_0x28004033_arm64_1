package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class p implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f73519d;

    public p(di5.l lVar) {
        this.f73519d = lVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16;
        Bundle bundle = (Bundle) obj;
        List list = ph5.p0.f327427d;
        di5.l lVar = this.f73519d;
        if (bundle == null) {
            u uVar = u.f73532a;
            p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "getAllInfoAsync, data is null");
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(list)));
            return;
        }
        bundle.setClassLoader(MonitoredBluetoothDeviceInfo.class.getClassLoader());
        List parcelableArrayList = bundle.getParcelableArrayList("List_MonitoredBluetoothDeviceInfo");
        if (parcelableArrayList != null) {
            list = parcelableArrayList;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = (MonitoredBluetoothDeviceInfo) obj2;
            if (monitoredBluetoothDeviceInfo.isValid()) {
                z16 = true;
            } else {
                p21.a.f323746a.b("MicroMsg.AppBrandMonitoredBluetoothDeviceService", "getAllInfoAsync, deviceInfo: " + monitoredBluetoothDeviceInfo + " is invalid");
                z16 = false;
            }
            if (z16) {
                arrayList.add(obj2);
            }
        }
        lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
    }
}
