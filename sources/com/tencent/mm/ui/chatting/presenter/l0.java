package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class l0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m0 f189953d;

    public l0(m0 m0Var) {
        this.f189953d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f189953d;
        s0 s0Var = m0Var.f189958e;
        ox4.f fVar = s0Var.f189997f;
        if (fVar != null) {
            fVar.A(m0Var.f189957d, s0Var.f190000i.size());
        }
    }
}
