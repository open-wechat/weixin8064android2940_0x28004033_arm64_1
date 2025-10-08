package jk4;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import gl.d4;
import java.math.BigDecimal;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final JSONObject f280694a;

    /* renamed from: b, reason: collision with root package name */
    public final String f280695b;

    /* renamed from: c, reason: collision with root package name */
    public final String f280696c;

    /* renamed from: d, reason: collision with root package name */
    public final String f280697d;

    /* renamed from: e, reason: collision with root package name */
    public final int f280698e;

    /* renamed from: f, reason: collision with root package name */
    public final String f280699f;

    public e(JSONObject raw) {
        kotlin.jvm.internal.o.g(raw, "raw");
        this.f280694a = raw;
        String str = "";
        this.f280695b = "";
        this.f280696c = "";
        this.f280697d = "";
        this.f280698e = -1;
        this.f280699f = "";
        String strOptString = raw.optString("hotword", "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f280695b = strOptString;
        String plainString = new BigDecimal(String.valueOf(raw.optDouble(d4.COL_ID, 0.0d))).toPlainString();
        kotlin.jvm.internal.o.f(plainString, "toPlainString(...)");
        this.f280696c = plainString;
        String strOptString2 = raw.optString("mixerCommonContext", "");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f280697d = strOptString2;
        this.f280698e = raw.optInt("isOpenSearchWebView", -1);
        try {
            String strOptString3 = raw.optJSONArray("tags").optJSONObject(0).optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
            kotlin.jvm.internal.o.d(strOptString3);
            str = strOptString3;
        } catch (Exception unused) {
        }
        this.f280699f = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && kotlin.jvm.internal.o.b(this.f280694a, ((e) obj).f280694a);
    }

    public int hashCode() {
        return this.f280694a.hashCode();
    }

    public String toString() {
        return "FTSHotspotItem(raw=" + this.f280694a + ')';
    }
}
