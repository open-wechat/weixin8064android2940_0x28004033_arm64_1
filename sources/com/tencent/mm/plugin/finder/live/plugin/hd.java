package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ay1;

/* loaded from: classes.dex */
public abstract class hd {
    public static final void a(wc wcVar, int i16) throws JSONException {
        long j16;
        if (wcVar.f3734d.getContext() instanceof FragmentActivity) {
            StringBuilder sb6 = new StringBuilder();
            qb2.nc ncVar = qb2.nc.f334681a;
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            if (v0Var != null && v0Var.V1 == 2) {
                dk2.j jVar = (dk2.j) ncVar.i(dk2.j.class);
                j16 = jVar != null ? jVar.f212121g : 0L;
            } else {
                j16 = ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p;
            }
            sb6.append(j16);
            sb6.append('_');
            sb6.append(System.currentTimeMillis());
            String sessionId = sb6.toString();
            Context context = wcVar.f3734d.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            cd cdVar = new cd(wcVar);
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAssistant2", "showRechargeFoodsDialog sessionId:".concat(sessionId), null);
            af4.n nVar = new af4.n();
            nVar.f2916a = i16;
            nVar.f2918c = sessionId;
            nVar.f2928m = true;
            nVar.f2919d = new qb2.z3(fragmentActivity, cdVar);
            ((df4.y) ((af4.i) rg0.j1.s(af4.i.class))).d(fragmentActivity, nVar);
            if (i16 == 16) {
                boolean z16 = ((zd2.v0) wcVar.P0(zd2.v0.class)).V1 == 2;
                long j17 = ((zd2.x0) wcVar.P0(zd2.x0.class)).f444313m;
                if (!z16) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).Hb(yc2.q3.f434377r1, 6, System.currentTimeMillis() - ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("object_id", ah0.v.t(j17));
                yc2.x0.f434680a.a(jSONObject);
                pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
                yc2.f3[] f3VarArr = yc2.f3.f433863d;
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                ((yc2.h0) qaVar).sd("watch_live_pay", string);
            }
        }
    }

    public static final void b(wc wcVar, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(wcVar, "<this>");
        com.tencent.mm.sdk.platformtools.m2.o("FinderLiveChargePayPluginEx", "payForLive fromClick:" + z16, new Object[0]);
        if (z16) {
            yc2.x0.f434680a.c(false, ((zd2.v0) wcVar.P0(zd2.v0.class)).V1 == 2, ((zd2.x0) wcVar.P0(zd2.x0.class)).f444313m);
        }
        ld2.u.e(wcVar, null, null, new zc(wcVar, z16, null), 3, null);
    }

    public static final void c(wc wcVar, long j16) {
        boolean z16;
        boolean z17;
        l62.k kVar;
        kotlin.jvm.internal.o.g(wcVar, "<this>");
        if (((zd2.w0) wcVar.P0(zd2.w0.class)).A3()) {
            ((zd2.w0) wcVar.P0(zd2.w0.class)).f444291g = true;
        }
        wcVar.w1(false);
        zd2.g0 g0Var = (zd2.g0) wcVar.P0(zd2.g0.class);
        StringBuilder sb6 = new StringBuilder("before setPurchased true,");
        qd2.a aVar = qd2.a.f335566a;
        sb6.append(aVar.y(((zd2.x0) g0Var.business(zd2.x0.class)).f444317q));
        com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", sb6.toString(), null);
        ay1 ay1VarC3 = g0Var.C3();
        if (ay1VarC3 != null) {
            ay1VarC3.set(1, Boolean.TRUE);
        }
        com.tencent.mm.sdk.platformtools.m2.j("LiveChargeSlice", "after setPurchased true," + aVar.y(((zd2.x0) g0Var.business(zd2.x0.class)).f444317q), null);
        tw4.u7.i(wcVar.f3734d.getContext(), wcVar.f3734d.getContext().getString(R.string.d_5), R.raw.icons_outlined_done);
        y62.t0 t0Var = (y62.t0) wcVar.T0(y62.t0.class);
        if (t0Var != null && (kVar = t0Var.f431743n) != null) {
            kVar.d(((zd2.x0) wcVar.P0(zd2.x0.class)).f444317q.getLong(0), true, true);
        }
        dd2.c cVar = (dd2.c) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).Vc();
        if (!cVar.f210244f) {
            cVar.G0();
        }
        dd2.b bVar = (dd2.b) cVar.f210245g.get(Long.valueOf(j16));
        if (bVar != null) {
            bVar.f210241d = 1;
            bVar.f210242e = 0;
        }
        Object obj = cVar.f210245g.get(Long.valueOf(j16));
        kotlin.jvm.internal.o.f(obj, "get(...)");
        cVar.d1(j16, (dd2.b) obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargeInfoStorage", "setPayForLive liveId:" + j16 + ",cache size:" + cVar.f210245g.size(), null);
        aj0.c.e(wcVar.f108850p, aj0.b.H4, null, 2, null);
        zd2.x0 x0Var = (zd2.x0) qb2.nc.f334681a.i(zd2.x0.class);
        if (x0Var != null) {
            FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
            z16 = false;
            long j17 = x0Var.f444317q.getLong(0);
            dl.ka kaVar = feedUpdateEvent.f51600g;
            kaVar.f213389a = j17;
            kaVar.f213390b = 21;
            z17 = true;
            kaVar.f213392d = 1;
            feedUpdateEvent.e();
            FeedUpdateEvent feedUpdateEvent2 = new FeedUpdateEvent();
            long j18 = x0Var.f444317q.getLong(0);
            dl.ka kaVar2 = feedUpdateEvent2.f51600g;
            kaVar2.f213389a = j18;
            kaVar2.f213390b = 28;
            kaVar2.f213392d = 1;
            feedUpdateEvent2.e();
        } else {
            z16 = false;
            z17 = true;
        }
        wcVar.K0(8);
        int i16 = wcVar.A;
        boolean z18 = ((zd2.v0) wcVar.P0(zd2.v0.class)).V1 == 2 ? z17 : z16;
        long j19 = ((zd2.x0) wcVar.P0(zd2.x0.class)).f444313m;
        dk2.j jVar = (dk2.j) wcVar.P0(dk2.j.class);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j26 = jVar.f212121g;
        long j27 = (j26 <= 0 || j26 >= jElapsedRealtime) ? 0L : jElapsedRealtime - j26;
        int i17 = ((dk2.j) wcVar.P0(dk2.j.class)).f212128q;
        if (!z18) {
            ((yc2.p0) bv4.n0.c(yc2.p0.class)).Hb(yc2.q3.f434377r1, 2, System.currentTimeMillis() - ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("object_id", ah0.v.t(j19));
        jSONObject.put("amount", i16);
        jSONObject.put("duration", j27 <= 0 ? Integer.valueOf(i17) : Long.valueOf(j27));
        yc2.x0.f434680a.a(jSONObject);
        pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
        yc2.f3[] f3VarArr = yc2.f3.f433863d;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        ((yc2.h0) qaVar).sd("pay_live_record", string);
    }
}
