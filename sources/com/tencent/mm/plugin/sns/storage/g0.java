package com.tencent.mm.plugin.sns.storage;

/* loaded from: classes4.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public int f156261a;

    /* renamed from: b, reason: collision with root package name */
    public int f156262b;

    /* renamed from: c, reason: collision with root package name */
    public String f156263c;

    /* renamed from: d, reason: collision with root package name */
    public String f156264d;

    /* renamed from: e, reason: collision with root package name */
    public String f156265e;

    public g0(int i16, int i17, String adChainTextColor, String adChainTextColorDark, String adChainReportDataStr, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        adChainTextColor = (i18 & 4) != 0 ? "" : adChainTextColor;
        adChainTextColorDark = (i18 & 8) != 0 ? "" : adChainTextColorDark;
        adChainReportDataStr = (i18 & 16) != 0 ? "" : adChainReportDataStr;
        kotlin.jvm.internal.o.g(adChainTextColor, "adChainTextColor");
        kotlin.jvm.internal.o.g(adChainTextColorDark, "adChainTextColorDark");
        kotlin.jvm.internal.o.g(adChainReportDataStr, "adChainReportDataStr");
        this.f156261a = i16;
        this.f156262b = i17;
        this.f156263c = adChainTextColor;
        this.f156264d = adChainTextColorDark;
        this.f156265e = adChainReportDataStr;
    }
}
