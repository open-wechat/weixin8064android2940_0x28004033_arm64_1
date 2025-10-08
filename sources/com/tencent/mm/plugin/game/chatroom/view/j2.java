package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class j2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameChatCommentFooter f130782d;

    public j2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130782d = gameChatCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatCommentFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameChatCommentFooter gameChatCommentFooter = this.f130782d;
        gameChatCommentFooter.f130533g.setVisibility(8);
        p2 p2Var = gameChatCommentFooter.G;
        p2Var.f130851a = false;
        p2Var.f130853c = null;
        p2Var.f130852b = false;
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/GameChatCommentFooter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
