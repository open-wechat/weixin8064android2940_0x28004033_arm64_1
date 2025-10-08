package com.tencent.mm.ui;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class nc {

    /* renamed from: a */
    public static int f196245a;

    /* renamed from: b */
    public static int f196246b;

    /* renamed from: c */
    public static int f196247c;

    /* renamed from: d */
    public static int f196248d;

    /* renamed from: e */
    public static int f196249e;

    /* renamed from: f */
    public static int f196250f;

    /* renamed from: g */
    public static int f196251g;

    /* renamed from: h */
    public static int f196252h;

    static {
        boolean zE = tw4.f.e() & p002do.a.a();
        int i16 = zE ? R.anim.ea : R.anim.d1;
        f196245a = i16;
        int i17 = R.anim.p;
        int i18 = zE ? R.anim.e6 : R.anim.p;
        f196246b = i18;
        if (zE) {
            i17 = R.anim.e4;
        }
        f196247c = i17;
        int i19 = zE ? R.anim.ed : R.anim.d6;
        f196248d = i19;
        f196249e = i16;
        f196250f = i18;
        f196251g = i17;
        f196252h = i19;
    }

    public static void a() {
        vn.v1.f384939g.getClass();
        boolean z16 = false;
        if (vn.h1.f384828b) {
            vn.h1.f384828b = false;
            z16 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMFragmentActivity", "lm: setAnimationStyle swipbackType = " + z16, null);
        if (z16) {
            boolean zE = tw4.f.e() & p002do.a.a();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMFragmentActivity", "lm: setAnimationStyle supportSwipe = " + zE, null);
            f196245a = zE ? R.anim.eb : R.anim.d1;
            int i16 = R.anim.p;
            f196246b = zE ? R.anim.e7 : R.anim.p;
            if (zE) {
                i16 = R.anim.e5;
            }
            f196247c = i16;
            int i17 = zE ? R.anim.ee : R.anim.d6;
            f196248d = i17;
            f196249e = f196245a;
            f196250f = f196246b;
            f196251g = f196247c;
            f196252h = i17;
        }
    }
}
