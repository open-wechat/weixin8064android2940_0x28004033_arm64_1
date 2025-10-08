package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.app.Activity;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.ui.nc;

/* loaded from: classes8.dex */
public abstract class u {
    public static final boolean a(Activity activity, AppBrandInitConfig config, AppBrandStatObject stat) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(stat, "stat");
        if (!(config instanceof AppBrandInitConfigWC)) {
            return false;
        }
        try {
            if (!h.a((AppBrandInitConfigWC) config, stat)) {
                return false;
            }
            activity.overridePendingTransition(nc.f196245a, nc.f196246b);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
