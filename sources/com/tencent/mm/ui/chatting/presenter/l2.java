package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class l2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m2 f189955d;

    public l2(m2 m2Var) {
        this.f189955d = m2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2 m2Var = this.f189955d;
        t2 t2Var = m2Var.f189961e;
        ox4.f fVar = t2Var.f189997f;
        if (fVar != null) {
            fVar.A(m2Var.f189960d, t2Var.f190000i.size());
        }
    }
}
