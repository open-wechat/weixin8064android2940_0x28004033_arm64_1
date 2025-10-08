package ct3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f205889a;

    /* renamed from: b, reason: collision with root package name */
    public int f205890b;

    /* renamed from: c, reason: collision with root package name */
    public int f205891c;

    /* renamed from: d, reason: collision with root package name */
    public int f205892d;

    /* renamed from: e, reason: collision with root package name */
    public int f205893e;

    /* renamed from: f, reason: collision with root package name */
    public int f205894f;

    /* renamed from: g, reason: collision with root package name */
    public int f205895g;

    /* renamed from: h, reason: collision with root package name */
    public final int f205896h;

    public a(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, kotlin.jvm.internal.i iVar) {
        i16 = (i36 & 1) != 0 ? 0 : i16;
        i17 = (i36 & 2) != 0 ? 0 : i17;
        i18 = (i36 & 4) != 0 ? 0 : i18;
        i19 = (i36 & 8) != 0 ? 0 : i19;
        i26 = (i36 & 16) != 0 ? 0 : i26;
        i27 = (i36 & 32) != 0 ? 0 : i27;
        i28 = (i36 & 64) != 0 ? 0 : i28;
        i29 = (i36 & 128) != 0 ? is4.a.b(a3.f181960a, 12) : i29;
        this.f205889a = i16;
        this.f205890b = i17;
        this.f205891c = i18;
        this.f205892d = i19;
        this.f205893e = i26;
        this.f205894f = i27;
        this.f205895g = i28;
        this.f205896h = i29;
    }

    public final int a(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i16 = !z16 ? this.f205895g : this.f205890b - this.f205893e;
        SnsMethodCalculate.markEndTimeMs("getContentViewHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return i16;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getHalfScreenHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        SnsMethodCalculate.markEndTimeMs("getHalfScreenHeaderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return this.f205896h;
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i16 = this.f205895g;
        SnsMethodCalculate.markEndTimeMs("getInitVisibleHalfScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return i16;
    }

    public final int d() {
        SnsMethodCalculate.markStartTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i16 = this.f205890b;
        SnsMethodCalculate.markEndTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return i16;
    }

    public final int e() {
        SnsMethodCalculate.markStartTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i16 = this.f205889a;
        SnsMethodCalculate.markEndTimeMs("getScreenWidth", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return i16;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return true;
        }
        if (!(obj instanceof a)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        a aVar = (a) obj;
        if (this.f205889a != aVar.f205889a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205890b != aVar.f205890b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205891c != aVar.f205891c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205892d != aVar.f205892d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205893e != aVar.f205893e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205894f != aVar.f205894f) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        if (this.f205895g != aVar.f205895g) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
            return false;
        }
        int i16 = this.f205896h;
        int i17 = aVar.f205896h;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return i16 == i17;
    }

    public final int f() {
        SnsMethodCalculate.markStartTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i16 = (this.f205894f - this.f205896h) - this.f205893e;
        SnsMethodCalculate.markEndTimeMs("getSpaceHolderHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return i16;
    }

    public final int g() {
        SnsMethodCalculate.markStartTimeMs("getTopContainerHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int i16 = this.f205894f;
        SnsMethodCalculate.markEndTimeMs("getTopContainerHeight", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return i16;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        int iHashCode = (((((((((((((Integer.hashCode(this.f205889a) * 31) + Integer.hashCode(this.f205890b)) * 31) + Integer.hashCode(this.f205891c)) * 31) + Integer.hashCode(this.f205892d)) * 31) + Integer.hashCode(this.f205893e)) * 31) + Integer.hashCode(this.f205894f)) * 31) + Integer.hashCode(this.f205895g)) * 31) + Integer.hashCode(this.f205896h);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        String str = "ContentSizeAttr(screenWidth=" + this.f205889a + ", screenHeight=" + this.f205890b + ", statusBarHeight=" + this.f205891c + ", actionBarHeight=" + this.f205892d + ", statusBarAndActionBarHeight=" + this.f205893e + ", topContainerHeight=" + this.f205894f + ", initVisibleHalfScreenHeight=" + this.f205895g + ", halfScreenHeaderHeight=" + this.f205896h + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.activity.AdHalfScreenPageUI$ContentSizeAttr");
        return str;
    }
}
