package com.tencent.mm.plugin.finder.convert;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class ch {

    /* renamed from: e, reason: collision with root package name */
    public static final ch f97521e;

    /* renamed from: f, reason: collision with root package name */
    public static final ch f97522f;

    /* renamed from: g, reason: collision with root package name */
    public static final ch f97523g;

    /* renamed from: h, reason: collision with root package name */
    public static final ch f97524h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ ch[] f97525i;

    /* renamed from: d, reason: collision with root package name */
    public final int f97526d;

    static {
        ch chVar = new ch(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        f97521e = chVar;
        ch chVar2 = new ch("NODATA", 1, 1);
        f97522f = chVar2;
        ch chVar3 = new ch("CARD_ENTER", 2, 2);
        f97523g = chVar3;
        ch chVar4 = new ch("MEDIA_EMPTY", 3, 3);
        f97524h = chVar4;
        ch[] chVarArr = {chVar, chVar2, chVar3, chVar4};
        f97525i = chVarArr;
        wh5.b.a(chVarArr);
    }

    public ch(String str, int i16, int i17) {
        this.f97526d = i17;
    }

    public static ch valueOf(String str) {
        return (ch) Enum.valueOf(ch.class, str);
    }

    public static ch[] values() {
        return (ch[]) f97525i.clone();
    }
}
