package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class b2 implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179889a;

    public b2(ChatFooter chatFooter) {
        this.f179889a = chatFooter;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.j4
    public nx4.c a() {
        j4 j4Var = this.f179889a.D2;
        if (j4Var == null) {
            return null;
        }
        return j4Var.a();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.j4
    public String b() {
        j4 j4Var = this.f179889a.D2;
        return j4Var == null ? "" : j4Var.b();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.j4
    public String c() {
        ChatFooter chatFooter = this.f179889a;
        j4 j4Var = chatFooter.D2;
        return j4Var == null ? chatFooter.f179676d : j4Var.c();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.j4
    public int d() {
        j4 j4Var = this.f179889a.D2;
        if (j4Var == null) {
            return 0;
        }
        return j4Var.d();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.j4
    public com.tencent.mm.ui.chatting.manager.k e() {
        return null;
    }
}
