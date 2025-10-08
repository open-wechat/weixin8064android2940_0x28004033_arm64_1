package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcelable;

/* loaded from: classes13.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Parcelable f74005d;

    /* renamed from: e */
    public final /* synthetic */ m0 f74006e;

    public l0(m0 m0Var, Parcelable parcelable) {
        this.f74006e = m0Var;
        this.f74005d = parcelable;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f74006e;
        MainProcessTask.a(this.f74005d, m0Var.f74009d.f74011b);
        m0Var.f74009d.f74011b.v();
    }
}
