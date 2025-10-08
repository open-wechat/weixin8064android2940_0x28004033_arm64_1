package org.chromium.base;

import org.chromium.base.ImportantFileWriterAndroid;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class ImportantFileWriterAndroidJni implements ImportantFileWriterAndroid.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.ImportantFileWriterAndroidJni.1
        public void setInstanceForTesting(ImportantFileWriterAndroid.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            ImportantFileWriterAndroidJni.testInstance = natives;
        }
    };
    private static ImportantFileWriterAndroid.Natives testInstance;

    public static ImportantFileWriterAndroid.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            ImportantFileWriterAndroid.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of ImportantFileWriterAndroid.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new ImportantFileWriterAndroidJni();
    }

    @Override // org.chromium.base.ImportantFileWriterAndroid.Natives
    public boolean writeFileAtomically(String str, byte[] bArr) {
        return GEN_JNI.org_chromium_base_ImportantFileWriterAndroid_writeFileAtomically(str, bArr);
    }
}
