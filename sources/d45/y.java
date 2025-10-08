package d45;

import com.tencent.mm.autogen.events.ForwardChattingReportEndEvent;
import com.tencent.mm.autogen.events.ForwardChattingReportStartEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import dl.ae;
import dl.be;
import dl.ce;
import java.util.LinkedHashMap;
import java.util.Map;
import sn0.g0;

/* loaded from: classes9.dex */
public final class y extends fs4.c {

    /* renamed from: d */
    public static final y f208167d = new y();

    /* renamed from: e */
    public static boolean f208168e = true;

    public final int c(i8 i8Var) {
        String strJ = i8Var.j();
        if (strJ != null) {
            boolean z16 = x8.f182599a;
            rn0.q qVarU = rn0.q.u(strJ);
            Integer numValueOf = qVarU != null ? Integer.valueOf(qVarU.f347435i) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return -1;
    }

    public final void d(String talker, long j16) {
        kotlin.jvm.internal.o.g(talker, "talker");
        i8 i8VarN = g0.U0.n(talker, j16);
        if (i8VarN != null) {
            ForwardChattingReportStartEvent forwardChattingReportStartEvent = new ForwardChattingReportStartEvent();
            be beVar = forwardChattingReportStartEvent.f51694g;
            beVar.getClass();
            y yVar = f208167d;
            beVar.f212415a = yVar.c(i8VarN);
            forwardChattingReportStartEvent.e();
            ce ceVar = forwardChattingReportStartEvent.f51695h;
            Map map = ceVar.f212488a;
            if (map == null || map.isEmpty()) {
                return;
            }
            Map customParams = ceVar.f212488a;
            kotlin.jvm.internal.o.f(customParams, "customParams");
            synchronized (yVar.f233190b) {
                if (yVar.f233190b.containsKey(Long.valueOf(j16))) {
                    Map map2 = (Map) ((LinkedHashMap) yVar.f233190b).get(Long.valueOf(j16));
                    if (map2 != null) {
                        map2.putAll(customParams);
                    }
                } else {
                    Map map3 = yVar.f233190b;
                    Long lValueOf = Long.valueOf(j16);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(customParams);
                    map3.put(lValueOf, linkedHashMap);
                }
            }
        }
    }

    public final void e(i8 msgInfo, Map params, boolean z16) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        kotlin.jvm.internal.o.g(params, "params");
        Map mapB = b(msgInfo.getMsgId());
        ForwardChattingReportEndEvent forwardChattingReportEndEvent = new ForwardChattingReportEndEvent();
        int type = msgInfo.getType();
        ae aeVar = forwardChattingReportEndEvent.f51693g;
        aeVar.f212304a = type;
        aeVar.f212305b = f208167d.c(msgInfo);
        aeVar.f212307d = mapB;
        aeVar.f212308e = params;
        aeVar.f212306c = msgInfo.getMsgId();
        aeVar.f212309f = z16;
        aeVar.f212310g = msgInfo.V0();
        forwardChattingReportEndEvent.e();
        if (mapB == null || mapB.isEmpty()) {
            return;
        }
        params.putAll(mapB);
    }
}
