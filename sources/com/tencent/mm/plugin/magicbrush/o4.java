package com.tencent.mm.plugin.magicbrush;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final o4 f139342d;

    /* renamed from: e, reason: collision with root package name */
    public static final o4 f139343e;

    /* renamed from: f, reason: collision with root package name */
    public static final o4 f139344f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ o4[] f139345g;

    static {
        o4 o4Var = new o4("AllEvent", 0);
        f139342d = o4Var;
        o4 o4Var2 = new o4("OnScreenShot", 1);
        f139343e = o4Var2;
        o4 o4Var3 = new o4("OnOrientationChange", 2);
        f139344f = o4Var3;
        o4[] o4VarArr = {o4Var, o4Var2, o4Var3};
        f139345g = o4VarArr;
        wh5.b.a(o4VarArr);
    }

    public o4(String str, int i16) {
    }

    public static o4 valueOf(String str) {
        return (o4) Enum.valueOf(o4.class, str);
    }

    public static o4[] values() {
        return (o4[]) f139345g.clone();
    }
}
