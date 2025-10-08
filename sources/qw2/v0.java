package qw2;

import android.content.Context;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$AnchorLiveEntrance;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveIntPayload;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$LiveStartInfoPayload;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Map;

@cv4.b(dependencies = {j20.x.class})
/* loaded from: classes8.dex */
public final class v0 extends bv4.w implements r1 {

    /* renamed from: d */
    public q1 f340649d;

    /* renamed from: e */
    public sw2.p f340650e;

    /* renamed from: f */
    public boolean f340651f;

    /* renamed from: g */
    public boolean f340652g = true;

    /* renamed from: h */
    public boolean f340653h;

    /* renamed from: i */
    public com.tencent.mm.plugin.gamelive.playgame.a f340654i;

    /* renamed from: m */
    public p1 f340655m;

    /* renamed from: n */
    public int f340656n;

    /* renamed from: o */
    public long f340657o;

    public static final void aa(v0 v0Var, String str, Context context, boolean z16) {
        v0Var.f340653h = true;
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        r4 r4Var = j20.u.f276170g;
        r4Var.putBoolean("onLivingStatusForCrashCheck", false);
        r4Var.putString("onLiveAppIdForCrashCheck", "");
        r4Var.putInt("onLiveVersionTypeForCrashCheck", 0);
        v0Var.ya();
        v[] vVarArr = v.f340648d;
        GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = new GameLiveAppbrandProcessService$EnterFinderLiveRequest(str, 0, 4, z16 ? 1 : 0, null, null, 0, 0L, 242, null);
        s0 s0Var = s0.f340643a;
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, gameLiveAppbrandProcessService$EnterFinderLiveRequest, s0Var, null);
    }

    public void da(String appId, int i16, Context context, int i17, l1 l1Var) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(context, "context");
        ((rd5.t0) rd5.t0.f344539d).B(new b0(appId, i16, context, this, i17, l1Var));
    }

    public void fa(int i16) {
        com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.A, null, 0, new GameLiveAppbrandEventService$AnchorLiveEntrance(i16, this.f340656n, this.f340657o), 6, null), j20.q.class, null);
    }

    public final void ga(int i16, int i17, GameLiveAppbrandEventService$LiveStartInfoPayload gameLiveAppbrandEventService$LiveStartInfoPayload) {
        k6 k6Var;
        sw2.p pVar = this.f340650e;
        if (pVar == null || (k6Var = pVar.f359419a) == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.menu.r rVar = new com.tencent.mm.plugin.appbrand.menu.r();
        rVar.u((com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p);
        rVar.t(ph5.c1.j(new oh5.l("event", Integer.valueOf(i16)), new oh5.l(TPReportKeys.PlayerStep.PLAYER_REASON, Integer.valueOf(i17))));
        m2.j("GameLiveAppbrandEventService", "zbql: send Event:" + i16 + ",reason:" + i17, null);
        com.tencent.mm.plugin.appbrand.menu.t[] tVarArr = com.tencent.mm.plugin.appbrand.menu.t.f81028d;
        if (i16 == 1) {
            ((j20.u) bv4.n0.c(j20.u.class)).getClass();
            r4 r4Var = j20.u.f276170g;
            Map mapJ = ph5.c1.j(new oh5.l("nickname", r4Var.getString("Game_Live_Nickname", "")), new oh5.l("headerUrl", r4Var.getString("Game_Live_anchorHeadUrl", "")), new oh5.l("joinLiveTips", r4Var.getString("Game_Live_joinLiveTips", "")), new oh5.l("liveId", Long.valueOf(r4Var.getLong("Game_Live_liveId", 0L))), new oh5.l("finderUsername", r4Var.getString("Game_Live_finderUsrName", "")), new oh5.l("wxaGameExportId", r4Var.getString("Game_Live_finderGameExportId", "")));
            m2.j("GameLiveAppbrandEventService", "zbql: start Event,nickname:%s", r4Var.getString("Game_Live_Nickname", ""));
            rVar.s("extra", mapJ);
        }
        rVar.m();
    }

    public void ma(Boolean bool) {
        k6 k6Var;
        boolean zBooleanValue = bool.booleanValue();
        if (zBooleanValue) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276152t, null, 0, null, 14, null), j20.q.class, null);
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276153u, null, 0, null, 14, null), j20.q.class, null);
        }
        sw2.p pVar = this.f340650e;
        if (pVar != null && (k6Var = pVar.f359419a) != null) {
            sw2.c cVar = new sw2.c();
            m2.j("GameLiveAppbrandEventService", "send LiveMute event without volumn\uff0cmute:" + zBooleanValue, null);
            cVar.u((com.tencent.mm.plugin.appbrand.service.c0) k6Var.f70473p);
            cVar.s("mute", Boolean.valueOf(zBooleanValue ^ true));
            cVar.m();
        }
        this.f340652g = zBooleanValue;
        ((rw2.b0) ((rw2.k0) bv4.n0.c(rw2.k0.class))).aa(false, false);
    }

    public void sa(Boolean bool, int i16) {
        boolean zBooleanValue = bool.booleanValue();
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        j20.u.f276170g.putBoolean("disableLiveInfo", !zBooleanValue);
        if (zBooleanValue) {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new GameLiveCommonService$IPCLiveControlData(j20.l.f276154v, null, 0, new GameLiveAppbrandEventService$LiveIntPayload(i16), 6, null), j20.q.class, null);
        }
    }

    public final void ya() {
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        r4 r4Var = j20.u.f276170g;
        if (!r4Var.getBoolean("isPushing", false)) {
            m2.j("MicroMsg.GameLiveAppbrandProcessService", "stopPushing: isNotPushing return", null);
            return;
        }
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        r4Var.putBoolean("isPushing", false);
        q1 q1Var = this.f340649d;
        if (q1Var != null) {
            u0 u0Var = u0.f340647d;
            l31.t tVar = (l31.t) q1Var;
            tVar.f279266g.getMagicBrush().e();
            tVar.f279266g.b(false, 0, new l31.r(tVar, u0Var));
        }
    }
}
