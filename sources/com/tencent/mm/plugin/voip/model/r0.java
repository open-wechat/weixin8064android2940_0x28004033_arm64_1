package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f166744d;

    public r0(g1 g1Var) {
        this.f166744d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l3 l3Var = this.f166744d.f166480z;
        if (l3Var != null) {
            l3Var.I(false);
        }
    }
}
