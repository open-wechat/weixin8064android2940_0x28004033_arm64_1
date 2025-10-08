package d45;

import bv4.n0;
import com.tencent.mm.autogen.events.ForwardChattingReportStartEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.be;
import dl.ce;
import iw1.f0;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class z extends com.tencent.mm.sdk.event.n {
    public z() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ForwardChattingReportStartEvent event = (ForwardChattingReportStartEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        be beVar = event.f51694g;
        if (beVar == null) {
            return true;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((mz.m) ((nz.q) n0.c(nz.q.class))).getClass();
        linkedHashMap.put("comment_scene", ex1.a.f224471n);
        String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
        if (strYa == null) {
            strYa = "";
        }
        linkedHashMap.put("behaviour_session_id", strYa);
        int i16 = beVar.f212415a;
        if (i16 == 51 || i16 == 129 || i16 == 63) {
            ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
            String strD = fx1.b.d();
            if (strD == null) {
                strD = "";
            }
            linkedHashMap.put("finder_tab_context_id", strD);
            ((mz.m) ((nz.r) n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            linkedHashMap.put("finder_context_id", strC != null ? strC : "");
        }
        ce ceVar = event.f51695h;
        Map map = ceVar.f212488a;
        if (map != 0) {
            map.putAll(linkedHashMap);
            linkedHashMap = map;
        }
        ceVar.f212488a = linkedHashMap;
        return true;
    }
}
