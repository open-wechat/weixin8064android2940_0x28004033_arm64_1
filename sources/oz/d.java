package oz;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import r53.a4;

/* loaded from: classes8.dex */
public class d implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) throws Throwable {
        oy1.e eVarHb = oy1.e.Hb();
        eVarHb.getClass();
        if (!"expt".equals(str)) {
            m2.s("MicroMsg.ExptService.Write", "receive expt xml but subtype[%s] is error", str);
        } else if (map == null || map.size() <= 0) {
            m2.s("MicroMsg.ExptService.Write", "receive expt xml but map is null", null);
        } else {
            String str2 = (String) map.get(".sysmsg.content");
            boolean z16 = false;
            if (x8.K0(str2)) {
                m2.s("MicroMsg.ExptService.Write", "receive expt xml but content is null", null);
            } else {
                qy1.a aVar = new qy1.a();
                if (aVar.a(str2) && aVar.f340904o == 1 && aVar.f340896d > 0) {
                    LinkedList linkedList = new LinkedList();
                    LinkedList linkedList2 = new LinkedList();
                    if (aVar.f340898f < 0) {
                        g0.INSTANCE.B(863L, 164L, 1L);
                        linkedList.add(Integer.valueOf(aVar.f340896d));
                    } else {
                        g0.INSTANCE.B(863L, 165L, 1L);
                        linkedList2.add(aVar);
                    }
                    eVarHb.Vc(0, linkedList, linkedList2);
                    eVarHb.ic(false);
                    eVarHb.mc(null, aVar);
                    z16 = true;
                }
            }
            if (z16) {
                m2.j("MicroMsg.ExptService.Write", "consumeNewXml xml [%s] ", str2);
            } else {
                eVarHb.Rb(str2);
            }
        }
        return null;
    }
}
