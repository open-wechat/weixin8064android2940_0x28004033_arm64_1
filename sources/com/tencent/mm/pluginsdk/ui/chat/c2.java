package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.ui.chatting.component.bl;

/* loaded from: classes7.dex */
public class c2 implements r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179917a;

    public c2(ChatFooter chatFooter) {
        this.f179917a = chatFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.r9
    public void a() {
        ai4.l lVar = ChatFooter.f179661y5;
        this.f179917a.i0();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.r9
    public void b(String str) {
        ChatFooter chatFooter = this.f179917a;
        v4 v4Var = chatFooter.Q;
        if (v4Var != null) {
            v4Var.d(str);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatFooter", "onSendMsg listener is null !!!", null);
        }
        chatFooter.f179691g.n();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.r9
    public void c(boolean z16) {
        ChatFooter chatFooter = this.f179917a;
        if (z16) {
            l4 l4Var = chatFooter.f179773v2;
            if (l4Var != null) {
                ((bl) l4Var).a(Boolean.TRUE);
                return;
            }
            return;
        }
        l4 l4Var2 = chatFooter.f179773v2;
        if (l4Var2 != null) {
            ((bl) l4Var2).a(Boolean.FALSE);
        }
    }
}
