package com.tencent.mm.plugin.game.ui.chat_tab;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes9.dex */
public final class b0 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ GameMsgNoticeFragment f132800a;

    public b0(GameMsgNoticeFragment gameMsgNoticeFragment) {
        this.f132800a = gameMsgNoticeFragment;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        GameMsgNoticeFragment gameMsgNoticeFragment = this.f132800a;
        int i16 = GameMsgNoticeFragment.f132691s;
        gameMsgNoticeFragment.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new e0(gameMsgNoticeFragment), gameMsgNoticeFragment.f132692d);
        WxRefreshLayout wxRefreshLayout = this.f132800a.f132695g;
        if (wxRefreshLayout != null) {
            wxRefreshLayout.f(true);
            return true;
        }
        kotlin.jvm.internal.o.o("refreshLayout");
        throw null;
    }
}
