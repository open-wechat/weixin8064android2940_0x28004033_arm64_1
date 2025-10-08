package com.tencent.mm.pluginsdk.ui.chat;

import android.content.res.Resources;

/* loaded from: classes7.dex */
public class d3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f179969d;

    public d3(ChatFooter chatFooter) {
        this.f179969d = chatFooter;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatFooter", "withLastText: ", null);
        ChatFooter chatFooter = this.f179969d;
        chatFooter.X0();
        chatFooter.w0(true);
    }
}
