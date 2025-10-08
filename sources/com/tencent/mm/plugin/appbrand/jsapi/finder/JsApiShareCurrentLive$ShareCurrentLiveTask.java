package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.os.Bundle;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONObject;
import qb2.nc;
import wq4.jp1;

/* loaded from: classes.dex */
class JsApiShareCurrentLive$ShareCurrentLiveTask extends com.tencent.mm.plugin.appbrand.ipc.v implements androidx.lifecycle.x {
    private JsApiShareCurrentLive$ShareCurrentLiveTask() {
    }

    public static /* synthetic */ oh5.f0 b() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        JSONObject jSONObject;
        FinderObject finderObject;
        jp1 liveInfo;
        getActivityContext().getLifecycle().a(this);
        JsApiShareCurrentLive$ShareCurrentLiveResult jsApiShareCurrentLive$ShareCurrentLiveResult = new JsApiShareCurrentLive$ShareCurrentLiveResult();
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof JsApiShareCurrentLive$ShareCurrentLiveRequest)) {
            m2.s("JsApiShareCurrentLive", "handleRequest, request not instance of ShareCurrentLiveRequest", null);
            finishProcess(jsApiShareCurrentLive$ShareCurrentLiveResult);
            return;
        }
        try {
            jSONObject = new JSONObject(((JsApiShareCurrentLive$ShareCurrentLiveRequest) appBrandProxyUIProcessTask$ProcessRequest).f76384d);
        } catch (Throwable unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            m2.e("JsApiShareCurrentLive", "data is null", null);
            finishProcess(jsApiShareCurrentLive$ShareCurrentLiveResult);
            return;
        }
        m2.j("JsApiShareCurrentLive", "ShareCurrentLiveTask json:" + jSONObject, null);
        String liveId = jSONObject.optString("liveID", "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("instantDiscountActivityExtra");
        if (jSONObjectOptJSONObject != null) {
            String strOptString = jSONObjectOptJSONObject.optString("activityKey");
            String strOptString2 = jSONObjectOptJSONObject.optString("coverMaskImageURL");
            Bundle bundle = new Bundle();
            bundle.putString("instantDiscountActivityKey", strOptString);
            bundle.putString("instantDiscountMaskUrl", strOptString2);
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            MMActivity activity = getActivityContext();
            JsApiShareCurrentLive$ShareCurrentLiveTask$$a jsApiShareCurrentLive$ShareCurrentLiveTask$$a = new JsApiShareCurrentLive$ShareCurrentLiveTask$$a();
            ((v4) x0Var).getClass();
            kotlin.jvm.internal.o.g(activity, "activity");
            kotlin.jvm.internal.o.g(liveId, "liveId");
            nc ncVar = nc.f334681a;
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            Long lValueOf = (v0Var == null || (finderObject = v0Var.f444180m) == null || (liveInfo = finderObject.getLiveInfo()) == null) ? null : Long.valueOf(liveInfo.getLong(0));
            long jY = ah0.v.Y(liveId);
            if (lValueOf != null && jY == lValueOf.longValue()) {
                ncVar.g0(activity, bundle, jsApiShareCurrentLive$ShareCurrentLiveTask$$a);
            } else {
                m2.e("MicroMsg.FinderLiveFeatureService", "shareLiveToFriendFromJs failed, liveId " + jY + " does not match current liveId " + liveId, null);
            }
        }
        finishProcess(jsApiShareCurrentLive$ShareCurrentLiveResult);
    }
}
