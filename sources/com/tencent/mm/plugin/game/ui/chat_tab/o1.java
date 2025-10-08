package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI;

/* loaded from: classes9.dex */
public class o1 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ GameWebTabUI.IPCInvoke_readGameLifeConversation f132860d;

    public o1(GameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation) {
        this.f132860d = iPCInvoke_readGameLifeConversation;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (u0Var.f264845d instanceof iw2.i) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            GameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = this.f132860d;
            if (jCurrentTimeMillis - iPCInvoke_readGameLifeConversation.f132769e < 1000) {
                return;
            }
            iPCInvoke_readGameLifeConversation.f132769e = jCurrentTimeMillis;
            if (iPCInvoke_readGameLifeConversation.f132768d != null) {
                ((rd5.t0) rd5.t0.f344539d).h(new n1(this), "MicroMsg.GameWebTabUI");
            }
        }
    }
}
