package um1;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public abstract class i0 {
    public static LinkedList a(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.ShareCardLayoutDataParser", "parseShareCardIcons jsonContent is null", null);
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                m2.e("MicroMsg.ShareCardLayoutDataParser", "parseShareCardIcons itemListJson is null", null);
                return null;
            }
            LinkedList linkedList = new LinkedList();
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                linkedList.add(jSONArray.optString(i16));
            }
            return linkedList;
        } catch (JSONException e16) {
            m2.n("MicroMsg.ShareCardLayoutDataParser", e16, "", new Object[0]);
            return null;
        }
    }

    public static om1.j b(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.ShareCardLayoutDataParser", "parseShareCardLayoutData jsonContent is null", null);
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("list");
            if (jSONObjectOptJSONObject == null) {
                m2.e("MicroMsg.ShareCardLayoutDataParser", "parseShareCardLayoutData resultJson is null", null);
                return null;
            }
            om1.j jVar = new om1.j();
            jVar.f320876c = jSONObjectOptJSONObject.optString("local_city");
            jVar.f320874a = c(jSONObjectOptJSONObject.optString("local_city_list"));
            jVar.f320875b = c(jSONObjectOptJSONObject.optString("other_city_list"));
            jVar.f320877d = jSONObjectOptJSONObject.optBoolean("local_end");
            jVar.f320878e = jSONObjectOptJSONObject.optBoolean("other_end");
            jVar.f320879f = jSONObjectOptJSONObject.optBoolean("show_red_dot");
            jVar.f320880g = jSONObjectOptJSONObject.optBoolean("show_new");
            jVar.f320882i = jSONObjectOptJSONObject.optString("tips");
            jVar.f320881h = a(jSONObjectOptJSONObject.optString("icons"));
            jSONObjectOptJSONObject.optInt("newest_sharecard_time_second");
            Object[] objArr = new Object[5];
            int i16 = 1;
            objArr[0] = Integer.valueOf(jVar.f320877d ? 1 : 0);
            objArr[1] = Integer.valueOf(jVar.f320878e ? 1 : 0);
            objArr[2] = Integer.valueOf(jVar.f320879f ? 1 : 0);
            if (!jVar.f320880g) {
                i16 = 0;
            }
            objArr[3] = Integer.valueOf(i16);
            objArr[4] = jVar.f320882i;
            m2.j("MicroMsg.ShareCardLayoutDataParser", "localEnd:%d, otherEnd:%d, showRedDot:%d, showNew:%d, tips:%s", objArr);
            return jVar;
        } catch (JSONException e16) {
            m2.n("MicroMsg.ShareCardLayoutDataParser", e16, "", new Object[0]);
            return null;
        }
    }

    public static LinkedList c(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.e("MicroMsg.ShareCardLayoutDataParser", "parseShareCardLayoutItem jsonContent is null", null);
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray(oa.b.ITEM_LIST);
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                LinkedList linkedList = new LinkedList();
                for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                    om1.k kVar = new om1.k();
                    kVar.f320883a = jSONObjectOptJSONObject.optString("card_id");
                    kVar.f320884b = jSONObjectOptJSONObject.optString("card_tp_id");
                    kVar.f320885c = jSONObjectOptJSONObject.optString("announcement");
                    jSONObjectOptJSONObject.optInt("end_time", 0);
                    jSONObjectOptJSONObject.optInt("update_time", 0);
                    jSONObjectOptJSONObject.optInt("item_type", 0);
                    kVar.f320886d = jSONObjectOptJSONObject.optInt("top", 0);
                    m2.j("MicroMsg.ShareCardLayoutDataParser", "ljd: card_tp_id:" + kVar.f320884b + " top:" + kVar.f320886d, null);
                    linkedList.add(kVar);
                }
                return linkedList;
            }
            m2.e("MicroMsg.ShareCardLayoutDataParser", "parseShareCardLayoutItem itemListJson is null", null);
            return null;
        } catch (JSONException e16) {
            m2.n("MicroMsg.ShareCardLayoutDataParser", e16, "", new Object[0]);
            return null;
        }
    }
}
