package ta1;

import com.tencent.mm.sdk.platformtools.m2;
import j11.p0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e implements p0 {

    /* renamed from: h, reason: collision with root package name */
    public static final d f362807h = new d(null);

    /* renamed from: d, reason: collision with root package name */
    public final String f362808d;

    /* renamed from: e, reason: collision with root package name */
    public final String f362809e;

    /* renamed from: f, reason: collision with root package name */
    public final String f362810f;

    /* renamed from: g, reason: collision with root package name */
    public final int f362811g;

    public e(String mimeType, String materialPath, String materialName, int i16) {
        o.g(mimeType, "mimeType");
        o.g(materialPath, "materialPath");
        o.g(materialName, "materialName");
        this.f362808d = mimeType;
        this.f362809e = materialPath;
        this.f362810f = materialName;
        this.f362811g = i16;
    }

    @Override // j11.p0
    public String a() throws JSONException {
        String string;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mimeType", this.f362808d);
            jSONObject.put("materialPath", this.f362809e);
            jSONObject.put("materialName", this.f362810f);
            jSONObject.put("materialSize", this.f362811g);
            string = jSONObject.toString();
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.AppBrandOpenMaterialNativeExtraData", "toJsonString fail since " + e16, null);
            string = "{}";
        }
        o.d(string);
        return string;
    }

    public /* synthetic */ e(String str, String str2, String str3, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, str2, (i17 & 4) != 0 ? "" : str3, (i17 & 8) != 0 ? 0 : i16);
    }
}
