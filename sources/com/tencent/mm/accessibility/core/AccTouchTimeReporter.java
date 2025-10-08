package com.tencent.mm.accessibility.core;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import kotlin.Metadata;
import kq1.a;
import lq1.v;
import nt0.kc;
import oh5.l;
import ph5.b1;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0014\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u00a8\u0006\u001c"}, d2 = {"Lcom/tencent/mm/accessibility/core/AccTouchTimeReporter;", "", "", "isEnable", "Loh5/f0;", "recordTimeDuration", "", "durMs", "addToDurTimeMs", "tryReport", "realReportDurTime", "onNotifyChange", "onAppForeground", "", "TAG", "Ljava/lang/String;", AccTouchTimeReporter.MMKVKey_TouchDurTimeMs, AccTouchTimeReporter.MMKVKey_LastReportTimeMs, "Lcom/tencent/mm/sdk/platformtools/r4;", "kotlin.jvm.PlatformType", "mmkv", "Lcom/tencent/mm/sdk/platformtools/r4;", "lastRecordTouchEnableTimeMs", "J", "lastTouchEnable", "Z", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccTouchTimeReporter {
    private static final String MMKVKey_LastReportTimeMs = "MMKVKey_LastReportTimeMs";
    private static final String MMKVKey_TouchDurTimeMs = "MMKVKey_TouchDurTimeMs";
    private static final String TAG = "MicroMsg.AccTouchTimeReporter";
    private static long lastRecordTouchEnableTimeMs;
    private static boolean lastTouchEnable;
    public static final AccTouchTimeReporter INSTANCE = new AccTouchTimeReporter();
    private static final r4 mmkv = r4.H("AccTouchTimeReporter");

    private AccTouchTimeReporter() {
    }

    private final void addToDurTimeMs(long j16) {
        r4 r4Var = mmkv;
        long j17 = r4Var.getLong(MMKVKey_TouchDurTimeMs, 0L);
        r4Var.putLong(MMKVKey_TouchDurTimeMs, j17 + j16);
        m2.j(TAG, "addToDurTimeMs:" + j17 + " + " + j16, null);
    }

    private final void realReportDurTime(long j16) {
        m2.j(TAG, "realReport: " + j16, null);
        ((a) ((v) n0.c(v.class))).lc("touch_enable_dur_oneday", b1.d(new l("durTime", Long.valueOf(j16))), 33811);
    }

    private final void recordTimeDuration(boolean z16) {
        long jC = kc.c();
        if (lastTouchEnable) {
            addToDurTimeMs(jC - lastRecordTouchEnableTimeMs);
        }
        lastRecordTouchEnableTimeMs = jC;
        lastTouchEnable = z16;
        if (z16) {
            tryReport();
        }
    }

    private final void tryReport() {
        long jC = kc.c();
        r4 r4Var = mmkv;
        if (jC - r4Var.getLong(MMKVKey_LastReportTimeMs, 0L) > 86400000 || v9.f182561c) {
            realReportDurTime(r4Var.getLong(MMKVKey_TouchDurTimeMs, 0L));
            r4Var.putLong(MMKVKey_LastReportTimeMs, jC);
            r4Var.putLong(MMKVKey_TouchDurTimeMs, 0L);
        }
    }

    public final void onAppForeground(boolean z16) {
        if (a3.q()) {
            recordTimeDuration(z16);
        }
    }

    public final void onNotifyChange(boolean z16) {
        if (a3.q()) {
            recordTimeDuration(z16);
        }
    }
}
