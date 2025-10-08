package pr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public int f330329a;

    /* renamed from: b, reason: collision with root package name */
    public int f330330b;

    /* renamed from: c, reason: collision with root package name */
    public int f330331c;

    /* renamed from: d, reason: collision with root package name */
    public int f330332d;

    public o0(int i16, int i17, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        i16 = (i26 & 1) != 0 ? 0 : i16;
        i17 = (i26 & 2) != 0 ? 0 : i17;
        i18 = (i26 & 4) != 0 ? 0 : i18;
        i19 = (i26 & 8) != 0 ? 0 : i19;
        this.f330329a = i16;
        this.f330330b = i17;
        this.f330331c = i18;
        this.f330332d = i19;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
            return true;
        }
        if (!(obj instanceof o0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
            return false;
        }
        o0 o0Var = (o0) obj;
        if (this.f330329a != o0Var.f330329a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
            return false;
        }
        if (this.f330330b != o0Var.f330330b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
            return false;
        }
        if (this.f330331c != o0Var.f330331c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
            return false;
        }
        int i16 = this.f330332d;
        int i17 = o0Var.f330332d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
        int iHashCode = (((((Integer.hashCode(this.f330329a) * 31) + Integer.hashCode(this.f330330b)) * 31) + Integer.hashCode(this.f330331c)) * 31) + Integer.hashCode(this.f330332d);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
        String str = "VideoInfo(videoDuration=" + this.f330329a + ", playTimeInterval=" + this.f330330b + ", playCount=" + this.f330331c + ", playCompletedCount=" + this.f330332d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenPageStatistic$VideoInfo");
        return str;
    }
}
