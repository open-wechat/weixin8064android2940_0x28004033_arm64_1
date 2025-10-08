package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r1 f132837d;

    /* renamed from: e */
    public final /* synthetic */ o f132838e;

    public i(o oVar, r1 r1Var) {
        this.f132838e = oVar;
        this.f132837d = r1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r1 r1Var = this.f132837d;
        if (r1Var != null) {
            r1Var.a(this.f132838e.f132854b.getHeight());
        }
    }
}
