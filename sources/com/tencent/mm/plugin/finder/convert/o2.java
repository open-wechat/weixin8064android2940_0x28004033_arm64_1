package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class o2 extends Enum {

    /* renamed from: g */
    public static final n2 f98444g;

    /* renamed from: h */
    public static final o2 f98445h;

    /* renamed from: i */
    public static final /* synthetic */ o2[] f98446i;

    /* renamed from: d */
    public final float f98447d;

    /* renamed from: e */
    public final int f98448e;

    /* renamed from: f */
    public final int f98449f;

    static {
        o2 o2Var = new o2("RATIO_4_3", 0, 1.3333334f, R.dimen.c2, R.dimen.bu);
        o2 o2Var2 = new o2("RATIO_3_4", 1, 0.75f, R.dimen.bu, R.dimen.c2);
        o2 o2Var3 = new o2("RATIO_1_1", 2, 1.0f, R.dimen.bu, R.dimen.bu);
        o2 o2Var4 = new o2("RATIO_16_9", 3, 1.7777778f, R.dimen.c2, R.dimen.dr);
        f98445h = o2Var4;
        o2[] o2VarArr = {o2Var, o2Var2, o2Var3, o2Var4, new o2("RATIO_9_16", 4, 0.5625f, R.dimen.dr, R.dimen.c2)};
        f98446i = o2VarArr;
        wh5.b.a(o2VarArr);
        f98444g = new n2(null);
    }

    public o2(String str, int i16, float f16, int i17, int i18) {
        super(str, i16);
        this.f98447d = f16;
        this.f98448e = i17;
        this.f98449f = i18;
    }

    public static o2 valueOf(String str) {
        return (o2) Enum.valueOf(o2.class, str);
    }

    public static o2[] values() {
        return (o2[]) f98446i.clone();
    }

    public final float h() {
        return this.f98447d;
    }
}
