package com.tencent.mm.plugin.luckymoney.model;

/* loaded from: classes10.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f136695d;

    public i2(r2 r2Var) {
        this.f136695d = r2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j0 j0VarG = j0.g();
        j0VarG.f200528c = new h("", 1);
        j0VarG.c(new w1(this), true);
    }
}
