package com.tencent.mm.plugin.appbrand.report;

import android.os.PersistableBundle;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes8.dex */
public final class y2 {

    /* renamed from: a, reason: collision with root package name */
    public static final y2 f83335a = new y2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f83336b = oh5.h.a(u2.f83319d);

    /* renamed from: c, reason: collision with root package name */
    public static final Integer[] f83337c = {1084, 1046, 1045};

    public static final r4 a(y2 y2Var) {
        y2Var.getClass();
        Object value = ((oh5.n) f83336b).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (r4) value;
    }

    public static final void b(y2 y2Var, String str) {
        y2Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeAppLaunchOpenSdkAdTracer", "reportKV key[18460] value[" + str + ']', null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(18460, str);
    }

    public final void c(AppBrandInitConfigWC initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        QualitySession qualitySession = initConfig.f72862a2;
        String str = qualitySession != null ? qualitySession.f83042d : null;
        if (str == null || str.length() == 0) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new v2(str, initConfig), "MicroMsg.WeAppLaunchOpenSdkAdTracer");
    }

    public final void d(LaunchParcel parcel, String instanceId) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        kotlin.jvm.internal.o.g(instanceId, "instanceId");
        if (parcel.f80025p == null) {
            Integer[] numArr = f83337c;
            AppBrandStatObject appBrandStatObject = parcel.f80024o;
            if (!ph5.z.E(numArr, appBrandStatObject != null ? Integer.valueOf(appBrandStatObject.f82713f) : null)) {
                return;
            }
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        PersistableBundle persistableBundle = parcel.C;
        String string = persistableBundle != null ? persistableBundle.getString("KEY_OPENSDK_AD_TRACE_KEY") : null;
        h0Var.f292782d = string;
        String str = string;
        if (str == null || str.length() == 0) {
            PersistableBundle persistableBundle2 = parcel.f80037w;
            h0Var.f292782d = persistableBundle2 != null ? persistableBundle2.getString("adUxInfo") : null;
        }
        CharSequence charSequence = (CharSequence) h0Var.f292782d;
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new w2(instanceId, h0Var), "MicroMsg.WeAppLaunchOpenSdkAdTracer");
    }

    public final void e(AppBrandInitConfigWC initConfig) {
        kotlin.jvm.internal.o.g(initConfig, "initConfig");
        QualitySession qualitySession = initConfig.f72862a2;
        String str = qualitySession != null ? qualitySession.f83042d : null;
        if (str == null || str.length() == 0) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new x2(str, initConfig), "MicroMsg.WeAppLaunchOpenSdkAdTracer");
    }
}
