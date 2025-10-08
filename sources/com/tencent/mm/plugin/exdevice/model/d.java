package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes8.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f93318d;

    public d(k kVar) {
        this.f93318d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.f93318d;
        for (String str : kVar.f93405g.keySet()) {
            com.tencent.mm.sdk.platformtools.m2.j("ExDeviceSendIotLogic", "start send pending " + str, null);
            p.l(str, "send_data_failed");
        }
        kVar.f93405g.clear();
    }
}
