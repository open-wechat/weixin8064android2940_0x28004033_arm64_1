package qs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f339573a;

    /* renamed from: b, reason: collision with root package name */
    public final int f339574b;

    /* renamed from: c, reason: collision with root package name */
    public final String f339575c;

    /* renamed from: d, reason: collision with root package name */
    public final long f339576d;

    public n(String url, int i16, String str, long j16) {
        kotlin.jvm.internal.o.g(url, "url");
        this.f339573a = url;
        this.f339574b = i16;
        this.f339575c = str;
        this.f339576d = j16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
            return true;
        }
        if (!(obj instanceof n)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
            return false;
        }
        n nVar = (n) obj;
        if (!kotlin.jvm.internal.o.b(this.f339573a, nVar.f339573a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
            return false;
        }
        if (this.f339574b != nVar.f339574b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f339575c, nVar.f339575c)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
            return false;
        }
        long j16 = this.f339576d;
        long j17 = nVar.f339576d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
        return j16 == j17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
        int iHashCode = ((this.f339573a.hashCode() * 31) + Integer.hashCode(this.f339574b)) * 31;
        String str = this.f339575c;
        int iHashCode2 = ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.f339576d);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
        String str = "PreloadResNode(url=" + this.f339573a + ", type=" + this.f339574b + ", md5=" + this.f339575c + ", size=" + this.f339576d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageResPreloader$PreloadResNode");
        return str;
    }
}
