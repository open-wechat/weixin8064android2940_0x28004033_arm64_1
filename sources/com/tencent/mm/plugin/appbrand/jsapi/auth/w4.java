package com.tencent.mm.plugin.appbrand.jsapi.auth;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class w4 {

    /* renamed from: d, reason: collision with root package name */
    public static final w4 f75306d;

    /* renamed from: e, reason: collision with root package name */
    public static final w4 f75307e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ w4[] f75308f;

    static {
        w4 w4Var = new w4("HALF_SCREEN_DIALOG", 0);
        f75306d = w4Var;
        w4 w4Var2 = new w4("ACTIVITY", 1);
        f75307e = w4Var2;
        w4[] w4VarArr = {w4Var, w4Var2};
        f75308f = w4VarArr;
        wh5.b.a(w4VarArr);
    }

    public w4(String str, int i16) {
    }

    public static w4 valueOf(String str) {
        return (w4) Enum.valueOf(w4.class, str);
    }

    public static w4[] values() {
        return (w4[]) f75308f.clone();
    }
}
