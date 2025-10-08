package lb1;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j2 {
    public String A;
    public String B;

    /* renamed from: a, reason: collision with root package name */
    public long f297169a;

    /* renamed from: b, reason: collision with root package name */
    public long f297170b;

    /* renamed from: c, reason: collision with root package name */
    public long f297171c;

    /* renamed from: d, reason: collision with root package name */
    public long f297172d;

    /* renamed from: e, reason: collision with root package name */
    public long f297173e;

    /* renamed from: f, reason: collision with root package name */
    public long f297174f;

    /* renamed from: g, reason: collision with root package name */
    public long f297175g;

    /* renamed from: h, reason: collision with root package name */
    public long f297176h;

    /* renamed from: i, reason: collision with root package name */
    public long f297177i;

    /* renamed from: j, reason: collision with root package name */
    public long f297178j;

    /* renamed from: k, reason: collision with root package name */
    public long f297179k;

    /* renamed from: l, reason: collision with root package name */
    public long f297180l;

    /* renamed from: m, reason: collision with root package name */
    public long f297181m;

    /* renamed from: n, reason: collision with root package name */
    public long f297182n;

    /* renamed from: o, reason: collision with root package name */
    public long f297183o;

    /* renamed from: p, reason: collision with root package name */
    public long f297184p;

    /* renamed from: q, reason: collision with root package name */
    public long f297185q;

    /* renamed from: r, reason: collision with root package name */
    public long f297186r;

    /* renamed from: s, reason: collision with root package name */
    public long f297187s;

    /* renamed from: t, reason: collision with root package name */
    public long f297188t;

    /* renamed from: u, reason: collision with root package name */
    public long f297189u;

    /* renamed from: v, reason: collision with root package name */
    public long f297190v;

    /* renamed from: w, reason: collision with root package name */
    public long f297191w;

    /* renamed from: x, reason: collision with root package name */
    public long f297192x;

    /* renamed from: y, reason: collision with root package name */
    public long f297193y;

    /* renamed from: z, reason: collision with root package name */
    public long f297194z;

    public j2(long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, long j36, long j37, long j38, long j39, long j46, long j47, long j48, long j49, long j56, long j57, long j58, long j59, long j66, long j67, long j68, long j69, long j76, long j77, String str, String str2, int i16, kotlin.jvm.internal.i iVar) {
        long j78 = (i16 & 1) != 0 ? 0L : j16;
        long j79 = (i16 & 2) != 0 ? 0L : j17;
        long j86 = (i16 & 4) != 0 ? 0L : j18;
        long j87 = (i16 & 8) != 0 ? 0L : j19;
        long j88 = (i16 & 16) != 0 ? 0L : j26;
        long j89 = (i16 & 32) != 0 ? 0L : j27;
        long j96 = (i16 & 64) != 0 ? 0L : j28;
        long j97 = (i16 & 128) != 0 ? 0L : j29;
        long j98 = (i16 & 256) != 0 ? 0L : j36;
        long j99 = (i16 & 512) != 0 ? 0L : j37;
        long j100 = (i16 & 1024) != 0 ? 0L : j38;
        long j101 = (i16 & 2048) != 0 ? 0L : j39;
        long j102 = (i16 & 4096) != 0 ? 0L : j46;
        long j103 = (i16 & 8192) != 0 ? 0L : j47;
        long j104 = (i16 & 16384) != 0 ? 0L : j48;
        long j105 = (32768 & i16) != 0 ? 0L : j49;
        long j106 = (65536 & i16) != 0 ? 0L : j56;
        long j107 = (131072 & i16) != 0 ? 0L : j57;
        long j108 = (262144 & i16) != 0 ? 0L : j58;
        long j109 = (524288 & i16) != 0 ? 0L : j59;
        long j110 = (1048576 & i16) != 0 ? 0L : j66;
        long j111 = (2097152 & i16) != 0 ? 0L : j67;
        long j112 = (4194304 & i16) != 0 ? 0L : j68;
        long j113 = (8388608 & i16) != 0 ? 0L : j69;
        long j114 = (16777216 & i16) != 0 ? 0L : j76;
        long j115 = (33554432 & i16) != 0 ? 0L : j77;
        String appId = (67108864 & i16) != 0 ? "" : str;
        String phoneNumber = (i16 & 134217728) == 0 ? str2 : "";
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(phoneNumber, "phoneNumber");
        this.f297169a = j78;
        this.f297170b = j79;
        this.f297171c = j86;
        this.f297172d = j87;
        this.f297173e = j88;
        this.f297174f = j89;
        this.f297175g = j96;
        this.f297176h = j97;
        this.f297177i = j98;
        this.f297178j = j99;
        this.f297179k = j100;
        this.f297180l = j101;
        this.f297181m = j102;
        this.f297182n = j103;
        this.f297183o = j104;
        this.f297184p = j105;
        this.f297185q = j106;
        this.f297186r = j107;
        this.f297187s = j108;
        this.f297188t = j109;
        this.f297189u = j110;
        this.f297190v = j111;
        this.f297191w = j112;
        this.f297192x = j113;
        this.f297193y = j114;
        this.f297194z = j115;
        this.A = appId;
        this.B = phoneNumber;
    }

    public String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isBindPhone", this.f297169a);
        jSONObject.put("bindSuccess", this.f297170b);
        jSONObject.put("getPhoneNumberCount", this.f297171c);
        jSONObject.put("clickConfirmCount", this.f297172d);
        jSONObject.put("clickDenyCount", this.f297173e);
        jSONObject.put("clickCancelCount", this.f297174f);
        jSONObject.put("confirmBindedPhoneCount", this.f297175g);
        jSONObject.put("confirmUnBindPhoneCount", this.f297176h);
        jSONObject.put("clickInfoCount", this.f297177i);
        jSONObject.put("clickUseOtherPhoneCount", this.f297178j);
        jSONObject.put("clickManagePhoneCount", this.f297179k);
        jSONObject.put("clickGetVerifyCodeCount", this.f297180l);
        jSONObject.put("getVerifyCodeSuccessCount", this.f297181m);
        jSONObject.put("getVerifyCodeFailedCount", this.f297182n);
        jSONObject.put("clickAddPhoneDoneCount", this.f297183o);
        jSONObject.put("addPhoneSuccessCount", this.f297184p);
        jSONObject.put("addPhoneFailedCount", this.f297185q);
        jSONObject.put("addPhoneAndSaveCount", this.f297186r);
        jSONObject.put("addPhoneNotSaveCount", this.f297187s);
        jSONObject.put("clickAddPhoneOnManagePageCount", this.f297188t);
        jSONObject.put("deletePhoneCount", this.f297189u);
        jSONObject.put("deletePhoneSuccessCount", this.f297190v);
        jSONObject.put("deletePhoneFailedCount", this.f297191w);
        jSONObject.put("verifyCodeCount", this.f297192x);
        jSONObject.put("verifyCodeSuccessCount", this.f297193y);
        jSONObject.put("verifyCodeFailedCount", this.f297194z);
        jSONObject.put("appId", this.A);
        jSONObject.put("phoneNumber", this.B);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j2(String jsonStr) {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, null, 268435455, null);
        kotlin.jvm.internal.o.g(jsonStr, "jsonStr");
        try {
            JSONObject jSONObject = new JSONObject(jsonStr);
            try {
                this.f297169a = jSONObject.optLong("isBindPhone", 0L);
                this.f297170b = jSONObject.optLong("bindSuccess", 0L);
                this.f297171c = jSONObject.optLong("getPhoneNumberCount", 0L);
                this.f297172d = jSONObject.optLong("clickConfirmCount", 0L);
                this.f297173e = jSONObject.optLong("clickDenyCount", 0L);
                this.f297174f = jSONObject.optLong("clickCancelCount", 0L);
                this.f297175g = jSONObject.optLong("confirmBindedPhoneCount", 0L);
                this.f297176h = jSONObject.optLong("confirmUnBindPhoneCount", 0L);
                this.f297177i = jSONObject.optLong("clickInfoCount", 0L);
                this.f297178j = jSONObject.optLong("clickUseOtherPhoneCount", 0L);
                this.f297179k = jSONObject.optLong("clickManagePhoneCount", 0L);
                this.f297180l = jSONObject.optLong("clickGetVerifyCodeCount", 0L);
                this.f297181m = jSONObject.optLong("getVerifyCodeSuccessCount", 0L);
                this.f297182n = jSONObject.optLong("getVerifyCodeFailedCount", 0L);
                this.f297183o = jSONObject.optLong("clickAddPhoneDoneCount", 0L);
                this.f297184p = jSONObject.optLong("addPhoneSuccessCount", 0L);
                this.f297185q = jSONObject.optLong("addPhoneFailedCount", 0L);
                this.f297186r = jSONObject.optLong("addPhoneAndSaveCount", 0L);
                this.f297187s = jSONObject.optLong("addPhoneNotSaveCount", 0L);
                this.f297188t = jSONObject.optLong("clickAddPhoneOnManagePageCount", 0L);
                this.f297189u = jSONObject.optLong("deletePhoneCount", 0L);
                this.f297190v = jSONObject.optLong("deletePhoneSuccessCount", 0L);
                this.f297191w = jSONObject.optLong("deletePhoneFailedCount", 0L);
                this.f297192x = jSONObject.optLong("verifyCodeCount", 0L);
                this.f297193y = jSONObject.optLong("verifyCodeSuccessCount", 0L);
                this.f297194z = jSONObject.optLong("verifyCodeFailedCount", 0L);
                String strOptString = jSONObject.optString("appId", "");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                this.A = strOptString;
                String strOptString2 = jSONObject.optString("phoneNumber", "");
                kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
                this.B = strOptString2;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
        }
    }
}
