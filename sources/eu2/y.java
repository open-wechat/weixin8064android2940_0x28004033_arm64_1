package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteMsgRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteMsgResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes4.dex */
public final class y extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224055d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224056e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f224057f;

    /* renamed from: g, reason: collision with root package name */
    public final String f224058g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f224059h;

    public y(String chatRoomName, long j16, boolean z16, String userName, int i16) {
        kotlin.jvm.internal.o.g(chatRoomName, "chatRoomName");
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new VoteMsgRequest();
        lVar.f66575b = new VoteMsgResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/votemsg";
        lVar.f66577d = 4569;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224056e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.VoteMsgRequest");
        VoteMsgRequest voteMsgRequest = (VoteMsgRequest) fVar;
        voteMsgRequest.chatroom_name = chatRoomName;
        voteMsgRequest.seq = j16;
        voteMsgRequest.is_vote = z16;
        Object objM = j1.u().d().m(y2.USERINFO_GAME_CHAT_ROOM_VOTE_EDUCATION_INT, 0);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        voteMsgRequest.need_education = x8.q1((Integer) objM) == 0;
        m2.j("GameChatRoom.CgiVoteMsg", "seq:" + j16 + ", isVote:" + z16, null);
        this.f224057f = Long.valueOf(j16);
        this.f224058g = userName;
        this.f224059h = Integer.valueOf(i16);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224055d = u0Var;
        return dispatch(sVar, this.f224056e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4569;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiVoteMsg", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        u0 u0Var = this.f224055d;
        kotlin.jvm.internal.o.d(u0Var);
        u0Var.onSceneEnd(i17, i18, str, this);
    }
}
