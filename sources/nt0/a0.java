package nt0;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes7.dex */
public class a0 implements r {
    public com.tencent.mm.modelbase.q0 a(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        String str2 = (String) map.get(".sysmsg.brand_username");
        String str3 = (String) map.get(".sysmsg.revoke_climsgid");
        String str4 = (String) map.get(".sysmsg.replacemsg");
        LinkedList linkedListO2 = ((com.tencent.mm.storage.k8) n8.b().v()).o2(str2, str3);
        if (linkedListO2 != null && !linkedListO2.isEmpty()) {
            Iterator it = linkedListO2.iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                if ((i8Var.F & 4) != 4) {
                    i8Var.g1(str4);
                    i8Var.setType(10000);
                    g9.n(i8Var, p0Var);
                    ((com.tencent.mm.storage.k8) n8.b().v()).vb(i8Var.getMsgId(), i8Var, true);
                }
                com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) n8.b().s()).p(str2);
                if (p3VarP != null && p3VarP.g1() > 0) {
                    if (p3VarP.g1() >= ((com.tencent.mm.storage.k8) n8.b().v()).W9(i8Var)) {
                        p3VarP.b2(p3VarP.g1() - 1);
                        ((com.tencent.mm.storage.q3) n8.b().s()).Y(p3VarP, p3VarP.l1());
                    }
                }
                rg0.j1.e().j(new z(this, i8Var));
            }
        }
        return null;
    }
}
