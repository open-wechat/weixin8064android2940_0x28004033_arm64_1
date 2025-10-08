package com.tencent.mm.plugin.appbrand.debugger;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f73399d;

    public q1(n1 n1Var) {
        this.f73399d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var;
        LinkedList linkedList = new LinkedList();
        synchronized (this.f73399d.f73381b.f73194u) {
            linkedList.addAll(this.f73399d.f73388i);
            this.f73399d.f73388i.clear();
            n1Var = this.f73399d;
            n1Var.f73386g = false;
        }
        synchronized (n1Var) {
            n1Var.i(linkedList, true, false);
        }
    }
}
