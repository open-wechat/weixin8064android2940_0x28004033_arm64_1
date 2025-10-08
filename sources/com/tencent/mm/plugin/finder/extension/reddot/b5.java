package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class b5 {

    /* renamed from: e, reason: collision with root package name */
    public static final b5 f99607e;

    /* renamed from: f, reason: collision with root package name */
    public static final b5 f99608f;

    /* renamed from: g, reason: collision with root package name */
    public static final b5 f99609g;

    /* renamed from: h, reason: collision with root package name */
    public static final b5 f99610h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ b5[] f99611i;

    /* renamed from: d, reason: collision with root package name */
    public final int f99612d;

    static {
        b5 b5Var = new b5("Default", 0, 0);
        f99607e = b5Var;
        b5 b5Var2 = new b5("Click", 1, 1);
        f99608f = b5Var2;
        b5 b5Var3 = new b5("OverCnt", 2, 2);
        f99609g = b5Var3;
        b5 b5Var4 = new b5("ConfigChange", 3, 3);
        f99610h = b5Var4;
        b5[] b5VarArr = {b5Var, b5Var2, b5Var3, b5Var4};
        f99611i = b5VarArr;
        wh5.b.a(b5VarArr);
    }

    public b5(String str, int i16, int i17) {
        this.f99612d = i17;
    }

    public static b5 valueOf(String str) {
        return (b5) Enum.valueOf(b5.class, str);
    }

    public static b5[] values() {
        return (b5[]) f99611i.clone();
    }
}
