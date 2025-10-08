package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f132808d;

    /* renamed from: e */
    public final /* synthetic */ GameMsgNoticeFragment f132809e;

    public c0(View view, GameMsgNoticeFragment gameMsgNoticeFragment) {
        this.f132808d = view;
        this.f132809e = gameMsgNoticeFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/GameMsgNoticeFragment$onBindHeaderViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("game_msg_center_tab_type", 2);
        Integer numValueOf = null;
        oq4.l.j(this.f132808d.getContext(), "game", ".ui.message.GameMsgCenterUI", intent, null);
        Object tag = view.getTag();
        if (tag != null) {
            numValueOf = Integer.valueOf(tag instanceof Integer ? ((Number) tag).intValue() : 0);
        }
        com.tencent.mm.game.report.l.c(a3.f181960a, 21, 2101, 2, 6, (int) nw2.a.f314870a, this.f132809e.N(numValueOf));
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameMsgNoticeFragment$onBindHeaderViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
