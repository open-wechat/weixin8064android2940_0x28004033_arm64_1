package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w1 f190032d;

    public v1(w1 w1Var) {
        this.f190032d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w1 w1Var = this.f190032d;
        c2 c2Var = w1Var.f190038e;
        ox4.f fVar = c2Var.f189997f;
        if (fVar != null) {
            fVar.A(w1Var.f190037d, c2Var.f190000i.size());
        }
    }
}
