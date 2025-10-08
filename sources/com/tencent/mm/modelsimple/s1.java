package com.tencent.mm.modelsimple;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class s1 {

    /* renamed from: e, reason: collision with root package name */
    public static final s1 f67264e;

    /* renamed from: f, reason: collision with root package name */
    public static final s1 f67265f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ s1[] f67266g;

    /* renamed from: d, reason: collision with root package name */
    public final int f67267d;

    static {
        s1 s1Var = new s1("kPushLoginUrlAutoLoginSettingDisabled", 0, 0);
        f67264e = s1Var;
        s1 s1Var2 = new s1("kPushLoginUrlAutoLoginSettingEnabled", 1, 1);
        f67265f = s1Var2;
        s1[] s1VarArr = {s1Var, s1Var2};
        f67266g = s1VarArr;
        wh5.b.a(s1VarArr);
    }

    public s1(String str, int i16, int i17) {
        this.f67267d = i17;
    }

    public static s1 valueOf(String str) {
        return (s1) Enum.valueOf(s1.class, str);
    }

    public static s1[] values() {
        return (s1[]) f67266g.clone();
    }
}
