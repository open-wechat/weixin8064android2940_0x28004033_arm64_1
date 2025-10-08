package org.chromium.net;

import org.chromium.net.HttpNegotiateAuthenticator;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class HttpNegotiateAuthenticatorJni implements HttpNegotiateAuthenticator.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.net.HttpNegotiateAuthenticatorJni.1
        public void setInstanceForTesting(HttpNegotiateAuthenticator.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            HttpNegotiateAuthenticatorJni.testInstance = natives;
        }
    };
    private static HttpNegotiateAuthenticator.Natives testInstance;

    /* renamed from: org.chromium.net.HttpNegotiateAuthenticatorJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(HttpNegotiateAuthenticator.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            HttpNegotiateAuthenticatorJni.testInstance = natives;
        }
    }

    public static HttpNegotiateAuthenticator.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            HttpNegotiateAuthenticator.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of HttpNegotiateAuthenticator.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new HttpNegotiateAuthenticatorJni();
    }

    @Override // org.chromium.net.HttpNegotiateAuthenticator.Natives
    public void setResult(long j16, HttpNegotiateAuthenticator httpNegotiateAuthenticator, int i16, String str) {
        GEN_JNI.org_chromium_net_HttpNegotiateAuthenticator_setResult(j16, httpNegotiateAuthenticator, i16, str);
    }
}
