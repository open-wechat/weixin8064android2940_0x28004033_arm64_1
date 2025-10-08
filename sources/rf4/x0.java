package rf4;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gl.d4;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class x0 {

    /* renamed from: a, reason: collision with root package name */
    public String f345158a;

    /* renamed from: b, reason: collision with root package name */
    public int f345159b;

    /* renamed from: c, reason: collision with root package name */
    public String f345160c;

    /* renamed from: d, reason: collision with root package name */
    public String f345161d;

    /* renamed from: e, reason: collision with root package name */
    public String f345162e;

    public static x0 a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        x0 x0Var = new x0();
        x0Var.f345158a = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        jSONObject.optString("desc");
        jSONObject.optString("logo_url");
        x0Var.f345159b = jSONObject.optInt("jump_type", 0);
        x0Var.f345160c = jSONObject.optString("jump_url");
        x0Var.f345161d = jSONObject.optString(d4.COL_USERNAME);
        x0Var.f345162e = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        return x0Var;
    }
}
