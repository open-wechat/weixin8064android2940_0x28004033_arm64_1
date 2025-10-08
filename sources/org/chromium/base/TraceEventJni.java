package org.chromium.base;

import org.chromium.base.TraceEvent;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class TraceEventJni implements TraceEvent.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.base.TraceEventJni.1
        public void setInstanceForTesting(TraceEvent.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            TraceEventJni.testInstance = natives;
        }
    };
    private static TraceEvent.Natives testInstance;

    public static TraceEvent.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            TraceEvent.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of TraceEvent.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new TraceEventJni();
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void addViewDump(int i16, int i17, boolean z16, boolean z17, String str, String str2, long j16) {
        GEN_JNI.org_chromium_base_TraceEvent_addViewDump(i16, i17, z16, z17, str, str2, j16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void begin(String str, String str2) {
        GEN_JNI.org_chromium_base_TraceEvent_begin(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void beginToplevel(String str) {
        GEN_JNI.org_chromium_base_TraceEvent_beginToplevel(str);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void beginWithIntArg(String str, int i16) {
        GEN_JNI.org_chromium_base_TraceEvent_beginWithIntArg(str, i16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void end(String str, String str2, long j16) {
        GEN_JNI.org_chromium_base_TraceEvent_end(str, str2, j16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void endToplevel(String str) {
        GEN_JNI.org_chromium_base_TraceEvent_endToplevel(str);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void finishAsync(String str, long j16) {
        GEN_JNI.org_chromium_base_TraceEvent_finishAsync(str, j16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void initViewHierarchyDump(long j16, Object obj) {
        GEN_JNI.org_chromium_base_TraceEvent_initViewHierarchyDump(j16, obj);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void instant(String str, String str2) {
        GEN_JNI.org_chromium_base_TraceEvent_instant(str, str2);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void instantAndroidIPC(String str, long j16) {
        GEN_JNI.org_chromium_base_TraceEvent_instantAndroidIPC(str, j16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void instantAndroidToolbar(int i16, int i17, int i18) {
        GEN_JNI.org_chromium_base_TraceEvent_instantAndroidToolbar(i16, i17, i18);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void registerEnabledObserver() {
        GEN_JNI.org_chromium_base_TraceEvent_registerEnabledObserver();
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public long startActivityDump(String str, long j16) {
        return GEN_JNI.org_chromium_base_TraceEvent_startActivityDump(str, j16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void startAsync(String str, long j16) {
        GEN_JNI.org_chromium_base_TraceEvent_startAsync(str, j16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public boolean viewHierarchyDumpEnabled() {
        return GEN_JNI.org_chromium_base_TraceEvent_viewHierarchyDumpEnabled();
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void webViewStartupStage1(long j16, long j17) {
        GEN_JNI.org_chromium_base_TraceEvent_webViewStartupStage1(j16, j17);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void webViewStartupStage2(long j16, long j17, boolean z16) {
        GEN_JNI.org_chromium_base_TraceEvent_webViewStartupStage2(j16, j17, z16);
    }

    @Override // org.chromium.base.TraceEvent.Natives
    public void webViewStartupTotalFactoryInit(long j16, long j17) {
        GEN_JNI.org_chromium_base_TraceEvent_webViewStartupTotalFactoryInit(j16, j17);
    }
}
