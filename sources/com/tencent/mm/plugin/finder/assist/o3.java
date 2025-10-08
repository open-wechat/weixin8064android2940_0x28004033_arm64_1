package com.tencent.mm.plugin.finder.assist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class o3 {

    /* renamed from: e, reason: collision with root package name */
    public static final o3 f96955e;

    /* renamed from: f, reason: collision with root package name */
    public static final o3 f96956f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o3[] f96957g;

    /* renamed from: d, reason: collision with root package name */
    public final int f96958d;

    static {
        o3 o3Var = new o3("Unknown", 0, 0);
        o3 o3Var2 = new o3("ThanksButton", 1, 1);
        f96955e = o3Var2;
        o3 o3Var3 = new o3("Other", 2, 2);
        f96956f = o3Var3;
        o3[] o3VarArr = {o3Var, o3Var2, o3Var3};
        f96957g = o3VarArr;
        wh5.b.a(o3VarArr);
    }

    public o3(String str, int i16, int i17) {
        this.f96958d = i17;
    }

    public static o3 valueOf(String str) {
        return (o3) Enum.valueOf(o3.class, str);
    }

    public static o3[] values() {
        return (o3[]) f96957g.clone();
    }
}
