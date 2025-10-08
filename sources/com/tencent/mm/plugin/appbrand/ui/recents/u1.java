package com.tencent.mm.plugin.appbrand.ui.recents;

import java.util.Iterator;

/* loaded from: classes12.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f84930d;

    public u1(a2 a2Var) {
        this.f84930d = a2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        a2 a2Var = this.f84930d;
        Iterator it = a2Var.f84798J.iterator();
        while (it.hasNext()) {
            c1 c1Var = (c1) it.next();
            a2Var.getClass();
            g4.b2 b2VarA = g4.o1.a(c1Var.itemView);
            a2Var.K.add(c1Var);
            b2VarA.g(0.0f);
            b2VarA.c(a2Var.f7811e);
            b2VarA.d(new v1(a2Var, c1Var, b2VarA));
            b2VarA.f();
        }
        a2Var.f84798J.clear();
    }
}
