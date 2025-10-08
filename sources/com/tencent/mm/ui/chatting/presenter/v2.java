package com.tencent.mm.ui.chatting.presenter;

/* loaded from: classes7.dex */
public class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w2 f190033d;

    public v2(w2 w2Var) {
        this.f190033d = w2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w2 w2Var = this.f190033d;
        e3 e3Var = w2Var.f190040e;
        ox4.f fVar = e3Var.f189997f;
        if (fVar != null) {
            fVar.A(w2Var.f190039d, e3Var.f190000i.size());
        }
    }
}
