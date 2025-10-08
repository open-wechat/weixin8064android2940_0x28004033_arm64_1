package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class a5 {

    /* renamed from: e, reason: collision with root package name */
    public static final a5 f99569e;

    /* renamed from: f, reason: collision with root package name */
    public static final a5 f99570f;

    /* renamed from: g, reason: collision with root package name */
    public static final a5 f99571g;

    /* renamed from: h, reason: collision with root package name */
    public static final a5 f99572h;

    /* renamed from: i, reason: collision with root package name */
    public static final a5 f99573i;

    /* renamed from: m, reason: collision with root package name */
    public static final a5 f99574m;

    /* renamed from: n, reason: collision with root package name */
    public static final a5 f99575n;

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ a5[] f99576o;

    /* renamed from: d, reason: collision with root package name */
    public final int f99577d;

    static {
        a5 a5Var = new a5("FAIL_OR_EMPTY", 0, 0);
        f99569e = a5Var;
        a5 a5Var2 = new a5("S_LEVEL", 1, 1);
        f99570f = a5Var2;
        a5 a5Var3 = new a5("X_STRATEGY", 2, 2);
        f99571g = a5Var3;
        a5 a5Var4 = new a5("EXPOSE", 3, 3);
        f99572h = a5Var4;
        a5 a5Var5 = new a5("EXEMPT", 4, 4);
        f99573i = a5Var5;
        a5 a5Var6 = new a5("BIZ_X_STRATEGY", 5, 5);
        f99574m = a5Var6;
        a5 a5Var7 = new a5("KARA_SORT", 6, 6);
        f99575n = a5Var7;
        a5[] a5VarArr = {a5Var, a5Var2, a5Var3, a5Var4, a5Var5, a5Var6, a5Var7};
        f99576o = a5VarArr;
        wh5.b.a(a5VarArr);
    }

    public a5(String str, int i16, int i17) {
        this.f99577d = i17;
    }

    public static a5 valueOf(String str) {
        return (a5) Enum.valueOf(a5.class, str);
    }

    public static a5[] values() {
        return (a5[]) f99576o.clone();
    }
}
