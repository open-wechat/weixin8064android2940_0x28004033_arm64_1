package lu2;

import android.view.View;
import com.tencent.mm.autogen.events.ChatRoomAtFunctionEvent;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import dl.b2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class u0 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f300700d;

    public u0(x xVar) {
        this.f300700d = xVar;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        x xVar = this.f300700d;
        if (xVar.M != null && !xVar.r() && !bu2.y.e(xVar.S).f18037b) {
            ChatRoomAtFunctionEvent chatRoomAtFunctionEvent = new ChatRoomAtFunctionEvent();
            String str = xVar.f300713m.from_username;
            b2 b2Var = chatRoomAtFunctionEvent.f51383g;
            b2Var.f212361a = str;
            b2Var.f212362b = ((hu2.e) xVar.M).field_nickName;
            chatRoomAtFunctionEvent.e();
            com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
            long j16 = xVar.f300712i;
            long j17 = xVar.f300711h;
            ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
            fVar.g(4L, 27L, j16, j17, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, xVar.X);
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/game/chatroom/piece/GameChatItemVH$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
