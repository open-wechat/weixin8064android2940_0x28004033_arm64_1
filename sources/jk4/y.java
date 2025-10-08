package jk4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f280790a;

    /* renamed from: b, reason: collision with root package name */
    public final int f280791b;

    /* renamed from: c, reason: collision with root package name */
    public final String f280792c;

    /* renamed from: d, reason: collision with root package name */
    public final String f280793d;

    /* renamed from: e, reason: collision with root package name */
    public final int f280794e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f280795f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.l f280796g;

    public y(JSONObject raw, int i16) {
        JSONObject jSONObjectOptJSONObject;
        kotlin.jvm.internal.o.g(raw, "raw");
        this.f280790a = raw;
        this.f280791b = i16;
        this.f280792c = "";
        this.f280793d = "";
        String strOptString = raw.optString("hotword", "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f280792c = strOptString;
        String strOptString2 = raw.optString("mixerCommonContext", "");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f280793d = strOptString2;
        this.f280794e = raw.optInt(oa.b.SOURCE, 0);
        String strOptString3 = raw.optString("showText", "");
        kotlin.jvm.internal.o.d(strOptString3);
        if (strOptString3.length() > 0) {
            this.f280795f = wk5.n0.y(strOptString3, "font-color-BOLD", false);
        }
        JSONArray jSONArrayOptJSONArray = raw.optJSONArray("tags");
        if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return;
        }
        String strOptString4 = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        String strOptString5 = jSONObjectOptJSONObject.optString("color", "");
        int iOptInt = jSONObjectOptJSONObject.optInt("type", 0);
        kotlin.jvm.internal.o.d(strOptString5);
        if (wk5.n0.y(strOptString5, "var(--ORANGE)", false)) {
            this.f280796g = new oh5.l(strOptString4, "orange");
        } else if (iOptInt == 1) {
            this.f280796g = new oh5.l(strOptString4, "blue");
        }
    }

    public final String a() {
        StringBuilder sb6 = new StringBuilder();
        int i16 = this.f280791b;
        sb6.append(i16 + 1);
        sb6.append('|');
        sb6.append(i16 + 1);
        sb6.append('|');
        sb6.append(eo.r0.b(this.f280792c, ProtocolPackage.ServerEncoding));
        sb6.append("||1||||title|");
        sb6.append(this.f280794e);
        return sb6.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f280790a, yVar.f280790a) && this.f280791b == yVar.f280791b;
    }

    public int hashCode() {
        return (this.f280790a.hashCode() * 31) + Integer.hashCode(this.f280791b);
    }

    public String toString() {
        return "FTSRecommendItem(raw=" + this.f280790a + ", index=" + this.f280791b + ')';
    }
}
