package h21;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public final String f258262a;

    /* renamed from: b, reason: collision with root package name */
    public final String f258263b;

    /* renamed from: c, reason: collision with root package name */
    public final String f258264c;

    /* renamed from: d, reason: collision with root package name */
    public final String f258265d;

    public o(JSONObject jSONObject) {
        this.f258262a = jSONObject.optString("pagePath");
        this.f258263b = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        this.f258264c = jSONObject.optString("iconData");
        this.f258265d = jSONObject.optString("selectedIconData");
    }
}
