package com.tencent.mm.model.newabtest;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Iterator;
import java.util.LinkedList;
import rg0.j1;
import wq4.zz2;

/* loaded from: classes8.dex */
public class c implements h3 {
    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        d.f66293a = false;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.ABTestUpdater", "Update Error: %d, %d, next update will be performed %d(s) later", Integer.valueOf(i16), Integer.valueOf(i17), 86400);
            d.c();
            d.b(86400);
            d.a();
            return 0;
        }
        zz2 zz2Var = (zz2) oVar.f66621b.f66604a;
        d.c();
        j1.u().d().x(y2.USERINFO_ABTEST_SERVER_TIMESTAMP_INT, Integer.valueOf(zz2Var.f416512f));
        d.b(zz2Var.f416511e);
        LinkedList<Integer> linkedList = zz2Var.f416513g;
        if (x8.L0(linkedList)) {
            m2.s("MicroMsg.ABTestUpdater", "No expired Exp", null);
        } else {
            com.tencent.mm.storage.e eVarDa = a0.da();
            eVarDa.getClass();
            if (!x8.L0(linkedList)) {
                for (Integer num : linkedList) {
                    if (num != null) {
                        com.tencent.mm.storage.c cVar = new com.tencent.mm.storage.c();
                        cVar.field_expId = String.valueOf(num);
                        eVarDa.delete(cVar, "expId");
                    }
                }
            }
            com.tencent.mm.storage.b bVarAa = a0.aa();
            bVarAa.getClass();
            if (!x8.L0(linkedList)) {
                for (Integer num2 : linkedList) {
                    if (num2 != null) {
                        com.tencent.mm.storage.a aVar = new com.tencent.mm.storage.a();
                        aVar.field_expId = String.valueOf(num2);
                        bVarAa.delete(aVar, "expId");
                    }
                }
            }
        }
        LinkedList linkedList2 = zz2Var.f416510d;
        if (linkedList2 == null || linkedList2.size() == 0) {
            m2.s("MicroMsg.ABTestUpdater", "No Exp", null);
        } else {
            LinkedList linkedList3 = new LinkedList();
            LinkedList linkedList4 = new LinkedList();
            Iterator it = linkedList2.iterator();
            while (it.hasNext()) {
                a aVarC = b.c(yy0.j1.b((com.tencent.mm.protobuf.g) it.next()));
                linkedList3.addAll(aVarC.f66280a);
                linkedList4.addAll(aVarC.f66281b);
            }
            a0.da().O0(linkedList3, 0);
            a0.aa().G0(linkedList4, 1);
        }
        d.a();
        m2.j("MicroMsg.ABTestUpdater", "Update Interval: %d", Integer.valueOf(zz2Var.f416511e));
        return 0;
    }
}
