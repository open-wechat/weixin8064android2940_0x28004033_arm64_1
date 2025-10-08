package com.tencent.mm.plugin.appbrand.report.quality;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class s1 {

    /* renamed from: d, reason: collision with root package name */
    public static final s1 f83262d;

    /* renamed from: e, reason: collision with root package name */
    public static final s1 f83263e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ s1[] f83264f;

    static {
        s1 s1Var = new s1("START", 0);
        f83262d = s1Var;
        s1 s1Var2 = new s1("OK", 1);
        f83263e = s1Var2;
        s1[] s1VarArr = {s1Var, s1Var2, new s1("FAIL", 2)};
        f83264f = s1VarArr;
        wh5.b.a(s1VarArr);
    }

    public s1(String str, int i16) {
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) f83264f.clone();
    }
}
