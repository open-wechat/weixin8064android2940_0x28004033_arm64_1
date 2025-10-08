package com.tencent.mm.plugin.profile.half_screen;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import r53.i3;
import wq4.cw4;
import wq4.dw4;
import wq4.rd4;

/* loaded from: classes.dex */
public final class q0 {
    public q0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(d3 d3Var, List list) {
        boolean z16 = false;
        if (list == null || d3Var == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(ph5.n0.T(list));
        if (arrayList.size() > 5) {
            return false;
        }
        if (!d3Var.u2()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (ti1.e.c(str)) {
                    arrayList2.add(str);
                }
            }
            d3Var.b3(com.tencent.mm.contact.a.a(arrayList2));
            com.tencent.mm.contact.a.d(d3Var);
            ((u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3Var);
            return true;
        }
        String strH1 = d3Var.h1();
        rd4 rd4Var = new rd4();
        rd4Var.f408975d = strH1;
        dw4 dw4Var = new dw4();
        dw4Var.f397710e = new LinkedList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            String str2 = (String) it5.next();
            if (ti1.e.c(str2)) {
                cw4 cw4Var = new cw4();
                cw4Var.f396837d = str2;
                LinkedList linkedList = dw4Var.f397710e;
                if (linkedList != null) {
                    linkedList.add(cw4Var);
                }
                arrayList3.add(str2);
            }
        }
        dw4Var.f397709d = arrayList3.size();
        rd4Var.f408976e = dw4Var;
        ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(60, rd4Var));
        d3 d3VarN = ((u1) ((i3) rg0.j1.s(i3.class))).fa().n(strH1, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0 && d3VarN.u2()) {
            String strA = com.tencent.mm.contact.a.a(arrayList3);
            m2.j("MicroMsg.ModPhoneUIC", "[dealModPhoneNumberList] username:%s %s", strH1, strA);
            d3VarN.b3(strA);
            com.tencent.mm.contact.a.d(d3VarN);
            ((u1) ((i3) rg0.j1.s(i3.class))).fa().o0(strH1, d3VarN);
            z16 = true;
        }
        return z16;
    }
}
