package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.ReceiveChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.ReceiveChatroomMsgResponse;

/* loaded from: classes4.dex */
public class s extends n1 implements l0 {

    /* renamed from: d */
    public u0 f224041d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f224042e;

    /* renamed from: f */
    public final int f224043f;

    public s(String str, long j16, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ReceiveChatroomMsgRequest();
        lVar.f66575b = new ReceiveChatroomMsgResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/receivechatroommsg";
        lVar.f66577d = 4302;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66583j = true;
        lVar.f66584k = 25000;
        this.f224043f = i16;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224042e = oVarA;
        ReceiveChatroomMsgRequest receiveChatroomMsgRequest = (ReceiveChatroomMsgRequest) oVarA.f66620a.f66594a;
        receiveChatroomMsgRequest.chatroom_name = str;
        receiveChatroomMsgRequest.seq = j16;
        receiveChatroomMsgRequest.version = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224041d = u0Var;
        return dispatch(sVar, this.f224042e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4302;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f224041d.onSceneEnd(i17, i18, str, this);
    }
}
