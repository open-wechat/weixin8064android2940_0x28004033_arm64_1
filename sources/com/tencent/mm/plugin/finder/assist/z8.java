package com.tencent.mm.plugin.finder.assist;

import nt0.kc;

/* loaded from: classes3.dex */
public final class z8 {

    /* renamed from: b */
    public static long f97263b;

    /* renamed from: c */
    public static long f97264c;

    /* renamed from: d */
    public static long f97265d;

    /* renamed from: e */
    public static long f97266e;

    /* renamed from: f */
    public static long f97267f;

    /* renamed from: h */
    public static int f97269h;

    /* renamed from: a */
    public static final z8 f97262a = new z8();

    /* renamed from: g */
    public static int f97268g = 1;

    public static /* synthetic */ void c(z8 z8Var, tb2.e eVar, int i16, int i17, String str, String str2, int i18, Object obj) {
        if ((i18 & 4) != 0) {
            i17 = 0;
        }
        z8Var.b(eVar, i16, i17, (i18 & 8) != 0 ? "" : str, (i18 & 16) != 0 ? "" : str2);
    }

    public final void a(long j16, long j17, long j18, String snn, int i16, int i17, int i18, String statistics, int i19, int i26, String liveEventMsg, String extra) {
        kotlin.jvm.internal.o.g(snn, "snn");
        kotlin.jvm.internal.o.g(statistics, "statistics");
        kotlin.jvm.internal.o.g(liveEventMsg, "liveEventMsg");
        kotlin.jvm.internal.o.g(extra, "extra");
        pp2.j9 j9Var = (pp2.j9) bv4.n0.c(pp2.j9.class);
        long j19 = f97263b;
        long j26 = f97264c - j19;
        long j27 = f97265d - j19;
        long j28 = f97266e - j19;
        long j29 = f97268g;
        String strA = com.tencent.mm.sdk.platformtools.z2.a(nt0.w1.s() + f97263b);
        kotlin.jvm.internal.o.f(strA, "getMD5String(...)");
        ((fk2.f3) j9Var).Re(1, j17, j18, i16, 0, j19, j26, j27, j28, i17, i18, statistics, 0, 0, "", i19, i26, liveEventMsg, extra, snn, j16, j29, strA);
    }

    public final void b(tb2.e buContext, int i16, int i17, String msg, String extra) {
        kotlin.jvm.internal.o.g(buContext, "buContext");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(extra, "extra");
        long integer = ((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getInteger(4);
        Integer numValueOf = Integer.valueOf(((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getInteger(6));
        if (!(numValueOf.intValue() > 0)) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : kc.e();
        long j16 = ((zd2.x0) buContext.a(zd2.x0.class)).f444317q.getLong(0);
        long j17 = iIntValue - integer;
        String str = ((zd2.x0) buContext.a(zd2.x0.class)).f444323w;
        boolean zA3 = ((zd2.c6) buContext.a(zd2.c6.class)).A3();
        int i18 = ((zd2.v0) buContext.a(zd2.v0.class)).X1;
        int i19 = ((zd2.v0) buContext.a(zd2.v0.class)).W1;
        String str2 = ((zd2.v0) buContext.a(zd2.v0.class)).f444150g2;
        if (str2 == null) {
            str2 = "";
        }
        a(j16, integer, j17, str, zA3 ? 1 : 0, i18, i19, str2, i16, i17, msg, extra);
    }
}
