package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class g1 {

    /* renamed from: d, reason: collision with root package name */
    public static final f1 f167611d;

    /* renamed from: e, reason: collision with root package name */
    public static final g1 f167612e;

    /* renamed from: f, reason: collision with root package name */
    public static final g1 f167613f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ g1[] f167614g;

    static {
        g1 g1Var = new g1("BalanceEntry", 0);
        f167612e = g1Var;
        g1 g1Var2 = new g1("BalanceRecharge", 1);
        f167613f = g1Var2;
        g1[] g1VarArr = {g1Var, g1Var2};
        f167614g = g1VarArr;
        wh5.b.a(g1VarArr);
        f167611d = new f1(null);
    }

    public g1(String str, int i16) {
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) f167614g.clone();
    }
}
