package com.tencent.mm.plugin.game.ui.chat_tab;

/* loaded from: classes6.dex */
public class v1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.e1 f132881d;

    /* renamed from: e */
    public final /* synthetic */ MMGameWebTabUI f132882e;

    public v1(MMGameWebTabUI mMGameWebTabUI, com.tencent.mm.plugin.game.model.e1 e1Var) {
        this.f132882e = mMGameWebTabUI;
        this.f132881d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMGameWebTabUI mMGameWebTabUI = this.f132882e;
        mMGameWebTabUI.f132777i.getGameTabWidget().e(mMGameWebTabUI.f132778m, this.f132881d.F2.f132099b);
    }
}
