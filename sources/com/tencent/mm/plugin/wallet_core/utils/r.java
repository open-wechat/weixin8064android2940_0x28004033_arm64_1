package com.tencent.mm.plugin.wallet_core.utils;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class r {

    /* renamed from: e, reason: collision with root package name */
    public static final r f170937e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f170938f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f170939g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r[] f170940h;

    /* renamed from: d, reason: collision with root package name */
    public final int f170941d;

    static {
        r rVar = new r(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        r rVar2 = new r("TRANSFER", 1, 1);
        f170937e = rVar2;
        r rVar3 = new r("C2C", 2, 2);
        f170938f = rVar3;
        r rVar4 = new r("C2C_THIRD", 3, 3);
        f170939g = rVar4;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4};
        f170940h = rVarArr;
        wh5.b.a(rVarArr);
    }

    public r(String str, int i16, int i17) {
        this.f170941d = i17;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f170940h.clone();
    }
}
