package o51;

import android.view.View;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j1 extends c41.h {
    private static final int CTRL_INDEX = 361;
    public static final String NAME = "updateLivePusher";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("livePusherId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00af -> B:54:0x00ba). Please report as a decompilation issue!!! */
    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        m2.j("MicroMsg.JsApiUpdateLivePusher", "onUpdateView : livePusherId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiUpdateLivePusher", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        View view2 = (View) ((CoverViewContainer) view).d(View.class);
        if (!(view2 instanceof AppBrandLivePusherView)) {
            m2.e("MicroMsg.JsApiUpdateLivePusher", "targetView not AppBrandLivePusherView", null);
            return false;
        }
        AppBrandLivePusherView appBrandLivePusherView = (AppBrandLivePusherView) view2;
        if (jSONObject.has(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE)) {
            appBrandLivePusherView.f76738h = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, appBrandLivePusherView.f76738h);
            jSONObject.optString("filterImageMd5", null);
            if (x8.K0(appBrandLivePusherView.f76738h)) {
                try {
                    jSONObject.put(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, "");
                } catch (JSONException e16) {
                    m2.s("MicroMsg.JsApiUpdateLivePusher", "parseFilterImage, ignore exception:%s", e16);
                }
            } else if (appBrandLivePusherView.f76738h.startsWith("http://") || appBrandLivePusherView.f76738h.startsWith("https://")) {
                jSONObject.remove(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE);
            }
        }
        appBrandLivePusherView.g(n1.b(jSONObject));
        Object objHas = V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE;
        try {
            if (jSONObject.has(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE)) {
                String string = jSONObject.getString(V2TXJSAdapterConstants.PUSHER_KEY_BACKGROUND_IMAGE);
                String strOptString = jSONObject.optString("backgroundMD5");
                if (x8.K0(string)) {
                    m2.j("MicroMsg.JsApiUpdateLivePusher", "convertBackgroundImageToLocalPath, url is null", null);
                } else {
                    com.tencent.mm.plugin.appbrand.utils.d0.c(tVar, string, strOptString, new g1(this, appBrandLivePusherView, string));
                }
            }
        } catch (JSONException e17) {
            m2.j("MicroMsg.JsApiUpdateLivePusher", "onUpdateView param=%s exp=%s", objHas, e17.getLocalizedMessage());
        }
        try {
            objHas = jSONObject.has(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE);
            if (objHas != 0) {
                String string2 = jSONObject.getString(V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE);
                if (x8.K0(string2)) {
                    m2.j("MicroMsg.JsApiUpdateLivePusher", "convertFilterImageToLocalPath, url is null", null);
                } else {
                    com.tencent.mm.plugin.appbrand.utils.d0.c(tVar, string2, null, new h1(this, appBrandLivePusherView, string2));
                }
            }
        } catch (JSONException e18) {
            m2.j("MicroMsg.JsApiUpdateLivePusher", "onUpdateView param=%s exp=%s", V2TXJSAdapterConstants.PUSHER_KEY_FILTER_IMAGE, e18.getLocalizedMessage());
        }
        try {
            if (jSONObject.has(V2TXJSAdapterConstants.PUSHER_KEY_WATERMARK_IMAGE)) {
                String string3 = jSONObject.getString(V2TXJSAdapterConstants.PUSHER_KEY_WATERMARK_IMAGE);
                String strOptString2 = jSONObject.optString("watermarkMD5");
                if (x8.K0(string3)) {
                    m2.j("MicroMsg.JsApiUpdateLivePusher", "convertWatermarkImageToLocalPath, url is null", null);
                } else {
                    com.tencent.mm.plugin.appbrand.utils.d0.c(tVar, string3, strOptString2, new i1(this, appBrandLivePusherView));
                }
            }
            return true;
        } catch (JSONException e19) {
            m2.j("MicroMsg.JsApiUpdateLivePusher", "onUpdateView param=%s exp=%s", V2TXJSAdapterConstants.PUSHER_KEY_WATERMARK_IMAGE, e19.getLocalizedMessage());
            return true;
        }
    }
}
