package com.tencent.mm.plugin.multitalk.model;

import android.widget.ImageView;

/* loaded from: classes13.dex */
public final class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f141200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f141201e;

    public i3(ImageView imageView, a0 a0Var) {
        this.f141200d = imageView;
        this.f141201e = a0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        a0 a0Var = this.f141201e;
        ((com.tencent.mm.feature.avatar.w) zVar).fa(this.f141200d, a0Var.getF141535m());
        a0Var.b();
    }
}
