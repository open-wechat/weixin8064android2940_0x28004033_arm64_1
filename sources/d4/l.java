package d4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final t0.g f208043a = new t0.g(16);

    /* renamed from: b, reason: collision with root package name */
    public static final ExecutorService f208044b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object f208045c;

    /* renamed from: d, reason: collision with root package name */
    public static final t0.n f208046d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new q("fonts-androidx", 10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f208044b = threadPoolExecutor;
        f208045c = new Object();
        f208046d = new t0.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static d4.k a(java.lang.String r7, android.content.Context r8, d4.f r9, int r10) throws android.content.res.Resources.NotFoundException {
        /*
            t0.g r0 = d4.l.f208043a
            java.lang.Object r1 = r0.get(r7)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            if (r1 == 0) goto L10
            d4.k r7 = new d4.k
            r7.<init>(r1)
            return r7
        L10:
            r1 = 0
            d4.m r9 = d4.d.a(r8, r9, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L5c
            r2 = 1
            r3 = -3
            d4.n[] r4 = r9.f208048b
            int r9 = r9.f208047a
            if (r9 == 0) goto L22
            if (r9 == r2) goto L20
            goto L35
        L20:
            r9 = -2
            goto L3d
        L22:
            if (r4 == 0) goto L3c
            int r9 = r4.length
            if (r9 != 0) goto L28
            goto L3c
        L28:
            int r9 = r4.length
            r2 = 0
            r5 = r2
        L2b:
            if (r5 >= r9) goto L3c
            r6 = r4[r5]
            int r6 = r6.f208053e
            if (r6 == 0) goto L39
            if (r6 >= 0) goto L37
        L35:
            r9 = r3
            goto L3d
        L37:
            r9 = r6
            goto L3d
        L39:
            int r5 = r5 + 1
            goto L2b
        L3c:
            r9 = r2
        L3d:
            if (r9 == 0) goto L45
            d4.k r7 = new d4.k
            r7.<init>(r9)
            return r7
        L45:
            x3.p r9 = x3.h.f419675a
            android.graphics.Typeface r8 = r9.b(r8, r1, r4, r10)
            if (r8 == 0) goto L56
            r0.put(r7, r8)
            d4.k r7 = new d4.k
            r7.<init>(r8)
            return r7
        L56:
            d4.k r7 = new d4.k
            r7.<init>(r3)
            return r7
        L5c:
            d4.k r7 = new d4.k
            r8 = -1
            r7.<init>(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d4.l.a(java.lang.String, android.content.Context, d4.f, int):d4.k");
    }
}
