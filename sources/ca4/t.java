package ca4;

import com.tencent.mm.plugin.trafficmonitor.TrafficClickFlowReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

@cv4.b
/* loaded from: classes11.dex */
public class t extends bv4.w implements ab0.q {
    public void aa(String str) {
        m2.j("FileTransportStatsService", "A download event from " + str + " is occurred.", null);
        Map map = TrafficClickFlowReceiver.f165368a;
        TrafficClickFlowReceiver.f165370c = System.currentTimeMillis();
    }

    public void da(String str, dm.f fVar, dm.g gVar) {
        if (q.f21429b || str == null) {
            return;
        }
        if (fVar == null && gVar == null) {
            return;
        }
        if (fVar == null) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) q.f21431d;
            s sVar = (s) concurrentHashMap.get(str);
            if (sVar == null) {
                sVar = new s();
                concurrentHashMap.put(str, sVar);
            }
            sVar.f21434a++;
            sVar.f21435b = System.currentTimeMillis();
        }
        if (str.startsWith("finder")) {
            return;
        }
        ((t0) t0.f344539d).g(new r(fVar, str));
    }
}
