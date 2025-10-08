package com.tencent.mm.plugin.appbrand.debugger;

import java.util.Comparator;
import wq4.ir6;

/* loaded from: classes8.dex */
public class p1 implements Comparator {
    public p1(n1 n1Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ir6 ir6Var = (ir6) obj;
        ir6 ir6Var2 = (ir6) obj2;
        if (ir6Var == null || ir6Var2 == null) {
            return 0;
        }
        return ir6Var.f401834d - ir6Var2.f401834d;
    }
}
