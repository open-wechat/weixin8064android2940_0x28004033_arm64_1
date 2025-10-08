package org.chromium.base;

import org.chromium.base.CpuFeatures;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class CpuFeaturesJni implements CpuFeatures.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.CpuFeaturesJni.1
        public void setInstanceForTesting(CpuFeatures.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CpuFeaturesJni.testInstance = natives;
        }
    };
    private static CpuFeatures.Natives testInstance;

    public static CpuFeatures.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            CpuFeatures.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CpuFeatures.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new CpuFeaturesJni();
    }

    @Override // org.chromium.base.CpuFeatures.Natives
    public int getCoreCount() {
        return GEN_JNI.org_chromium_base_CpuFeatures_getCoreCount();
    }

    @Override // org.chromium.base.CpuFeatures.Natives
    public long getCpuFeatures() {
        return GEN_JNI.org_chromium_base_CpuFeatures_getCpuFeatures();
    }
}
