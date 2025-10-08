package lu2;

import android.view.View;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteInfo;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes9.dex */
public class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f300622d;

    public c0(x xVar) {
        this.f300622d = xVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        eu2.y yVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if ((view.getTag() instanceof VoteInfo) && ((VoteInfo) view.getTag()).can_vote) {
            boolean z16 = ((VoteInfo) view.getTag()).voted_by_me;
            x xVar = this.f300622d;
            if (z16) {
                String str = xVar.S;
                ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
                yVar = new eu2.y(str, chatroomMsgPack.seq, false, chatroomMsgPack.from_username, 16);
            } else {
                String str2 = xVar.S;
                ChatroomMsgPack chatroomMsgPack2 = xVar.f300713m;
                yVar = new eu2.y(str2, chatroomMsgPack2.seq, true, chatroomMsgPack2.from_username, 16);
            }
            j1.d().g(yVar);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
