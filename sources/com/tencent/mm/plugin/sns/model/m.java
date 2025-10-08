package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f154677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f154678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154679f;

    public m(AdLandingPagesProxy adLandingPagesProxy, String str, long j16) {
        this.f154679f = adLandingPagesProxy;
        this.f154677d = str;
        this.f154678e = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f154677d;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$9");
        String string = "";
        try {
            ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
            com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str);
            if (mVarG == null) {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "getOpenSdkAppInfoMM, no cahcer, appId=" + str, null);
                ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).getClass();
                mVarG = com.tencent.mm.pluginsdk.model.app.w.j(str, true);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "getOpenSdkAppInfoMM, hit cache, appId=" + str, null);
            }
            if (mVarG != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    String str2 = mVarG.field_appIconUrl;
                    boolean z16 = x8.f182599a;
                    if (str2 == null) {
                        str2 = "";
                    }
                    jSONObject.put("icon", str2);
                    String str3 = mVarG.field_appName;
                    if (str3 == null) {
                        str3 = "";
                    }
                    jSONObject.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, str3);
                    String str4 = mVarG.field_packageName;
                    if (str4 == null) {
                        str4 = "";
                    }
                    jSONObject.put("pkg", str4);
                    string = jSONObject.toString();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "getOpenSdkAppInfoMM, exp=" + th6.toString(), null);
        }
        this.f154679f.CLIENT_CALL("onGetOpenSdkAppInfo", string, Long.valueOf(this.f154678e));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$9");
    }
}
