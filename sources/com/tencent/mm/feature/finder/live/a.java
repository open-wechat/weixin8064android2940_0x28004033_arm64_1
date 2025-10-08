package com.tencent.mm.feature.finder.live;

import wq4.i92;
import wq4.ms0;
import wq4.tt1;

@cv4.b
/* loaded from: classes3.dex */
public final class a extends bv4.w implements s00.o0 {
    public com.tencent.mm.modelbase.i aa(long j16, long j17, int i16, ms0 cmdItem) {
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        return new rb2.f1(j16, j17, i16, cmdItem);
    }

    public ms0 da(String finderUsername, boolean z16) {
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        rb2.e1 e1Var = rb2.f1.f343955u;
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 4);
        i92 i92Var = new i92();
        i92Var.set(0, finderUsername);
        i92Var.set(1, Integer.valueOf(z16 ? 2 : 1));
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(i92Var.toByteArray()));
        return ms0Var;
    }

    public ms0 fa(boolean z16, String finderName) {
        kotlin.jvm.internal.o.g(finderName, "finderName");
        rb2.e1 e1Var = rb2.f1.f343955u;
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 8);
        tt1 tt1Var = new tt1();
        tt1Var.set(0, finderName);
        tt1Var.set(1, 1);
        tt1Var.set(2, Integer.valueOf(z16 ? 1 : 2));
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(tt1Var.toByteArray()));
        return ms0Var;
    }
}
