package iq;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f271870a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static long f271871b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f271872c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f271873d;

    public final void a() {
        long jCurrentTimeMillis = System.currentTimeMillis() - f271871b;
        m2.j("MicroMsg.ChatEmojiBtnClickReport", "recordClose: " + jCurrentTimeMillis + ", " + f271871b + ", " + f271873d, null);
        if (f271873d) {
            g0 g0Var = g0.INSTANCE;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(f271872c ? 2 : 4);
            objArr[1] = Long.valueOf(jCurrentTimeMillis);
            g0Var.c(17302, objArr);
        }
        f271873d = false;
    }
}
