package com.tencent.mm.accessibility.core;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadSetting;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0004\u001a,\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003H\u0002\u001a\u0012\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t*\u00020\u0000\u001a\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0002\u001a \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002\"\u0014\u0010\u0014\u001a\u00020\u00018\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u0017\" \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\r0\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0019\u0010\u001a\",\u0010\u001b\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\u00180\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001b\u0010\u001a\u00a8\u0006\u001c"}, d2 = {"Landroid/accessibilityservice/AccessibilityServiceInfo;", "", "hasPerformActionCount", "", "hasMarkClearInfo", "hasMarkFakeInfo", "hasMarkInitInfo", "Lcom/tencent/mm/accessibility/core/ServiceReportInfo;", "convertToRptInfo", "", "kotlin.jvm.PlatformType", "getServiceName", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Lcom/tencent/mm/sdk/platformtools/r4;", "getMMKV", "mmkvName", "serviceName", DownloadSetting.TYPE_BOOLEAN, "Loh5/f0;", "cachePutMMKVBoolean", "OneDay", "I", "TAG", "Ljava/lang/String;", "", "typeMMKVMap", "Ljava/util/Map;", "cacheMap", "feature-autoaccessibility_release"}, k = 2, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class AccServiceInfoReporterKt {
    private static final int OneDay = 86400000;
    private static final String TAG = "MicroMsg.AccServiceInfoReporter";
    private static final Map<String, r4> typeMMKVMap = new LinkedHashMap();
    private static final Map<String, Map<String, Boolean>> cacheMap = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cachePutMMKVBoolean(String str, String str2, boolean z16) {
        Map<String, Map<String, Boolean>> map = cacheMap;
        Map<String, Boolean> map2 = map.get(str);
        Boolean bool = map2 != null ? map2.get(str2) : null;
        if (bool == null) {
            getMMKV(str).putBoolean(str2, z16);
            Map<String, Boolean> linkedHashMap = map.get(str);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
                map.put(str, linkedHashMap);
            }
            linkedHashMap.put(str2, Boolean.valueOf(z16));
            m2.j(TAG, "cachePutMMKVBoolean: cacheValue != boolean: " + str + ' ' + str2 + ' ' + z16, null);
            return;
        }
        if (o.b(bool, Boolean.valueOf(z16))) {
            return;
        }
        getMMKV(str).putBoolean(str2, z16);
        Map<String, Boolean> linkedHashMap2 = map.get(str);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap<>();
            map.put(str, linkedHashMap2);
        }
        linkedHashMap2.put(str2, Boolean.valueOf(z16));
        m2.j(TAG, "cachePutMMKVBoolean: cacheValue != boolean: " + str + ' ' + str2 + ' ' + z16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ServiceReportInfo convertToRptInfo(AccessibilityServiceInfo accessibilityServiceInfo, int i16, boolean z16, boolean z17, boolean z18) {
        String id6 = accessibilityServiceInfo.getId();
        o.f(id6, "getId(...)");
        String packageName = accessibilityServiceInfo.getResolveInfo().serviceInfo.packageName;
        o.f(packageName, "packageName");
        String name = accessibilityServiceInfo.getResolveInfo().serviceInfo.name;
        o.f(name, "name");
        String processName = accessibilityServiceInfo.getResolveInfo().serviceInfo.processName;
        o.f(processName, "processName");
        return new ServiceReportInfo(id6, packageName, name, processName, accessibilityServiceInfo.flags, accessibilityServiceInfo.getCapabilities(), accessibilityServiceInfo.eventTypes, accessibilityServiceInfo.feedbackType, Build.VERSION.SDK_INT >= 31 ? accessibilityServiceInfo.isAccessibilityTool() : false, i16, z16, z17, z18);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r4 getMMKV(String str) {
        Map<String, r4> map = typeMMKVMap;
        r4 r4Var = map.get(str);
        if (r4Var != null) {
            return r4Var;
        }
        r4 r4VarH = r4.H(str);
        o.d(r4VarH);
        map.put(str, r4VarH);
        return r4VarH;
    }

    public static final String getServiceName(AccessibilityServiceInfo accessibilityServiceInfo) {
        o.g(accessibilityServiceInfo, "<this>");
        return accessibilityServiceInfo.getResolveInfo().serviceInfo.name;
    }
}
