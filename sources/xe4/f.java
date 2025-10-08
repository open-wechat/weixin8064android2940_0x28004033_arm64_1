package xe4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public int f422879a;

    /* renamed from: b, reason: collision with root package name */
    public String f422880b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f422881c;

    /* renamed from: d, reason: collision with root package name */
    public String f422882d;

    /* renamed from: e, reason: collision with root package name */
    public String f422883e;

    /* renamed from: f, reason: collision with root package name */
    public String f422884f;

    /* renamed from: g, reason: collision with root package name */
    public String f422885g;

    /* renamed from: h, reason: collision with root package name */
    public String f422886h;

    /* renamed from: i, reason: collision with root package name */
    public String f422887i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f422888j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public boolean f422889k;

    public static f a(String str) throws JSONException {
        f fVar = new f();
        try {
            JSONObject jSONObject = new JSONObject(str);
            fVar.f422879a = jSONObject.optInt("retcode");
            fVar.f422889k = jSONObject.optBoolean("disabled");
            fVar.f422880b = jSONObject.optString("entrance_name");
            fVar.f422881c = jSONObject.optBoolean("reddot");
            fVar.f422882d = jSONObject.optString("refund_lingqian_title");
            fVar.f422883e = jSONObject.optString("refund_lingqian_desc");
            fVar.f422884f = jSONObject.optString("refund_origin_title");
            fVar.f422885g = jSONObject.optString("refund_origin_desc");
            fVar.f422886h = jSONObject.optString("top_tip");
            fVar.f422887i = jSONObject.optString("refund_time_title");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("refund_time");
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                ArrayList arrayList = fVar.f422888j;
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
                g gVar = new g();
                gVar.f422890a = jSONObject2.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                gVar.f422891b = jSONObject2.optString("desc");
                gVar.f422892c = jSONObject2.optString("iconurl");
                gVar.f422893d = jSONObject2.optString("iconmd5");
                arrayList.add(gVar);
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.NetSceneGetHbRefundConfig", "doGetHbRefundConfig() Exception:%s", e16.getMessage());
        }
        return fVar;
    }

    public String b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("retcode", this.f422879a);
            jSONObject.put("disabled", this.f422889k);
            jSONObject.put("entrance_name", this.f422880b);
            jSONObject.put("reddot", this.f422881c);
            jSONObject.put("refund_lingqian_title", this.f422882d);
            jSONObject.put("refund_lingqian_desc", this.f422883e);
            jSONObject.put("refund_origin_title", this.f422884f);
            jSONObject.put("refund_origin_desc", this.f422885g);
            jSONObject.put("top_tip", this.f422886h);
            jSONObject.put("refund_time_title", this.f422887i);
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f422888j.iterator();
            while (it.hasNext()) {
                jSONArray.put(((g) it.next()).a());
            }
            jSONObject.put("refund_time", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e16) {
            m2.e("MicroMsg.NetSceneGetHbRefundConfig", "HbRefundConfig getJSONObjectString() Exception: %s", e16.getMessage());
            return "";
        }
    }

    public String toString() {
        return "HbRefundConfig{retcode=" + this.f422879a + ", entrance_name='" + this.f422880b + "', reddot=" + this.f422881c + ", refund_lingqian_title='" + this.f422882d + "', refund_lingqian_desc='" + this.f422883e + "', refund_origin_title='" + this.f422884f + "', refund_origin_desc='" + this.f422885g + "', top_tip='" + this.f422886h + "', refund_time_title='" + this.f422887i + "', refund_time=" + this.f422888j + ", disabled=" + this.f422889k + '}';
    }
}
