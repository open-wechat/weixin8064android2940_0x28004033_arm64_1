package com.tencent.mm.plugin.finder.extension.reddot;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d5 {

    /* renamed from: e, reason: collision with root package name */
    public static final d5 f99650e;

    /* renamed from: f, reason: collision with root package name */
    public static final d5 f99651f;

    /* renamed from: g, reason: collision with root package name */
    public static final d5 f99652g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ d5[] f99653h;

    /* renamed from: d, reason: collision with root package name */
    public final int f99654d;

    static {
        d5 d5Var = new d5(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0, 0);
        f99650e = d5Var;
        d5 d5Var2 = new d5("X_STRATEGY_CUSTOMER", 1, 1);
        f99651f = d5Var2;
        d5 d5Var3 = new d5("X_STRATEGY_SERVER", 2, 2);
        f99652g = d5Var3;
        d5[] d5VarArr = {d5Var, d5Var2, d5Var3};
        f99653h = d5VarArr;
        wh5.b.a(d5VarArr);
    }

    public d5(String str, int i16, int i17) {
        this.f99654d = i17;
    }

    public static d5 valueOf(String str) {
        return (d5) Enum.valueOf(d5.class, str);
    }

    public static d5[] values() {
        return (d5[]) f99653h.clone();
    }
}
