package org.chromium.base;

import org.chromium.base.FileUtils;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
public class FileUtilsJni implements FileUtils.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.FileUtilsJni.1
        public void setInstanceForTesting(FileUtils.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            FileUtilsJni.testInstance = natives;
        }
    };
    private static FileUtils.Natives testInstance;

    /* renamed from: org.chromium.base.FileUtilsJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(FileUtils.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            FileUtilsJni.testInstance = natives;
        }
    }

    public static FileUtils.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            FileUtils.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of FileUtils.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new FileUtilsJni();
    }

    @Override // org.chromium.base.FileUtils.Natives
    public String getAbsoluteFilePath(String str) {
        return GEN_JNI.org_chromium_base_FileUtils_getAbsoluteFilePath(str);
    }
}
