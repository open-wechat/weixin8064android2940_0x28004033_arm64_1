package org.chromium.base;

import org.chromium.base.JavaHandlerThread;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class JavaHandlerThreadJni implements JavaHandlerThread.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.JavaHandlerThreadJni.1
        public void setInstanceForTesting(JavaHandlerThread.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            JavaHandlerThreadJni.testInstance = natives;
        }
    };
    private static JavaHandlerThread.Natives testInstance;

    public static JavaHandlerThread.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            JavaHandlerThread.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of JavaHandlerThread.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new JavaHandlerThreadJni();
    }

    @Override // org.chromium.base.JavaHandlerThread.Natives
    public void initializeThread(long j16, long j17) {
        GEN_JNI.org_chromium_base_JavaHandlerThread_initializeThread(j16, j17);
    }

    @Override // org.chromium.base.JavaHandlerThread.Natives
    public void onLooperStopped(long j16) {
        GEN_JNI.org_chromium_base_JavaHandlerThread_onLooperStopped(j16);
    }
}
