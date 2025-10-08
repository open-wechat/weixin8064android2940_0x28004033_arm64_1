package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.SendChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.SendChatroomMsgResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;

/* loaded from: classes9.dex */
public class t extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224044d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224045e;

    public t(bu2.j jVar) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new SendChatroomMsgRequest();
        lVar.f66575b = new SendChatroomMsgResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/sendchatroommsg";
        lVar.f66577d = 4993;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224045e = oVarA;
        SendChatroomMsgRequest sendChatroomMsgRequest = (SendChatroomMsgRequest) oVarA.f66620a.f66594a;
        sendChatroomMsgRequest.chatroom_name = jVar.f18052b;
        ChatroomMsgPack chatroomMsgPack = new ChatroomMsgPack();
        chatroomMsgPack.msg_type = jVar.f18053c;
        chatroomMsgPack.from_username = jVar.f18051a;
        if (x8.K0(jVar.f18054d)) {
            Object[] objArr = new Object[4];
            String str = jVar.f18051a;
            str = str == null ? "" : str;
            char[] cArr = z2.f182641a;
            objArr[0] = z2.b(str.getBytes());
            objArr[1] = jVar.f18052b;
            objArr[2] = Integer.valueOf(x8.Q(10, 0));
            objArr[3] = Long.valueOf(System.currentTimeMillis());
            jVar.f18054d = String.format("gamelife_chatroom_%s%s%s_%s", objArr);
        }
        m2.j("GameChatRoom.CgiSendChatRoomMsg", "send chat msg, msgType:%d", Integer.valueOf(jVar.f18053c));
        chatroomMsgPack.cli_msg_id = jVar.f18054d;
        chatroomMsgPack.channel_id = jVar.f18055e;
        chatroomMsgPack.send_time = System.currentTimeMillis();
        chatroomMsgPack.msg_content = jVar.f18057g;
        chatroomMsgPack.msg_options = jVar.f18056f;
        sendChatroomMsgRequest.msg_pack = chatroomMsgPack;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224044d = u0Var;
        return dispatch(sVar, this.f224045e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4993;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiSendChatRoomMsg", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f224044d.onSceneEnd(i17, i18, str, this);
    }
}
