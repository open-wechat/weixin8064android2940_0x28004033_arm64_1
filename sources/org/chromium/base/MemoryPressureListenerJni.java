package org.chromium.base;

import org.chromium.base.MemoryPressureListener;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class MemoryPressureListenerJni implements MemoryPressureListener.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.MemoryPressureListenerJni.1
        public void setInstanceForTesting(MemoryPressureListener.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            MemoryPressureListenerJni.testInstance = natives;
        }
    };
    private static MemoryPressureListener.Natives testInstance;

    /* renamed from: org.chromium.base.MemoryPressureListenerJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(MemoryPressureListener.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            MemoryPressureListenerJni.testInstance = natives;
        }
    }

    public static MemoryPressureListener.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            MemoryPressureListener.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of MemoryPressureListener.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new MemoryPressureListenerJni();
    }

    @Override // org.chromium.base.MemoryPressureListener.Natives
    public void onMemoryPressure(int i16) {
        GEN_JNI.org_chromium_base_MemoryPressureListener_onMemoryPressure(i16);
    }
}
