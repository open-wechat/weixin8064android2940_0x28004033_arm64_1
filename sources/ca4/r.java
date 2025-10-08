package ca4;

import com.tencent.mm.plugin.trafficmonitor.TrafficClickFlowReceiver;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public class r extends de5.n {

    /* renamed from: d */
    public final /* synthetic */ dm.f f21432d;

    /* renamed from: e */
    public final /* synthetic */ String f21433e;

    public r(dm.f fVar, String str) {
        this.f21432d = fVar;
        this.f21433e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f21433e;
        dm.f fVar = this.f21432d;
        if (fVar == null) {
            p pVar = (p) ((ConcurrentHashMap) q.f21428a).remove(str);
            long jO = r4.G().o("FileTransportStats_accumulateSize");
            if (pVar != null) {
                long j16 = pVar.f21426c;
                long j17 = pVar.f21425b;
                if (j17 >= j16) {
                    jO += j17 - j16;
                    r4.G().y("FileTransportStats_accumulateSize", jO);
                    m2.j("FileTransportStats", pVar.toString(), null);
                } else {
                    m2.j("FileTransportStats", "error: total len < finished len, fileInfo=%s", pVar.toString());
                }
            }
            m2.j("FileTransportStats", "accumulate size = %d", Long.valueOf(jO));
            return;
        }
        Map map = q.f21428a;
        p pVar2 = (p) ((ConcurrentHashMap) map).get(str);
        long jO2 = r4.G().o("FileTransportStats_accumulateSize");
        if (pVar2 != null) {
            long j18 = fVar.field_finishedLength;
            long j19 = pVar2.f21426c;
            if (j18 < j19) {
                m2.j("FileTransportStats", "error: current finished len(%d) < last finished len(%d)", Long.valueOf(j18), Long.valueOf(pVar2.f21426c));
                return;
            } else {
                r4.G().y("FileTransportStats_accumulateSize", jO2 + (j18 - j19));
                pVar2.f21426c = fVar.field_finishedLength;
                return;
            }
        }
        r4.G().y("FileTransportStats_accumulateSize", jO2 + fVar.field_finishedLength);
        ((ConcurrentHashMap) map).put(str, new p(this.f21433e, fVar.field_toltalLength, fVar.field_finishedLength, fVar.field_isUploadTask));
        Map map2 = TrafficClickFlowReceiver.f165368a;
        if (System.currentTimeMillis() - TrafficClickFlowReceiver.f165370c <= 10000) {
            return;
        }
        Iterator it = ((ConcurrentHashMap) o0.b().f21420a).values().iterator();
        while (it.hasNext()) {
            ((g0) it.next()).f21354e = str;
        }
        m2.s("FileTransportStats", "abnormal file transport: mediaId=%s, info=[%s]", str, fVar.toString());
    }
}
