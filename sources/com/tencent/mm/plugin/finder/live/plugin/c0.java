package com.tencent.mm.plugin.finder.live.plugin;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c0 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ n0 f106177d;

    public c0(n0 n0Var) {
        this.f106177d = n0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        c0 c0Var = this;
        zd2.f fVar = (zd2.f) obj;
        n0 n0Var = c0Var.f106177d;
        String adVideoId = ((zd2.w) n0Var.P0(zd2.w.class)).f444283n;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAdVideoPlugin", "liveAdId:" + adVideoId + " onVideoPlayStateChange: " + fVar, null);
        int i16 = fVar == null ? -1 : b0.f106037a[fVar.ordinal()];
        yc2.u uVar = n0Var.f107492s;
        if (i16 == 1) {
            uVar.a(adVideoId);
            return;
        }
        if (i16 != 2) {
            if (i16 != 3) {
                if (i16 != 4) {
                    return;
                }
                uVar.a(adVideoId);
                return;
            } else {
                uVar.getClass();
                kotlin.jvm.internal.o.g(adVideoId, "adVideoId");
                if (TextUtils.isEmpty(adVideoId)) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoEnter return for adVideoId:".concat(adVideoId), null);
                    return;
                } else {
                    uVar.f434564a = nt0.kc.c();
                    return;
                }
            }
        }
        uVar.getClass();
        kotlin.jvm.internal.o.g(adVideoId, "adVideoId");
        if (TextUtils.isEmpty(adVideoId)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoExit return for adVideoId:".concat(adVideoId), null);
        } else if (uVar.f434564a == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoExit return for startupVideoEnter:" + uVar.f434564a, null);
        } else {
            if (TextUtils.isEmpty(adVideoId)) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoEnterInternal return for adVideoId:".concat(adVideoId), null);
            } else {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                jSONObject.put("advertise_id", adVideoId);
                jSONObject.put("advertise_type", 1);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String strR = wk5.i0.r(string, ",", ";", false);
                com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoEnterInternal json: " + jSONObject, null);
                bv4.m mVarC = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.f434396x1, strR, 0L, null, null, null, null, null, 252, null);
            }
            long jC = nt0.kc.c() - uVar.f434564a;
            uVar.f434564a = 0L;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 2);
            jSONObject2.put("advertise_id", adVideoId);
            jSONObject2.put("advertise_type", 1);
            jSONObject2.put("watch_duration", jC);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            String strR2 = wk5.i0.r(string2, ",", ";", false);
            com.tencent.mm.sdk.platformtools.m2.j("FinderAdVideoReporter", "reportStartupVideoExit json: " + jSONObject2, null);
            bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC2, yc2.q3.f434396x1, strR2, 0L, null, null, null, null, null, 252, null);
            c0Var = this;
        }
        n0 n0Var2 = c0Var.f106177d;
        ld2.u.n(n0Var2, null, null, new a0(n0Var2, null), 3, null);
    }
}
