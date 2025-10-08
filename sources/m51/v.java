package m51;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.k4;
import com.tencent.mm.plugin.appbrand.widget.input.p0;
import com.tencent.mm.plugin.appbrand.widget.input.q1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import gl.d4;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.k0;
import zc1.z;

/* loaded from: classes12.dex */
public class v extends a {
    public static final int CTRL_INDEX = 1;
    public static final String NAME = "showKeyboard";

    public void H(p0 p0Var) {
    }

    public p0 I(WeakReference weakReference, String str, int i16) {
        return new t(this, weakReference, i16, str);
    }

    public final void J(int i16, int i17, p5 p5Var) {
        try {
            int iE = z.e(i17);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("inputId", i16);
                try {
                    jSONObject.put("height", iE);
                    p5Var.e("onKeyboardShow", jSONObject.toString(), 0);
                } catch (JSONException e16) {
                    throw new lf0.f(e16);
                }
            } catch (JSONException e17) {
                throw new lf0.f(e17);
            }
        } catch (lf0.f e18) {
            m2.e("MicroMsg.JsApiShowKeyboard", "", e18.getMessage());
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: K */
    public void A(p5 p5Var, JSONObject jSONObject, int i16) {
        int iOptInt;
        int iOptInt2 = jSONObject.optInt("cursor", -2);
        if (jSONObject.has("selectionStart") || jSONObject.has("selectionEnd")) {
            iOptInt2 = jSONObject.optInt("selectionStart", -2);
            iOptInt = jSONObject.optInt("selectionEnd", -2);
        } else {
            iOptInt = iOptInt2;
        }
        try {
            int i17 = jSONObject.getInt("inputId");
            if (!(this instanceof i)) {
                x3.h(new o(this, p5Var, i17, iOptInt2, iOptInt, i16));
                return;
            }
        } catch (JSONException unused) {
        }
        ge1.f fVar = new ge1.f();
        if (L(fVar, jSONObject, p5Var, i16)) {
            if (!jSONObject.has("inputId")) {
                int iHashCode = (p5Var.hashCode() + "#" + System.currentTimeMillis() + "#" + System.nanoTime()).hashCode();
                fVar.Q = iHashCode;
                J(iHashCode, 0, p5Var);
            }
            k0.b(new p(this, p5Var, iOptInt2, iOptInt, ys4.c.e(jSONObject, "data"), fVar, i16));
        }
    }

    public boolean L(ge1.f fVar, JSONObject jSONObject, p5 p5Var, int i16) {
        JSONObject jSONObjectOptJSONObject;
        if (!G(fVar, jSONObject, p5Var, i16)) {
            return false;
        }
        fVar.P = jSONObject.optInt("parentId");
        fVar.Q = jSONObject.optInt("inputId");
        fVar.f237701b = Integer.valueOf(Math.max(0, fVar.f237701b.intValue()));
        Integer num = fVar.f237702c;
        fVar.f237702c = Integer.valueOf(num == null ? 0 : Math.max(0, num.intValue()));
        fVar.R = jSONObject.optString("type", MimeTypes.BASE_TYPE_TEXT);
        if (!q1.f86371e.contains(fVar.R)) {
            p5Var.a(i16, o("fail:unsupported input type"));
            return false;
        }
        if (fVar.B == null) {
            fVar.B = Boolean.TRUE;
        }
        fVar.S = jSONObject.optBoolean("password");
        fVar.F = Boolean.valueOf(jSONObject.optBoolean("password"));
        if (jSONObject.has("showCoverView")) {
            fVar.G = Boolean.valueOf(jSONObject.optBoolean("showCoverView", false));
        }
        g6.c(jSONObject, fVar);
        k4.c(jSONObject, fVar);
        if ((!(this instanceof i)) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("dropdown")) != null) {
            ge1.a aVar = new ge1.a();
            jSONObjectOptJSONObject.optInt("marginLeft");
            jSONObjectOptJSONObject.optInt("marginRight");
            aVar.f237688a = jSONObjectOptJSONObject.optString("width");
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("options");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                aVar.f237689b = new ArrayList();
                for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i17);
                    if (jSONObjectOptJSONObject2 != null) {
                        String strOptString = jSONObjectOptJSONObject2.optString(d4.COL_ID);
                        String strOptString2 = jSONObjectOptJSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                        String strOptString3 = jSONObjectOptJSONObject2.optString("content");
                        if (!x8.K0(strOptString) && !x8.K0(strOptString2)) {
                            ge1.b bVar = new ge1.b();
                            bVar.f237690a = strOptString;
                            bVar.f237691b = strOptString2;
                            bVar.f237692c = strOptString3;
                            aVar.f237689b.add(bVar);
                        }
                    }
                }
                fVar.V = aVar;
            }
        }
        return true;
    }
}
