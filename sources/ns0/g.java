package ns0;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class g extends ou4.a {

    /* renamed from: a, reason: collision with root package name */
    public int f313968a;

    /* renamed from: b, reason: collision with root package name */
    public int f313969b;

    /* renamed from: c, reason: collision with root package name */
    public int f313970c;

    /* renamed from: d, reason: collision with root package name */
    public int f313971d;

    /* renamed from: e, reason: collision with root package name */
    public String f313972e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f313973f = "";

    @Override // ou4.a
    public ou4.a a(JSONObject jsonObj) {
        kotlin.jvm.internal.o.g(jsonObj, "jsonObj");
        this.f313969b = jsonObj.optInt("compatVersion");
        this.f313970c = jsonObj.optInt("resVersion");
        this.f313971d = jsonObj.optInt("baseVersion");
        String strOptString = jsonObj.optString("sha1");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        this.f313972e = strOptString;
        String strOptString2 = jsonObj.optString("fullSha1");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        this.f313973f = strOptString2;
        return this;
    }

    public final boolean c() {
        int i16 = this.f313969b;
        t tVar = t.f313988a;
        int i17 = t.f313989b;
        boolean z16 = i16 == i17;
        m2.j("MaasSdkResConfig", "isComp: " + z16 + ' ' + this.f313969b + ' ' + i17 + ' ', null);
        return z16;
    }

    public final boolean d() {
        if (this.f313970c <= 0 || this.f313971d <= 0) {
            return false;
        }
        if (this.f313972e.length() > 0) {
            return this.f313973f.length() > 0;
        }
        return false;
    }

    public String toString() {
        return "MaasSdkResConfig(compatVersion=" + this.f313969b + ", resVersion=" + this.f313970c + ", baseVersion=" + this.f313971d + ", sha1='" + this.f313972e + "', fullSha1='" + this.f313973f + "')";
    }
}
