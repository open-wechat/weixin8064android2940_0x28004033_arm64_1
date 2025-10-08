package rb2;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveIntPayload;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import g32.i4;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.al2;
import wq4.mk1;
import wq4.nk1;
import wq4.r17;
import wq4.vy0;
import wq4.wx2;

/* loaded from: classes7.dex */
public final class o extends qp2.j {

    /* renamed from: t, reason: collision with root package name */
    public final s00.v0 f344018t;

    /* renamed from: u, reason: collision with root package name */
    public final String f344019u;

    /* renamed from: v, reason: collision with root package name */
    public final mk1 f344020v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(long j16, long j17, com.tencent.mm.protobuf.g liveCookies, JSONObject jo5, al2 al2Var, s00.v0 callback) throws JSONException {
        super(al2Var, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.o.g(liveCookies, "liveCookies");
        kotlin.jvm.internal.o.g(jo5, "jo");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f344018t = callback;
        this.f344019u = "Finder.GameLive.CgiFinderGameLivePlaygameSetTeamupConfig";
        mk1 mk1Var = new mk1();
        this.f344020v = mk1Var;
        mk1Var.set(1, i4.f235504a.a(6917));
        mk1Var.set(2, Long.valueOf(j16));
        mk1Var.set(3, Long.valueOf(j17));
        mk1Var.set(4, liveCookies);
        mk1Var.set(5, np2.c.f(al2Var));
        mk1Var.set(6, 1);
        wx2 wx2Var = new wx2();
        wx2Var.set(0, 1);
        wx2Var.set(1, Integer.valueOf(jo5.optInt("join_team_mode")));
        r17 r17Var = new r17();
        r17Var.set(0, jo5.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
        r17Var.set(1, jo5.optString("teamup_desc"));
        r17Var.set(2, jo5.optString("member_desc"));
        r17Var.set(4, jo5.optString("teamup_extra_data"));
        vy0 vy0Var = new vy0();
        vy0Var.set(0, jo5.optString("appid"));
        vy0Var.set(2, Integer.valueOf(jo5.optInt("versionType")));
        vy0Var.set(1, jo5.optString(ConstantsKinda.INTENT_LITEAPP_PATH));
        r17Var.set(5, vy0Var);
        wx2Var.set(2, r17Var);
        mk1Var.set(7, wx2Var);
        nk1 nk1Var = new nk1();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = mk1Var;
        lVar.f66575b = nk1Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivegamesetteamupconfig";
        lVar.f66577d = 6917;
        k(lVar.a());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appid", jo5.optString("appid"));
        jSONObject.put("type", 2);
        jSONObject.put("gametype", 1);
        jSONObject.put("sourceid", jo5.optString("sourceid"));
        jSONObject.put("teamupsetting", jo5.optString("join_team_mode"));
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.L6((qa) mVarC, yc2.i4.Y, jSONObject.toString(), null, 4, null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        nk1 resp = (nk1) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j(this.f344019u, "[onCgiBack] scene:" + this.f344020v.getInteger(6) + ",errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + ' ', null);
        j20.n nVar = (j20.n) this.f344018t;
        nVar.getClass();
        GameLiveAppbrandEventService$LiveIntPayload gameLiveAppbrandEventService$LiveIntPayload = new GameLiveAppbrandEventService$LiveIntPayload(i17);
        com.tencent.mm.ipcinvoker.r rVar = nVar.f276160a;
        if (rVar != null) {
            rVar.a(new GameLiveCommonService$IPCLiveControlData(j20.l.f276139d, null, 0, gameLiveAppbrandEventService$LiveIntPayload, 6, null));
        }
    }
}
