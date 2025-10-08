package gj4;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a */
    public final HashMap f247414a = new HashMap();

    /* renamed from: b */
    public final HashMap f247415b = new HashMap();

    public l() {
        try {
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_webview_jsapi_call_limit, "{\"list\":[{\"limit\":10,\"pos\":14},{\"limit\":10,\"pos\":15}]}", true);
            JSONArray jSONArrayOptJSONArray = new JSONObject(strFa).optJSONArray("list");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    Object obj = jSONArrayOptJSONArray.get(i16);
                    kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    JSONObject jSONObject = (JSONObject) obj;
                    this.f247415b.put(Integer.valueOf(jSONObject.optInt("pos")), Integer.valueOf(jSONObject.optInt("limit")));
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiFrequentHelper", "size=" + this.f247415b.size() + ", config=" + strFa, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiFrequentHelper", "parse fail: ex=" + th6.getMessage(), null);
        }
    }

    public final boolean a(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        HashMap map = this.f247415b;
        if (map.containsKey(numValueOf)) {
            Object obj = map.get(Integer.valueOf(i16));
            kotlin.jvm.internal.o.d(obj);
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue <= 0) {
                return false;
            }
            HashMap map2 = this.f247414a;
            k kVar = (k) map2.get(Integer.valueOf(i16));
            long jCurrentTimeMillis = System.currentTimeMillis() / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL;
            if (kVar == null) {
                kVar = new k(jCurrentTimeMillis, 1);
            } else if (kVar.f247408a == jCurrentTimeMillis) {
                kVar.f247409b++;
            } else {
                kVar.f247408a = jCurrentTimeMillis;
                kVar.f247409b = 1;
            }
            map2.put(Integer.valueOf(i16), kVar);
            if (kVar.f247409b >= iIntValue) {
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiFrequentHelper", "isTooFrequent controlByte:" + i16 + ", count:" + kVar.f247409b, null);
        }
        return false;
    }

    public final void b(int i16, String funcName, String url) {
        k kVar;
        kotlin.jvm.internal.o.g(funcName, "funcName");
        kotlin.jvm.internal.o.g(url, "url");
        Integer numValueOf = Integer.valueOf(i16);
        HashMap map = this.f247415b;
        if (map.containsKey(numValueOf)) {
            Object obj = map.get(Integer.valueOf(i16));
            kotlin.jvm.internal.o.d(obj);
            int iIntValue = ((Number) obj).intValue();
            if (iIntValue > 0 && (kVar = (k) this.f247414a.get(Integer.valueOf(i16))) != null && kVar.f247409b == iIntValue) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                m6 m6Var = z8.f181549a;
                g0Var.c(18188, funcName, ba.a(url));
            }
        }
    }
}
