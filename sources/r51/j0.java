package r51;

import com.tencent.mapsdk.raster.model.LatLng;
import com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class j0 implements MarkerTranslateAnimator.MarkerTranslateStatusListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2 f342135a;

    public j0(n1 n1Var, p2 p2Var) {
        this.f342135a = p2Var;
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator.MarkerTranslateStatusListener
    public void onInterpolatePoint(LatLng latLng, int i16, MarkerTranslateAnimator.MarkerTranslateStatusListener.AnimationStatus animationStatus) throws JSONException {
        com.tencent.mm.plugin.appbrand.jsapi.t tVarE;
        p2 p2Var = this.f342135a;
        if (p2Var == null || latLng == null) {
            return;
        }
        double latitude = latLng.getLatitude();
        double longitude = latLng.getLongitude();
        int iOrdinal = animationStatus.ordinal();
        q51.k1 k1Var = (q51.k1) p2Var;
        k1Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiMoveMapMarkerAlong", "onInterpolatePoint index::%d, animationStatus:%d", Integer.valueOf(i16), Integer.valueOf(iOrdinal));
        k1Var.f333154e.getClass();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = k1Var.f333150a;
        c41.k kVar = (c41.k) lVar.B(c41.k.class);
        if (kVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "getComponentView NULL IComponentConverter", null);
            tVarE = null;
        } else {
            tVarE = kVar.E(lVar, k1Var.f333151b);
        }
        if (tVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "ComponentView is null.", null);
            return;
        }
        q51.b1 b1Var = new q51.b1();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mapId", k1Var.f333152c);
            jSONObject.put("markerId", k1Var.f333153d);
            jSONObject.put("latitude", latitude);
            jSONObject.put("longitude", longitude);
            jSONObject.put(oa.b.INDEX, i16);
            jSONObject.put("animationStatus", iOrdinal);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiMoveMapMarkerAlong", "put JSON data error : %s", e16);
        }
        b1Var.f76779f = jSONObject.toString();
        int componentId = tVarE.getComponentId();
        b1Var.p(lVar);
        b1Var.f76781h = componentId;
        b1Var.m();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiMoveMapMarkerAlong", "OnMapInterpolatePointJsEvent:%s", jSONObject.toString());
    }

    @Override // com.tencent.tencentmap.mapsdk.vector.compat.utils.animation.MarkerTranslateAnimator.MarkerTranslateStatusListener
    public void onInterpolateRotation(float f16, MarkerTranslateAnimator.MarkerTranslateStatusListener.AnimationStatus animationStatus) {
    }
}
