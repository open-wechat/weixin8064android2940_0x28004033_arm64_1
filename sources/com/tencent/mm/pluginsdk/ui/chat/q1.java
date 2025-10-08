package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.ui.chatting.component.kk;

/* loaded from: classes7.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ChatFooter f180179d;

    public q1(ChatFooter chatFooter) {
        this.f180179d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        p1 p1Var = new p1(this);
        ChatFooter chatFooter = this.f180179d;
        chatFooter.post(p1Var);
        chatFooter.f179719m.getSizeAnimController().cancel();
        j4 j4Var = chatFooter.D2;
        if (j4Var == null || j4Var.a() == null) {
            return;
        }
        ((kk) ((hx4.c2) chatFooter.D2.a().f315255c.a(hx4.c2.class))).m0().cancel();
    }
}
