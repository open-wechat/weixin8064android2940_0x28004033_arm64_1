package qw2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.feature.gamelive.GameLiveCommonService$IPCLiveControlData;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.gamelive.event.GameLiveAppbrandEventService$SimpleLiveStateChangePayload;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.na;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import qb2.k5;
import qb2.m5;
import qb2.n5;
import qb2.nc;
import wq4.gj1;

@cv4.b(dependencies = {j20.x.class})
/* loaded from: classes8.dex */
public final class g1 extends bv4.w implements s1 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f340598d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f340599e;

    /* renamed from: f, reason: collision with root package name */
    public q2 f340600f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f340601g;

    /* renamed from: h, reason: collision with root package name */
    public final vb5.n f340602h = new d1(this);

    public final void Ba() {
        if (this.f340601g) {
            m2.j("MicroMsg.GameLiveMainProcessService", "zbql:unRegisterFinderLiveCallback", null);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            vb5.n nVar = this.f340602h;
            ((v4) x0Var).getClass();
            if (nVar != null) {
                n5 n5Var = nc.f334693g;
                n5Var.getClass();
                ah0.v.V(new m5(n5Var, nVar));
            }
            this.f340601g = false;
        }
    }

    public final synchronized void aa(boolean z16) {
        q2 q2Var;
        m2.j("MicroMsg.GameLiveMainProcessService", "enableForegroundService current:" + this.f340599e + " request:" + z16, null);
        Context context = a3.f181960a;
        if (z16) {
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new b1(this, context, null), 3, null);
        } else if (this.f340599e) {
            q2 q2Var2 = this.f340600f;
            if ((q2Var2 != null && q2Var2.a()) && (q2Var = this.f340600f) != null) {
                o2.a(q2Var, null, 1, null);
            }
            this.f340600f = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new c1(context, this, null), 3, null);
        }
    }

    public final void da(boolean z16) {
        m2.j("MicroMsg.GameLiveMainProcessService", "enableVoiceCapture %b", Boolean.valueOf(z16));
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        int i16 = z16 ? 100 : 0;
        ((v4) x0Var).getClass();
        ei0.v0 v0Var = nc.f334685c;
        if (v0Var != null) {
            m2.j("MicroMsg.LiveCore", "setVoiceCaptureVolume volume:" + i16, null);
            TXAudioEffectManager audioEffectManager = v0Var.R().getAudioEffectManager();
            if (audioEffectManager != null) {
                audioEffectManager.setVoiceCaptureVolume(i16);
            }
        }
    }

    public final void fa() {
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        gj1 gj1Var = nc.f334693g.f334662b;
        j20.u uVar = (j20.u) bv4.n0.c(j20.u.class);
        if (gj1Var != null) {
            if (!x8.K0(gj1Var.getString(3))) {
                String string = gj1Var.getString(3);
                uVar.getClass();
                j20.u.f276170g.putString("Game_Live_Nickname", string);
            }
            if (gj1Var.getLong(1) != 0) {
                long j16 = gj1Var.getLong(1);
                uVar.getClass();
                j20.u.f276170g.putLong("Game_Live_liveId", j16);
            }
            if (!x8.K0(gj1Var.getString(2))) {
                String string2 = gj1Var.getString(2);
                uVar.getClass();
                j20.u.f276170g.putString("Game_Live_joinLiveTips", string2);
            }
            if (!x8.K0(gj1Var.getString(4))) {
                String string3 = gj1Var.getString(4);
                uVar.getClass();
                j20.u.f276170g.putString("Game_Live_anchorHeadUrl", string3);
            }
            if (!x8.K0(gj1Var.getString(5))) {
                String string4 = gj1Var.getString(5);
                uVar.getClass();
                j20.u.f276170g.putString("Game_Live_finderGameExportId", string4);
            }
        }
        String strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null);
        uVar.getClass();
        r4 r4Var = j20.u.f276170g;
        r4Var.putString("Game_Live_finderUsrName", strSa);
        m2.j("MicroMsg.GameLiveMainProcessService", "zbql:getStartData:gameLiveNickname:%s ,gameLiveAnchorHeadUrl:%s , exportId:%s", r4Var.getString("Game_Live_Nickname", ""), r4Var.getString("Game_Live_anchorHeadUrl", ""), r4Var.getString("Game_Live_finderGameExportId", ""));
    }

    public void ga(Context context, String appId, int i16, Boolean bool, Boolean bool2, Long l16) {
        boolean zBooleanValue = bool.booleanValue();
        boolean zBooleanValue2 = bool2.booleanValue();
        long jLongValue = l16.longValue();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        m2.j("MicroMsg.GameLiveMainProcessService", "launchWAGameForFinderLive " + appId + ' ' + i16 + ' ' + zBooleanValue + ' ' + zBooleanValue2, null);
        j20.u uVar = (j20.u) bv4.n0.c(j20.u.class);
        if (zBooleanValue) {
            aa(true);
            uVar.Ba(appId);
            r4 r4Var = j20.u.f276170g;
            r4Var.putInt("onLiveVersionType", i16);
            uVar.sa(j20.j.f276133g);
            r4Var.putInt("gameLivePrepareScene", (zBooleanValue2 ? j20.s.f276165g : j20.s.f276166h).f276168d);
            r4Var.putBoolean("onLivingStatusForCrashCheck", true);
            uVar.f276173f = false;
            r4Var.putString("onLiveAppIdForCrashCheck", appId);
            r4Var.putInt("onLiveVersionTypeForCrashCheck", i16);
            ma();
        } else if (uVar.f276173f) {
            r4 r4Var2 = j20.u.f276170g;
            if (appId.equals(r4Var2.getString("onLiveAppIdForCrashCheck", "")) && i16 == r4Var2.getInt("onLiveVersionTypeForCrashCheck", 0)) {
                m2.j("MicroMsg.GameLiveMainProcessService", "zbql: resumeGameLiveFromCrash", null);
                ma();
                fa();
                j20.u uVar2 = (j20.u) bv4.n0.c(j20.u.class);
                m2.j("MicroMsg.GameLiveMainProcessService", "zbql:resumeGameLiveFromCrash reset GameLiveCommonService params", null);
                uVar2.ga();
                uVar2.Ba(appId);
                r4Var2.putInt("onLiveVersionType", i16);
                uVar2.sa(j20.j.f276136m);
                m2.j("MicroMsg.GameLiveMainProcessService", "zbql:resumeGameLiveFromCrash reset GameLiveCommonService params done", null);
                uVar.f276173f = false;
            } else {
                m2.e("MicroMsg.GameLiveMainProcessService", "zbql:wrong!!!! reset crash state in launchWAGameForFinderLive,but the appid or versionType is wrong", null);
            }
        }
        b5 b5Var = (b5) bv4.n0.c(b5.class);
        if (b5Var != null) {
            j11.w0 w0Var = new j11.w0();
            w0Var.f275952b = appId;
            w0Var.f275954c = i16;
            w0Var.f275967k = zBooleanValue ? 1198 : 1197;
            String strSa = ((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).sa(null);
            m2.j("MicroMsg.GameLiveMainProcessService", "zbql:" + strSa + ':' + jLongValue, null);
            w0Var.f275968l = strSa + ':' + jLongValue;
            ((oc) b5Var).Ia(context, w0Var);
        }
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        j20.u.f276170g.putLong("Game_Live_liveId", jLongValue);
    }

    public final void ma() {
        m2.j("MicroMsg.GameLiveMainProcessService", "zbql:registerFinderLiveCallback", null);
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        vb5.n nVar = this.f340602h;
        ((v4) x0Var).getClass();
        if (nVar != null) {
            n5 n5Var = nc.f334693g;
            n5Var.getClass();
            ah0.v.V(new k5(n5Var, nVar));
        }
        this.f340601g = true;
    }

    public final void sa(j20.l action, int i16, int i17) {
        kotlin.jvm.internal.o.g(action, "action");
        com.tencent.mm.ipcinvoker.extension.l.a(((j20.u) bv4.n0.c(j20.u.class)).aa(), new GameLiveCommonService$IPCLiveControlData(action, null, 0, new GameLiveAppbrandEventService$SimpleLiveStateChangePayload(ph5.c1.j(new oh5.l("event", Integer.valueOf(i16)), new oh5.l(TPReportKeys.PlayerStep.PLAYER_REASON, Integer.valueOf(i17)))), 6, null), j20.q.class, null);
    }

    public final void ya(Context context, String appId, int i16, boolean z16, String path, String reportInfo, int i17, long j16) {
        WindowManager windowManager;
        Display defaultDisplay;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(reportInfo, "reportInfo");
        ((j20.u) bv4.n0.c(j20.u.class)).getClass();
        ((g1) bv4.n0.c(g1.class)).ma();
        ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).getClass();
        na naVar = (na) bv4.n0.c(na.class);
        Intent intent = new Intent();
        intent.putExtra("APPID", appId);
        intent.putExtra("VERSION_TYPE", i16);
        intent.putExtra("IGNORE_CONTINUE_LIVE", z16);
        intent.putExtra("WXA_DEVELOPER_CUSTOM_PARAM", path);
        intent.putExtra("REPORT_INFO", reportInfo);
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_TYPE", i17);
        intent.putExtra("KEY_PARAMS_ANCHOR_LIVE_PATH_ENTRANCE_ID", j16);
        boolean z17 = context instanceof Activity;
        Activity activity = z17 ? (Activity) context : null;
        Integer numValueOf = (activity == null || (windowManager = activity.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? null : Integer.valueOf(defaultDisplay.getRotation());
        if (numValueOf != null && numValueOf.intValue() == 1) {
            intent.putExtra("LANDSCAPE_TYPE", 1);
        } else if (numValueOf != null && numValueOf.intValue() == 3) {
            intent.putExtra("LANDSCAPE_TYPE", 2);
        } else {
            intent.putExtra("LANDSCAPE_TYPE", 0);
        }
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        m2.j("Finder.ActivityRouter", "FinderGameLivePostVerifyUI", null);
        Intent intent2 = z17 ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.C).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameLivePostVerifyUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameLivePostVerifyUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
