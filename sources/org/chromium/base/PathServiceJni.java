package org.chromium.base;

import org.chromium.base.PathService;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class PathServiceJni implements PathService.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.PathServiceJni.1
        public void setInstanceForTesting(PathService.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            PathServiceJni.testInstance = natives;
        }
    };
    private static PathService.Natives testInstance;

    public static PathService.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            PathService.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of PathService.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new PathServiceJni();
    }

    @Override // org.chromium.base.PathService.Natives
    public void override(int i16, String str) {
        GEN_JNI.org_chromium_base_PathService_override(i16, str);
    }
}
