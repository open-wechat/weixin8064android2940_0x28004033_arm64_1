package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f284488a;

    /* renamed from: b, reason: collision with root package name */
    public final String f284489b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f284490c;

    public a0(String photoPath, String str, boolean z16) {
        kotlin.jvm.internal.o.g(photoPath, "photoPath");
        this.f284488a = photoPath;
        this.f284489b = str;
        this.f284490c = z16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
            return true;
        }
        if (!(obj instanceof a0)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
            return false;
        }
        a0 a0Var = (a0) obj;
        if (!kotlin.jvm.internal.o.b(this.f284488a, a0Var.f284488a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
            return false;
        }
        if (!kotlin.jvm.internal.o.b(this.f284489b, a0Var.f284489b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
            return false;
        }
        boolean z16 = this.f284490c;
        boolean z17 = a0Var.f284490c;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
        return z16 == z17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
        int iHashCode = this.f284488a.hashCode() * 31;
        String str = this.f284489b;
        int iHashCode2 = ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.f284490c);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
        return iHashCode2;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
        String str = "Photo(photoPath=" + this.f284488a + ", videoPath=" + this.f284489b + ", isLivePhoto=" + this.f284490c + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.snstimeline.TimelineSessionPostInfo$Photo");
        return str;
    }
}
