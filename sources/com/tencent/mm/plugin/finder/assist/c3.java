package com.tencent.mm.plugin.finder.assist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class c3 {

    /* renamed from: e, reason: collision with root package name */
    public static final c3 f96574e;

    /* renamed from: f, reason: collision with root package name */
    public static final c3 f96575f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ c3[] f96576g;

    /* renamed from: d, reason: collision with root package name */
    public final int f96577d;

    static {
        c3 c3Var = new c3("None", 0, 0);
        c3 c3Var2 = new c3("Above", 1, 1);
        f96574e = c3Var2;
        c3 c3Var3 = new c3("Below", 2, 2);
        f96575f = c3Var3;
        c3[] c3VarArr = {c3Var, c3Var2, c3Var3};
        f96576g = c3VarArr;
        wh5.b.a(c3VarArr);
    }

    public c3(String str, int i16, int i17) {
        this.f96577d = i17;
    }

    public static c3 valueOf(String str) {
        return (c3) Enum.valueOf(c3.class, str);
    }

    public static c3[] values() {
        return (c3[]) f96576g.clone();
    }

    public final int h() {
        return this.f96577d;
    }
}
