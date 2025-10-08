package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f190485d;

    public a1(h1 h1Var) {
        this.f190485d = h1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h1 h1Var = this.f190485d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = h1Var.C;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        h1Var.C.dismiss();
    }
}
