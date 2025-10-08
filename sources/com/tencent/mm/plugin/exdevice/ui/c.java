package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f93867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f93868e;

    public c(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI, String str) {
        this.f93868e = exdeviceAddDataSourceUI;
        this.f93867d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExdeviceAddDataSourceUI exdeviceAddDataSourceUI = this.f93868e;
        exdeviceAddDataSourceUI.f93629q = tw4.e1.P(exdeviceAddDataSourceUI.getContext(), "", exdeviceAddDataSourceUI.getString(R.string.f46576zq), true, true, new b(this));
    }
}
