package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.plugin.appbrand.service.l5;

/* loaded from: classes4.dex */
public final class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f71347d;

    public b0(c0 c0Var) {
        this.f71347d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f71347d;
        c0Var.f71352b.a(l5.Success_AllPkgDownloaded);
        d0.f71357b.remove(c0Var.f71351a, c0Var);
    }
}
