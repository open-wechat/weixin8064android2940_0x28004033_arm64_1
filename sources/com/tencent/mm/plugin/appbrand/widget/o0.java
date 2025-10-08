package com.tencent.mm.plugin.appbrand.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class o0 {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f86515d;

    /* renamed from: e, reason: collision with root package name */
    public static final o0 f86516e;

    /* renamed from: f, reason: collision with root package name */
    public static final o0 f86517f;

    /* renamed from: g, reason: collision with root package name */
    public static final o0 f86518g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ o0[] f86519h;

    static {
        o0 o0Var = new o0("NONE", 0);
        f86515d = o0Var;
        o0 o0Var2 = new o0("NOT_FULL_SCREEN", 1);
        f86516e = o0Var2;
        o0 o0Var3 = new o0("FULL_SCREEN", 2);
        f86517f = o0Var3;
        o0 o0Var4 = new o0("DISMISS", 3);
        f86518g = o0Var4;
        o0[] o0VarArr = {o0Var, o0Var2, o0Var3, o0Var4};
        f86519h = o0VarArr;
        wh5.b.a(o0VarArr);
    }

    public o0(String str, int i16) {
    }

    public static o0 valueOf(String str) {
        return (o0) Enum.valueOf(o0.class, str);
    }

    public static o0[] values() {
        return (o0[]) f86519h.clone();
    }
}
