package org.chromium.base;

import org.chromium.base.JavaExceptionReporter;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class JavaExceptionReporterJni implements JavaExceptionReporter.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.JavaExceptionReporterJni.1
        public void setInstanceForTesting(JavaExceptionReporter.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            JavaExceptionReporterJni.testInstance = natives;
        }
    };
    private static JavaExceptionReporter.Natives testInstance;

    /* renamed from: org.chromium.base.JavaExceptionReporterJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(JavaExceptionReporter.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            JavaExceptionReporterJni.testInstance = natives;
        }
    }

    public static JavaExceptionReporter.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            JavaExceptionReporter.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of JavaExceptionReporter.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new JavaExceptionReporterJni();
    }

    @Override // org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaException(boolean z16, Throwable th6) {
        GEN_JNI.org_chromium_base_JavaExceptionReporter_reportJavaException(z16, th6);
    }

    @Override // org.chromium.base.JavaExceptionReporter.Natives
    public void reportJavaStackTrace(String str) {
        GEN_JNI.org_chromium_base_JavaExceptionReporter_reportJavaStackTrace(str);
    }
}
