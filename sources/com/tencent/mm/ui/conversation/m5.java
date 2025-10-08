package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public final class m5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o5 f194965d;

    public m5(o5 o5Var) {
        this.f194965d = o5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.f0 f0Var;
        o5 o5Var = this.f194965d;
        b4 b4VarN = o5Var.n("message_fold");
        if (b4VarN != null) {
            if (b4VarN.f194571s.getTop() > o5Var.f195053s || b4VarN.f194571s.getTop() <= o5Var.f195052r) {
                o5Var.x(false);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            o5Var.x(true);
        }
    }
}
