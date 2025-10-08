package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f93926d;

    public h(i iVar) {
        this.f93926d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f93926d.f93954a;
        int i16 = ExdeviceAddDataSourceUI.f93619t;
        exdeviceAddDataSourceUI.K6(4);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Stop scan...", null);
    }
}
