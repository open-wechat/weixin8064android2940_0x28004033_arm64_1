package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final String f339594a;

    /* renamed from: b, reason: collision with root package name */
    public final String f339595b;

    /* renamed from: c, reason: collision with root package name */
    public final long f339596c;

    public y(String dynamicCanvas, String onetimeCanvas, long j16) {
        kotlin.jvm.internal.o.g(dynamicCanvas, "dynamicCanvas");
        kotlin.jvm.internal.o.g(onetimeCanvas, "onetimeCanvas");
        this.f339594a = dynamicCanvas;
        this.f339595b = onetimeCanvas;
        this.f339596c = j16;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        SnsMethodCalculate.markEndTimeMs("getDynamicCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        return this.f339594a;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getOnetimeCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        SnsMethodCalculate.markEndTimeMs("getOnetimeCanvas", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        return this.f339595b;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
            return true;
        }
        if (!(obj instanceof y)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
            return false;
        }
        y yVar = (y) obj;
        if (!kotlin.jvm.internal.o.b(this.f339594a, yVar.f339594a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f339595b, yVar.f339595b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
            return false;
        }
        long j16 = this.f339596c;
        long j17 = yVar.f339596c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        return j16 == j17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        int iHashCode = (((this.f339594a.hashCode() * 31) + this.f339595b.hashCode()) * 31) + Long.hashCode(this.f339596c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        String str = "PageElement(dynamicCanvas=" + this.f339594a + ", onetimeCanvas=" + this.f339595b + ", localCacheTime=" + this.f339596c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.PageElement");
        return str;
    }
}
