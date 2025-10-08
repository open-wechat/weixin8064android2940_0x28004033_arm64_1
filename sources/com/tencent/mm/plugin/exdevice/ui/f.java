package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f93905d;

    public f(i iVar) {
        this.f93905d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f93905d.f93954a;
        int i16 = ExdeviceAddDataSourceUI.f93619t;
        exdeviceAddDataSourceUI.K6(1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Stop scan...", null);
    }
}
