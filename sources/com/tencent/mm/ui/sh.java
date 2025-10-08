package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class sh implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SingleChatInfoUI f196642d;

    public sh(SingleChatInfoUI singleChatInfoUI) {
        this.f196642d = singleChatInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SingleChatInfoUI singleChatInfoUI = this.f196642d;
        if (com.tencent.mm.storage.d3.G3(singleChatInfoUI.f185487o)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "[+] onDeleteContact: chatbot username:%s, notify to server now.", singleChatInfoUI.f185487o);
            ((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).ma(singleChatInfoUI.f185487o);
            singleChatInfoUI.N6("yuanbao_chat_delete_suc", null);
        }
        singleChatInfoUI.setResult(1);
        singleChatInfoUI.finish();
    }
}
