package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class cd extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wc f106222d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd(wc wcVar) {
        super(1);
        this.f106222d = wcVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        if (((Boolean) obj).booleanValue()) {
            wc wcVar = this.f106222d;
            hd.b(wcVar, false);
            boolean z16 = ((zd2.v0) wcVar.P0(zd2.v0.class)).V1 == 2;
            long j16 = ((zd2.x0) wcVar.P0(zd2.x0.class)).f444313m;
            if (z16) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("object_id", ah0.v.t(j16));
                yc2.x0.f434680a.a(jSONObject);
                pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
                yc2.f3[] f3VarArr = yc2.f3.f433863d;
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                ((yc2.h0) qaVar).sd("watch_live_pay_succ", string);
            } else {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Hb(yc2.q3.f434377r1, 7, System.currentTimeMillis() - ((yc2.p0) bv4.n0.c(yc2.p0.class)).f434214p);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveChargePayPluginEx", "showWecoinInfo fail!", null);
        }
        return oh5.f0.f319900a;
    }
}
