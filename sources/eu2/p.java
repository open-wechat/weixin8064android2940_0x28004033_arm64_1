package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.LeaveChatroomRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.LeaveChatroomResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class p extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224034d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224035e;

    public p(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new LeaveChatroomRequest();
        lVar.f66575b = new LeaveChatroomResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/leavechatroom";
        lVar.f66577d = 4979;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224035e = oVarA;
        ((LeaveChatroomRequest) oVarA.f66620a.f66594a).chatroom_name = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224034d = u0Var;
        return dispatch(sVar, this.f224035e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4979;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiLeaveChatRoom", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f224034d.onSceneEnd(i17, i18, str, this);
    }
}
