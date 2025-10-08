package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.GetCanJoinChatroomRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetCanJoinChatroomResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class i extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224013d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224014e;

    public i(Lbs lbs) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new GetCanJoinChatroomRequest();
        lVar.f66575b = new GetCanJoinChatroomResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getcanjoinchatroom";
        lVar.f66577d = 4631;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224014e = oVarA;
        GetCanJoinChatroomRequest getCanJoinChatroomRequest = (GetCanJoinChatroomRequest) oVarA.f66620a.f66594a;
        if (lbs != null) {
            getCanJoinChatroomRequest.lbs_info = lbs;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224013d = u0Var;
        return dispatch(sVar, this.f224014e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4631;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiGetRecommendChatRoom", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f224013d.onSceneEnd(i17, i18, str, this);
    }
}
