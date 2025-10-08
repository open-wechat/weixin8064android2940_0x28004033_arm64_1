package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f189883d;

    public d2(e2 e2Var) {
        this.f189883d = e2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e2 e2Var = this.f189883d;
        k2 k2Var = e2Var.f189892e;
        ox4.f fVar = k2Var.f189997f;
        if (fVar != null) {
            fVar.A(e2Var.f189891d, k2Var.f190000i.size());
        }
    }
}
