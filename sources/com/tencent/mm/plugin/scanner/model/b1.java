package com.tencent.mm.plugin.scanner.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class b1 {

    /* renamed from: d, reason: collision with root package name */
    public static final b1 f149490d;

    /* renamed from: e, reason: collision with root package name */
    public static final b1 f149491e;

    /* renamed from: f, reason: collision with root package name */
    public static final b1 f149492f;

    /* renamed from: g, reason: collision with root package name */
    public static final b1 f149493g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ b1[] f149494h;

    static {
        b1 b1Var = new b1("None", 0);
        f149490d = b1Var;
        b1 b1Var2 = new b1("SuccessWithLocal", 1);
        f149491e = b1Var2;
        b1 b1Var3 = new b1("SuccessWithRemote", 2);
        f149492f = b1Var3;
        b1 b1Var4 = new b1("Fail", 3);
        f149493g = b1Var4;
        b1[] b1VarArr = {b1Var, b1Var2, b1Var3, b1Var4};
        f149494h = b1VarArr;
        wh5.b.a(b1VarArr);
    }

    public b1(String str, int i16) {
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) f149494h.clone();
    }
}
