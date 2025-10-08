package tq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: k, reason: collision with root package name */
    public static final a f366551k = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public long f366552a;

    /* renamed from: b, reason: collision with root package name */
    public String f366553b;

    /* renamed from: c, reason: collision with root package name */
    public long f366554c;

    /* renamed from: d, reason: collision with root package name */
    public final int f366555d;

    /* renamed from: e, reason: collision with root package name */
    public int f366556e;

    /* renamed from: f, reason: collision with root package name */
    public final int f366557f;

    /* renamed from: g, reason: collision with root package name */
    public final String f366558g;

    /* renamed from: h, reason: collision with root package name */
    public String f366559h;

    /* renamed from: i, reason: collision with root package name */
    public String f366560i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f366561j;

    public b(long j16, String str, long j17, int i16, int i17, int i18, String str2, String str3, String str4, boolean z16, int i19, i iVar) {
        long j18 = (i19 & 1) != 0 ? 0L : j16;
        String snsIdStr = (i19 & 2) != 0 ? "" : str;
        long j19 = (i19 & 4) == 0 ? j17 : 0L;
        int i26 = (i19 & 8) != 0 ? 0 : i16;
        int i27 = (i19 & 16) != 0 ? -1 : i17;
        int i28 = (i19 & 32) != 0 ? 0 : i18;
        String uxInfo = (i19 & 64) != 0 ? "" : str2;
        String aboveSnsId = (i19 & 128) != 0 ? "" : str3;
        String belowSnsId = (i19 & 256) == 0 ? str4 : "";
        boolean z17 = (i19 & 512) == 0 ? z16 : false;
        o.g(snsIdStr, "snsIdStr");
        o.g(uxInfo, "uxInfo");
        o.g(aboveSnsId, "aboveSnsId");
        o.g(belowSnsId, "belowSnsId");
        this.f366552a = j18;
        this.f366553b = snsIdStr;
        this.f366554c = j19;
        this.f366555d = i26;
        this.f366556e = i27;
        this.f366557f = i28;
        this.f366558g = uxInfo;
        this.f366559h = aboveSnsId;
        this.f366560i = belowSnsId;
        this.f366561j = z17;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getAboveSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        String str = this.f366559h;
        SnsMethodCalculate.markEndTimeMs("getAboveSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getBelowSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        String str = this.f366560i;
        SnsMethodCalculate.markEndTimeMs("getBelowSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return str;
    }

    public final long c() {
        SnsMethodCalculate.markStartTimeMs("getCreateTime", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        long j16 = this.f366554c;
        SnsMethodCalculate.markEndTimeMs("getCreateTime", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return j16;
    }

    public final long d() {
        SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        long j16 = this.f366552a;
        SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return j16;
    }

    public final String e() {
        SnsMethodCalculate.markStartTimeMs("getSnsIdStr", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        String str = this.f366553b;
        SnsMethodCalculate.markEndTimeMs("getSnsIdStr", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return str;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        boolean z16 = (obj instanceof b) && this.f366552a == ((b) obj).f366552a;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return z16;
    }

    public final void f(String str) {
        SnsMethodCalculate.markStartTimeMs("setAboveSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        o.g(str, "<set-?>");
        this.f366559h = str;
        SnsMethodCalculate.markEndTimeMs("setAboveSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
    }

    public final void g(String str) {
        SnsMethodCalculate.markStartTimeMs("setBelowSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        o.g(str, "<set-?>");
        this.f366560i = str;
        SnsMethodCalculate.markEndTimeMs("setBelowSnsId", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
    }

    public final JSONObject h() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsId", this.f366553b);
        jSONObject.put("createTime", this.f366554c);
        jSONObject.put("exposeCnt", this.f366555d);
        jSONObject.put("adPosAbs", this.f366556e);
        jSONObject.put("adPosRelative", this.f366557f);
        jSONObject.put("isExpired", this.f366561j);
        jSONObject.put("aboveSnsId", this.f366559h);
        jSONObject.put("belowSnsId", this.f366560i);
        jSONObject.put("uxInfo", this.f366558g);
        SnsMethodCalculate.markEndTimeMs("toJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return jSONObject;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        int iHashCode = Long.hashCode(this.f366552a);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return iHashCode;
    }

    public final JSONObject i() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("toStorageJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("snsId", this.f366552a);
        jSONObject.put("createTime", this.f366554c);
        jSONObject.put("aboveSnsId", this.f366559h);
        jSONObject.put("belowSnsId", this.f366560i);
        SnsMethodCalculate.markEndTimeMs("toStorageJson", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return jSONObject;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        String str = "[id=" + this.f366553b + ", topId=" + this.f366559h + ", belowId=" + this.f366560i + ", time=" + this.f366554c + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.adpull.SnsAdPositionStorage$AdRecord");
        return str;
    }
}
