package qb2;

import com.tencent.liteapp.storage.WxaLiteAppInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class ge implements j11.p0 {

    /* renamed from: e, reason: collision with root package name */
    public long f334400e;

    /* renamed from: f, reason: collision with root package name */
    public int f334401f;

    /* renamed from: n, reason: collision with root package name */
    public boolean f334406n;

    /* renamed from: p, reason: collision with root package name */
    public int f334408p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f334409q;

    /* renamed from: r, reason: collision with root package name */
    public int f334410r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f334412t;

    /* renamed from: d, reason: collision with root package name */
    public String f334399d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f334402g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f334403h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f334404i = "";

    /* renamed from: m, reason: collision with root package name */
    public String f334405m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f334407o = "";

    /* renamed from: s, reason: collision with root package name */
    public boolean f334411s = true;

    /* renamed from: u, reason: collision with root package name */
    public String f334413u = "";

    /* renamed from: v, reason: collision with root package name */
    public String f334414v = "";

    @Override // j11.p0
    public String a() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(WxaLiteAppInfo.KEY_EXTRA_DATA, this.f334399d);
            jSONObject.put("productId", this.f334400e);
            jSONObject.put("isPreRender", this.f334401f);
            jSONObject.put("openMode", this.f334402g);
            String str = this.f334403h;
            if (str == null) {
                str = "";
            }
            jSONObject.put("shopExtraData", str);
            jSONObject.put("finderUsername", this.f334405m);
            jSONObject.put("finderLiveToken", this.f334404i);
            jSONObject.put("hasClientDragBar", this.f334406n);
            jSONObject.put("liveScene", this.f334407o);
            jSONObject.put("entranceGMsgID", this.f334413u);
            jSONObject.put("query", this.f334414v);
            com.tencent.mm.sdk.platformtools.m2.j("WxLiveShoppingExtranData", "finderUsername:" + this.f334405m + ", finderLiveToken:" + this.f334404i + ", entranceGMsgID:" + this.f334413u, null);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.d(string);
            return string;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("WxLiveShoppingExtranData", e16, "", new Object[0]);
            return "{}";
        }
    }

    public String toString() {
        return a();
    }
}
