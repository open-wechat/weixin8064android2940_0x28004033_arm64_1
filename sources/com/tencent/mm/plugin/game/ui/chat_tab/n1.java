package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameWebTabUI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes9.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f132852d;

    public n1(o1 o1Var) {
        this.f132852d = o1Var;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        o1 o1Var = this.f132852d;
        o1Var.f132860d.a();
        GameWebTabUI.IPCInvoke_readGameLifeConversation iPCInvoke_readGameLifeConversation = o1Var.f132860d;
        com.tencent.mm.ipcinvoker.r rVar = iPCInvoke_readGameLifeConversation.f132768d;
        if (rVar != null) {
            rVar.a(iPCInvoke_readGameLifeConversation.f132770f);
        }
    }
}
