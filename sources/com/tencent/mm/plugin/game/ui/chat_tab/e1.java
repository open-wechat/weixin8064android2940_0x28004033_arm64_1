package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.plugin.game.ui.chat_tab.GameTabData2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class e1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GameTabData2.TabItem f132824d;

    /* renamed from: e */
    public final /* synthetic */ GameWebTabUI f132825e;

    public e1(GameWebTabUI gameWebTabUI, GameTabData2.TabItem tabItem) {
        this.f132825e = gameWebTabUI;
        this.f132824d = tabItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameWebTabUI gameWebTabUI = this.f132825e;
        if (gameWebTabUI.isFinishing() || gameWebTabUI.isDestroyed()) {
            m2.e("MicroMsg.GameWebTabUI", "isFinishing or isDestroyed", null);
        } else {
            com.tencent.mm.ipcinvoker.r rVar = GameWebTabUI.f132757w;
            gameWebTabUI.S6(this.f132824d, true);
        }
    }
}
