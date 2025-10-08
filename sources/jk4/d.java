package jk4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f280687a;

    /* renamed from: b, reason: collision with root package name */
    public final String f280688b;

    /* renamed from: c, reason: collision with root package name */
    public final int f280689c;

    /* renamed from: d, reason: collision with root package name */
    public final List f280690d;

    /* renamed from: e, reason: collision with root package name */
    public final String f280691e;

    /* renamed from: f, reason: collision with root package name */
    public final String f280692f;

    public d(JSONObject raw) {
        int length;
        kotlin.jvm.internal.o.g(raw, "raw");
        this.f280687a = raw;
        this.f280688b = "";
        this.f280690d = new ArrayList();
        this.f280691e = "";
        this.f280692f = "";
        String strOptString = raw.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f280688b = strOptString;
        this.f280689c = raw.optInt("parenttype", 68);
        String strOptString2 = raw.optString("bgImage", "");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f280691e = strOptString2;
        String strOptString3 = raw.optString("bgImageDark", "");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        this.f280692f = strOptString3;
        try {
            JSONArray jSONArrayOptJSONArray = raw.optJSONArray("items");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() - 1 < 0) {
                return;
            }
            int i16 = 0;
            while (true) {
                List list = this.f280690d;
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i16);
                kotlin.jvm.internal.o.f(jSONObjectOptJSONObject, "optJSONObject(...)");
                list.add(new e(jSONObjectOptJSONObject));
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
        return (obj instanceof d) && kotlin.jvm.internal.o.b(this.f280687a, ((d) obj).f280687a);
    }

    public int hashCode() {
        return this.f280687a.hashCode();
    }

    public String toString() {
        return "FTSHotspotBlock(raw=" + this.f280687a + ')';
    }
}
