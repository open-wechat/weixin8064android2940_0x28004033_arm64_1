package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.MMGameWebTabUI;

/* loaded from: classes9.dex */
public class z1 implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ MMGameWebTabUI.IPCInvoke_readGameLifeConversation f132910d;

    public z1(MMGameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation) {
        this.f132910d = iPCInvoke_readGameLifeConversation;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        MMGameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation;
        com.tencent.mm.ipcinvoker.r rVar;
        if (!(u0Var.f264845d instanceof iw2.i) || (rVar = (iPCInvoke_readGameLifeConversation = this.f132910d).f132785d) == null) {
            return;
        }
        rVar.a(iPCInvoke_readGameLifeConversation.a());
    }
}
