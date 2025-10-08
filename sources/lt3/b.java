package lt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f300434a;

    /* renamed from: b, reason: collision with root package name */
    public final String f300435b;

    /* renamed from: c, reason: collision with root package name */
    public final String f300436c;

    /* renamed from: d, reason: collision with root package name */
    public final int f300437d;

    /* renamed from: e, reason: collision with root package name */
    public final int f300438e;

    /* renamed from: f, reason: collision with root package name */
    public final int f300439f;

    /* renamed from: g, reason: collision with root package name */
    public final JSONObject f300440g;

    /* renamed from: h, reason: collision with root package name */
    public final String f300441h;

    public b(String frameSetName, String id6, String linkId, int i16, int i17, int i18, JSONObject components, String compDsl) {
        o.g(frameSetName, "frameSetName");
        o.g(id6, "id");
        o.g(linkId, "linkId");
        o.g(components, "components");
        o.g(compDsl, "compDsl");
        this.f300434a = frameSetName;
        this.f300435b = id6;
        this.f300436c = linkId;
        this.f300437d = i16;
        this.f300438e = i17;
        this.f300439f = i18;
        this.f300440g = components;
        this.f300441h = compDsl;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getId", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        SnsMethodCalculate.markEndTimeMs("getId", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        return this.f300435b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        b bVar = (b) obj;
        if (!o.b(this.f300434a, bVar.f300434a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        if (!o.b(this.f300435b, bVar.f300435b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        if (!o.b(this.f300436c, bVar.f300436c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        if (this.f300437d != bVar.f300437d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        if (this.f300438e != bVar.f300438e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        if (this.f300439f != bVar.f300439f) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        if (!o.b(this.f300440g, bVar.f300440g)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
            return false;
        }
        boolean zB = o.b(this.f300441h, bVar.f300441h);
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        return zB;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        int iHashCode = (((((((((((((this.f300434a.hashCode() * 31) + this.f300435b.hashCode()) * 31) + this.f300436c.hashCode()) * 31) + Integer.hashCode(this.f300437d)) * 31) + Integer.hashCode(this.f300438e)) * 31) + Integer.hashCode(this.f300439f)) * 31) + this.f300440g.hashCode()) * 31) + this.f300441h.hashCode();
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        String str = "MBNodeInfo(frameSetName=" + this.f300434a + ", id=" + this.f300435b + ", linkId=" + this.f300436c + ", width=" + this.f300437d + ", height=" + this.f300438e + ", fullScreen=" + this.f300439f + ", components=" + this.f300440g + ", compDsl=" + this.f300441h + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.magicbrush.landing.MBNodeInfo");
        return str;
    }
}
