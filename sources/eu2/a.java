package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.BlockChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.BlockChatroomMsgResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f223995d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f223996e;

    public a(String str, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new BlockChatroomMsgRequest();
        lVar.f66575b = new BlockChatroomMsgResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/blockchatroommsg";
        lVar.f66577d = 4516;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f223996e = oVarA;
        BlockChatroomMsgRequest blockChatroomMsgRequest = (BlockChatroomMsgRequest) oVarA.f66620a.f66594a;
        blockChatroomMsgRequest.chatroom_name = str;
        blockChatroomMsgRequest.seq = j16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f223995d = u0Var;
        return dispatch(sVar, this.f223996e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4516;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiBlockChatRoomMsg", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f223995d.onSceneEnd(i17, i18, str, this);
    }
}
