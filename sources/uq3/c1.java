package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c1 {

    /* renamed from: c, reason: collision with root package name */
    public static final b1 f374864c = new b1(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f374865a;

    /* renamed from: b, reason: collision with root package name */
    public final String f374866b;

    public c1(String str, String str2) {
        this.f374865a = str;
        this.f374866b = str2;
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getColor", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity");
        SnsMethodCalculate.markEndTimeMs("getColor", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity");
        return this.f374865a;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getColorDark", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity");
        SnsMethodCalculate.markEndTimeMs("getColorDark", "com.tencent.mm.plugin.sns.ad.adxml.ColorEntity");
        return this.f374866b;
    }
}
