package com.tencent.mm.plugin.appbrand.launching;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class z5 {

    /* renamed from: d, reason: collision with root package name */
    public static final z5 f80568d;

    /* renamed from: e, reason: collision with root package name */
    public static final z5 f80569e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ z5[] f80570f;

    static {
        z5 z5Var = new z5("AlreadyInQueue", 0);
        f80568d = z5Var;
        z5 z5Var2 = new z5("Enqueued", 1);
        f80569e = z5Var2;
        z5[] z5VarArr = {z5Var, z5Var2};
        f80570f = z5VarArr;
        wh5.b.a(z5VarArr);
    }

    public z5(String str, int i16) {
    }

    public static z5 valueOf(String str) {
        return (z5) Enum.valueOf(z5.class, str);
    }

    public static z5[] values() {
        return (z5[]) f80570f.clone();
    }
}
