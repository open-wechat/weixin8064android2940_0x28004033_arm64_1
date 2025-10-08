package fe2;

import android.content.Intent;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.live.plugin.wc;
import com.tencent.trtc.TRTCCloudDef;
import dl.ka;
import java.util.LinkedList;
import qb2.nc;
import wd2.e6;
import wq4.a02;
import wq4.al2;
import wq4.jp1;
import wq4.rq0;
import wq4.tz3;
import wq4.u52;
import wq4.u61;
import wq4.x61;
import x52.nl;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a */
    public static final h f228097a = new h();

    /* renamed from: b */
    public static final oh5.g f228098b = oh5.h.a(g.f228087d);

    public final void a(l5 l5Var) {
        kotlin.jvm.internal.o.g(l5Var, "<this>");
        com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "checkChargeLiveInvalid live info:" + qd2.a.f335566a.y(((zd2.x0) l5Var.c(zd2.x0.class)).f444317q), null);
        if (((zd2.g0) l5Var.c(zd2.g0.class)).G3()) {
            td2.c cVar = l5Var.f389183c;
            td2.c cVar2 = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? cVar : null;
            if (cVar2 != null) {
                ld2.u.o(cVar2, null, null, new d(l5Var, null), 3, null);
            }
        }
    }

    public final void b(l5 l5Var) {
        wc wcVar;
        ViewGroup viewGroup;
        y62.t0 t0Var;
        oh5.f0 f0Var;
        td2.c cVar;
        y62.t0 t0Var2;
        wc wcVar2;
        kotlin.jvm.internal.o.g(l5Var, "<this>");
        String str = "checkLiveCharge info:" + qd2.a.f335566a.y(((zd2.x0) l5Var.c(zd2.x0.class)).f444317q);
        String str2 = l5Var.f228160f;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        boolean zD3 = zd2.g0.D3((zd2.g0) l5Var.c(zd2.g0.class), null, 1, null);
        AppCompatActivity appCompatActivity = l5Var.f389182b;
        if (!zD3) {
            if (((h62.a0) l5Var.c(h62.a0.class)).f259235i) {
                return;
            }
            md2.k4.f304092a.G(appCompatActivity, 8192);
            return;
        }
        nl nlVar = nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) nl.V3).getValue()).p()).intValue() == 1 || ((h62.a0) l5Var.c(h62.a0.class)).f259235i) {
            md2.k4.f304092a.W2(appCompatActivity, 8192, 8192);
        } else {
            md2.k4.f304092a.G(appCompatActivity, 8192);
        }
        if (((zd2.g0) l5Var.c(zd2.g0.class)).F3() || (((h62.a0) l5Var.c(h62.a0.class)).f259234h && ((h62.a0) l5Var.c(h62.a0.class)).f259233g)) {
            td2.c cVar2 = l5Var.f389183c;
            if (cVar2 != null) {
                cVar2.applyLiveScene(0);
            }
            td2.c cVar3 = l5Var.f389183c;
            if (cVar3 != null && (t0Var = (y62.t0) cVar3.getController(y62.t0.class)) != null) {
                t0Var.P3();
            }
            td2.c cVar4 = l5Var.f389183c;
            long j16 = (cVar4 == null || (wcVar = (wc) cVar4.getPlugin(wc.class)) == null || (viewGroup = wcVar.f3734d) == null || viewGroup.getVisibility() != 0) ? false : true ? 300L : 0L;
            td2.c cVar5 = l5Var.f389183c;
            if (cVar5 != null) {
                cVar5.postDelayed(new e(l5Var, j16), j16);
                return;
            }
            return;
        }
        td2.c cVar6 = l5Var.f389183c;
        if (cVar6 != null) {
            cVar6.applyLiveScene(1);
        }
        wc wcVar3 = l5Var.T0;
        if (wcVar3 != null) {
            wc.y1(wcVar3, l62.l.f296163a.a(((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0), ((zd2.g0) l5Var.c(zd2.g0.class)).f443784m), false, false, 6, null);
        }
        if (((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Vc().O0(((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0))) {
            md2.k4.f304092a.e3(appCompatActivity, "charge live invalid!");
            td2.c cVar7 = l5Var.f389183c;
            if (cVar7 == null || (wcVar2 = (wc) cVar7.getPlugin(wc.class)) == null) {
                return;
            }
            wcVar2.u1();
            return;
        }
        u52 u52Var = ((zd2.g0) l5Var.c(zd2.g0.class)).f443784m;
        if (u52Var == null || (cVar = l5Var.f389183c) == null || (t0Var2 = (y62.t0) cVar.getController(y62.t0.class)) == null) {
            f0Var = null;
        } else {
            long j17 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
            StringBuilder sb6 = new StringBuilder("startChargeLiveCountDown liveId:");
            sb6.append(j17);
            sb6.append(",t");
            sb6.append("FinderLiveUrlOption:[" + u52Var.getInteger(1) + ',' + u52Var.getInteger(3) + ']');
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j(t0Var2.f431742m, sb6.toString(), null);
            if (t0Var2.f431743n == null) {
                l62.k kVar = new l62.k(1, j17, 0, 0, 12, null);
                kVar.f296155d = new y62.r0(t0Var2);
                t0Var2.f431743n = kVar;
            }
            l62.k kVar2 = t0Var2.f431743n;
            if (kVar2 != null) {
                kVar2.c(u52Var);
            }
            d62.q qVar = (d62.q) t0Var2.E3(d62.q.class);
            if (qVar != null) {
                qVar.v1("startChargeLiveCountDown");
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "checkLiveCharge but trialInfo is null!", null);
        }
    }

    public final void c(l5 l5Var) {
        oh5.f0 f0Var;
        xh0.w wVar;
        LinkedList linkedListF5;
        zd2.x0 x0Var;
        jp1 jp1Var;
        zd2.x0 x0Var2;
        jp1 jp1Var2;
        kotlin.jvm.internal.o.g(l5Var, "<this>");
        ni0.s sVarC = l5Var.C();
        String str = l5Var.f228160f;
        if (sVarC == null || (wVar = sVarC.G1.f356126a) == null) {
            f0Var = null;
        } else {
            xh0.t tVar = (xh0.t) wVar;
            xh0.f0 f0VarI = tVar.i();
            com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameReportBackup " + f0VarI, null);
            if (f0VarI.f423638e && (linkedListF5 = ((zd2.v0) l5Var.c(zd2.v0.class)).f5()) != null) {
                ((mz.m) ((nz.q) bv4.n0.c(nz.q.class))).getClass();
                String str2 = ex1.a.f224471n;
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                td2.c cVar = l5Var.f389183c;
                String strValueOf = String.valueOf(p0Var.ma((cVar == null || (x0Var2 = (zd2.x0) cVar.business(zd2.x0.class)) == null || (jp1Var2 = x0Var2.f444317q) == null) ? 0L : jp1Var2.getLong(0)));
                md2.j4 j4Var = md2.j4.f304079a;
                long jE = j4Var.e(linkedListF5, f0VarI);
                if (jE > 0) {
                    kotlin.jvm.internal.o.d(str2);
                    tVar.p(str2, strValueOf, ((h62.z) l5Var.c(h62.z.class)).f259326g, ((h62.z) l5Var.c(h62.z.class)).f259327h);
                    tVar.e(str2, strValueOf, jE);
                }
                kotlin.jvm.internal.o.d(str2);
                td2.c cVar2 = l5Var.f389183c;
                j4Var.K(str2, (cVar2 == null || (x0Var = (zd2.x0) cVar2.business(zd2.x0.class)) == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0), strValueOf, jE, linkedListF5, f0VarI, "backup");
                com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameReportBackup businessFirstFrame:" + jE, null);
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "firstFrameReportBackup but player is null!", null);
        }
    }

    public final void d(l5 l5Var) {
        String stringExtra;
        qb2.k4 k4Var;
        String str;
        kotlin.jvm.internal.o.g(l5Var, "<this>");
        if (((Boolean) ((oh5.n) f228098b).getValue()).booleanValue()) {
            zd2.g0 g0Var = (zd2.g0) l5Var.c(zd2.g0.class);
            if (1 != g0Var.f443780f) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", "cacheLiveMode 1", null);
            }
            g0Var.f443780f = 1;
            td2.c cVar = l5Var.f389183c;
            if (cVar != null) {
                md2.k4.f304092a.j3(l5Var.f389186a, cVar, false);
            }
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            long j16 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
            ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213389a = j16;
            kaVar.f213390b = 14;
            feedUpdateEvent.e();
            td2.c cVar2 = l5Var.f389183c;
            if (cVar2 != null) {
                md2.k4.f304092a.E2(l5Var.f389186a, cVar2);
            }
            td2.c cVar3 = l5Var.f389183c;
            if (cVar3 != null) {
                com.tencent.mm.plugin.finder.live.view.k0.hideLoadingLayer$default(cVar3, false, 1, null);
                return;
            }
            return;
        }
        long j17 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0);
        AppCompatActivity appCompatActivity = l5Var.f389182b;
        String strE = np2.c.e(appCompatActivity);
        long j18 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444313m;
        String str2 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444321u;
        String str3 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444322v;
        String str4 = ((zd2.v0) l5Var.c(zd2.v0.class)).f444193o4;
        int i16 = ((zd2.v0) l5Var.c(zd2.v0.class)).f444200p4;
        al2 al2Var = l5Var.f389185e;
        x61 x61Var = ((zd2.v0) l5Var.c(zd2.v0.class)).Y4;
        ei0.v0 v0Var = nc.f334685c;
        String str5 = v0Var != null ? v0Var.Y : null;
        xd2.n nVar = nc.D;
        String str6 = (nVar == null || (k4Var = nVar.f422710f) == null || (str = k4Var.f334558x) == null) ? "" : str;
        String str7 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444324x;
        a02 a02VarU = md2.k4.f304092a.U(appCompatActivity, ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0), l5Var.f228160f);
        long j19 = ((zd2.x0) l5Var.c(zd2.x0.class)).f444311h;
        Intent intent = appCompatActivity.getIntent();
        rb2.w wVar = new rb2.w(j17, null, strE, j18, 2, str2, str3, str4, i16, al2Var, 0, x61Var, str5, str6, 0, str7, a02VarU, j19, 0, (intent == null || (stringExtra = intent.getStringExtra("key_enter_live_param_source_web_url")) == null) ? "" : stringExtra, null, null, false, 7619584, null);
        d05.z zVar = d05.z.f207384a;
        e6 e6Var = (e6) zVar.a(appCompatActivity).a(e6.class);
        u61 u61Var = wVar.f344067w;
        e6Var.C3(u61Var);
        ((e6) zVar.a(appCompatActivity).a(e6.class)).D3(((zd2.x0) l5Var.c(zd2.x0.class)).f444311h, (rq0) u61Var.getCustom(1));
        wVar.j().K(new f(l5Var));
    }

    public final void e(tb2.e eVar, String source, AppCompatActivity appCompatActivity, jp1 respLiveInfo, tz3 respLiveSdkInfo) {
        sh0.u uVar;
        kotlin.jvm.internal.o.g(eVar, "<this>");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(respLiveInfo, "respLiveInfo");
        kotlin.jvm.internal.o.g(respLiveSdkInfo, "respLiveSdkInfo");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorLivingHelper", "processLiveRoomInfo source: ".concat(source), null);
        TRTCCloudDef.TRTCParams tRTCParams = new TRTCCloudDef.TRTCParams();
        b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
        String strG0 = s1VarB != null ? s1VarB.G0() : "";
        vh0.g gVar = new vh0.g(strG0, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), 0, null, 0L, 0L, null, 0, 0, 0, null, 0, 0L, 0, null, null, 0L, 0L, 262140, null);
        qb2.e4.f334289g.a(strG0, respLiveSdkInfo, respLiveInfo, tRTCParams, gVar, 2, eVar);
        String name = appCompatActivity != null ? appCompatActivity.getClass().getName() : null;
        String str = name != null ? name : "";
        zd2.x0 x0Var = (zd2.x0) eVar.a(zd2.x0.class);
        vh0.i iVar = new vh0.i(tRTCParams, gVar, new vh0.h(str));
        nc ncVar = nc.f334681a;
        ei0.v0 v0Var = nc.f334685c;
        ni0.s sVar = v0Var instanceof ni0.s ? (ni0.s) v0Var : null;
        if (sVar != null && (uVar = sVar.G1) != null) {
            uVar.q(iVar.f381704b, ((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ae(((zd2.x0) eVar.a(zd2.x0.class)).f444317q), md2.k4.f304092a.g0(source), ((h62.z) eVar.a(h62.z.class)).C3());
        }
        x0Var.a4(iVar);
    }
}
