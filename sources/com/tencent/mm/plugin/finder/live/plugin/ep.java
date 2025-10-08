package com.tencent.mm.plugin.finder.live.plugin;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ep {

    /* renamed from: e, reason: collision with root package name */
    public static final ep f106555e;

    /* renamed from: f, reason: collision with root package name */
    public static final ep f106556f;

    /* renamed from: g, reason: collision with root package name */
    public static final ep f106557g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ ep[] f106558h;

    /* renamed from: d, reason: collision with root package name */
    public final int f106559d;

    static {
        ep epVar = new ep(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        f106555e = epVar;
        ep epVar2 = new ep("SUGGEST_BUBBLE", 1, 1);
        f106556f = epVar2;
        ep epVar3 = new ep("SUGGEST_BUBBLE_SEARCH_PANEL", 2, 2);
        f106557g = epVar3;
        ep[] epVarArr = {epVar, epVar2, epVar3};
        f106558h = epVarArr;
        wh5.b.a(epVarArr);
    }

    public ep(String str, int i16, int i17) {
        this.f106559d = i17;
    }

    public static ep valueOf(String str) {
        return (ep) Enum.valueOf(ep.class, str);
    }

    public static ep[] values() {
        return (ep[]) f106558h.clone();
    }
}
