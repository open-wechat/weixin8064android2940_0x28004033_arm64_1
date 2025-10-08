package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class k3 implements com.tencent.mm.modelbase.u0 {
    public k3(s3 s3Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var instanceof gr.l) {
            com.tencent.mm.pluginsdk.model.a3 a3Var = (com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var);
            if (a3Var.f178573i.get("FTSAddContactTestNetScene") != null) {
                List list = a3Var.f178570f;
                if (i16 == 0 && i17 == 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSSearchTestLogic", "bind contact %s success", list.toString());
                    return;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTSSearchTestLogic", "errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                if (i17 == -44) {
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(1);
                    HashMap map = new HashMap();
                    map.put((String) list.get(0), 0);
                    String str2 = (String) a3Var.f178573i.get("verifyTicket");
                    ((fr.a) ((gr.k) bv4.n0.c(gr.k.class))).getClass();
                    com.tencent.mm.pluginsdk.model.a3 a3Var2 = new com.tencent.mm.pluginsdk.model.a3(2, list, linkedList, null, "\u4f60\u597d\uff0c\u6211\u662f\u73cd\u60dc", str2, map, str2, "");
                    a3Var2.f178573i.put("FTSAddContactTestNetScene", Boolean.TRUE);
                    rg0.j1.d().g(a3Var2);
                }
                if (i16 == 4 && i17 == -24 && !x8.K0(str)) {
                    ((em.a) ((em.k) bv4.n0.c(em.k.class))).Fa(com.tencent.mm.sdk.platformtools.a3.f181960a, str);
                }
            }
        }
    }
}
