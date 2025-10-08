package com.tencent.mm.plugin.card.ui;

/* loaded from: classes13.dex */
public class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l1 f89654d;

    public j1(l1 l1Var) {
        this.f89654d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f89654d;
        if (l1Var.f89685d.f89456p0.getVisibility() != 0) {
            l1Var.f89685d.f89456p0.setVisibility(0);
        }
    }
}
