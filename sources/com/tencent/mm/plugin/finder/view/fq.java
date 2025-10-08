package com.tencent.mm.plugin.finder.view;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class fq {

    /* renamed from: d, reason: collision with root package name */
    public static final fq f124215d;

    /* renamed from: e, reason: collision with root package name */
    public static final fq f124216e;

    /* renamed from: f, reason: collision with root package name */
    public static final fq f124217f;

    /* renamed from: g, reason: collision with root package name */
    public static final fq f124218g;

    /* renamed from: h, reason: collision with root package name */
    public static final fq f124219h;

    /* renamed from: i, reason: collision with root package name */
    public static final fq f124220i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ fq[] f124221m;

    static {
        fq fqVar = new fq(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f124215d = fqVar;
        fq fqVar2 = new fq("IMAGE", 1);
        f124216e = fqVar2;
        fq fqVar3 = new fq("VIDEO", 2);
        f124217f = fqVar3;
        fq fqVar4 = new fq("LIVE", 3);
        f124218g = fqVar4;
        fq fqVar5 = new fq("LIVEROOM", 4);
        f124219h = fqVar5;
        fq fqVar6 = new fq("LIVE_CARD", 5);
        f124220i = fqVar6;
        fq[] fqVarArr = {fqVar, fqVar2, fqVar3, fqVar4, fqVar5, fqVar6};
        f124221m = fqVarArr;
        wh5.b.a(fqVarArr);
    }

    public fq(String str, int i16) {
    }

    public static fq valueOf(String str) {
        return (fq) Enum.valueOf(fq.class, str);
    }

    public static fq[] values() {
        return (fq[]) f124221m.clone();
    }
}
