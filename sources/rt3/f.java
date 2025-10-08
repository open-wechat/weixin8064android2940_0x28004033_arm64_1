package rt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f349555a;

    /* renamed from: b, reason: collision with root package name */
    public final int f349556b;

    /* renamed from: c, reason: collision with root package name */
    public final String f349557c;

    /* renamed from: d, reason: collision with root package name */
    public final String f349558d;

    public f(int i16, int i17, String str, String str2) {
        this.f349555a = i16;
        this.f349556b = i17;
        this.f349557c = str;
        this.f349558d = str2;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getLogInfo", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
        SnsMethodCalculate.markEndTimeMs("getLogInfo", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
        return this.f349558d;
    }

    public final boolean b(int i16) {
        SnsMethodCalculate.markStartTimeMs("hasFlag", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
        boolean z16 = (i16 & this.f349556b) != 0;
        SnsMethodCalculate.markEndTimeMs("hasFlag", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
        return z16;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
        String str = "resType=" + this.f349555a + ", flag=" + this.f349556b + ", extra=" + this.f349557c + ", logInfo=" + this.f349558d;
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.preload.detector.PreloadItem");
        return str;
    }
}
