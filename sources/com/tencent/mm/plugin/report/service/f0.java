package com.tencent.mm.plugin.report.service;

import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f148835a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f148836b;

    /* renamed from: c, reason: collision with root package name */
    public static long f148837c;

    /* renamed from: d, reason: collision with root package name */
    public static long f148838d;

    /* renamed from: e, reason: collision with root package name */
    public static long f148839e;

    static {
        new SparseArray();
        f148836b = true;
        f148837c = 0L;
        f148838d = 0L;
        f148839e = 0L;
    }

    public static void a(int i16) {
        if (f148836b) {
            SparseArray sparseArray = f148835a;
            boolean z16 = x8.f182599a;
            sparseArray.put(i16, Long.valueOf(System.currentTimeMillis()));
            System.currentTimeMillis();
        }
    }

    public static void b(int i16) {
        if (f148836b) {
            SparseArray sparseArray = f148835a;
            Long l16 = (Long) sparseArray.get(i16);
            if (l16 == null || l16.longValue() == -1) {
                return;
            }
            sparseArray.put(i16, -1L);
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - l16.longValue();
            if (jCurrentTimeMillis <= 0) {
                return;
            }
            switch (i16) {
                case 8:
                    if (!a3.f181963d) {
                        c(1, jCurrentTimeMillis);
                        d(227, jCurrentTimeMillis);
                        g0.INSTANCE.m(23, 1, 2, (int) jCurrentTimeMillis, false);
                        break;
                    } else {
                        g0.INSTANCE.m(23, 4, 5, (int) jCurrentTimeMillis, false);
                        break;
                    }
                case 9:
                    c(3, jCurrentTimeMillis);
                    d(229, jCurrentTimeMillis);
                    g0.INSTANCE.m(27, 1, 2, (int) jCurrentTimeMillis, false);
                    break;
                case 10:
                    c(2, jCurrentTimeMillis);
                    d(la.CTRL_INDEX, jCurrentTimeMillis);
                    g0.INSTANCE.m(28, 1, 2, (int) jCurrentTimeMillis, false);
                    break;
                case 12:
                    c(6, jCurrentTimeMillis);
                    break;
                case 13:
                    c(7, jCurrentTimeMillis);
                    break;
                case 14:
                    c(8, jCurrentTimeMillis);
                    break;
                case 18:
                    c(10, jCurrentTimeMillis);
                    break;
                case 19:
                    c(9, jCurrentTimeMillis);
                    break;
                case 20:
                    c(12, jCurrentTimeMillis);
                    break;
                case 21:
                    c(11, jCurrentTimeMillis);
                    break;
                case 22:
                    c(13, jCurrentTimeMillis);
                    break;
                case 23:
                    c(16, jCurrentTimeMillis);
                    break;
                case 24:
                    c(15, jCurrentTimeMillis);
                    break;
                case 25:
                    c(14, jCurrentTimeMillis);
                    break;
            }
            m2.j("MicroMsg.ReportLogInfo", "ReportLogInfo operationEnd eventID:%d  time:%d", Integer.valueOf(i16), Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static void c(int i16, long j16) {
        e0 e0Var;
        if (i16 == 6) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis < f148837c + 60000) {
                return;
            } else {
                f148837c = jCurrentTimeMillis;
            }
        } else if (i16 == 7) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jCurrentTimeMillis2 < f148838d + 60000) {
                return;
            } else {
                f148838d = jCurrentTimeMillis2;
            }
        } else if (i16 == 8) {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            if (jCurrentTimeMillis3 < f148839e + 60000) {
                return;
            } else {
                f148839e = jCurrentTimeMillis3;
            }
        }
        synchronized (e0.class) {
            if (e0.f148828e == null) {
                e0.f148828e = new e0();
                e0.a();
            }
            e0Var = e0.f148828e;
        }
        if (e0Var.f148829a) {
            g0.INSTANCE.q(11335, true, false, Integer.valueOf(i16), Long.valueOf(j16), Integer.valueOf(e0Var.f148831c), Long.valueOf(e0Var.f148830b[0]), Long.valueOf(e0Var.f148830b[1]), Long.valueOf(e0Var.f148832d));
        } else {
            g0.INSTANCE.q(11335, true, false, Integer.valueOf(i16), Long.valueOf(j16));
        }
    }

    public static void d(int i16, long j16) {
        if (j16 <= 0) {
            return;
        }
        if (j16 < 1000) {
            g0.INSTANCE.x(i16, 0, 1, false);
            return;
        }
        if (j16 < 2000) {
            g0.INSTANCE.x(i16, 0, 3, false);
            return;
        }
        if (j16 < 5000) {
            g0.INSTANCE.x(i16, 0, 5, false);
        } else if (j16 < 10000) {
            g0.INSTANCE.x(i16, 0, 7, false);
        } else {
            g0.INSTANCE.x(i16, 0, 9, false);
        }
    }

    public static void e(int i16) {
        if (f148836b) {
            f148835a.put(i16, -1L);
        }
    }
}
