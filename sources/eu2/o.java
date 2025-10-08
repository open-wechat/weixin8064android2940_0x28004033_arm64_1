package eu2;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.game.autogen.chatroom.ExportExternInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.JoinChatroomRequest;
import com.tencent.mm.plugin.game.autogen.chatroom.JoinChatroomResponse;
import com.tencent.mm.plugin.game.autogen.chatroom.Lbs;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class o extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f224029d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f224030e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f224031f;

    /* renamed from: g, reason: collision with root package name */
    public final long f224032g;

    /* renamed from: h, reason: collision with root package name */
    public final long f224033h;

    public o(String str, Lbs lbs, boolean z16, long j16, long j17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new JoinChatroomRequest();
        lVar.f66575b = new JoinChatroomResponse();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamegamelifeappsvr/joinchatroom";
        lVar.f66577d = 4897;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f224031f = z16;
        this.f224032g = j16;
        this.f224033h = j17;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f224030e = oVarA;
        JoinChatroomRequest joinChatroomRequest = (JoinChatroomRequest) oVarA.f66620a.f66594a;
        joinChatroomRequest.chatroom_name = str;
        if (lbs != null) {
            joinChatroomRequest.lbs_info = lbs;
        }
        ExportExternInfo exportExternInfo = new ExportExternInfo();
        exportExternInfo.sourceid = j17;
        exportExternInfo.ssid = j16;
        joinChatroomRequest.extern_info = exportExternInfo;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f224029d = u0Var;
        return dispatch(sVar, this.f224030e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4897;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException {
        m2.j("GameChatRoom.CgiJoinChatRoom", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        if (i17 == 0 && i18 == 0 && this.f224031f) {
            com.tencent.mm.game.report.g.f64197a.m(1L, 14L, 0L, this.f224032g, this.f224033h);
        }
        this.f224029d.onSceneEnd(i17, i18, str, this);
    }
}
