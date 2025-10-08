package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Intent;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.nl;

/* loaded from: classes6.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o f132843d;

    public k(o oVar) {
        this.f132843d = oVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        o oVar = this.f132843d;
        if (oVar.f132853a.isDestroyed() || oVar.f132853a.isFinishing()) {
            return;
        }
        String str = oVar.f132855c;
        oVar.getClass();
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.ChatTabPresenter", "preload url: %s", str);
        NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent = new NotifyGameWebviewOperationEvent();
        nl nlVar = notifyGameWebviewOperationEvent.f51888g;
        nlVar.f213676a = 3;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        nlVar.f213678c = intent;
        notifyGameWebviewOperationEvent.e();
    }
}
