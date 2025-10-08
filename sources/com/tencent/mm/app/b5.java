package com.tencent.mm.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class b5 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f50665a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public static final boolean[] f50666b = {false};

    public static void a(int i16, int i17, int i18) {
        boolean[] zArr = f50666b;
        synchronized (zArr) {
            if (zArr[0]) {
                ql3.f.INSTANCE.idkeyStat(i16, i17, i18, true);
            } else {
                List list = f50665a;
                synchronized (list) {
                    ((ArrayList) list).add(new y4(i16, i17, i18));
                }
            }
        }
    }

    public static void b(int i16, Object... objArr) {
        boolean[] zArr = f50666b;
        synchronized (zArr) {
            if (zArr[0]) {
                ql3.f.INSTANCE.c(i16, objArr);
            } else {
                List list = f50665a;
                synchronized (list) {
                    ((ArrayList) list).add(new z4(i16, objArr));
                }
            }
        }
    }

    public static void c(String str, String str2, Object... objArr) {
        boolean[] zArr = f50666b;
        synchronized (zArr) {
            if (zArr[0]) {
                com.tencent.mm.sdk.platformtools.m2.e(str, str2, objArr);
            } else {
                List list = f50665a;
                synchronized (list) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                str2 = String.format(str2, objArr);
                            }
                        } finally {
                        }
                    }
                    ((ArrayList) list).add(new a5(6, str, str2));
                }
            }
        }
    }

    public static void d(String str, Throwable th6, String str2, Object... objArr) {
        boolean[] zArr = f50666b;
        synchronized (zArr) {
            if (zArr[0]) {
                com.tencent.mm.sdk.platformtools.m2.n(str, th6, str2, objArr);
            } else {
                StringBuilder sb6 = new StringBuilder();
                if (objArr == null || objArr.length <= 0) {
                    sb6.append(str2);
                } else {
                    sb6.append(String.format(str2, objArr));
                }
                sb6.append("  ");
                sb6.append(Log.getStackTraceString(th6));
                List list = f50665a;
                synchronized (list) {
                    ((ArrayList) list).add(new a5(6, str, sb6.toString()));
                }
            }
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        boolean[] zArr = f50666b;
        synchronized (zArr) {
            if (zArr[0]) {
                com.tencent.mm.sdk.platformtools.m2.j(str, str2, objArr);
            } else {
                List list = f50665a;
                synchronized (list) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                str2 = String.format(str2, objArr);
                            }
                        } finally {
                        }
                    }
                    ((ArrayList) list).add(new a5(4, str, str2));
                }
            }
        }
    }

    public static void f(String str, String str2, Object... objArr) {
        boolean[] zArr = f50666b;
        synchronized (zArr) {
            if (zArr[0]) {
                com.tencent.mm.sdk.platformtools.m2.s(str, str2, objArr);
            } else {
                List list = f50665a;
                synchronized (list) {
                    if (objArr != null) {
                        try {
                            if (objArr.length > 0) {
                                str2 = String.format(str2, objArr);
                            }
                        } finally {
                        }
                    }
                    ((ArrayList) list).add(new a5(5, str, str2));
                }
            }
        }
    }
}
