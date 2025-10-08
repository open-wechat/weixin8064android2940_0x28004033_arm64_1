package com.tencent.mm.minigame;

/* loaded from: classes8.dex */
public final class c0 extends Enum {

    /* renamed from: e */
    public static final c0 f64985e;

    /* renamed from: f */
    public static final c0 f64986f;

    /* renamed from: g */
    public static final c0 f64987g;

    /* renamed from: h */
    public static final /* synthetic */ c0[] f64988h;

    /* renamed from: d */
    public final boolean f64989d;

    static {
        c0 c0Var = new c0("FORCE_SHOW", 0, true);
        f64985e = c0Var;
        f0 f0Var = f0.f65021a;
        c0 c0Var2 = new c0("SHOW_IN_DEBUG", 1, f0.f65022b);
        f64986f = c0Var2;
        c0 c0Var3 = new c0("NOT_SHOW", 2, false);
        f64987g = c0Var3;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3};
        f64988h = c0VarArr;
        wh5.b.a(c0VarArr);
    }

    public c0(String str, int i16, boolean z16) {
        super(str, i16);
        this.f64989d = z16;
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f64988h.clone();
    }
}
