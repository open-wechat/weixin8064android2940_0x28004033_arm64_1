package com.tencent.mm.plugin.appbrand.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class d4 {

    /* renamed from: d, reason: collision with root package name */
    public static final d4 f85170d;

    /* renamed from: e, reason: collision with root package name */
    public static final d4 f85171e;

    /* renamed from: f, reason: collision with root package name */
    public static final d4 f85172f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ d4[] f85173g;

    static {
        d4 d4Var = new d4("UNSPECIFIED", 0);
        f85170d = d4Var;
        d4 d4Var2 = new d4("PORTRAIT", 1);
        f85171e = d4Var2;
        d4 d4Var3 = new d4("LANDSCAPE", 2);
        f85172f = d4Var3;
        d4[] d4VarArr = {d4Var, d4Var2, d4Var3};
        f85173g = d4VarArr;
        wh5.b.a(d4VarArr);
    }

    public d4(String str, int i16) {
    }

    public static d4 valueOf(String str) {
        return (d4) Enum.valueOf(d4.class, str);
    }

    public static d4[] values() {
        return (d4[]) f85173g.clone();
    }
}
