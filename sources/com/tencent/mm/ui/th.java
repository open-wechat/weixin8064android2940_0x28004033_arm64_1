package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class th implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SingleChatInfoUI f196688d;

    public th(SingleChatInfoUI singleChatInfoUI) {
        this.f196688d = singleChatInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SingleChatInfoUI singleChatInfoUI = this.f196688d;
        if (com.tencent.mm.storage.d3.G3(singleChatInfoUI.f185487o)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "[+] onDeleteContact cancle: chatbot username:%s", singleChatInfoUI.f185487o);
            singleChatInfoUI.N6("yuanbao_chat_delete_cancel", null);
        }
    }
}
