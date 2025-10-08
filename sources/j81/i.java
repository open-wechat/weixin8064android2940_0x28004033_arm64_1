package j81;

import android.util.Size;
import android.view.Surface;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.utils.u4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONArray;
import org.json.JSONObject;
import p41.b0;
import zc1.z;

/* loaded from: classes8.dex */
public class i extends a {
    private static final int CTRL_INDEX = 807;
    public static final String NAME = "updateXWebCamera";

    /* JADX WARN: Multi-variable type inference failed */
    public boolean F(l lVar, Surface surface, b0 b0Var, JSONObject jSONObject) {
        boolean z16;
        m2.j("MicroMsg.JsApiUpdateXWebCamera", "update xweb camera view", null);
        if (b0Var == 0) {
            m2.s("MicroMsg.JsApiUpdateXWebCamera", "the camera view is null", null);
            return false;
        }
        jSONObject.optInt("cameraId");
        String strOptString = jSONObject.optString(V2TXJSAdapterConstants.PUSHER_KEY_DEVICE_POSITION, "back");
        String strOptString2 = jSONObject.optString("flash", "auto");
        boolean zOptBoolean = jSONObject.optBoolean("needOutput", false);
        b0Var.setAppId(lVar.getAppId());
        AppBrandCameraView appBrandCameraView = (AppBrandCameraView) b0Var;
        appBrandCameraView.k(strOptString, false);
        b0Var.setFlash(strOptString2);
        b0Var.setNeedOutput(zOptBoolean);
        if (surface != null) {
            b0Var.setCustomSurface(surface);
            m2.j("MicroMsg.JsApiUpdateXWebCamera", "set a new surface when update camera", null);
            z16 = true;
        } else {
            z16 = false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("position");
        int iJ = z.j(jSONObjectOptJSONObject, "width", 0);
        int iJ2 = z.j(jSONObjectOptJSONObject, "height", 0);
        boolean zP = (iJ == 0 || iJ2 == 0) ? false : appBrandCameraView.p(iJ, iJ2, false);
        if (lVar instanceof p5) {
            int[] iArrA = u4.a((p5) lVar);
            b0Var.setDisplayScreenSize(new Size(iArrA[0], iArrA[1]));
        }
        String strOptString3 = jSONObject.optString("mode");
        if (!x8.K0(strOptString3)) {
            b0Var.setMode(strOptString3);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scanArea");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 4) {
            m2.j("MicroMsg.JsApiUpdateXWebCamera", "scanAreaArray:%s, scanAreaArray.length:%d", jSONArrayOptJSONArray, Integer.valueOf(jSONArrayOptJSONArray.length()));
            appBrandCameraView.n(z.c(jSONArrayOptJSONArray.optInt(0)), z.c(jSONArrayOptJSONArray.optInt(1)), z.c(jSONArrayOptJSONArray.optInt(2)), z.c(jSONArrayOptJSONArray.optInt(3)));
        }
        b0Var.setScanFreq(jSONObject.optInt("scanFreq"));
        if (zP || z16) {
            appBrandCameraView.i();
            appBrandCameraView.h();
        } else {
            appBrandCameraView.r();
        }
        return true;
    }
}
