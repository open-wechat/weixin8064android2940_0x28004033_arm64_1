package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomRealtimeInfoRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomRealtimeInfoResponse;

/* loaded from: classes4.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public u0 f224007d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f224008e;

    /* renamed from: f */
    public final int f224009f;

    public g(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new GetChatroomRealtimeInfoRequest();
        lVar.f66575b = new GetChatroomRealtimeInfoResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getchatroomrealtimeinfo";
        lVar.f66577d = 4316;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66583j = true;
        lVar.f66584k = 25000;
        this.f224009f = i16;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224008e = oVarA;
        GetChatroomRealtimeInfoRequest getChatroomRealtimeInfoRequest = (GetChatroomRealtimeInfoRequest) oVarA.f66620a.f66594a;
        getChatroomRealtimeInfoRequest.chatroom_name = str;
        getChatroomRealtimeInfoRequest.version = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224007d = u0Var;
        return dispatch(sVar, this.f224008e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4316;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f224007d.onSceneEnd(i17, i18, str, this);
    }
}
