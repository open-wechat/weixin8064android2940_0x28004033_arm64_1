package org.chromium.base;

import org.chromium.base.CommandLine;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class CommandLineJni implements CommandLine.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.CommandLineJni.1
        public void setInstanceForTesting(CommandLine.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CommandLineJni.testInstance = natives;
        }
    };
    private static CommandLine.Natives testInstance;

    /* renamed from: org.chromium.base.CommandLineJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(CommandLine.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CommandLineJni.testInstance = natives;
        }
    }

    public static CommandLine.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            CommandLine.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CommandLine.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new CommandLineJni();
    }

    @Override // org.chromium.base.CommandLine.Natives
    public void appendSwitch(String str) {
        GEN_JNI.org_chromium_base_CommandLine_appendSwitch(str);
    }

    @Override // org.chromium.base.CommandLine.Natives
    public void appendSwitchWithValue(String str, String str2) {
        GEN_JNI.org_chromium_base_CommandLine_appendSwitchWithValue(str, str2);
    }

    @Override // org.chromium.base.CommandLine.Natives
    public void appendSwitchesAndArguments(String[] strArr) {
        GEN_JNI.org_chromium_base_CommandLine_appendSwitchesAndArguments(strArr);
    }

    @Override // org.chromium.base.CommandLine.Natives
    public String getSwitchValue(String str) {
        return GEN_JNI.org_chromium_base_CommandLine_getSwitchValue(str);
    }

    @Override // org.chromium.base.CommandLine.Natives
    public String[] getSwitchesFlattened() {
        return GEN_JNI.org_chromium_base_CommandLine_getSwitchesFlattened();
    }

    @Override // org.chromium.base.CommandLine.Natives
    public boolean hasSwitch(String str) {
        return GEN_JNI.org_chromium_base_CommandLine_hasSwitch(str);
    }

    @Override // org.chromium.base.CommandLine.Natives
    public void init(String[] strArr) {
        GEN_JNI.org_chromium_base_CommandLine_init(strArr);
    }

    @Override // org.chromium.base.CommandLine.Natives
    public void removeSwitch(String str) {
        GEN_JNI.org_chromium_base_CommandLine_removeSwitch(str);
    }
}
