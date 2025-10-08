package com.tencent.mm.plugin.finder.extension.reddot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s5 {

    /* renamed from: d, reason: collision with root package name */
    public static final s5 f100121d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s5[] f100122e;

    static {
        s5 s5Var = new s5("SAME_DAY", 0);
        f100121d = s5Var;
        s5[] s5VarArr = {s5Var, new s5("SAME_HOUR", 1), new s5("SAME_MINUTE", 2)};
        f100122e = s5VarArr;
        wh5.b.a(s5VarArr);
    }

    public s5(String str, int i16) {
    }

    public static s5 valueOf(String str) {
        return (s5) Enum.valueOf(s5.class, str);
    }

    public static s5[] values() {
        return (s5[]) f100122e.clone();
    }
}
