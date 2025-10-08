package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomMsgResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224001d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224002e;

    /* renamed from: f, reason: collision with root package name */
    public final int f224003f;

    /* renamed from: g, reason: collision with root package name */
    public final long f224004g;

    public e(String str, long j16, long j17, int i16, long j18, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new GetChatroomMsgRequest();
        lVar.f66575b = new GetChatroomMsgResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getchatroommsg";
        lVar.f66577d = 4562;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224002e = oVarA;
        GetChatroomMsgRequest getChatroomMsgRequest = (GetChatroomMsgRequest) oVarA.f66620a.f66594a;
        getChatroomMsgRequest.chatroom_name = str;
        if (j16 > 0) {
            getChatroomMsgRequest.seq_gt = j16;
        } else if (j17 > 0) {
            getChatroomMsgRequest.seq_lt = j17;
        }
        getChatroomMsgRequest.channel_id = i17;
        this.f224003f = i16;
        this.f224004g = j18;
        m2.j("GameChatRoom.CgiGetChatRoomMsg", "gtSeq:%d, ltSeq:%d, channelId:%d", Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224001d = u0Var;
        return dispatch(sVar, this.f224002e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4562;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiGetChatRoomMsg", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        this.f224001d.onSceneEnd(i17, i18, str, this);
    }
}
