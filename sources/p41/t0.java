package p41;

import android.util.Size;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t0 extends c41.h {
    private static final int CTRL_INDEX = 331;
    public static final String NAME = "updateCamera";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("cameraId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        m2.j("MicroMsg.JsApiUpdateCamera", "onUpdateView : cameraId=%d", Integer.valueOf(i16));
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiUpdateCamera", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        KeyEvent.Callback callback = (View) ((CoverViewContainer) view).d(View.class);
        if (callback == null || !(callback instanceof a0)) {
            m2.s("MicroMsg.JsApiUpdateCamera", "the camera view(%s) is null", Integer.valueOf(i16));
            return false;
        }
        a0 a0Var = (a0) callback;
        jSONObject.optInt("cameraId");
        String strOptString = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_DEVICE_POSITION, "back");
        String strOptString2 = jSONObject.optString("flash", "auto");
        boolean zOptBoolean = jSONObject.optBoolean("needOutput", false);
        a0Var.setAppId(tVar.getAppId());
        AppBrandCameraView appBrandCameraView = (AppBrandCameraView) a0Var;
        appBrandCameraView.k(strOptString, false);
        a0Var.setFlash(strOptString2);
        a0Var.setNeedOutput(zOptBoolean);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
        int iJ = zc1.z.j(jSONObjectOptJSONObject, "width", 0);
        int iJ2 = zc1.z.j(jSONObjectOptJSONObject, "height", 0);
        boolean zP = (iJ == 0 || iJ2 == 0) ? false : appBrandCameraView.p(iJ, iJ2, false);
        y yVar = (y) tVar.B(y.class);
        if (yVar != null) {
            int[] iArrA = ((i81.h) yVar).a(tVar);
            if (iArrA.length == 2 && iArrA[0] > 0 && iArrA[1] > 0) {
                a0Var.setDisplayScreenSize(new Size(iArrA[0], iArrA[1]));
                m2.j("MicroMsg.JsApiUpdateCamera", "onUpdateView screen width: %d, screen height: %d", Integer.valueOf(iArrA[0]), Integer.valueOf(iArrA[1]));
            }
        }
        String strOptString3 = jSONObject.optString("mode");
        if (!x8.K0(strOptString3)) {
            a0Var.setMode(strOptString3);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scanArea");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 4) {
            m2.j("MicroMsg.JsApiUpdateCamera", "scanAreaArray:%s, scanAreaArray.length:%d", jSONArrayOptJSONArray, Integer.valueOf(jSONArrayOptJSONArray.length()));
            appBrandCameraView.n(zc1.z.c(jSONArrayOptJSONArray.optInt(0)), zc1.z.c(jSONArrayOptJSONArray.optInt(1)), zc1.z.c(jSONArrayOptJSONArray.optInt(2)), zc1.z.c(jSONArrayOptJSONArray.optInt(3)));
        }
        a0Var.setScanFreq(jSONObject.optInt("scanFreq"));
        if (zP) {
            appBrandCameraView.i();
            appBrandCameraView.h();
        } else {
            appBrandCameraView.r();
        }
        return true;
    }
}
