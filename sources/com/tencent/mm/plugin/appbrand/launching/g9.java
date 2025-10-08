package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.luggage.sdk.config.LaunchWxaAppInfoParcelized;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.tencentmap.mapsdk.maps.TencentMapInitializer;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.fv3;
import wq4.hy;
import wq4.i07;
import wq4.iq4;
import wq4.lv3;

/* loaded from: classes8.dex */
public final class g9 extends gl.d7 {
    public static final ht4.e0 I = gl.d7.initAutoDBInfo(gl.d7.class);
    public transient boolean H;

    public void D0(AppBrandSysConfigWC appBrandSysConfigWC) throws JSONException {
        com.tencent.mm.protobuf.g gVar;
        wq4.t1 t1Var = this.field_actionsheetInfo;
        boolean z16 = true;
        appBrandSysConfigWC.f72920y0 = t1Var != null && t1Var.f410381d;
        appBrandSysConfigWC.f72910l1 = t1Var != null && t1Var.f410382e;
        appBrandSysConfigWC.f72911p1 = t1Var != null && t1Var.f410384g;
        appBrandSysConfigWC.f72912q1 = t1Var != null ? t1Var.f410383f : 0;
        if (t1Var == null || (gVar = t1Var.f410385h) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LaunchWxaAppInfo", "fillLaunchConfig, appId:%s, field_actionsheetInfo null", this.field_appId);
            appBrandSysConfigWC.f72913r1 = null;
        } else {
            appBrandSysConfigWC.f72913r1 = gVar.f181696a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.LaunchWxaAppInfo", "fillLaunchConfig, appId:%s, has field_actionsheetInfo", this.field_appId);
        }
        iq4 iq4Var = this.field_operationInfo;
        if (iq4Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(iq4Var.f401811d)) {
            appBrandSysConfigWC.D = this.field_operationInfo.f401811d;
            try {
                JSONObject jSONObject = new JSONObject(appBrandSysConfigWC.D).getJSONObject(TencentMapInitializer.KEY_AGREE_PRIVACY);
                appBrandSysConfigWC.f258273n = jSONObject.getInt("banLocationIfEmptyDesc") == 1;
                appBrandSysConfigWC.f258274o = jSONObject.getInt("banGetWifiListIfEmptyDesc") == 1;
            } catch (JSONException unused) {
                appBrandSysConfigWC.f258273n = false;
                appBrandSysConfigWC.f258274o = false;
            }
            String str = appBrandSysConfigWC.D;
            appBrandSysConfigWC.f258270h = true;
            appBrandSysConfigWC.f258271i = true;
            appBrandSysConfigWC.f258272m = true;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandSysConfigUtil", "operationInfo nil", null);
            } else {
                try {
                    JSONObject jSONObject2 = new JSONObject(str).getJSONObject("bgKeepAlive");
                    appBrandSysConfigWC.f258270h = jSONObject2.optInt("music", 1) == 1;
                    appBrandSysConfigWC.f258271i = jSONObject2.optInt(oa.b.LOCATION, 1) == 1;
                    if (jSONObject2.optInt("bluetooth", 1) != 1) {
                        z16 = false;
                    }
                    appBrandSysConfigWC.f258272m = z16;
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandSysConfigUtil", "assembleBgKeepAliveConfigByOperationInfo operationInfo:%s", str);
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandSysConfigUtil", "assembleBgKeepAliveConfigByOperationInfo exp:%s", e16);
                }
            }
        }
        appBrandSysConfigWC.A = new LaunchWxaAppInfoParcelized(new AppRuntimeApiPermissionBundle(this.field_jsapiInfo), null, this.field_opConfig, false, false, null, this.field_showThirdBusiTips, 0);
        appBrandSysConfigWC.f28830x0 = this.field_openId;
    }

    public final boolean E0(String str) throws JSONException {
        iq4 iq4Var = this.field_operationInfo;
        if (iq4Var != null && !com.tencent.mm.sdk.platformtools.x8.K0(iq4Var.f401811d)) {
            try {
                JSONObject jSONObject = new JSONObject(this.field_operationInfo.f401811d);
                if (!jSONObject.has("jumpWeAppFromLongPressCodeBanInfo")) {
                    return false;
                }
                JSONObject jSONObject2 = jSONObject.getJSONObject("jumpWeAppFromLongPressCodeBanInfo");
                if (jSONObject2.has(str)) {
                    return jSONObject2.optInt(str, 0) == 1;
                }
                return false;
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LaunchWxaAppInfo", "[banjump] shouldBanJumpInternal fail", e16);
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        fv3 fv3Var;
        hy hyVar;
        i07 i07Var;
        wq4.t1 t1Var;
        iq4 iq4Var;
        if (!(obj instanceof g9)) {
            return false;
        }
        g9 g9Var = (g9) obj;
        return this.field_appId.equals(g9Var.field_appId) && (fv3Var = this.field_launchAction) != null && zc1.g0.a(fv3Var, g9Var.field_launchAction) && (hyVar = this.field_jsapiInfo) != null && zc1.g0.a(hyVar, g9Var.field_jsapiInfo) && (i07Var = this.field_hostInfo) != null && zc1.g0.a(i07Var, g9Var.field_hostInfo) && (t1Var = this.field_actionsheetInfo) != null && zc1.g0.a(t1Var, g9Var.field_actionsheetInfo) && (iq4Var = this.field_operationInfo) != null && zc1.g0.a(iq4Var, g9Var.field_operationInfo) && ym5.l.c(this.field_opConfig, g9Var.field_opConfig) && this.field_expiredAtTimestampSeconds == g9Var.field_expiredAtTimestampSeconds && ym5.l.c(this.field_openId, g9Var.field_openId);
    }

    @Override // gl.d7, ht4.f0
    public ht4.e0 getDBInfo() {
        return I;
    }

    public void y0(lv3 lv3Var) {
        this.field_launchAction = lv3Var.f404429d;
        this.field_jsapiInfo = lv3Var.f404430e;
        this.field_hostInfo = lv3Var.f404431f;
        this.field_actionsheetInfo = lv3Var.f404433h;
        this.field_operationInfo = lv3Var.f404434i;
        this.field_opConfig = lv3Var.f404437o;
        long jB = zc1.f0.b(lv3Var.f404439q);
        if (jB > 0) {
            this.field_expiredAtTimestampSeconds = nt0.kc.e() + jB;
        } else {
            this.field_expiredAtTimestampSeconds = 0L;
        }
        this.field_openId = lv3Var.f404440r;
        this.field_showThirdBusiTips = lv3Var.f404441s;
    }
}
