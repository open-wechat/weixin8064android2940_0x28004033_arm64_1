package rr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import mx3.k1;

/* loaded from: classes4.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public String f348836a;

    /* renamed from: b, reason: collision with root package name */
    public String f348837b;

    /* renamed from: c, reason: collision with root package name */
    public long f348838c;

    /* renamed from: d, reason: collision with root package name */
    public int f348839d;

    /* renamed from: e, reason: collision with root package name */
    public int f348840e;

    @k1(flag = 4, resType = 2)
    public String imageUrl;

    public s() {
        this.f348839d = -1;
        this.f348840e = -1;
    }

    public final s a(s original) {
        SnsMethodCalculate.markStartTimeMs("deepCopy", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        kotlin.jvm.internal.o.g(original, "original");
        s sVar = new s(original.imageUrl, original.f348836a, original.f348837b, original.f348838c, original.f348839d, original.f348840e);
        SnsMethodCalculate.markEndTimeMs("deepCopy", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return sVar;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        String str = this.f348837b;
        SnsMethodCalculate.markEndTimeMs("getCardId", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return str;
    }

    public final long c() {
        SnsMethodCalculate.markStartTimeMs("getPickedTime", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        long j16 = this.f348838c;
        SnsMethodCalculate.markEndTimeMs("getPickedTime", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return j16;
    }

    public final int d() {
        SnsMethodCalculate.markStartTimeMs("getShowIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        int i16 = this.f348840e;
        SnsMethodCalculate.markEndTimeMs("getShowIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return i16;
    }

    public final String e() {
        SnsMethodCalculate.markStartTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        String str = this.f348836a;
        SnsMethodCalculate.markEndTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return str;
    }

    public final int f() {
        SnsMethodCalculate.markStartTimeMs("getXmlIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        int i16 = this.f348839d;
        SnsMethodCalculate.markEndTimeMs("getXmlIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return i16;
    }

    public final boolean g() {
        SnsMethodCalculate.markStartTimeMs("isPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        boolean z16 = this.f348838c > 0;
        SnsMethodCalculate.markEndTimeMs("isPicked", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return z16;
    }

    public final void h(long j16) {
        SnsMethodCalculate.markStartTimeMs("setPickedTime", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        this.f348838c = j16;
        SnsMethodCalculate.markEndTimeMs("setPickedTime", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
    }

    public final void i(int i16) {
        SnsMethodCalculate.markStartTimeMs("setShowIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        this.f348840e = i16;
        SnsMethodCalculate.markEndTimeMs("setShowIndex", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        String str = "[title=" + this.f348836a + ", cardId=" + this.f348837b + ", pickedTime=" + this.f348838c + ", xmlIndex=" + this.f348839d + ", showIndex=" + this.f348840e + ']';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardInfo$CardItem");
        return str;
    }

    public s(String str, String str2, String str3, long j16, int i16, int i17) {
        this.imageUrl = str;
        this.f348836a = str2;
        this.f348837b = str3;
        this.f348838c = j16;
        this.f348839d = i16;
        this.f348840e = i17;
    }
}
