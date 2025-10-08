package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.sdk.platformtools.d4;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class p0 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ ChatRoomStateView f130849d;

    public p0(ChatRoomStateView chatRoomStateView) {
        this.f130849d = chatRoomStateView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ChatRoomStateView chatRoomStateView = this.f130849d;
        View view = chatRoomStateView.f130520g;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView$2", "onTimerExpired", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/game/chatroom/view/ChatRoomStateView$2", "onTimerExpired", "()Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        chatRoomStateView.f130527q = null;
        return true;
    }
}
