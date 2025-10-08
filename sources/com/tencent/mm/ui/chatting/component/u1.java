package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class u1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f188171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f188172e;

    public u1(g2 g2Var, String str) {
        this.f188172e = g2Var;
        this.f188171d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f188172e.f186947d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChatroomComponent", "[getChatroomInfoDetail] mChattingContext is null!", null);
        } else {
            nt0.s1.c(this.f188171d);
        }
    }
}
