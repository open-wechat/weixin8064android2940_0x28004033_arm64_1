package com.tencent.mm.accessibility.core;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.view.accessibility.AccessibilityManager;
import bv4.n0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import nt0.kc;
import oh5.l;
import ph5.c1;
import ph5.d0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\t\u0010\bR\u001c\u0010\f\u001a\n \u000b*\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/accessibility/core/AccInterceptActionReporter;", "", "Loh5/f0;", "realReport", "countService", "tryReportInterceptInfo", "", "TAG", "Ljava/lang/String;", AccInterceptActionReporter.MMKVKey_LastReportTimeMs, "Lcom/tencent/mm/sdk/platformtools/r4;", "kotlin.jvm.PlatformType", "mmkv", "Lcom/tencent/mm/sdk/platformtools/r4;", "", "lastTryTime", "J", "<init>", "()V", "feature-autoaccessibility_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccInterceptActionReporter {
    private static final String MMKVKey_LastReportTimeMs = "MMKVKey_LastReportTimeMs";
    private static final String TAG = "MicroMsg.AccInterceptActionReporter";
    private static long lastTryTime;
    public static final AccInterceptActionReporter INSTANCE = new AccInterceptActionReporter();
    private static final r4 mmkv = r4.H("AccInterceptActionReporter");

    private AccInterceptActionReporter() {
    }

    private final void countService() {
        m2.j(TAG, "countService", null);
        Object systemService = a3.f181960a.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null) {
            return;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        o.d(enabledAccessibilityServiceList);
        ArrayList<String> arrayList = new ArrayList(d0.q(enabledAccessibilityServiceList, 10));
        for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
            o.d(accessibilityServiceInfo);
            arrayList.add(AccServiceInfoReporterKt.getServiceName(accessibilityServiceInfo));
        }
        for (String str : arrayList) {
            r4 r4Var = mmkv;
            r4Var.putInt(str, r4Var.getInt(str, 0) + 1);
            m2.j(TAG, "countService:" + str, null);
        }
    }

    private final void realReport() {
        m2.j(TAG, "realReport", null);
        String[] strArrB = mmkv.b();
        o.f(strArrB, "allKeys(...)");
        ArrayList<String> arrayList = new ArrayList();
        for (String str : strArrB) {
            if (!o.b(str, MMKVKey_LastReportTimeMs)) {
                arrayList.add(str);
            }
        }
        for (String str2 : arrayList) {
            v vVar = (v) n0.c(v.class);
            l lVar = new l(FFmpegMetadataRetriever.METADATA_KEY_SERVICE_NAME, str2);
            r4 r4Var = mmkv;
            ((a) vVar).lc("service_action_intercept", c1.j(lVar, new l("count", String.valueOf(r4Var.getInt(str2, 0)))), 33811);
            m2.j(TAG, "realReport: " + str2 + " to " + r4Var.getInt(str2, 0), null);
        }
        mmkv.d();
    }

    public final void tryReportInterceptInfo() {
        long jC = kc.c();
        if (jC - lastTryTime < 5 * 1000) {
            return;
        }
        countService();
        m2.j(TAG, "tryReportFakeInfo", null);
        lastTryTime = jC;
        r4 r4Var = mmkv;
        long j16 = 60;
        if (jC - r4Var.getLong(MMKVKey_LastReportTimeMs, 0L) > 1 * 24 * j16 * 1000 * j16 || v9.f182561c) {
            realReport();
            r4Var.putLong(MMKVKey_LastReportTimeMs, jC);
        }
    }
}
