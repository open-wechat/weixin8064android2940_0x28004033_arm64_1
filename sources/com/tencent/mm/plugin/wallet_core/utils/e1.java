package com.tencent.mm.plugin.wallet_core.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class e1 {

    /* renamed from: e, reason: collision with root package name */
    public static final e1 f170846e;

    /* renamed from: f, reason: collision with root package name */
    public static final e1 f170847f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ e1[] f170848g;

    /* renamed from: d, reason: collision with root package name */
    public final int f170849d;

    static {
        e1 e1Var = new e1("SENDER", 0, 1);
        f170846e = e1Var;
        e1 e1Var2 = new e1("RECEIVER", 1, 2);
        f170847f = e1Var2;
        e1[] e1VarArr = {e1Var, e1Var2};
        f170848g = e1VarArr;
        wh5.b.a(e1VarArr);
    }

    public e1(String str, int i16, int i17) {
        this.f170849d = i17;
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) f170848g.clone();
    }
}
