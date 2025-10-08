package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public class n2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f81057d;

    public n2(AppBrandRuntime appBrandRuntime) {
        this.f81057d = appBrandRuntime;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        AppBrandRuntime appBrandRuntime = this.f81057d;
        appBrandRuntime.c("onResourcePrepareTimeout", new Object[0]);
        appBrandRuntime.R0();
        return false;
    }
}
