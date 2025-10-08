package org.chromium.base;

import android.os.PowerManager;

/* loaded from: classes11.dex */
public final class PowerMonitorForQ {

    /* renamed from: org.chromium.base.PowerMonitorForQ$1 */
    public class AnonymousClass1 implements PowerManager.OnThermalStatusChangedListener {
        @Override // android.os.PowerManager.OnThermalStatusChangedListener
        public void onThermalStatusChanged(int i16) {
            PowerMonitorJni.get().onThermalStatusChanged(i16);
        }
    }

    private PowerMonitorForQ() {
    }

    public static void addThermalStatusListener(PowerManager powerManager) {
        powerManager.addThermalStatusListener(new PowerManager.OnThermalStatusChangedListener() { // from class: org.chromium.base.PowerMonitorForQ.1
            @Override // android.os.PowerManager.OnThermalStatusChangedListener
            public void onThermalStatusChanged(int i16) {
                PowerMonitorJni.get().onThermalStatusChanged(i16);
            }
        });
    }
}
