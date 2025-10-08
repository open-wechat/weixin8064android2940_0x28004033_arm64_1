package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;
import android.widget.PopupWindow;

/* loaded from: classes7.dex */
public class i2 implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180047d;

    public i2(ChatFooter chatFooter) {
        this.f180047d = chatFooter;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() throws Resources.NotFoundException {
        ChatFooter chatFooter = this.f180047d;
        if (chatFooter.f179705i5 == m4.MODE_TRANS && chatFooter.f179727n4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "dismiss from keyback, need cancelRecording", null);
            chatFooter.f179744q3.b(6);
            chatFooter.Q.n();
        }
        ChatFooter.c(chatFooter);
        chatFooter.c1(0, true, -1);
    }
}
