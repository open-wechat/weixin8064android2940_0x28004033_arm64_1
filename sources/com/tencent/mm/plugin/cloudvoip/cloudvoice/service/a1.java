package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes8.dex */
public class a1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b1 f90424d;

    public a1(b1 b1Var) {
        this.f90424d = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90424d.f90433a;
        if (o2Var.f90571o != vw.g.ReasonManual) {
            o2Var.f90571o = vw.g.ReasonInterrupted;
        }
    }
}
