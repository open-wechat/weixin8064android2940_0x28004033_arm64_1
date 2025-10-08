package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo;

/* loaded from: classes8.dex */
public class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxaPkgWrappingInfo f79767d;

    public h1(r1 r1Var, WxaPkgWrappingInfo wxaPkgWrappingInfo) {
        this.f79767d = wxaPkgWrappingInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        WxaPkgWrappingInfo wxaPkgWrappingInfo = this.f79767d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPrepareTask", "runInClientProcess, prepare done, appPkg [%d | %s]", Integer.valueOf(wxaPkgWrappingInfo.pkgVersion), com.tencent.mm.sdk.platformtools.x8.v(wxaPkgWrappingInfo.f71037e));
    }
}
