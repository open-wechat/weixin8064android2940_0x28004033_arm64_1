package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f187869d;

    public o0(m0 m0Var) {
        this.f187869d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m0 m0Var = this.f187869d;
        nx4.c cVar = m0Var.f186947d;
        if (cVar == null || cVar.f315255c.a(hx4.r0.class) == null) {
            return;
        }
        try {
            m0Var.f186947d.O(((com.tencent.mm.plugin.messenger.foundation.u1) bv4.n0.c(com.tencent.mm.plugin.messenger.foundation.u1.class)).fa().q(m0Var.f186947d.v()), m0Var.f186947d.f315264l.getIntent().getStringExtra("override_session_id"));
            ((tb) ((hx4.r0) m0Var.f186947d.f315255c.a(hx4.r0.class))).B();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChatBotComponent", th6, "[-] getContact on enter chatbot chatting failed.", new Object[0]);
        }
    }
}
