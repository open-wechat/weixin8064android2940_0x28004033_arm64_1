package ju0;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class d implements yw0.p {

    /* renamed from: n, reason: collision with root package name */
    public int f284165n;

    /* renamed from: t, reason: collision with root package name */
    public di5.p f284171t;

    /* renamed from: u, reason: collision with root package name */
    public di5.l f284172u;

    /* renamed from: v, reason: collision with root package name */
    public Bitmap f284173v;

    /* renamed from: d, reason: collision with root package name */
    public c f284158d = c.f284156f;

    /* renamed from: e, reason: collision with root package name */
    public String f284159e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f284160f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f284161g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f284162h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f284163i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f284164m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f284166o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f284167p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f284168q = "";

    /* renamed from: r, reason: collision with root package name */
    public int f284169r = 146;

    /* renamed from: s, reason: collision with root package name */
    public int f284170s = 146;

    public final void a() {
        String str = this.f284168q;
        int iHashCode = str.hashCode();
        if (iHashCode == 48936) {
            str.equals("1:1");
            return;
        }
        if (iHashCode == 50861) {
            if (str.equals("3:4")) {
                this.f284170s = 195;
            }
        } else if (iHashCode == 51821 && str.equals("4:3")) {
            this.f284169r = 195;
        }
    }

    public final void b() {
        try {
            JSONObject jSONObject = new JSONObject(this.f284166o);
            String strOptString = jSONObject.optString(DownloadInfo.CONTENTTYPE);
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            this.f284159e = strOptString;
            String strOptString2 = jSONObject.optString("subSource");
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
            this.f284164m = strOptString2;
            String strOptString3 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
            this.f284161g = strOptString3;
            String strOptString4 = jSONObject.optString("thumbUrl");
            kotlin.jvm.internal.o.f(strOptString4, "optString(...)");
            this.f284160f = strOptString4;
            String strOptString5 = jSONObject.optString("ratioType");
            kotlin.jvm.internal.o.f(strOptString5, "optString(...)");
            this.f284168q = strOptString5;
            this.f284165n = jSONObject.optInt("count");
            this.f284167p = c(jSONObject.optInt("duration"));
        } catch (JSONException e16) {
            m2.e("AskShareViewModel", e16.getMessage(), null);
        }
        String str = this.f284159e;
        this.f284158d = kotlin.jvm.internal.o.b(str, "photo") ? c.f284154d : kotlin.jvm.internal.o.b(str, "video") ? c.f284155e : c.f284156f;
        a();
    }

    public final String c(int i16) {
        if (i16 < 1) {
            return "";
        }
        int i17 = i16 / 3600;
        int i18 = i16 % 3600;
        int i19 = i18 / 60;
        int i26 = i18 % 60;
        StringBuilder sb6 = new StringBuilder();
        if (i17 > 0) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(i17);
            sb7.append(':');
            sb6.append(sb7.toString());
        }
        StringBuilder sb8 = new StringBuilder();
        sb8.append(i19);
        sb8.append(':');
        sb6.append(sb8.toString());
        if (i26 < 10) {
            sb6.append("0" + i26);
        } else {
            sb6.append(i26);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public Object clone() {
        return super.clone();
    }
}
