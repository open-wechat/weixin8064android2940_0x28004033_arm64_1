package o51;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveBase;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class x0 extends c41.d {
    private static final int CTRL_INDEX = 360;
    public static final String NAME = "insertLivePusher";

    /* renamed from: g */
    public int f316627g;

    @Override // c41.d, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        m1.a();
        if (lVar.getF139119d() instanceof Activity) {
            this.f316627g = 0;
            P((Activity) lVar.getF139119d(), lVar, jSONObject, i16);
            return;
        }
        m2.s("MicroMsg.JsApiInsertLivePusher", "invokeAfterRequestPermission pageContext not activity", null);
        String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 4);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, u(str, jSONObject2));
        ib1.e1.c(lVar.getAppId());
    }

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("livePusherId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        return new CoverViewContainer(tVar.getF139119d(), new AppBrandLivePusherView(tVar.getF139119d()));
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        m2.j("MicroMsg.JsApiInsertLivePusher", "onInsertView livePusherId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiInsertLivePusher", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return;
        }
        TXLiveBase.setAppVersion(String.format("weixin_%s", tVar.getAppId()));
        AppBrandLivePusherView appBrandLivePusherView = (AppBrandLivePusherView) ((CoverViewContainer) view).d(AppBrandLivePusherView.class);
        if (appBrandLivePusherView == null) {
            m2.e("MicroMsg.JsApiInsertLivePusher", "pusherView null", null);
            return;
        }
        h0 h0Var = new h0(this, appBrandLivePusherView);
        i0 i0Var = new i0(this, appBrandLivePusherView);
        j0 j0Var = new j0(this, appBrandLivePusherView, tVar);
        k0 k0Var = new k0(this, appBrandLivePusherView, tVar, j0Var);
        tVar.A(h0Var);
        tVar.x(i0Var);
        tVar.f(k0Var);
        appBrandLivePusherView.setOnExitListener(new l0(this, tVar, h0Var, i0Var));
        com.tencent.mm.plugin.appbrand.x0.a(tVar.getAppId(), j0Var);
        appBrandLivePusherView.setOnPushEventListener(new m0(this, i16, tVar));
        appBrandLivePusherView.setBGMNotifyListener(new n0(this, i16, tVar));
        appBrandLivePusherView.setOnErrorListener(new o0(this, i16, tVar));
        appBrandLivePusherView.setAudioVolumeNotifyListener(new p0(this, i16, tVar));
        if (jSONObject.has(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE)) {
            appBrandLivePusherView.f76738h = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, appBrandLivePusherView.f76738h);
            jSONObject.optString("filterImageMd5", null);
            if (x8.K0(appBrandLivePusherView.f76738h)) {
                try {
                    jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, "");
                } catch (JSONException e16) {
                    m2.s("MicroMsg.JsApiInsertLivePusher", "parseFilterImage, ignore exception:%s", e16);
                }
            } else if (appBrandLivePusherView.f76738h.startsWith("http://") || appBrandLivePusherView.f76738h.startsWith("https://")) {
                jSONObject.remove(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE);
            }
        }
        k1 k1VarN = ((q1) appBrandLivePusherView.f76739i).n(appBrandLivePusherView, n1.b(jSONObject));
        m2.j("MicroMsg.AppBrandLivePusherView", "onInsert code:%d info:%s", Integer.valueOf(k1VarN.f316580a), k1VarN.f316581b);
        String strOptString = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE);
        String strOptString2 = jSONObject.optString("backgroundMD5");
        if (x8.K0(strOptString)) {
            m2.j("MicroMsg.JsApiInsertLivePusher", "convertBackgroundImageToLocalPath, url is null", null);
        } else {
            com.tencent.mm.plugin.appbrand.utils.d0.c(tVar, strOptString, strOptString2, new a0(this, appBrandLivePusherView, strOptString));
        }
        String strOptString3 = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE);
        if (x8.K0(strOptString3)) {
            m2.j("MicroMsg.JsApiInsertLivePusher", "convertFilterImageToLocalPath, url is null", null);
        } else {
            com.tencent.mm.plugin.appbrand.utils.d0.c(tVar, strOptString3, null, new b0(this, appBrandLivePusherView, strOptString3));
        }
        String strOptString4 = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_WATERMARK_IMAGE);
        String strOptString5 = jSONObject.optString("watermarkMD5");
        if (x8.K0(strOptString4)) {
            m2.j("MicroMsg.JsApiInsertLivePusher", "convertWatermarkImageToLocalPath, url is null", null);
        } else {
            com.tencent.mm.plugin.appbrand.utils.d0.c(tVar, strOptString4, strOptString5, new c0(this, appBrandLivePusherView));
        }
        appBrandLivePusherView.setContentDescription(view.getContext().getString(R.string.ip));
    }

    public final void P(Activity activity, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        int i17 = this.f316627g;
        this.f316627g = i17 + 1;
        if (i17 > 5) {
            m2.j("MicroMsg.JsApiInsertLivePusher", "doInvokeAfterRequestPermission, avoid dead loop", null);
            return;
        }
        ib1.e1.a(lVar.getAppId(), new e0(this, activity, lVar, jSONObject, i16));
        ib1.e1.a(lVar.getAppId(), new g0(this, activity, lVar, jSONObject, i16));
        if (!ue.u.a(activity, lVar, "android.permission.CAMERA", 117, "", "")) {
            m2.j("MicroMsg.JsApiInsertLivePusher", "doInvokeAfterRequestPermission, !retCameraPermission", null);
        } else if (!ue.u.a(activity, lVar, "android.permission.RECORD_AUDIO", 118, "", "")) {
            m2.j("MicroMsg.JsApiInsertLivePusher", "doInvokeAfterRequestPermission, !retMicrophonePermission", null);
        } else {
            m2.j("MicroMsg.JsApiInsertLivePusher", "doInvokeAfterRequestPermission, super.invoke", null);
            B(lVar, jSONObject, i16, lVar.getF139120e());
        }
    }
}
