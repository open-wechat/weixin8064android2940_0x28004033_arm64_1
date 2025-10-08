package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f94078d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f94079e;

    public q(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI, u uVar) {
        this.f94079e = exdeviceAddDataSourceUI;
        this.f94078d = uVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        tw4.e1.k(this.f94079e, R.string.c2u, R.string.c2s, R.string.c2t, R.string.c2v, false, new o(this), new p(this)).show();
    }
}
