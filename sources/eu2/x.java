package eu2;

import com.tencent.mm.autogen.events.ChatRoomJoinOrQuitEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.UserConfirmStatusRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.UserConfirmStatusResponse;
import com.tencent.mm.sdk.platformtools.m2;
import dl.c2;

/* loaded from: classes2.dex */
public class x extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224053d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224054e;

    public x(String str, int i16, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new UserConfirmStatusRequest();
        lVar.f66575b = new UserConfirmStatusResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/userconfirmstatus";
        lVar.f66577d = 4530;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224054e = oVarA;
        UserConfirmStatusRequest userConfirmStatusRequest = (UserConfirmStatusRequest) oVarA.f66620a.f66594a;
        userConfirmStatusRequest.chatroom_name = str;
        userConfirmStatusRequest.confirm_status = i16;
        userConfirmStatusRequest.notification_id = j16;
        m2.j("GameChatRoom.CgiUserConfirmStatus", "chatRoomName:%s, status:%d, id:%d", str, Integer.valueOf(i16), Long.valueOf(j16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224053d = u0Var;
        return dispatch(sVar, this.f224054e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4530;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiUserConfirmStatus", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        if (i17 == 0 && i18 == 0) {
            UserConfirmStatusRequest userConfirmStatusRequest = (UserConfirmStatusRequest) this.f224054e.f66620a.f66594a;
            if (userConfirmStatusRequest.confirm_status == 1) {
                ChatRoomJoinOrQuitEvent chatRoomJoinOrQuitEvent = new ChatRoomJoinOrQuitEvent();
                c2 c2Var = chatRoomJoinOrQuitEvent.f51384g;
                c2Var.f212458a = 2;
                c2Var.f212459b = userConfirmStatusRequest.chatroom_name;
                chatRoomJoinOrQuitEvent.e();
            }
        }
        this.f224053d.onSceneEnd(i17, i18, str, this);
    }
}
