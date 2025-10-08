package et3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public int f223929a;

    /* renamed from: b, reason: collision with root package name */
    public int f223930b;

    /* renamed from: c, reason: collision with root package name */
    public int f223931c;

    /* renamed from: d, reason: collision with root package name */
    public int f223932d;

    /* renamed from: e, reason: collision with root package name */
    public int f223933e;

    /* renamed from: f, reason: collision with root package name */
    public final int f223934f;

    /* renamed from: g, reason: collision with root package name */
    public int f223935g;

    /* renamed from: h, reason: collision with root package name */
    public final int f223936h;

    /* renamed from: i, reason: collision with root package name */
    public final int f223937i;

    public m(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, int i36, int i37, kotlin.jvm.internal.i iVar) {
        i16 = (i37 & 1) != 0 ? 0 : i16;
        i17 = (i37 & 2) != 0 ? 0 : i17;
        i18 = (i37 & 4) != 0 ? 0 : i18;
        i19 = (i37 & 8) != 0 ? 0 : i19;
        i26 = (i37 & 16) != 0 ? 0 : i26;
        i27 = (i37 & 32) != 0 ? 0 : i27;
        i28 = (i37 & 64) != 0 ? 0 : i28;
        i29 = (i37 & 128) != 0 ? is4.a.b(a3.f181960a, 12) : i29;
        i36 = (i37 & 256) != 0 ? is4.a.b(a3.f181960a, 28) : i36;
        this.f223929a = i16;
        this.f223930b = i17;
        this.f223931c = i18;
        this.f223932d = i19;
        this.f223933e = i26;
        this.f223934f = i27;
        this.f223935g = i28;
        this.f223936h = i29;
        this.f223937i = i36;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return true;
        }
        if (!(obj instanceof m)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        m mVar = (m) obj;
        if (this.f223929a != mVar.f223929a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        if (this.f223930b != mVar.f223930b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        if (this.f223931c != mVar.f223931c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        if (this.f223932d != mVar.f223932d) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        if (this.f223933e != mVar.f223933e) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        if (this.f223934f != mVar.f223934f) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        if (this.f223935g != mVar.f223935g) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        if (this.f223936h != mVar.f223936h) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
            return false;
        }
        int i16 = this.f223937i;
        int i17 = mVar.f223937i;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        int iHashCode = (((((((((((((((Integer.hashCode(this.f223929a) * 31) + Integer.hashCode(this.f223930b)) * 31) + Integer.hashCode(this.f223931c)) * 31) + Integer.hashCode(this.f223932d)) * 31) + Integer.hashCode(this.f223933e)) * 31) + Integer.hashCode(this.f223934f)) * 31) + Integer.hashCode(this.f223935g)) * 31) + Integer.hashCode(this.f223936h)) * 31) + Integer.hashCode(this.f223937i);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        String str = "ContentSizeAttr(screenWidth=" + this.f223929a + ", screenHeight=" + this.f223930b + ", statusBarHeight=" + this.f223931c + ", actionBarHeight=" + this.f223932d + ", statusBarAndActionBarHeight=" + this.f223933e + ", topContainerHeight=" + this.f223934f + ", initVisibleHalfScreenHeight=" + this.f223935g + ", halfScreenHeaderHeight=" + this.f223936h + ", halfScreenDragHeaderHeight=" + this.f223937i + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdPageUIDataUIC$ContentSizeAttr");
        return str;
    }
}
