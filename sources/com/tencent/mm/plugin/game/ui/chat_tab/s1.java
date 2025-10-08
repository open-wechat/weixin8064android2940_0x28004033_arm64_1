package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;

/* loaded from: classes6.dex */
public class s1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameTabData2.TabItem f132870d;

    /* renamed from: e */
    public final /* synthetic */ MMGameWebTabUI f132871e;

    public s1(MMGameWebTabUI mMGameWebTabUI, GameTabData2.TabItem tabItem) {
        this.f132871e = mMGameWebTabUI;
        this.f132870d = tabItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        MMGameWebTabUI mMGameWebTabUI = this.f132871e;
        if (mMGameWebTabUI.isFinishing() || mMGameWebTabUI.isDestroyed()) {
            return;
        }
        com.tencent.mm.ipcinvoker.r rVar = MMGameWebTabUI.f132776s;
        mMGameWebTabUI.P6(this.f132870d, true);
    }
}
