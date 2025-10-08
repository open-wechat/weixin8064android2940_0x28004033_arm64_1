package wu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f417472a;

    /* renamed from: b, reason: collision with root package name */
    public final int f417473b;

    /* renamed from: c, reason: collision with root package name */
    public final int f417474c;

    /* renamed from: d, reason: collision with root package name */
    public final int f417475d;

    public s(int i16, int i17, int i18, int i19) {
        this.f417472a = i16;
        this.f417473b = i17;
        this.f417474c = i18;
        this.f417475d = i19;
    }

    public final int a() {
        SnsMethodCalculate.markStartTimeMs("getItemCardWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        SnsMethodCalculate.markEndTimeMs("getItemCardWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        return this.f417474c;
    }

    public final int b() {
        SnsMethodCalculate.markStartTimeMs("getSplashCardWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        SnsMethodCalculate.markEndTimeMs("getSplashCardWidth", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        return this.f417472a;
    }

    public boolean equals(Object obj) {
        SnsMethodCalculate.markStartTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        if (this == obj) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            return true;
        }
        if (!(obj instanceof s)) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            return false;
        }
        s sVar = (s) obj;
        if (this.f417472a != sVar.f417472a) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            return false;
        }
        if (this.f417473b != sVar.f417473b) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            return false;
        }
        if (this.f417474c != sVar.f417474c) {
            SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
            return false;
        }
        int i16 = this.f417475d;
        int i17 = sVar.f417475d;
        SnsMethodCalculate.markEndTimeMs("equals", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        return i16 == i17;
    }

    public int hashCode() {
        SnsMethodCalculate.markStartTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        int iHashCode = (((((Integer.hashCode(this.f417472a) * 31) + Integer.hashCode(this.f417473b)) * 31) + Integer.hashCode(this.f417474c)) * 31) + Integer.hashCode(this.f417475d);
        SnsMethodCalculate.markEndTimeMs("hashCode", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        return iHashCode;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        String str = "ItemSize(splashCardWidth=" + this.f417472a + ", splashCardHeight=" + this.f417473b + ", itemCardWidth=" + this.f417474c + ", itemCardHeight=" + this.f417475d + ')';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookLogic$ItemSize");
        return str;
    }
}
