package com.tencent.mm.plugin.appbrand.report;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class j1 {

    /* renamed from: e, reason: collision with root package name */
    public static final j1 f82809e;

    /* renamed from: f, reason: collision with root package name */
    public static final j1 f82810f;

    /* renamed from: g, reason: collision with root package name */
    public static final j1 f82811g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j1[] f82812h;

    /* renamed from: d, reason: collision with root package name */
    public final int f82813d;

    static {
        j1 j1Var = new j1("EXPAND_CLICK_BTN", 0, 1);
        f82809e = j1Var;
        j1 j1Var2 = new j1("EXPAND_GESTURE", 1, 2);
        f82810f = j1Var2;
        j1 j1Var3 = new j1("EXPAND_CLICK_HALF_AREA", 2, 3);
        f82811g = j1Var3;
        j1[] j1VarArr = {j1Var, j1Var2, j1Var3};
        f82812h = j1VarArr;
        wh5.b.a(j1VarArr);
    }

    public j1(String str, int i16, int i17) {
        this.f82813d = i17;
    }

    public static j1 valueOf(String str) {
        return (j1) Enum.valueOf(j1.class, str);
    }

    public static j1[] values() {
        return (j1[]) f82812h.clone();
    }
}
