package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class h4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f180032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f180033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180034f;

    public h4(ChatFooter chatFooter, boolean z16, int i16) {
        this.f180034f = chatFooter;
        this.f180032d = z16;
        this.f180033e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatFooter chatFooter = this.f180034f;
        boolean z16 = this.f180032d;
        if (!z16 && chatFooter.N1) {
            tw4.e1.r(chatFooter.getContext(), chatFooter.getContext().getString(this.f180033e), "");
            chatFooter.C0();
            return;
        }
        if (z16) {
            return;
        }
        chatFooter.C0();
        com.tencent.mm.ui.chatting.component.h7 h7Var = (com.tencent.mm.ui.chatting.component.h7) ((hx4.u1) chatFooter.D2.a().f315255c.a(hx4.u1.class));
        com.tencent.mm.ui.chatting.component.n8 n8Var = (com.tencent.mm.ui.chatting.component.n8) ((hx4.k0) h7Var.f186947d.f315255c.a(hx4.k0.class));
        ChatFooter chatFooter2 = n8Var.f187816e;
        if (chatFooter2 == null) {
            return;
        }
        h7Var.f187488m = chatFooter2.getLastQuoteMsgId();
        h7Var.f187491p = n8Var.f187816e.getLastPartialQuoteText();
        h7Var.f187490o = n8Var.f187816e.getLastQuoteMsgTalker();
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(h7Var.f186947d.v());
        if (p3VarP != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Conversation", "clearQuoteInfo", null);
            p3VarP.C1(0L);
            sn0.m mVar = (sn0.m) bv4.n0.c(sn0.m.class);
            String msgTalker = p3VarP.l1();
            ((ww.m) mVar).getClass();
            kotlin.jvm.internal.o.g(msgTalker, "msgTalker");
            l73.c.f296390a.e(msgTalker, null, null);
            ((com.tencent.mm.storage.q3) nt0.n8.b().s()).Y(p3VarP, p3VarP.l1());
        }
    }
}
