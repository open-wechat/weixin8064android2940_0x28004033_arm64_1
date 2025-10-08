package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.gamelife.ui.GameLifeEmptyCoverView;
import com.tencent.mm.plugin.gamelife.ui.GameLifeLoadingCoverView;

/* loaded from: classes6.dex */
public class q implements r1 {

    /* renamed from: a */
    public final /* synthetic */ GameChatTabUI f132863a;

    public q(GameChatTabUI gameChatTabUI) {
        this.f132863a = gameChatTabUI;
    }

    @Override // com.tencent.mm.plugin.game.ui.chat_tab.r1
    public void a(int i16) {
        int i17 = GameChatTabUI.f132680s;
        GameChatTabUI gameChatTabUI = this.f132863a;
        ViewGroup.LayoutParams layoutParams = gameChatTabUI.K6().f284444b.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.bottomMargin = i16;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams3.topMargin = is4.a.b(gameChatTabUI, 152);
        FrameLayout frameLayout = gameChatTabUI.K6().f284445c;
        GameLifeLoadingCoverView gameLifeLoadingCoverView = gameChatTabUI.f133539m;
        if (gameLifeLoadingCoverView == null) {
            kotlin.jvm.internal.o.o("loadingCoverView");
            throw null;
        }
        frameLayout.addView(gameLifeLoadingCoverView, layoutParams3);
        FrameLayout frameLayout2 = gameChatTabUI.K6().f284445c;
        GameLifeEmptyCoverView gameLifeEmptyCoverView = gameChatTabUI.f133540n;
        if (gameLifeEmptyCoverView != null) {
            frameLayout2.addView(gameLifeEmptyCoverView, layoutParams3);
        } else {
            kotlin.jvm.internal.o.o("emptyCoverView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.game.ui.chat_tab.r1
    public void b(String str) {
        this.f132863a.f132682r = str;
    }
}
