package com.tencent.mm.plugin.finder.assist;

import wq4.ym2;

/* loaded from: classes2.dex */
public abstract class s7 {
    public static final boolean a(ym2 ym2Var) {
        kotlin.jvm.internal.o.g(ym2Var, "<this>");
        if (ym2Var.getInteger(3) == 1 || ym2Var.getInteger(3) == 4) {
            return true;
        }
        if (ym2Var.getInteger(3) == 5) {
            wq4.l1 l1Var = (wq4.l1) ym2Var.getCustom(19);
            if (l1Var != null && a.a(l1Var)) {
                return true;
            }
        }
        return false;
    }
}
