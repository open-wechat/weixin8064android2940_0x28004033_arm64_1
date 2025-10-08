package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f93915d;

    public g(i iVar) {
        this.f93915d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zE = ej1.a.e();
        i iVar = this.f93915d;
        if (!zE) {
            ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = iVar.f93954a;
            int i16 = ExdeviceAddDataSourceUI.f93619t;
            exdeviceAddDataSourceUI.K6(1);
        } else {
            ExdeviceAddDataSourceUI exdeviceAddDataSourceUI2 = iVar.f93954a;
            int i17 = ExdeviceAddDataSourceUI.f93619t;
            exdeviceAddDataSourceUI2.K6(3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Start scan...", null);
        }
    }
}
