package jk4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f280786a;

    /* renamed from: b, reason: collision with root package name */
    public final int f280787b;

    /* renamed from: c, reason: collision with root package name */
    public final String f280788c;

    /* renamed from: d, reason: collision with root package name */
    public final List f280789d;

    public x(JSONObject raw) {
        int length;
        kotlin.jvm.internal.o.g(raw, "raw");
        this.f280786a = raw;
        this.f280788c = "";
        this.f280789d = new ArrayList();
        int i16 = 0;
        this.f280787b = raw.optInt("type", 0);
        String strOptString = raw.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f280788c = strOptString;
        try {
            JSONArray jSONArrayOptJSONArray = raw.optJSONArray("items");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() - 1 < 0) {
                return;
            }
            while (true) {
                List list = this.f280789d;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                kotlin.jvm.internal.o.f(jSONObjectOptJSONObject, "optJSONObject(...)");
                list.add(new y(jSONObjectOptJSONObject, i16));
                if (i16 == length) {
                    return;
                } else {
                    i16++;
                }
            }
        } catch (JSONException unused) {
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x) && kotlin.jvm.internal.o.b(this.f280786a, ((x) obj).f280786a);
    }

    public int hashCode() {
        return this.f280786a.hashCode();
    }

    public String toString() {
        return "FTSRecommendBlock(raw=" + this.f280786a + ')';
    }
}
