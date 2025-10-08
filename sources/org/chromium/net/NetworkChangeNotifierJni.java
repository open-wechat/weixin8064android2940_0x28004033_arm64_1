package org.chromium.net;

import org.chromium.net.NetworkChangeNotifier;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class NetworkChangeNotifierJni implements NetworkChangeNotifier.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.net.NetworkChangeNotifierJni.1
        public void setInstanceForTesting(NetworkChangeNotifier.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            NetworkChangeNotifierJni.testInstance = natives;
        }
    };
    private static NetworkChangeNotifier.Natives testInstance;

    /* renamed from: org.chromium.net.NetworkChangeNotifierJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(NetworkChangeNotifier.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            NetworkChangeNotifierJni.testInstance = natives;
        }
    }

    public static NetworkChangeNotifier.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            NetworkChangeNotifier.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of NetworkChangeNotifier.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new NetworkChangeNotifierJni();
    }

    @Override // org.chromium.net.NetworkChangeNotifier.Natives
    public void notifyConnectionCostChanged(long j16, NetworkChangeNotifier networkChangeNotifier, int i16) {
        GEN_JNI.org_chromium_net_NetworkChangeNotifier_notifyConnectionCostChanged(j16, networkChangeNotifier, i16);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.Natives
    public void notifyConnectionTypeChanged(long j16, NetworkChangeNotifier networkChangeNotifier, int i16, long j17) {
        GEN_JNI.org_chromium_net_NetworkChangeNotifier_notifyConnectionTypeChanged(j16, networkChangeNotifier, i16, j17);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.Natives
    public void notifyMaxBandwidthChanged(long j16, NetworkChangeNotifier networkChangeNotifier, int i16) {
        GEN_JNI.org_chromium_net_NetworkChangeNotifier_notifyMaxBandwidthChanged(j16, networkChangeNotifier, i16);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.Natives
    public void notifyOfNetworkConnect(long j16, NetworkChangeNotifier networkChangeNotifier, long j17, int i16) {
        GEN_JNI.org_chromium_net_NetworkChangeNotifier_notifyOfNetworkConnect(j16, networkChangeNotifier, j17, i16);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.Natives
    public void notifyOfNetworkDisconnect(long j16, NetworkChangeNotifier networkChangeNotifier, long j17) {
        GEN_JNI.org_chromium_net_NetworkChangeNotifier_notifyOfNetworkDisconnect(j16, networkChangeNotifier, j17);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.Natives
    public void notifyOfNetworkSoonToDisconnect(long j16, NetworkChangeNotifier networkChangeNotifier, long j17) {
        GEN_JNI.org_chromium_net_NetworkChangeNotifier_notifyOfNetworkSoonToDisconnect(j16, networkChangeNotifier, j17);
    }

    @Override // org.chromium.net.NetworkChangeNotifier.Natives
    public void notifyPurgeActiveNetworkList(long j16, NetworkChangeNotifier networkChangeNotifier, long[] jArr) {
        GEN_JNI.org_chromium_net_NetworkChangeNotifier_notifyPurgeActiveNetworkList(j16, networkChangeNotifier, jArr);
    }
}
