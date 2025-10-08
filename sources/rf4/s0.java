package rf4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class s0 {

    /* renamed from: a, reason: collision with root package name */
    public String f345118a;

    /* renamed from: b, reason: collision with root package name */
    public String f345119b;

    /* renamed from: c, reason: collision with root package name */
    public String f345120c;

    /* renamed from: d, reason: collision with root package name */
    public String f345121d;

    /* renamed from: e, reason: collision with root package name */
    public String f345122e;

    public void a(JSONObject jSONObject) {
        this.f345118a = jSONObject.optString("url");
        this.f345119b = jSONObject.optString("wording");
        this.f345120c = jSONObject.optString("icon");
        this.f345121d = jSONObject.optString("btn_text");
        jSONObject.optInt("type");
        this.f345122e = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        jSONObject.optString("small_title");
    }
}
