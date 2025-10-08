package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.ui.chatting.component.vk;

/* loaded from: classes7.dex */
public class k3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180073d;

    public k3(ChatFooter chatFooter) {
        this.f180073d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        hx4.e2 e2Var;
        ChatFooter chatFooter = this.f180073d;
        j4 j4Var = chatFooter.D2;
        if (j4Var == null || j4Var.a() == null || (e2Var = (hx4.e2) chatFooter.D2.a().f315255c.a(hx4.e2.class)) == null) {
            return;
        }
        vk vkVar = (vk) e2Var;
        vkVar.f188269v = true;
        vkVar.u0();
    }
}
