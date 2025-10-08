package org.chromium.net;

import org.chromium.net.GURLUtils;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
public class GURLUtilsJni implements GURLUtils.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.net.GURLUtilsJni.1
        public void setInstanceForTesting(GURLUtils.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            GURLUtilsJni.testInstance = natives;
        }
    };
    private static GURLUtils.Natives testInstance;

    public static GURLUtils.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            GURLUtils.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of GURLUtils.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new GURLUtilsJni();
    }

    @Override // org.chromium.net.GURLUtils.Natives
    public String getOrigin(String str) {
        return GEN_JNI.org_chromium_net_GURLUtils_getOrigin(str);
    }
}
