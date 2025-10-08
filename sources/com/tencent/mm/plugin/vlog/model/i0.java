package com.tencent.mm.plugin.vlog.model;

/* loaded from: classes6.dex */
public final class i0 extends Enum {

    /* renamed from: d */
    public static final i0 f165541d;

    /* renamed from: e */
    public static final i0 f165542e;

    /* renamed from: f */
    public static final i0 f165543f;

    /* renamed from: g */
    public static final /* synthetic */ i0[] f165544g;

    static {
        i0 i0Var = new i0("NONE", 0);
        f165541d = i0Var;
        i0 i0Var2 = new i0("SHOOT", 1);
        f165542e = i0Var2;
        i0 i0Var3 = new i0("EDIT", 2);
        f165543f = i0Var3;
        i0[] i0VarArr = {i0Var, i0Var2, i0Var3};
        f165544g = i0VarArr;
        wh5.b.a(i0VarArr);
    }

    public i0(String str, int i16) {
        super(str, i16);
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) f165544g.clone();
    }
}
