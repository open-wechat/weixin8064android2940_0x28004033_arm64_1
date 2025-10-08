package org.chromium.base;

import org.chromium.base.ApplicationStatus;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class ApplicationStatusJni implements ApplicationStatus.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.ApplicationStatusJni.1
        public void setInstanceForTesting(ApplicationStatus.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            ApplicationStatusJni.testInstance = natives;
        }
    };
    private static ApplicationStatus.Natives testInstance;

    public static ApplicationStatus.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            ApplicationStatus.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of ApplicationStatus.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new ApplicationStatusJni();
    }

    @Override // org.chromium.base.ApplicationStatus.Natives
    public void onApplicationStateChange(int i16) {
        GEN_JNI.org_chromium_base_ApplicationStatus_onApplicationStateChange(i16);
    }
}
