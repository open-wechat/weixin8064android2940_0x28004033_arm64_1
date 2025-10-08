package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;

/* loaded from: classes8.dex */
public interface xb {
    AppBrandRuntime getActiveRuntime();

    Context getContext();

    int getStackSize();

    nb1.g getWindowAndroid();

    Context h();

    AppBrandRuntime i(AppBrandRuntime appBrandRuntime);

    void j(AppBrandRuntime appBrandRuntime, AppBrandInitConfig appBrandInitConfig);

    void k(AppBrandRuntime appBrandRuntime);

    default void l(AppBrandRuntime appBrandRuntime) {
    }

    boolean m(AppBrandRuntime appBrandRuntime);

    void n(AppBrandRuntime appBrandRuntime);

    void p(AppBrandRuntime appBrandRuntime, Object obj, Runnable runnable);
}
