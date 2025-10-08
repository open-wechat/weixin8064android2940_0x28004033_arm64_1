package com.tencent.mm.plugin.wallet_core.utils;

/* loaded from: classes8.dex */
public final class r0 extends Enum {

    /* renamed from: e */
    public static final q0 f170942e;

    /* renamed from: f */
    public static final r0 f170943f;

    /* renamed from: g */
    public static final r0 f170944g;

    /* renamed from: h */
    public static final r0 f170945h;

    /* renamed from: i */
    public static final /* synthetic */ r0[] f170946i;

    /* renamed from: d */
    public final int f170947d;

    static {
        r0 r0Var = new r0("Unknown", 0, 0);
        f170943f = r0Var;
        r0 r0Var2 = new r0("Enterprise", 1, 1);
        f170944g = r0Var2;
        r0 r0Var3 = new r0("Common", 2, 2);
        f170945h = r0Var3;
        r0[] r0VarArr = {r0Var, r0Var2, r0Var3};
        f170946i = r0VarArr;
        wh5.b.a(r0VarArr);
        f170942e = new q0(null);
    }

    public r0(String str, int i16, int i17) {
        super(str, i16);
        this.f170947d = i17;
    }

    public static r0 valueOf(String str) {
        return (r0) Enum.valueOf(r0.class, str);
    }

    public static r0[] values() {
        return (r0[]) f170946i.clone();
    }
}
