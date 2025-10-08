package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.GameLifeSessionStruct;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameChatTabUI f132867d;

    public s(GameChatTabUI gameChatTabUI) {
        this.f132867d = gameChatTabUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/chat_tab/GameChatTabUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameChatTabUI gameChatTabUI = this.f132867d;
        long intExtra = gameChatTabUI.getIntent().getIntExtra("game_report_from_scene", 0);
        GameLifeSessionStruct gameLifeSessionStruct = new GameLifeSessionStruct();
        gameLifeSessionStruct.f55504d = 2L;
        gameLifeSessionStruct.f55505e = 201L;
        gameLifeSessionStruct.f55506f = 0L;
        gameLifeSessionStruct.f55507g = 7L;
        gameLifeSessionStruct.f55508h = intExtra;
        gameLifeSessionStruct.k();
        aw2.f.u(gameChatTabUI, gameChatTabUI.f132682r);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/chat_tab/GameChatTabUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
