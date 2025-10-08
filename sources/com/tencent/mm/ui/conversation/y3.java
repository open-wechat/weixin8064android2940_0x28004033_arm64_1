package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f195318d;

    public y3(r3 r3Var, b4 b4Var) {
        this.f195318d = b4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b4 b4Var = this.f195318d;
        b4Var.f194556d.requestLayout();
        b4Var.f194556d.invalidate();
    }
}
