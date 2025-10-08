package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameWebTabUI.IPCInvoke_readGameLifeConversation.AnonymousClass2 f132862d;

    public p1(GameWebTabUI.IPCInvoke_readGameLifeConversation.AnonymousClass2 anonymousClass2) {
        this.f132862d = anonymousClass2;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        GameWebTabUI.IPCInvoke_readGameLifeConversation.AnonymousClass2 anonymousClass2 = this.f132862d;
        GameWebTabUI.IPCInvoke_readGameLifeConversation.this.a();
        GameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = GameWebTabUI.IPCInvoke_readGameLifeConversation.this;
        com.tencent.mm.ipcinvoker.r rVar = iPCInvoke_readGameLifeConversation.f132768d;
        if (rVar != null) {
            rVar.a(iPCInvoke_readGameLifeConversation.f132770f);
        }
    }
}
