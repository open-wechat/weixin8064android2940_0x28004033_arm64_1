package com.tencent.mm.plugin.game.chatroom.view;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.Channel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class k2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ GameChatCommentFooter f130795d;

    public k2(GameChatCommentFooter gameChatCommentFooter) {
        this.f130795d = gameChatCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/GameChatCommentFooter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameChatCommentFooter gameChatCommentFooter = this.f130795d;
        if (gameChatCommentFooter.C != null) {
            String string = gameChatCommentFooter.f130536m.getText().toString();
            if (gameChatCommentFooter.f130533g.getVisibility() == 0 && (gameChatCommentFooter.f130533g.getTag() instanceof Channel)) {
                i16 = ((Channel) gameChatCommentFooter.f130533g.getTag()).channel_id;
            } else {
                Channel channel = gameChatCommentFooter.I;
                i16 = channel != null ? channel.channel_id : 0;
            }
            q2 q2Var = gameChatCommentFooter.C;
            gameChatCommentFooter.getClass();
            HashSet hashSet = new HashSet();
            for (String str : string.split("@")) {
                int iIndexOf = str.indexOf(8197);
                if (iIndexOf > 0) {
                    String strSubstring = str.substring(0, iIndexOf);
                    Iterator it = ((HashMap) gameChatCommentFooter.D).entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            String str2 = (String) entry.getKey();
                            if (((List) entry.getValue()).contains(strSubstring)) {
                                hashSet.add(str2);
                                break;
                            }
                        }
                    }
                }
            }
            q2Var.a(string, new LinkedList(hashSet), i16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/GameChatCommentFooter$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
