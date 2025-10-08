package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.content.Context;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import j11.w0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class j0 implements xj.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f75486a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f75487b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f75488c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f75489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f75490e;

    public j0(com.tencent.mm.ipcinvoker.r rVar, JSONObject jSONObject, l0 l0Var, boolean z16, Context context) {
        this.f75486a = rVar;
        this.f75487b = jSONObject;
        this.f75488c = l0Var;
        this.f75489d = z16;
        this.f75490e = context;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        m2.j("MicroMsg.JsApiOpenBizPublishImageForAppBrand", "checkHasFinishRegisterAndLogin, success: " + z16 + ", err_msg: " + err_msg + ", extraInfo: " + jSONObject, null);
        com.tencent.mm.ipcinvoker.r rVar = this.f75486a;
        if (!z16) {
            rVar.a(new JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet(false, err_msg, new IPCString(jSONObject != null ? jSONObject.toString() : null)));
            return;
        }
        xj.n nVar = xj.o.f424060e;
        JSONObject jSONObject2 = this.f75487b;
        String strOptString = jSONObject2.optString("mpPublishAction", "openWeApp");
        this.f75488c.getClass();
        w0 w0Var = new w0();
        w0Var.f275952b = "wx0b2ec076ec39c786";
        w0Var.f275967k = jSONObject2.has(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE) ? x8.D1(jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE), 0) : 1037;
        w0Var.f275968l = jSONObject2.optString("sceneNote");
        String strOptString2 = jSONObject2.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        if (strOptString2.length() == 0) {
            xj.i iVar = (xj.i) bv4.n0.c(xj.i.class);
            xj.n nVar2 = xj.o.f424060e;
            String strOptString3 = jSONObject2.optString("mpPublishAction", "openWeApp");
            kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
            strOptString2 = ((sv.h) iVar).fa(nVar2.a(strOptString3));
        }
        w0Var.f275960f = strOptString2;
        w0Var.f275965i = new k0(jSONObject2);
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        appBrandLaunchReferrer.f72894d = 1;
        appBrandLaunchReferrer.f72897g = jSONObject2.optString("privateExtraData");
        appBrandLaunchReferrer.f72896f = jSONObject2.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
        appBrandLaunchReferrer.f72895e = jSONObject2.optString("sourceAppId");
        appBrandLaunchReferrer.f72901n = jSONObject2.optInt("sourceType");
        appBrandLaunchReferrer.f72900m = jSONObject2.optString("agentId");
        appBrandLaunchReferrer.f72907t = jSONObject2.optString("externalFileRefs");
        w0Var.f275975s = appBrandLaunchReferrer;
        w0Var.f275971o = new i0(rVar);
        h0 h0Var = new h0(rVar);
        xj.n nVar3 = xj.o.f424060e;
        boolean zD = ym5.l.d(strOptString, "openImage");
        Context activity = this.f75490e;
        if (zD) {
            xj.i iVar2 = (xj.i) bv4.n0.c(xj.i.class);
            kotlin.jvm.internal.o.f(activity, "$activity");
            ((sv.h) iVar2).ma(this.f75489d, activity, w0Var, h0Var);
        } else {
            xj.i iVar3 = (xj.i) bv4.n0.c(xj.i.class);
            kotlin.jvm.internal.o.f(activity, "$activity");
            ((sv.h) iVar3).ya(activity, w0Var, h0Var);
        }
    }
}
