package com.tencent.mm.plugin.game.ui.chat_tab;

import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.plugin.game.ui.message.InteractiveMsgMRecycleView;

/* loaded from: classes9.dex */
public final class d0 extends e2 {

    /* renamed from: a */
    public final /* synthetic */ GameMsgNoticeFragment f132819a;

    public d0(GameMsgNoticeFragment gameMsgNoticeFragment) {
        this.f132819a = gameMsgNoticeFragment;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        GameMsgNoticeFragment gameMsgNoticeFragment = this.f132819a;
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = gameMsgNoticeFragment.f132696h;
        if (interactiveMsgMRecycleView == null) {
            kotlin.jvm.internal.o.o("gameInteractiveMsgView");
            throw null;
        }
        c2 adapter = interactiveMsgMRecycleView.getAdapter();
        kotlin.jvm.internal.o.d(adapter);
        if (adapter.getItemCount() <= 1) {
            xu2.a aVar = gameMsgNoticeFragment.f132693e;
            kotlin.jvm.internal.o.d(aVar);
            aVar.f427673b.setVisibility(0);
        } else {
            xu2.a aVar2 = gameMsgNoticeFragment.f132693e;
            kotlin.jvm.internal.o.d(aVar2);
            aVar2.f427673b.setVisibility(8);
        }
    }
}
