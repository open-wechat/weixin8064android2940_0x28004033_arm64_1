package com.tencent.mm.plugin.appbrand.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class h4 {

    /* renamed from: d, reason: collision with root package name */
    public static final h4 f85214d;

    /* renamed from: e, reason: collision with root package name */
    public static final h4 f85215e;

    /* renamed from: f, reason: collision with root package name */
    public static final h4 f85216f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ h4[] f85217g;

    static {
        h4 h4Var = new h4("REQUEST_FAIL", 0);
        f85214d = h4Var;
        h4 h4Var2 = new h4("GRANTED", 1);
        f85215e = h4Var2;
        h4 h4Var3 = new h4("DENIED", 2);
        f85216f = h4Var3;
        h4[] h4VarArr = {h4Var, h4Var2, h4Var3};
        f85217g = h4VarArr;
        wh5.b.a(h4VarArr);
    }

    public h4(String str, int i16) {
    }

    public static h4 valueOf(String str) {
        return (h4) Enum.valueOf(h4.class, str);
    }

    public static h4[] values() {
        return (h4[]) f85217g.clone();
    }
}
