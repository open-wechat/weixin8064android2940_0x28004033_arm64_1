package ct3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public int f205898a;

    /* renamed from: b, reason: collision with root package name */
    public int f205899b;

    /* renamed from: c, reason: collision with root package name */
    public int f205900c;

    /* renamed from: d, reason: collision with root package name */
    public int f205901d;

    public b(int i16, int i17, int i18, int i19, int i26, kotlin.jvm.internal.i iVar) {
        i16 = (i26 & 1) != 0 ? 0 : i16;
        i17 = (i26 & 2) != 0 ? 0 : i17;
        i18 = (i26 & 4) != 0 ? 0 : i18;
        i19 = (i26 & 8) != 0 ? 0 : i19;
        this.f205898a = i16;
        this.f205899b = i17;
        this.f205900c = i18;
        this.f205901d = i19;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getMaterialHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        int i16 = this.f205899b;
        SnsMethodCalculate.markEndTimeMs("getMaterialHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        return i16;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getMaterialLeft", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        int i16 = this.f205900c;
        SnsMethodCalculate.markEndTimeMs("getMaterialLeft", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        return i16;
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getMaterialTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        int i16 = this.f205901d;
        SnsMethodCalculate.markEndTimeMs("getMaterialTop", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        return i16;
    }

    public final int d() {
        SnsMethodCalculate.markStartTimeMs("getMaterialWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        int i16 = this.f205898a;
        SnsMethodCalculate.markEndTimeMs("getMaterialWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        return i16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            return true;
        }
        if (!(obj instanceof b)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            return false;
        }
        b bVar = (b) obj;
        if (this.f205898a != bVar.f205898a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            return false;
        }
        if (this.f205899b != bVar.f205899b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            return false;
        }
        if (this.f205900c != bVar.f205900c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
            return false;
        }
        int i16 = this.f205901d;
        int i17 = bVar.f205901d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        int iHashCode = (((((Integer.hashCode(this.f205898a) * 31) + Integer.hashCode(this.f205899b)) * 31) + Integer.hashCode(this.f205900c)) * 31) + Integer.hashCode(this.f205901d);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        String str = "MaterialSizeData(materialWidth=" + this.f205898a + ", materialHeight=" + this.f205899b + ", materialLeft=" + this.f205900c + ", materialTop=" + this.f205901d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$MaterialSizeData");
        return str;
    }
}
