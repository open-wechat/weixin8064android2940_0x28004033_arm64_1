package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class dc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f84440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ec f84441e;

    public dc(ec ecVar, int i16) {
        this.f84441e = ecVar;
        this.f84440d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandXWebDownloadProxyUI appBrandXWebDownloadProxyUI = this.f84441e.f84463b;
        appBrandXWebDownloadProxyUI.f84261f.setMessage(appBrandXWebDownloadProxyUI.getContext().getString(R.string.f46318sf, String.valueOf(this.f84440d)));
    }
}
