package org.chromium.base.metrics;

import gn5.a;
import org.chromium.base.metrics.StatisticsRecorderAndroid;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class StatisticsRecorderAndroidJni implements StatisticsRecorderAndroid.Natives {
    public static final a TEST_HOOKS = new a() { // from class: org.chromium.base.metrics.StatisticsRecorderAndroidJni.1
        public void setInstanceForTesting(StatisticsRecorderAndroid.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            StatisticsRecorderAndroidJni.testInstance = natives;
        }
    };
    private static StatisticsRecorderAndroid.Natives testInstance;

    public static StatisticsRecorderAndroid.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            StatisticsRecorderAndroid.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of StatisticsRecorderAndroid.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new StatisticsRecorderAndroidJni();
    }

    @Override // org.chromium.base.metrics.StatisticsRecorderAndroid.Natives
    public String toJson(int i16) {
        return GEN_JNI.org_chromium_base_metrics_StatisticsRecorderAndroid_toJson(i16);
    }
}
