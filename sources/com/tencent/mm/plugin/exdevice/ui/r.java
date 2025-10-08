package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f94090d;

    public r(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f94090d = exdeviceAddDataSourceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f94090d.f93621f.notifyDataSetChanged();
    }
}
