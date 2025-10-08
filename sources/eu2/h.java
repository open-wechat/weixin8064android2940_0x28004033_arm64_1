package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.GetMyChatroomRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.GetMyChatroomResponse;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes4.dex */
public class h extends n1 implements l0 {

    /* renamed from: d */
    public u0 f224010d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f224011e;

    /* renamed from: f */
    public final int f224012f;

    public h(List list, String str, String str2, int i16, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new GetMyChatroomRequest();
        lVar.f66575b = new GetMyChatroomResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/getmychatroom";
        lVar.f66577d = 4989;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66583j = true;
        lVar.f66584k = 25000;
        this.f224012f = i17;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224011e = oVarA;
        GetMyChatroomRequest getMyChatroomRequest = (GetMyChatroomRequest) oVarA.f66620a.f66594a;
        x8.L0(list);
        getMyChatroomRequest.first_chatroom_name = str;
        getMyChatroomRequest.version = str2;
        getMyChatroomRequest.scene_type = i16;
        m2.j("GameChatRoom.CgiGetMyChatRoom", "request params, version:%s, scene:%d", str2, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224010d = u0Var;
        return dispatch(sVar, this.f224011e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4989;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f224010d.onSceneEnd(i17, i18, str, this);
    }
}
