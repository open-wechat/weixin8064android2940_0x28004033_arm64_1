package com.tencent.mm.plugin.appbrand.jsapi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class c1 {

    /* renamed from: d, reason: collision with root package name */
    public static final c1 f75640d;

    /* renamed from: e, reason: collision with root package name */
    public static final c1 f75641e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ c1[] f75642f;

    static {
        c1 c1Var = new c1("MP_SHORT_LINK", 0);
        f75640d = c1Var;
        c1 c1Var2 = new c1("PAGE_PATH", 1);
        f75641e = c1Var2;
        c1[] c1VarArr = {c1Var, c1Var2};
        f75642f = c1VarArr;
        wh5.b.a(c1VarArr);
    }

    public c1(String str, int i16) {
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) f75642f.clone();
    }
}
