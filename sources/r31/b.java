package r31;

import com.tencent.mm.plugin.appbrand.performance.l;
import com.tencent.mm.sdk.platformtools.m2;
import eo.r0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f341769a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f341770b = Collections.synchronizedMap(new LinkedHashMap());

    public final void a(String instanceId, String str, String name, long j16, long j17, String str2) {
        String strA;
        o.g(instanceId, "instanceId");
        o.g(name, "name");
        m2.j("MicroMsg.AppBrandAuditsUtil", "instanceId: %s, appId: %s, name: %s, start: %d, end : %d, args: %s", instanceId, str, name, Long.valueOf(j16), Long.valueOf(j17), str2);
        l lVar = new l();
        lVar.f82259a = str;
        lVar.f82260b = "Native";
        lVar.f82262d = name;
        lVar.f82261c = "X";
        lVar.f82263e = j16;
        lVar.f82264f = j17;
        if (str2 == null || (strA = r0.a(str2)) == null) {
            strA = "";
        }
        lVar.f82265g = strA;
        m2.j("MicroMsg.AppBrandAuditsUtil", "traceEvent, instanceId: %s, appId: %s, name: %s, start: %d, end : %d, args: %s", instanceId, str, name, Long.valueOf(j16), Long.valueOf(j17), str2);
        Map auditsTraceExtraDataMap = f341770b;
        o.f(auditsTraceExtraDataMap, "auditsTraceExtraDataMap");
        synchronized (auditsTraceExtraDataMap) {
            m2.j("MicroMsg.AppBrandAuditsUtil", "addEventToMap, event is " + lVar, null);
            if (!auditsTraceExtraDataMap.containsKey(instanceId)) {
                auditsTraceExtraDataMap.put(instanceId, new ArrayList());
            }
            List list = (List) auditsTraceExtraDataMap.get(instanceId);
            if (list != null) {
                list.add(lVar);
            }
        }
    }
}
