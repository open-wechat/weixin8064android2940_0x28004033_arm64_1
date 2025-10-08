package mx0;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    public String f307427a = "";

    /* renamed from: b, reason: collision with root package name */
    public final List f307428b = new LinkedList();

    public d0 a(JSONObject jSONObject) throws JSONException {
        this.f307427a = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("detail");
        if (jSONArrayOptJSONArray == null) {
            return this;
        }
        for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i16);
            e0 e0Var = new e0();
            List list = this.f307428b;
            e0Var.f307429a = jSONObject2.optString("icon");
            e0Var.f307430b = jSONObject2.optString("desc");
            e0Var.f307431c = jSONObject2.optInt("desc_type");
            e0Var.f307432d = jSONObject2.optInt("action");
            e0Var.f307433e = jSONObject2.optString("action_param");
            e0Var.f307437i = jSONObject2.optJSONArray("image_url");
            try {
                JSONObject jSONObject3 = new JSONObject(e0Var.f307433e);
                e0Var.f307434f = jSONObject3.optInt("iconwidth");
                e0Var.f307435g = jSONObject3.optInt("iconheight");
                e0Var.f307436h = jSONObject3.optString("ecsjumpinfo");
            } catch (JSONException e16) {
                m2.n("MicroMsg.OpenIMCustomDetail", e16, "OpenIMCustomDetail parse error", new Object[0]);
            }
            ((LinkedList) list).add(e0Var);
        }
        return this;
    }
}
