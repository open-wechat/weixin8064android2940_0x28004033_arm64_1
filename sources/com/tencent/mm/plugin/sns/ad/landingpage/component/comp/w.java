package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;

/* loaded from: classes4.dex */
public final class w extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2 {
    public final Context B;
    public final js3.c C;
    public final String D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f153244J;
    public final oh5.g K;
    public final oh5.g L;
    public final oh5.g M;
    public final oh5.g N;
    public final oh5.g P;
    public final oh5.g Q;
    public final oh5.g R;
    public final oh5.g S;
    public final oh5.g T;
    public final oh5.g U;

    public w(Context context, js3.c cVar, ViewGroup viewGroup) {
        super(context, cVar, viewGroup);
        this.B = context;
        this.C = cVar;
        this.D = "AdLandingDoubleLinkComp";
        this.E = oh5.h.a(new o(this));
        this.F = oh5.h.a(new p(this));
        this.G = oh5.h.a(new i(this));
        this.H = oh5.h.a(new k(this));
        this.I = oh5.h.a(new v(this));
        this.f153244J = oh5.h.a(new t(this));
        this.K = oh5.h.a(new u(this));
        this.L = oh5.h.a(new s(this));
        this.M = oh5.h.a(new h(this));
        this.N = oh5.h.a(new q(this));
        this.P = oh5.h.a(new g(this));
        this.Q = oh5.h.a(new m(this));
        this.R = oh5.h.a(new r(this));
        this.S = oh5.h.a(new j(this));
        this.T = oh5.h.a(new l(this));
        this.U = oh5.h.a(new n(this));
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.z2
    public void S() {
        boolean zF0;
        String stringExtra;
        String stringExtra2;
        Context context = this.B;
        String str = this.D;
        SnsMethodCalculate.markStartTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        try {
            StringBuilder sb6 = new StringBuilder("pkgName is ");
            sb6.append(i0());
            sb6.append(", schema is ");
            sb6.append(j0());
            sb6.append(", appId is ");
            sb6.append(e0());
            sb6.append(", doubleLinkH5Url is ");
            sb6.append(g0());
            sb6.append(", uxInfo is ");
            SnsMethodCalculate.markStartTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            Object value = ((oh5.n) this.L).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            SnsMethodCalculate.markEndTimeMs("getUxInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            sb6.append((String) value);
            sb6.append(", snsId is ");
            sb6.append(k0());
            sb6.append(", canvasId is ");
            SnsMethodCalculate.markStartTimeMs("getCanvasId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            Object value2 = ((oh5.n) this.S).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            SnsMethodCalculate.markEndTimeMs("getCanvasId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            sb6.append((String) value2);
            sb6.append(", enterScene is ");
            sb6.append(h0());
            sb6.append(", weappUserName=");
            sb6.append(m0());
            sb6.append(", weAppPath=");
            sb6.append(l0());
            sb6.append(", weappType=");
            SnsMethodCalculate.markStartTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            Integer num = (Integer) ((oh5.n) this.K).getValue();
            SnsMethodCalculate.markEndTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            sb6.append(num);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            n0();
            if (x8.N0(i0(), j0()) || !AdLandingPagesProxy.getInstance().isPkgInstalled(i0())) {
                zF0 = false;
            } else {
                Context context2 = this.B;
                String strE0 = e0();
                String strI0 = i0();
                String strJ0 = j0();
                SnsMethodCalculate.markStartTimeMs("getParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
                mt3.o0 o0Var = (mt3.o0) ((oh5.n) this.U).getValue();
                SnsMethodCalculate.markEndTimeMs("getParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
                zF0 = pw3.l0.f0(context2, strE0, strI0, "", strJ0, 2, o0Var);
            }
            if (zF0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "openApp succ", null);
            } else {
                String strM0 = m0();
                if (strM0 == null || strM0.length() == 0) {
                    String strG0 = g0();
                    if (!(strG0 == null || strG0.length() == 0)) {
                        bv3.a0.a(this.B, g0(), s(), h0(), com.tencent.mm.plugin.sns.storage.r2.n(k0()), V().f315124d);
                        com.tencent.mm.sdk.platformtools.m2.j(str, "adLandingJumpWebPageUI", null);
                    }
                } else {
                    if ((context instanceof Activity) && s().d() == 2) {
                        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                        stringExtra = ((Activity) context).getIntent().getStringExtra("sns_landing_pages_sessionId");
                        stringExtra2 = ((Activity) context).getIntent().getStringExtra("sns_landing_pages_ad_buffer");
                    } else {
                        stringExtra = "";
                        stringExtra2 = "";
                    }
                    String str2 = String.format("%s:%s:%s:%s:%d:%s:%s:%d", Arrays.copyOf(new Object[]{stringExtra, stringExtra2, V().f315124d, String.valueOf(System.currentTimeMillis() / 1000), Integer.valueOf(s().d()), s().o(), k0(), Integer.valueOf(s().l())}, 8));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    pw3.x0.q0(this.B, m0(), l0(), "", s().c(), s().m(), str2, s().o(), 1084);
                    com.tencent.mm.sdk.platformtools.m2.j(str, "jumpWeApp", null);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "doubleLinkjump exp is " + th6, null);
        }
        SnsMethodCalculate.markEndTimeMs("doBtnClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
    }

    public final String e0() {
        SnsMethodCalculate.markStartTimeMs("getAppId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        String str = (String) ((oh5.n) this.G).getValue();
        SnsMethodCalculate.markEndTimeMs("getAppId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return str;
    }

    public final js3.c f0() {
        SnsMethodCalculate.markStartTimeMs("getComponentBtnInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        SnsMethodCalculate.markEndTimeMs("getComponentBtnInfo", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return this.C;
    }

    public final String g0() {
        SnsMethodCalculate.markStartTimeMs("getDoubleLinkH5Url", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        String str = (String) ((oh5.n) this.H).getValue();
        SnsMethodCalculate.markEndTimeMs("getDoubleLinkH5Url", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return str;
    }

    public final int h0() {
        SnsMethodCalculate.markStartTimeMs("getEnterScene", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        int iIntValue = ((Number) ((oh5.n) this.T).getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getEnterScene", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return iIntValue;
    }

    public final String i0() {
        SnsMethodCalculate.markStartTimeMs("getPkgName", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        String str = (String) ((oh5.n) this.E).getValue();
        SnsMethodCalculate.markEndTimeMs("getPkgName", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return str;
    }

    public final String j0() {
        SnsMethodCalculate.markStartTimeMs("getSchema", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        String str = (String) ((oh5.n) this.F).getValue();
        SnsMethodCalculate.markEndTimeMs("getSchema", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return str;
    }

    public final String k0() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        Object value = ((oh5.n) this.N).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        String str = (String) value;
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return str;
    }

    public final String l0() {
        SnsMethodCalculate.markStartTimeMs("getWeAppPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        String str = (String) ((oh5.n) this.f153244J).getValue();
        SnsMethodCalculate.markEndTimeMs("getWeAppPath", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return str;
    }

    public final String m0() {
        SnsMethodCalculate.markStartTimeMs("getWeAppUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        String str = (String) ((oh5.n) this.I).getValue();
        SnsMethodCalculate.markEndTimeMs("getWeAppUserName", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        return str;
    }

    public final void n0() {
        SnsMethodCalculate.markStartTimeMs("setClickReportParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
        vx3.h hVar = this.f155650t;
        if (hVar != null) {
            hVar.b("pkg", i0());
        }
        vx3.h hVar2 = this.f155650t;
        if (hVar2 != null) {
            hVar2.b("appid", e0());
        }
        vx3.h hVar3 = this.f155650t;
        if (hVar3 != null) {
            hVar3.b("appPageUrlAndroid", j0());
        }
        vx3.h hVar4 = this.f155650t;
        if (hVar4 != null) {
            hVar4.b("doubleLinkH5Url", g0());
        }
        vx3.h hVar5 = this.f155650t;
        if (hVar5 != null) {
            hVar5.b("weAppUserName", m0());
        }
        vx3.h hVar6 = this.f155650t;
        if (hVar6 != null) {
            hVar6.b("weAppPath", l0());
        }
        vx3.h hVar7 = this.f155650t;
        if (hVar7 != null) {
            SnsMethodCalculate.markStartTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            Integer num = (Integer) ((oh5.n) this.K).getValue();
            SnsMethodCalculate.markEndTimeMs("getWeAppType", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
            hVar7.a("weAppType", num != null ? num.intValue() : 0L);
        }
        SnsMethodCalculate.markEndTimeMs("setClickReportParams", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingDoubleLinkComp");
    }
}
