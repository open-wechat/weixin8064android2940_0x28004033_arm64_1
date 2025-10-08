package com.tencent.mm.ui.conversation;

import com.tencent.mm.ui.chatting.ChattingUIFragment;

/* loaded from: classes9.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f194724d;

    public d0(e0 e0Var) {
        this.f194724d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f194724d;
        ChattingUIFragment unused = e0Var.f194752h.chattingFragmet;
        if (e0Var.f194752h.chattingFragmet != null) {
            e0Var.f194752h.chattingFragmet.onActivityResult(e0Var.f194749e & 65535, e0Var.f194750f, e0Var.f194751g);
        }
    }

    public String toString() {
        return super.toString() + "|PostSelectImageJob_onActivityResult";
    }
}
