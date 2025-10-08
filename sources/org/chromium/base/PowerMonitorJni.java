package org.chromium.base;

import org.chromium.base.PowerMonitor;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class PowerMonitorJni implements PowerMonitor.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.PowerMonitorJni.1
        public void setInstanceForTesting(PowerMonitor.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            PowerMonitorJni.testInstance = natives;
        }
    };
    private static PowerMonitor.Natives testInstance;

    /* renamed from: org.chromium.base.PowerMonitorJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(PowerMonitor.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            PowerMonitorJni.testInstance = natives;
        }
    }

    public static PowerMonitor.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            PowerMonitor.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of PowerMonitor.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new PowerMonitorJni();
    }

    @Override // org.chromium.base.PowerMonitor.Natives
    public void onBatteryChargingChanged() {
        GEN_JNI.org_chromium_base_PowerMonitor_onBatteryChargingChanged();
    }

    @Override // org.chromium.base.PowerMonitor.Natives
    public void onThermalStatusChanged(int i16) {
        GEN_JNI.org_chromium_base_PowerMonitor_onThermalStatusChanged(i16);
    }
}
