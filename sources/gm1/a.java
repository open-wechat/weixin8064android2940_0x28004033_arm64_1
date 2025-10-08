package gm1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public String f254360a;

    /* renamed from: b, reason: collision with root package name */
    public int f254361b;

    /* renamed from: c, reason: collision with root package name */
    public String f254362c;

    /* renamed from: d, reason: collision with root package name */
    public String f254363d;

    /* renamed from: e, reason: collision with root package name */
    public String f254364e;

    /* renamed from: f, reason: collision with root package name */
    public String f254365f;

    /* renamed from: g, reason: collision with root package name */
    public String f254366g;

    /* renamed from: h, reason: collision with root package name */
    public String f254367h;

    /* renamed from: i, reason: collision with root package name */
    public String f254368i;

    /* renamed from: j, reason: collision with root package name */
    public String f254369j;

    /* renamed from: k, reason: collision with root package name */
    public int f254370k;

    /* renamed from: l, reason: collision with root package name */
    public String f254371l;

    /* renamed from: m, reason: collision with root package name */
    public String f254372m;

    /* renamed from: n, reason: collision with root package name */
    public String f254373n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f254374o;

    /* renamed from: p, reason: collision with root package name */
    public String f254375p;

    public static LinkedList a(JSONArray jSONArray, boolean z16) throws JSONException {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i16);
            a aVar = new a();
            aVar.f254360a = jSONObject.optString("card_tp_id");
            aVar.f254361b = jSONObject.optInt("card_type");
            jSONObject.optString("color");
            aVar.f254362c = jSONObject.optString("logo_url");
            aVar.f254363d = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            aVar.f254364e = jSONObject.optString("sub_title");
            aVar.f254365f = jSONObject.optString("aux_title");
            aVar.f254366g = jSONObject.optString("encrypt_code");
            aVar.f254367h = jSONObject.optString("from_user_name");
            aVar.f254368i = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_APPID);
            jSONObject.optInt("end_time");
            aVar.f254369j = jSONObject.optString("card_user_id");
            aVar.f254370k = jSONObject.optInt("choose_optional");
            aVar.f254372m = jSONObject.optString("invoice_item");
            aVar.f254373n = jSONObject.optString("invoice_status");
            aVar.f254371l = jSONObject.optString("invoice_title");
            aVar.f254374o = z16;
            linkedList.add(aVar);
        }
        return linkedList;
    }
}
