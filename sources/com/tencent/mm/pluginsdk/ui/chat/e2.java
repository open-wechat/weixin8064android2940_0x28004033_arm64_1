package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179987d;

    public e2(ChatFooter chatFooter) {
        this.f179987d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatFooter chatFooter = this.f179987d;
        t9 t9Var = chatFooter.f179691g;
        if (t9Var != null) {
            t9Var.f();
            chatFooter.f179691g.setVisibility(8);
        }
    }
}
