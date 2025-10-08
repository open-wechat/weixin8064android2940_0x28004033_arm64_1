package com.tencent.mm.plugin.wallet_core.utils;

/* loaded from: classes8.dex */
public final class o0 {
    public o0(kotlin.jvm.internal.i iVar) {
    }

    public final p0 a(int i16) {
        p0 p0Var;
        p0[] p0VarArrValues = p0.values();
        int length = p0VarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                p0Var = null;
                break;
            }
            p0Var = p0VarArrValues[i17];
            if (p0Var.f170931d == i16) {
                break;
            }
            i17++;
        }
        return p0Var == null ? p0.f170928f : p0Var;
    }
}
