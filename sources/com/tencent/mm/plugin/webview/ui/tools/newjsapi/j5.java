package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j5 implements xj.j {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176146a;

    /* renamed from: b */
    public final /* synthetic */ JSONObject f176147b;

    /* renamed from: c */
    public final /* synthetic */ l5 f176148c;

    /* renamed from: d */
    public final /* synthetic */ boolean f176149d;

    /* renamed from: e */
    public final /* synthetic */ Context f176150e;

    public j5(com.tencent.mm.ipcinvoker.r rVar, JSONObject jSONObject, l5 l5Var, boolean z16, Context context) {
        this.f176146a = rVar;
        this.f176147b = jSONObject;
        this.f176148c = l5Var;
        this.f176149d = z16;
        this.f176150e = context;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenBizPublishImage", "checkHasFinishRegisterAndLogin, success: " + z16 + ", err_msg: " + err_msg + ", extraInfo: " + jSONObject, null);
        com.tencent.mm.ipcinvoker.r rVar = this.f176146a;
        if (!z16) {
            rVar.a(new JsApiOpenBizPublishImage$IPCBizPublishImageRet(false, err_msg, new IPCString(jSONObject != null ? jSONObject.toString() : null)));
            return;
        }
        h5 h5Var = new h5(rVar);
        xj.n nVar = xj.o.f424060e;
        JSONObject jSONObject2 = this.f176147b;
        String strOptString = jSONObject2.optString("mpPublishAction", "openImage");
        this.f176148c.getClass();
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = "wx0b2ec076ec39c786";
        w0Var.f275967k = jSONObject2.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) ? com.tencent.mm.sdk.platformtools.x8.D1(jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0) : 1018;
        w0Var.f275968l = jSONObject2.optString("sceneNote");
        String strOptString2 = jSONObject2.optString("relativeURL");
        if (strOptString2.length() == 0) {
            xj.i iVar = (xj.i) bv4.n0.c(xj.i.class);
            xj.n nVar2 = xj.o.f424060e;
            String strOptString3 = jSONObject2.optString("mpPublishAction");
            kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
            strOptString2 = ((sv.h) iVar).fa(nVar2.a(strOptString3));
        }
        w0Var.f275960f = strOptString2;
        w0Var.f275956d = com.tencent.mm.sdk.platformtools.x8.D1(jSONObject2.optString("appVersion"), 0);
        w0Var.f275965i = new k5(jSONObject2);
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 2;
        appBrandLaunchReferrer.f72897g = jSONObject2.optString("privateExtraData");
        appBrandLaunchReferrer.f72896f = jSONObject2.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
        appBrandLaunchReferrer.f72895e = jSONObject2.optString("sourceAppId");
        w0Var.f275975s = appBrandLaunchReferrer;
        w0Var.f275971o = new i5(rVar);
        boolean zD = ym5.l.d(strOptString, "openImage");
        Context activity = this.f176150e;
        if (zD) {
            xj.i iVar2 = (xj.i) bv4.n0.c(xj.i.class);
            kotlin.jvm.internal.o.f(activity, "$activity");
            ((sv.h) iVar2).ma(this.f176149d, activity, w0Var, h5Var);
        } else {
            xj.i iVar3 = (xj.i) bv4.n0.c(xj.i.class);
            kotlin.jvm.internal.o.f(activity, "$activity");
            ((sv.h) iVar3).ya(activity, w0Var, h5Var);
        }
    }
}
