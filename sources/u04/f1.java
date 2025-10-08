package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f368825a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f368826b;

    public f1(boolean z16, boolean z17) {
        this.f368825a = z16;
        this.f368826b = z17;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
            return true;
        }
        if (!(obj instanceof f1)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
            return false;
        }
        f1 f1Var = (f1) obj;
        if (this.f368825a != f1Var.f368825a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
            return false;
        }
        boolean z16 = this.f368826b;
        boolean z17 = f1Var.f368826b;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        return z16 == z17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        int iHashCode = (Boolean.hashCode(this.f368825a) * 31) + Boolean.hashCode(this.f368826b);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        String str = "SnsLivePhotoCheckWorkJobResult(isNeedToCancelPublish=" + this.f368825a + ", isBlockPublishToShowLoading=" + this.f368826b + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.SnsLivePhotoCheckWorkJobResult");
        return str;
    }
}
