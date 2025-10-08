package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f93889d;

    public e(i iVar) {
        this.f93889d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f93889d;
        if (iVar.f93954a.f93628p && !com.tencent.mm.sdk.platformtools.l2.a()) {
            iVar.f93954a.K6(4);
        } else {
            iVar.f93954a.K6(3);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ExdeviceAddDataSourceUI", "Start scan...", null);
        }
    }
}
