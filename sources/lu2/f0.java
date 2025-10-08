package lu2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ChatRoomAtFunctionEvent;
import com.tencent.mm.autogen.events.ChatRoomLocateInfoEvent;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomJumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.JumpInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgOptions;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import dl.b2;
import dl.d2;
import org.json.JSONException;
import rg0.j1;
import tw4.t4;

/* loaded from: classes9.dex */
public class f0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f300642d;

    public f0(x xVar) {
        this.f300642d = xVar;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        ChatroomJumpInfo chatroomJumpInfo;
        JumpInfo jumpInfo;
        MsgOptions msgOptions;
        VoteInfo voteInfo;
        int itemId = menuItem.getItemId();
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        x xVar = this.f300642d;
        switch (itemId) {
            case 9527:
                if (xVar.f300713m != null && xVar.M != null) {
                    ChatRoomAtFunctionEvent chatRoomAtFunctionEvent = new ChatRoomAtFunctionEvent();
                    String str = xVar.f300713m.from_username;
                    b2 b2Var = chatRoomAtFunctionEvent.f51383g;
                    b2Var.f212361a = str;
                    b2Var.f212362b = ((hu2.e) xVar.M).field_nickName;
                    chatRoomAtFunctionEvent.e();
                    long j16 = xVar.f300712i;
                    long j17 = xVar.f300711h;
                    ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
                    fVar.g(5L, 2L, j16, j17, chatroomMsgPack.seq, chatroomMsgPack.from_username, 0L, xVar.X);
                    break;
                }
                break;
            case 9528:
                if (xVar.f300713m != null) {
                    Intent intent = new Intent();
                    intent.putExtra("rawUrl", xVar.f300713m.msg_options.complaint_url);
                    oq4.l.j(xVar.f300710g, "webview", ".ui.tools.WebViewUI", intent, null);
                    break;
                }
                break;
            case 9529:
                if (xVar.M != null && xVar.N != null && (chatroomJumpInfo = xVar.Q) != null && (jumpInfo = chatroomJumpInfo.manage_jump_info) != null) {
                    String str2 = jumpInfo.jump_url;
                    if (!x8.K0(str2)) {
                        String strB = bu2.y.b(str2, "username=" + ((hu2.e) xVar.M).field_userName);
                        if (((hu2.e) xVar.N).field_userRole != null) {
                            strB = bu2.y.b(strB, "from_role=" + ((hu2.e) xVar.N).field_userRole.role);
                        }
                        if (((hu2.e) xVar.M).field_userRole != null) {
                            strB = bu2.y.b(strB, "to_role=" + ((hu2.e) xVar.M).field_userRole.role);
                        }
                        String strB2 = bu2.y.b(strB, "chatroom_name=" + xVar.S);
                        JumpInfo jumpInfo2 = new JumpInfo();
                        try {
                            jumpInfo2.parseFrom(xVar.Q.manage_jump_info.toByteArray());
                            jumpInfo2.jump_url = strB2;
                            bu2.y.h(xVar.f300710g, jumpInfo2);
                            break;
                        }
                    }
                }
                break;
            case 9530:
                ChatroomMsgPack chatroomMsgPack2 = xVar.f300713m;
                if (chatroomMsgPack2 != null) {
                    long j18 = chatroomMsgPack2.seq;
                    xVar.getClass();
                    Context context = xVar.f300710g;
                    i1 i1Var = new i1(context, 1, true);
                    i1Var.f198461i = new g0(xVar);
                    i1Var.f198469q = new h0(xVar, j18);
                    i1Var.s(true);
                    View viewInflate = LayoutInflater.from(context).inflate(R.layout.bht, (ViewGroup) null);
                    ((TextView) viewInflate.findViewById(R.id.mty)).setText(R.string.j4e);
                    i1Var.r(viewInflate, false);
                    i1Var.u();
                    break;
                }
                break;
            case 9531:
                ChatroomMsgPack chatroomMsgPack3 = xVar.f300713m;
                if (chatroomMsgPack3 != null) {
                    x.h(xVar, chatroomMsgPack3.seq, true);
                    break;
                }
                break;
            case 9532:
                ChatroomMsgPack chatroomMsgPack4 = xVar.f300713m;
                if (chatroomMsgPack4 != null) {
                    x.h(xVar, chatroomMsgPack4.seq, false);
                    break;
                }
                break;
            case 9533:
                if (xVar.f300713m != null) {
                    ChatRoomLocateInfoEvent chatRoomLocateInfoEvent = new ChatRoomLocateInfoEvent();
                    d2 d2Var = chatRoomLocateInfoEvent.f51385g;
                    d2Var.f212546a = 0;
                    d2Var.f212547b = xVar.f300713m.seq;
                    d2Var.f212548c = true;
                    chatRoomLocateInfoEvent.e();
                    long j19 = xVar.f300712i;
                    long j26 = xVar.f300711h;
                    ChatroomMsgPack chatroomMsgPack5 = xVar.f300713m;
                    fVar.g(13L, 2L, j19, j26, chatroomMsgPack5.seq, chatroomMsgPack5.from_username, 0L, xVar.X);
                    break;
                }
                break;
            case 9534:
                ChatroomMsgPack chatroomMsgPack6 = xVar.f300713m;
                if (chatroomMsgPack6 != null && (msgOptions = chatroomMsgPack6.msg_options) != null && (voteInfo = msgOptions.vote_info) != null && voteInfo.can_vote) {
                    j1.d().g(voteInfo.voted_by_me ? new eu2.y(xVar.S, chatroomMsgPack6.seq, false, chatroomMsgPack6.from_username, 15) : new eu2.y(xVar.S, chatroomMsgPack6.seq, true, chatroomMsgPack6.from_username, 15));
                    break;
                }
                break;
            default:
                xVar.w(menuItem.getItemId());
                break;
        }
    }
}
