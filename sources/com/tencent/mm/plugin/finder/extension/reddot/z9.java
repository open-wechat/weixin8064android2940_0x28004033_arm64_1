package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.a14;
import wq4.bn3;
import wq4.cn3;
import wq4.pk2;
import wq4.u50;
import wq4.xi;

/* loaded from: classes9.dex */
public abstract class z9 {

    /* renamed from: a */
    public static final boolean f100271a;

    static {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        f100271a = vs4.c.a();
    }

    public static final u50 a(pk2 pk2Var, int i16, int i17) {
        kotlin.jvm.internal.o.g(pk2Var, "<this>");
        Object obj = null;
        Iterator it = d(pk2Var, i16, null, 2, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            boolean z16 = false;
            if (((u50) next).getInteger(0) >= i17) {
                z16 = true;
            }
            if (z16) {
                obj = next;
                break;
            }
        }
        return (u50) obj;
    }

    public static final oh5.o b(pk2 pk2Var, xa exposeModel) {
        Object next;
        kotlin.jvm.internal.o.g(pk2Var, "<this>");
        kotlin.jvm.internal.o.g(exposeModel, "exposeModel");
        a14 a14Var = exposeModel.field_exposeCnt;
        int integer = a14Var != null ? a14Var.getInteger(0) : 0;
        a14 a14Var2 = exposeModel.field_banCnt;
        int integer2 = a14Var2 != null ? a14Var2.getInteger(0) : 0;
        Iterator it = d(pk2Var, exposeModel.field_businessType, null, 2, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((u50) next).getInteger(0) == integer) {
                break;
            }
        }
        u50 u50Var = (u50) next;
        if (u50Var == null) {
            return null;
        }
        return new oh5.o(Integer.valueOf(integer), Integer.valueOf(integer2), u50Var);
    }

    public static final LinkedList c(pk2 pk2Var, int i16, LinkedList defaultValue) {
        Object next;
        kotlin.jvm.internal.o.g(pk2Var, "<this>");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        if (i16 == 0) {
            return defaultValue;
        }
        LinkedList list = pk2Var.getList(4);
        kotlin.jvm.internal.o.f(list, "getBiz_control_items(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((xi) next).getInteger(2) == i16) {
                break;
            }
        }
        xi xiVar = (xi) next;
        LinkedList<u50> list2 = xiVar != null ? xiVar.getList(1) : null;
        boolean z16 = list2 == null || list2.isEmpty();
        boolean z17 = f100271a;
        if (z16) {
            if (!z17) {
                return defaultValue;
            }
            ArrayList arrayList = new ArrayList(ph5.d0.q(defaultValue, 10));
            Iterator it5 = defaultValue.iterator();
            while (it5.hasNext()) {
                u50 u50Var = (u50) it5.next();
                arrayList.add("(n:" + u50Var.getInteger(0) + " m:" + u50Var.getInteger(1) + ')');
            }
            arrayList.toString();
            return defaultValue;
        }
        if (z17) {
            StringBuilder sb6 = new StringBuilder("getControlItems businessType=");
            sb6.append(i16);
            sb6.append(", biz controlItems=");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
            for (u50 u50Var2 : list2) {
                arrayList2.add("(n:" + u50Var2.getInteger(0) + " m:" + u50Var2.getInteger(1));
            }
            sb6.append(arrayList2);
            sb6.append(')');
            com.tencent.mm.sdk.platformtools.m2.j("FinderReddotFreqConfigExt", sb6.toString(), null);
        }
        return list2;
    }

    public static LinkedList d(pk2 pk2Var, int i16, LinkedList linkedList, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            i16 = 0;
        }
        if ((i17 & 2) != 0) {
            linkedList = pk2Var.getList(0);
            kotlin.jvm.internal.o.f(linkedList, "getControl_items(...)");
        }
        return c(pk2Var, i16, linkedList);
    }

    public static final String e(bn3 bn3Var) {
        kotlin.jvm.internal.o.g(bn3Var, "<this>");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(bn3Var.getInteger(0));
        sb6.append(": ");
        LinkedList<cn3> list = bn3Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getRecord_items(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (cn3 cn3Var : list) {
            kotlin.jvm.internal.o.d(cn3Var);
            arrayList.add("(" + cn3Var.getInteger(0) + ',' + cn3Var.getInteger(1) + ',' + cn3Var.getInteger(2) + ')');
        }
        sb6.append(arrayList);
        sb6.append('\n');
        return sb6.toString();
    }

    public static final boolean f(pk2 pk2Var, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(pk2Var, "<this>");
        Object obj = null;
        Iterator it = d(pk2Var, i16, null, 2, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((u50) next).getInteger(0) == i17) {
                obj = next;
                break;
            }
        }
        u50 u50Var = (u50) obj;
        return u50Var != null && i18 < u50Var.getInteger(1);
    }

    public static final void g(a14 a14Var, int i16, pk2 freqConfig, int i17) {
        u50 u50VarA;
        int integer;
        kotlin.jvm.internal.o.g(a14Var, "<this>");
        kotlin.jvm.internal.o.g(freqConfig, "freqConfig");
        if (a14Var.getInteger(0) > 0 || f(freqConfig, i16, i17, a14Var.getInteger(0))) {
            u50VarA = a(freqConfig, i16, i17);
            integer = (u50VarA != null ? u50VarA.getInteger(1) : 0) - a14Var.getInteger(0);
        } else {
            u50VarA = null;
            integer = 0;
        }
        a14Var.set(3, Integer.valueOf(integer));
        if (f100271a) {
            a14Var.getInteger(0);
            a14Var.getInteger(3);
            if (u50VarA != null) {
                u50VarA.getInteger(0);
            }
            if (u50VarA != null) {
                u50VarA.getInteger(1);
            }
        }
    }
}
