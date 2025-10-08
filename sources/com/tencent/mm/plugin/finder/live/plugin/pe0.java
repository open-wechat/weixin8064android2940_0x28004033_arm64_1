package com.tencent.mm.plugin.finder.live.plugin;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class pe0 {

    /* renamed from: e, reason: collision with root package name */
    public static final oe0 f107835e;

    /* renamed from: f, reason: collision with root package name */
    public static final pe0 f107836f;

    /* renamed from: g, reason: collision with root package name */
    public static final pe0 f107837g;

    /* renamed from: h, reason: collision with root package name */
    public static final pe0 f107838h;

    /* renamed from: i, reason: collision with root package name */
    public static final pe0 f107839i;

    /* renamed from: m, reason: collision with root package name */
    public static final pe0 f107840m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ pe0[] f107841n;

    /* renamed from: d, reason: collision with root package name */
    public final int f107842d;

    static {
        pe0 pe0Var = new pe0(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        f107836f = pe0Var;
        pe0 pe0Var2 = new pe0("GIFT_PANEL", 1, 1);
        f107837g = pe0Var2;
        pe0 pe0Var3 = new pe0("TEAM_UP_FANS", 2, 2);
        f107838h = pe0Var3;
        pe0 pe0Var4 = new pe0("LIVE_HEADER_BTN", 3, 3);
        f107839i = pe0Var4;
        pe0 pe0Var5 = new pe0("TEAM_UP_FANS_SPECIAL_GIFT", 4, 4);
        f107840m = pe0Var5;
        pe0[] pe0VarArr = {pe0Var, pe0Var2, pe0Var3, pe0Var4, pe0Var5};
        f107841n = pe0VarArr;
        wh5.b.a(pe0VarArr);
        f107835e = new oe0(null);
    }

    public pe0(String str, int i16, int i17) {
        this.f107842d = i17;
    }

    public static pe0 valueOf(String str) {
        return (pe0) Enum.valueOf(pe0.class, str);
    }

    public static pe0[] values() {
        return (pe0[]) f107841n.clone();
    }
}
