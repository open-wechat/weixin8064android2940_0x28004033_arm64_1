package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.EnterChatroomRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.EnterChatroomResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class b extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f223997d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f223998e;

    public b(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new EnterChatroomRequest();
        lVar.f66575b = new EnterChatroomResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/enterchatroom";
        lVar.f66577d = 4593;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f223998e = oVarA;
        ((EnterChatroomRequest) oVarA.f66620a.f66594a).chatroom_name = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f223997d = u0Var;
        return dispatch(sVar, this.f223998e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4593;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiEnterChatRoom", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f223997d.onSceneEnd(i17, i18, str, this);
    }
}
