package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes6.dex */
public final class sb implements wb {

    /* renamed from: a, reason: collision with root package name */
    public AppBrandInitConfigWC f83364a;

    /* renamed from: b, reason: collision with root package name */
    public int f83365b;

    public sb(AppBrandInitConfigWC initialConfig) {
        kotlin.jvm.internal.o.g(initialConfig, "initialConfig");
        this.f83364a = initialConfig;
        this.f83365b = initialConfig.R1.f82713f;
    }

    @Override // com.tencent.mm.plugin.appbrand.wb
    public void a(AppBrandInitConfigWC newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        this.f83364a = newConfig;
        int i16 = newConfig.R1.f82713f;
        if (1038 != i16) {
            this.f83365b = i16;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.wb
    public Boolean b(AppBrandInitConfigWC newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        if (!this.f83364a.U1) {
            return null;
        }
        try {
            if (1038 == newConfig.R1.f82713f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC.FakeNativeRuntimeAutoReLaunchLogic", "shouldRelaunch return false. appId[" + this.f83364a.f72848d + "], reason=1038 back from other MiniProgram", null);
                return Boolean.FALSE;
            }
            String str = newConfig.f72853i;
            if (!(str == null || str.length() == 0)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC.FakeNativeRuntimeAutoReLaunchLogic", "shouldRelaunch return true appId[" + this.f83364a.f72848d + "] enterPath[" + newConfig.f72853i + ']', null);
                return Boolean.TRUE;
            }
            Boolean boolValueOf = Boolean.valueOf(this.f83365b != newConfig.R1.f82713f);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC.FakeNativeRuntimeAutoReLaunchLogic", "shouldRelaunch return " + boolValueOf.booleanValue() + " appId[" + this.f83364a.f72848d + "] mLastAcceptableScene[" + this.f83365b + "] newScene[" + newConfig.R1.f82713f + ']', null);
            return boolValueOf;
        } finally {
            a(newConfig);
        }
    }
}
