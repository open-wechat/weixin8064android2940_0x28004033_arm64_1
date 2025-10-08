package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.SetChatroomMsgChosenRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.SetChatroomMsgChosenResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class u extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224046d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224047e;

    public u(String str, long j16, boolean z16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new SetChatroomMsgChosenRequest();
        lVar.f66575b = new SetChatroomMsgChosenResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/setchatroommsgchosen";
        lVar.f66577d = 4383;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224047e = oVarA;
        SetChatroomMsgChosenRequest setChatroomMsgChosenRequest = (SetChatroomMsgChosenRequest) oVarA.f66620a.f66594a;
        setChatroomMsgChosenRequest.chatroom_name = str;
        setChatroomMsgChosenRequest.seq = j16;
        setChatroomMsgChosenRequest.is_chosen = z16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224046d = u0Var;
        return dispatch(sVar, this.f224047e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4383;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiSetChatroomMsgChosen", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f224046d.onSceneEnd(i17, i18, str, this);
    }
}
