package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.MiniProgramNavigationBackResult;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class n0 implements com.tencent.luggage.sdk.launching.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k6 f77394a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f77395b;

    public n0(k6 k6Var, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f77394a = k6Var;
        this.f77395b = appBrandInitConfigWC;
    }

    @Override // com.tencent.luggage.sdk.launching.i
    public void a(Parcelable parcelable) {
        MiniProgramNavigationBackResult miniProgramNavigationBackResult = (MiniProgramNavigationBackResult) parcelable;
        AppBrandInitConfigWC token = this.f77395b;
        kotlin.jvm.internal.o.g(token, "token");
        k6 k6Var = this.f77394a;
        if (k6Var != null) {
            k6Var.O0(token, miniProgramNavigationBackResult);
        }
    }
}
