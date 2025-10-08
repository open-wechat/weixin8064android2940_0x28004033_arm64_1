package rf4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class r0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f345106a;

    /* renamed from: b, reason: collision with root package name */
    public int f345107b;

    /* renamed from: c, reason: collision with root package name */
    public String f345108c;

    /* renamed from: d, reason: collision with root package name */
    public String f345109d;

    /* renamed from: e, reason: collision with root package name */
    public String f345110e;

    /* renamed from: f, reason: collision with root package name */
    public final List f345111f = new ArrayList();

    public static r0 a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return null;
        }
        r0 r0Var = new r0();
        jSONObject.optInt("block_layer_report_id");
        r0Var.f345106a = jSONObject.optBoolean("is_show");
        r0Var.f345107b = jSONObject.optInt("action_type");
        r0Var.f345108c = jSONObject.optString("tiny_app_username");
        r0Var.f345109d = jSONObject.optString("tiny_app_path");
        r0Var.f345110e = jSONObject.optString("url");
        if (jSONObject.has("text_info_array") && (jSONArrayOptJSONArray = jSONObject.optJSONArray("text_info_array")) != null) {
            for (int i16 = 0; i16 < jSONArrayOptJSONArray.length(); i16++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                q0 q0Var = new q0();
                q0Var.f345098a = jSONObjectOptJSONObject.optString("main_wording");
                q0Var.f345099b = jSONObjectOptJSONObject.optString("reminder_content");
                q0Var.f345100c = jSONObjectOptJSONObject.optString("action_btn_text");
                q0Var.f345101d = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE);
                ((ArrayList) r0Var.f345111f).add(q0Var);
            }
        }
        return r0Var;
    }
}
