package i43;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import nt0.w1;
import ph5.c1;
import ph5.d0;
import r53.a4;
import rd5.t0;

/* loaded from: classes6.dex */
public final class r implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        String strK;
        m2.j("MassSendTipNewXmlConsumer", "consumeNewXml start!!", null);
        if (map == null) {
            m2.j("MassSendTipNewXmlConsumer", "values is null", null);
            return null;
        }
        if (!w1.y()) {
            m2.j("MassSendTipNewXmlConsumer", "is not ExDeviceEnv", null);
            return null;
        }
        vn4.b bVar = new vn4.b();
        bVar.fromXmlMap(map);
        vn4.c cVarK = bVar.k();
        if (cVarK == null || (strK = cVarK.k()) == null) {
            StringBuilder sb6 = new StringBuilder("masMsgId");
            vn4.c cVarK2 = bVar.k();
            sb6.append(cVarK2 != null ? cVarK2.k() : null);
            m2.j("MassSendTipNewXmlConsumer", sb6.toString(), null);
        } else {
            long jB = d8.b(strK);
            LinkedList<vn4.d> linkedListM = bVar.m();
            ArrayList arrayList = new ArrayList(d0.q(linkedListM, 10));
            for (vn4.d dVar : linkedListM) {
                String strM = dVar.m();
                if (strM == null) {
                    strM = "";
                }
                String strK2 = dVar.k();
                arrayList.add(new oh5.l(strM, Long.valueOf(strK2 != null ? d8.b(strK2) : 0L)));
            }
            Map mapO = c1.o(arrayList);
            m2.j("MassSysTipHelper", "insertSysTip talkerMap:" + mapO + ", masMsgId:" + jB, null);
            ((t0) t0.f344539d).g(new h43.d0(mapO, jB));
        }
        m2.j("MassSendTipNewXmlConsumer", "consumeNewXml success!!", null);
        return null;
    }
}
