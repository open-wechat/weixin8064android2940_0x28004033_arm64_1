package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class pg implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ tg f187958d;

    public pg(tg tgVar) {
        this.f187958d = tgVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        tg tgVar = this.f187958d;
        if (tgVar.f188156v) {
            return;
        }
        tgVar.f188156v = true;
        tgVar.f188147m = -1L;
        nx4.c cVar = tgVar.f186947d;
        if (cVar != null) {
            cVar.G();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SearchComponent", "dismiss fts highlight", null);
    }
}
