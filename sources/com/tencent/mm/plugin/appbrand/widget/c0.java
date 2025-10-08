package com.tencent.mm.plugin.appbrand.widget;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class c0 {

    /* renamed from: d, reason: collision with root package name */
    public static final c0 f85810d;

    /* renamed from: e, reason: collision with root package name */
    public static final c0 f85811e;

    /* renamed from: f, reason: collision with root package name */
    public static final c0 f85812f;

    /* renamed from: g, reason: collision with root package name */
    public static final c0 f85813g;

    /* renamed from: h, reason: collision with root package name */
    public static final c0 f85814h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c0[] f85815i;

    static {
        c0 c0Var = new c0("INITIAL_HEIGHT", 0);
        f85810d = c0Var;
        c0 c0Var2 = new c0("APPEAR", 1);
        f85811e = c0Var2;
        c0 c0Var3 = new c0("FULL_SCREEN", 2);
        f85812f = c0Var3;
        c0 c0Var4 = new c0("DISMISS", 3);
        f85813g = c0Var4;
        c0 c0Var5 = new c0("DISMISS_AND_NOT_CLOSE_RUNTIME", 4);
        f85814h = c0Var5;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3, c0Var4, c0Var5};
        f85815i = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16) {
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f85815i.clone();
    }
}
