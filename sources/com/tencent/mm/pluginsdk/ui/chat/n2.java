package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes7.dex */
public class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180116d;

    public n2(ChatFooter chatFooter) {
        this.f180116d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() {
        ai4.l lVar = ChatFooter.f179661y5;
        ChatFooter chatFooter = this.f180116d;
        chatFooter.K4 = chatFooter.getContext().getResources().getDimensionPixelSize(R.dimen.a8s);
        chatFooter.O4 = chatFooter.getContext().getResources().getDimensionPixelSize(R.dimen.a8s);
        int bottom = chatFooter.C3.getBottom() - lk.a(chatFooter.getContext(), 56);
        chatFooter.L4 = bottom;
        int i16 = chatFooter.E4;
        if (bottom <= i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "invalid maxHeight, value:%s", Integer.valueOf(bottom));
            chatFooter.L4 = i16 * 2;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "transMinHeight:%s, transHeight:%s, normalHeight:%s, maxHeight:%s, cancelWidth:%s, voiceWidth:%s, transWidth:%s", Integer.valueOf(i16), Integer.valueOf(chatFooter.K4), Integer.valueOf(chatFooter.O4), Integer.valueOf(chatFooter.L4), Integer.valueOf(chatFooter.G4), Integer.valueOf(chatFooter.P4), Integer.valueOf(chatFooter.F4));
    }
}
