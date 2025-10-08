package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f93334d;

    public e(k kVar) {
        this.f93334d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f93334d;
        for (String str : kVar.f93405g.keySet()) {
            com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "start send pending " + str, null);
            NetworkDeviceInfo networkDeviceInfo = (NetworkDeviceInfo) kVar.f93405g.get(str);
            if (networkDeviceInfo != null) {
                kVar.b(kVar.f93406h, networkDeviceInfo, kVar.f93411m);
            }
        }
        kVar.f93405g.clear();
    }
}
