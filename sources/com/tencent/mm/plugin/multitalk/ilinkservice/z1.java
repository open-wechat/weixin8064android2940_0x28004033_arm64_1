package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f141066d;

    public z1(a2 a2Var) {
        this.f141066d = a2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f141066d.f140706a;
        if (i4Var.f140833o != c4.ReasonManual) {
            i4Var.f140833o = c4.ReasonInterrupted;
        }
        i4Var.V = d4.ILinkErrCallBroken;
        i4Var.Y.c(8, i4Var.f140836p1, null);
    }
}
