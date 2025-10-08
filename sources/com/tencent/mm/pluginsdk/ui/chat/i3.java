package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class i3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180048d;

    public i3(ChatFooter chatFooter) {
        this.f180048d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ai4.l lVar = ChatFooter.f179661y5;
        this.f180048d.e1(true, null);
        ((gz.b0) t5.a()).getClass();
        if (((ea0.e) ((fa0.e) bv4.n0.c(fa0.e.class))).isTeenMode()) {
            return;
        }
        ((sh4.e) ((oq.m) bv4.n0.c(oq.m.class))).aa();
    }
}
