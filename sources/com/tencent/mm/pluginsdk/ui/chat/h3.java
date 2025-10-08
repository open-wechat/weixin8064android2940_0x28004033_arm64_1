package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180031d;

    public h3(ChatFooter chatFooter) {
        this.f180031d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ai4.l lVar = ChatFooter.f179661y5;
        ChatFooter chatFooter = this.f180031d;
        chatFooter.w0(true);
        chatFooter.setToSendTextColor(true);
        boolean zShowSoftInput = chatFooter.F1.showSoftInput(chatFooter.f179719m.view(), 0);
        chatFooter.f179664a2++;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "showSoftInput %b, %s", Boolean.valueOf(zShowSoftInput), Integer.valueOf(chatFooter.f179664a2));
        if (zShowSoftInput || chatFooter.f179664a2 >= 10) {
            return;
        }
        chatFooter.postDelayed(this, 100L);
    }
}
