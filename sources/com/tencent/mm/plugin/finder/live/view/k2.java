package com.tencent.mm.plugin.finder.live.view;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class k2 {

    /* renamed from: d, reason: collision with root package name */
    public static final k2 f110061d;

    /* renamed from: e, reason: collision with root package name */
    public static final k2 f110062e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ k2[] f110063f;

    static {
        k2 k2Var = new k2("CIRCLE", 0);
        f110061d = k2Var;
        k2 k2Var2 = new k2("ROUND_RECT", 1);
        f110062e = k2Var2;
        k2[] k2VarArr = {k2Var, k2Var2};
        f110063f = k2VarArr;
        wh5.b.a(k2VarArr);
    }

    public k2(String str, int i16) {
    }

    public static k2 valueOf(String str) {
        return (k2) Enum.valueOf(k2.class, str);
    }

    public static k2[] values() {
        return (k2[]) f110063f.clone();
    }
}
