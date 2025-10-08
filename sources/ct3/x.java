package ct3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public int f205939a;

    /* renamed from: b, reason: collision with root package name */
    public int f205940b;

    /* renamed from: c, reason: collision with root package name */
    public int f205941c;

    /* renamed from: d, reason: collision with root package name */
    public int f205942d;

    /* renamed from: e, reason: collision with root package name */
    public int f205943e;

    /* renamed from: f, reason: collision with root package name */
    public int f205944f;

    public x(int i16, int i17, int i18, int i19, int i26, int i27, int i28, kotlin.jvm.internal.i iVar) {
        i16 = (i28 & 1) != 0 ? 0 : i16;
        i17 = (i28 & 2) != 0 ? 0 : i17;
        i18 = (i28 & 4) != 0 ? 0 : i18;
        i19 = (i28 & 8) != 0 ? 0 : i19;
        i26 = (i28 & 16) != 0 ? 0 : i26;
        i27 = (i28 & 32) != 0 ? 0 : i27;
        this.f205939a = i16;
        this.f205940b = i17;
        this.f205941c = i18;
        this.f205942d = i19;
        this.f205943e = i26;
        this.f205944f = i27;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        if (this.f205944f == 1) {
            int i16 = (this.f205940b - this.f205943e) - this.f205942d;
            SnsMethodCalculate.markEndTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return i16;
        }
        int i17 = ((this.f205940b - this.f205941c) - this.f205943e) - this.f205942d;
        SnsMethodCalculate.markEndTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        return i17;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return true;
        }
        if (!(obj instanceof x)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return false;
        }
        x xVar = (x) obj;
        if (this.f205939a != xVar.f205939a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205940b != xVar.f205940b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205941c != xVar.f205941c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205942d != xVar.f205942d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205943e != xVar.f205943e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
            return false;
        }
        int i16 = this.f205944f;
        int i17 = xVar.f205944f;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        int iHashCode = (((((((((Integer.hashCode(this.f205939a) * 31) + Integer.hashCode(this.f205940b)) * 31) + Integer.hashCode(this.f205941c)) * 31) + Integer.hashCode(this.f205942d)) * 31) + Integer.hashCode(this.f205943e)) * 31) + Integer.hashCode(this.f205944f);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        String str = "ContentSizeAttr(screenWidth=" + this.f205939a + ", screenHeight=" + this.f205940b + ", statusBarHeight=" + this.f205941c + ", navigationBarHeight=" + this.f205942d + ", visibleContentHeight=" + this.f205943e + ", presentationStyle=" + this.f205944f + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.HalfScreenVangoghPageUI$ContentSizeAttr");
        return str;
    }
}
