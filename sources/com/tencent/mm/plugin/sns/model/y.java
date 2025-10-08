package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import wq4.al6;

/* loaded from: classes4.dex */
public abstract class y {
    public static com.tencent.mm.modelbase.n1 a(String str, com.tencent.mm.modelbase.u0 u0Var, int i16) {
        SnsMethodCalculate.markStartTimeMs("getAddBrandScene", "com.tencent.mm.plugin.sns.model.AddBrandLogic");
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.model.AddBrandLogic");
        rg0.j1.d().a(30, u0Var);
        rg0.j1.d().a(i31.a.CTRL_INDEX, u0Var);
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.model.AddBrandLogic");
        if (com.tencent.mm.storage.d3.d4(str)) {
            ((n60.k) ((o60.b0) bv4.n0.c(o60.b0.class))).getClass();
            ox0.o oVar = new ox0.o(str, "", null);
            SnsMethodCalculate.markEndTimeMs("getAddBrandScene", "com.tencent.mm.plugin.sns.model.AddBrandLogic");
            return oVar;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(79);
        LinkedList linkedList2 = new LinkedList();
        linkedList2.add(str);
        gr.k kVar = (gr.k) bv4.n0.c(gr.k.class);
        LinkedList linkedList3 = new LinkedList();
        ((fr.a) kVar).getClass();
        com.tencent.mm.pluginsdk.model.a3 a3Var = new com.tencent.mm.pluginsdk.model.a3(1, linkedList2, linkedList, linkedList3, "", "", null, "", null);
        al6 al6Var = new al6();
        if (i16 == 182) {
            al6Var.f394885d = 2;
        } else {
            al6Var.f394885d = 1;
        }
        a3Var.Q(al6Var);
        SnsMethodCalculate.markEndTimeMs("getAddBrandScene", "com.tencent.mm.plugin.sns.model.AddBrandLogic");
        return a3Var;
    }

    public static void b(com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.model.AddBrandLogic");
        rg0.j1.d().s(30, u0Var);
        rg0.j1.d().s(i31.a.CTRL_INDEX, u0Var);
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.model.AddBrandLogic");
    }
}
