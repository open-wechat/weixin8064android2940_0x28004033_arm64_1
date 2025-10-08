package com.tencent.mm.sdk.platformtools;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a4 {

    /* renamed from: d, reason: collision with root package name */
    public static final a4 f181969d;

    /* renamed from: e, reason: collision with root package name */
    public static final a4 f181970e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a4[] f181971f;

    static {
        a4 a4Var = new a4("ENCODE", 0);
        f181969d = a4Var;
        a4 a4Var2 = new a4("REMOVE", 1);
        f181970e = a4Var2;
        a4[] a4VarArr = {a4Var, a4Var2};
        f181971f = a4VarArr;
        wh5.b.a(a4VarArr);
    }

    public a4(String str, int i16) {
    }

    public static a4 valueOf(String str) {
        return (a4) Enum.valueOf(a4.class, str);
    }

    public static a4[] values() {
        return (a4[]) f181971f.clone();
    }
}
