package q51;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;
import r51.y2;

/* loaded from: classes11.dex */
public class y extends b {
    public static final int CTRL_INDEX = -2;
    public static final String NAME = "getMapRotate";

    @Override // q51.b, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        super.A(lVar, jSONObject, i16);
        if (jSONObject == null) {
            m2.e("MicroMsg.JsApiGetMapRotate", "data is null", null);
            lVar.a(i16, o("fail:invalid data"));
            return;
        }
        m2.j("MicroMsg.JsApiGetMapRotate", "data:%s", jSONObject);
        y2 y2VarE = E(lVar, jSONObject);
        if (y2VarE == null) {
            m2.e("MicroMsg.JsApiGetMapRotate", "mapView is null, return", null);
            lVar.a(i16, o("fail:mapview is null"));
        } else {
            HashMap map = new HashMap();
            map.put(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, Float.valueOf(((r51.n1) y2VarE).f342200e.getMap().getCameraPosition().getBearing()));
            m2.j("MicroMsg.JsApiGetMapRotate", "getMapRotate ok, values:%s", map.toString());
            C(lVar, i16, r("ok", map), true, ((r51.n1) y2VarE) instanceof r81.h);
        }
    }
}
