package org.chromium.net;

import org.chromium.net.X509Util;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class X509UtilJni implements X509Util.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.net.X509UtilJni.1
        public void setInstanceForTesting(X509Util.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            X509UtilJni.testInstance = natives;
        }
    };
    private static X509Util.Natives testInstance;

    /* renamed from: org.chromium.net.X509UtilJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(X509Util.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            X509UtilJni.testInstance = natives;
        }
    }

    public static X509Util.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            X509Util.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of X509Util.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new X509UtilJni();
    }

    @Override // org.chromium.net.X509Util.Natives
    public void notifyClientCertStoreChanged() {
        GEN_JNI.org_chromium_net_X509Util_notifyClientCertStoreChanged();
    }

    @Override // org.chromium.net.X509Util.Natives
    public void notifyTrustStoreChanged() {
        GEN_JNI.org_chromium_net_X509Util_notifyTrustStoreChanged();
    }
}
