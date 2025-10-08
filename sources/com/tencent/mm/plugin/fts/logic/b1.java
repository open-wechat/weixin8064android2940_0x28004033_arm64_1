package com.tencent.mm.plugin.fts.logic;

import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes9.dex */
public final class b1 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f129259n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ m1 f129260o;

    public b1(m1 m1Var, String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f129260o = m1Var;
        this.f129259n = userName;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteKefuContactTask";
    }

    @Override // fs2.c
    public boolean i() {
        m1 m1Var = this.f129260o;
        CopyOnWriteArraySet copyOnWriteArraySet = m1Var.f129357h;
        String str = this.f129259n;
        copyOnWriteArraySet.remove(str);
        ls2.e eVar = m1Var.f129355f;
        if (eVar != null) {
            eVar.e0(new int[]{131089, 131090}, str);
        }
        c3 c3VarPa = ((com.tencent.mm.plugin.fts.d0) bv4.n0.c(com.tencent.mm.plugin.fts.d0.class)).Pa();
        c3VarPa.f129278g.e0(es2.d.f223665l, str);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return "delete kefu contact " + this.f129259n;
    }
}
