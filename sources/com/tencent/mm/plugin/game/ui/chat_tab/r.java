package com.tencent.mm.plugin.game.ui.chat_tab;

import android.os.MessageQueue;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.SwipeBackLayout;

/* loaded from: classes6.dex */
public class r implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ GameChatTabUI f132865d;

    public r(GameChatTabUI gameChatTabUI) {
        this.f132865d = gameChatTabUI;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        GameChatTabUI gameChatTabUI = this.f132865d;
        if (!gameChatTabUI.isDestroyed() && !gameChatTabUI.isFinishing()) {
            int i16 = GameChatTabUI.f132680s;
            gameChatTabUI.getSwipeBackLayout().setEnableGesture(false);
            View viewFindViewById = gameChatTabUI.findViewById(R.id.nsv);
            if (viewFindViewById != null) {
                ((SwipeBackLayout) viewFindViewById).setEnableGesture(false);
            }
        }
        return false;
    }
}
