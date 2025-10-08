package com.tencent.mm.plugin.multitask;

/* loaded from: classes9.dex */
public final class r1 {
    public r1(kotlin.jvm.internal.i iVar) {
    }

    public final m0 a() {
        s1 s1Var = s1.f141692e;
        if (s1Var == null) {
            synchronized (this) {
                s1Var = s1.f141692e;
                if (s1Var == null) {
                    s1Var = new s1();
                    s1.f141692e = s1Var;
                }
            }
        }
        return s1Var;
    }
}
