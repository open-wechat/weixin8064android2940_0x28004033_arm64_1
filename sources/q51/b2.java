package q51;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f333123d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f333124e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f333125f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d2 f333126g;

    public b2(d2 d2Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f333126g = d2Var;
        this.f333123d = lVar;
        this.f333124e = jSONObject;
        this.f333125f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.jsapi.l lVar;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar2;
        d2 d2Var = this.f333126g;
        d2Var.f333135h.set(true);
        int i16 = 0;
        Object[] objArr = null;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar3 = this.f333123d;
        JSONObject jSONObject = this.f333124e;
        int i17 = this.f333125f;
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiTranslateMapMarker", "data is invalid, err", null);
            d2Var.G(lVar3, i17, "fail:invalid data", false);
            return;
        }
        jSONObject.toString();
        y2 y2VarE = d2Var.E(lVar3, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiTranslateMapMarker", "mapView is null, return", null);
            d2Var.G(lVar3, i17, String.format("fail:internal error %s", "mapview is null"), false);
            return;
        }
        String strOptString = jSONObject.optString("markerId");
        try {
            JSONArray jSONArray = new JSONArray(jSONObject.optString("keyFrames"));
            LinkedList linkedList = new LinkedList();
            jSONArray.length();
            int i18 = 0;
            while (i18 < jSONArray.length()) {
                try {
                    JSONObject jSONObject2 = (JSONObject) jSONArray.get(i18);
                    r51.v1 v1Var = new r51.v1();
                    int iOptInt = jSONObject2.optInt("duration", i16);
                    v1Var.f342342f = iOptInt;
                    if (iOptInt == 0) {
                        m2.e("MicroMsg.JsApiTranslateMapMarker", "keyFrame.duration is zero, err continue", objArr);
                        lVar2 = lVar3;
                    } else {
                        lVar2 = lVar3;
                        try {
                            v1Var.f342341e = (float) jSONObject2.optDouble(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, 0.0d);
                            String strOptString2 = jSONObject2.optString("latitude");
                            if (!x8.K0(strOptString2)) {
                                v1Var.f342340d = x8.F(strOptString2, 0.0d);
                            }
                            String strOptString3 = jSONObject2.optString("longitude");
                            if (!x8.K0(strOptString3)) {
                                v1Var.f342339c = x8.F(strOptString3, 0.0d);
                            }
                            linkedList.add(v1Var);
                        } catch (JSONException e16) {
                            e = e16;
                            lVar = lVar2;
                            m2.e("MicroMsg.JsApiTranslateMapMarker", "parse keyFrames error, exception : %s", e);
                            d2Var.G(lVar, i17, String.format("fail:internal error %s", "parse json fail"), ((r51.n1) y2VarE) instanceof r81.h);
                        }
                    }
                    i18++;
                    lVar3 = lVar2;
                    i16 = 0;
                    objArr = null;
                } catch (JSONException e17) {
                    e = e17;
                    lVar2 = lVar3;
                    lVar = lVar2;
                    m2.e("MicroMsg.JsApiTranslateMapMarker", "parse keyFrames error, exception : %s", e);
                    d2Var.G(lVar, i17, String.format("fail:internal error %s", "parse json fail"), ((r51.n1) y2VarE) instanceof r81.h);
                }
            }
            lVar2 = lVar3;
            lVar = lVar2;
            try {
                ((r51.n1) y2VarE).c0(strOptString, linkedList, new c2(d2Var, lVar, i17, y2VarE));
            } catch (JSONException e18) {
                e = e18;
                m2.e("MicroMsg.JsApiTranslateMapMarker", "parse keyFrames error, exception : %s", e);
                d2Var.G(lVar, i17, String.format("fail:internal error %s", "parse json fail"), ((r51.n1) y2VarE) instanceof r81.h);
            }
        } catch (JSONException e19) {
            e = e19;
            lVar = lVar3;
        }
    }
}
