package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomPanelRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomPanelResponse;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224005d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224006e;

    public f(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new GetChatroomPanelRequest();
        lVar.f66575b = new GetChatroomPanelResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getchatroompanel";
        lVar.f66577d = 5072;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224006e = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.game.autogen.chatroom.GetChatroomPanelRequest");
        ((GetChatroomPanelRequest) fVar).chatroom_name = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224005d = u0Var;
        return dispatch(sVar, this.f224006e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5072;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("GameChatRoom.CgiVoteMsg", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        u0 u0Var = this.f224005d;
        kotlin.jvm.internal.o.d(u0Var);
        u0Var.onSceneEnd(i17, i18, str, this);
    }
}
