package com.tencent.mm.plugin.multitask;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;

/* loaded from: classes9.dex */
public final class q0 {

    /* renamed from: a */
    public static final int f141673a;

    /* renamed from: b */
    public static final int f141674b;

    /* renamed from: c */
    public static final int f141675c;

    /* renamed from: d */
    public static final int f141676d;

    /* renamed from: e */
    public static final int f141677e;

    /* renamed from: f */
    public static final int f141678f;

    /* renamed from: g */
    public static final float f141679g;

    /* renamed from: h */
    public static final int f141680h;

    /* renamed from: i */
    public static final int f141681i;

    /* renamed from: j */
    public static int f141682j;

    /* renamed from: k */
    public static final int f141683k;

    /* renamed from: l */
    public static final int f141684l;

    /* renamed from: m */
    public static final int f141685m;

    static {
        int iC;
        int iH = nk.h(a3.f181960a);
        int dimensionPixelSize = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.a0g);
        int iF = is4.a.f(a3.f181960a, R.dimen.a0j);
        f141673a = iF;
        f141674b = is4.a.f(a3.f181960a, R.dimen.a0a);
        f141675c = is4.a.f(a3.f181960a, R.dimen.a0b);
        int iF2 = is4.a.f(a3.f181960a, R.dimen.a0h);
        f141676d = iF2;
        f141677e = is4.a.f(a3.f181960a, R.dimen.a0i);
        int dimensionPixelSize2 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.a16);
        int dimensionPixelSize3 = a3.f181960a.getResources().getDimensionPixelSize(R.dimen.a15);
        f141678f = dimensionPixelSize3;
        f141679g = dimensionPixelSize3 / dimensionPixelSize2;
        is4.a.B(a3.f181960a);
        int i16 = s93.c.f354101a;
        f141680h = dimensionPixelSize + iH;
        f141681i = (is4.a.k(a3.f181960a) - dimensionPixelSize) - ((i16 + iF) + iF2);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        try {
            iC = nk.c(context);
        } catch (Exception e16) {
            m2.e("MicroMsg.FloatBallViewConstants", "getNavigationBarHeight exception:%s", e16);
            iC = 0;
        }
        f141682j = iC;
        f141683k = iH;
        f141684l = is4.a.B(a3.f181960a) - is4.a.f(a3.f181960a, R.dimen.ao6);
        f141685m = (int) (is4.a.k(a3.f181960a) * 0.4f);
    }
}
