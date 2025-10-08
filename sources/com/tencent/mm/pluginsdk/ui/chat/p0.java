package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes3.dex */
public class p0 implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180164d;

    public p0(ChatFooter chatFooter) {
        this.f180164d = chatFooter;
    }

    @Override // a45.e
    public void K5(String str) {
    }

    @Override // a45.e
    public void f1(String str) {
    }

    @Override // a45.e
    public void z0(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "onSendTextMore !", null);
        j4 j4Var = this.f180164d.D2;
        if (j4Var != null) {
            ((com.tencent.mm.ui.chatting.component.y6) ((hx4.c0) j4Var.a().f315255c.a(hx4.c0.class))).s0(102);
        }
    }
}
