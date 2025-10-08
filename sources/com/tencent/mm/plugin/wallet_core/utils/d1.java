package com.tencent.mm.plugin.wallet_core.utils;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class d1 {

    /* renamed from: e, reason: collision with root package name */
    public static final d1 f170834e;

    /* renamed from: f, reason: collision with root package name */
    public static final d1 f170835f;

    /* renamed from: g, reason: collision with root package name */
    public static final d1 f170836g;

    /* renamed from: h, reason: collision with root package name */
    public static final d1 f170837h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ d1[] f170838i;

    /* renamed from: d, reason: collision with root package name */
    public final int f170839d;

    static {
        d1 d1Var = new d1("SYNC", 0, 1);
        f170834e = d1Var;
        d1 d1Var2 = new d1("SHOW", 1, 2);
        f170835f = d1Var2;
        d1 d1Var3 = new d1("MODIFY", 2, 3);
        f170836g = d1Var3;
        d1 d1Var4 = new d1("DELETE", 3, 4);
        f170837h = d1Var4;
        d1[] d1VarArr = {d1Var, d1Var2, d1Var3, d1Var4};
        f170838i = d1VarArr;
        wh5.b.a(d1VarArr);
    }

    public d1(String str, int i16, int i17) {
        this.f170839d = i17;
    }

    public static d1 valueOf(String str) {
        return (d1) Enum.valueOf(d1.class, str);
    }

    public static d1[] values() {
        return (d1[]) f170838i.clone();
    }
}
