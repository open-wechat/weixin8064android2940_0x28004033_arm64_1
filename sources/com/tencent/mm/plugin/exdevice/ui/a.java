package com.tencent.mm.plugin.exdevice.ui;

/* loaded from: classes10.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f93847d;

    public a(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f93847d = exdeviceAddDataSourceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f93847d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = exdeviceAddDataSourceUI.f93629q;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        exdeviceAddDataSourceUI.f93629q.dismiss();
    }
}
