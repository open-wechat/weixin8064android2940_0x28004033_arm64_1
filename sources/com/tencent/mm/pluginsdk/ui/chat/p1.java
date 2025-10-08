package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.component.kk;

/* loaded from: classes7.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f180165d;

    public p1(q1 q1Var) {
        this.f180165d = q1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q1 q1Var = this.f180165d;
        ChatFooter chatFooter = q1Var.f180179d;
        ai4.l lVar = ChatFooter.f179661y5;
        if (chatFooter.f179719m.getTag(R.id.bpj) != null) {
            ChatFooter chatFooter2 = q1Var.f180179d;
            chatFooter2.setDelaySendAnim(false);
            chatFooter2.y(ChatFooter.k(chatFooter2, chatFooter2.f179719m.getText()));
            chatFooter2.f179719m.getSizeAnimController().resume();
            j4 j4Var = chatFooter2.D2;
            if (j4Var == null || j4Var.a() == null) {
                return;
            }
            ((kk) ((hx4.c2) chatFooter2.D2.a().f315255c.a(hx4.c2.class))).m0().resume();
        }
    }
}
