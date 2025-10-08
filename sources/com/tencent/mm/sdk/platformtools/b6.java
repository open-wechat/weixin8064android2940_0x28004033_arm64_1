package com.tencent.mm.sdk.platformtools;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class b6 {

    /* renamed from: d, reason: collision with root package name */
    public static final b6 f181989d;

    /* renamed from: e, reason: collision with root package name */
    public static final b6 f181990e;

    /* renamed from: f, reason: collision with root package name */
    public static final b6 f181991f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ b6[] f181992g;

    static {
        b6 b6Var = new b6("NOTSET", 0);
        f181989d = b6Var;
        b6 b6Var2 = new b6("ON", 1);
        f181990e = b6Var2;
        b6 b6Var3 = new b6("OFF", 2);
        f181991f = b6Var3;
        b6[] b6VarArr = {b6Var, b6Var2, b6Var3};
        f181992g = b6VarArr;
        wh5.b.a(b6VarArr);
    }

    public b6(String str, int i16) {
    }

    public static b6 valueOf(String str) {
        return (b6) Enum.valueOf(b6.class, str);
    }

    public static b6[] values() {
        return (b6[]) f181992g.clone();
    }
}
