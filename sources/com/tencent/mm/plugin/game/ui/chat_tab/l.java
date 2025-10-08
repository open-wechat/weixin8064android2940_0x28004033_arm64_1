package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes6.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f132845d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.e1 f132846e;

    /* renamed from: f */
    public final /* synthetic */ o f132847f;

    public l(o oVar, String str, com.tencent.mm.plugin.game.model.e1 e1Var) {
        this.f132847f = oVar;
        this.f132845d = str;
        this.f132846e = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        yv2.u uVar = this.f132847f.f132854b;
        if (uVar != null) {
            uVar.getGameTabWidget().e(this.f132845d, this.f132846e.F2.f132099b);
        }
    }
}
