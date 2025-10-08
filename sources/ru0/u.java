package ru0;

import android.content.Context;
import android.content.DialogInterface;
import android.os.HandlerThread;
import android.os.Looper;
import bv4.n0;
import com.tencent.map.geolocation.sapp.TencentLocationListener;
import com.tencent.map.geolocation.sapp.internal.TencentExtraKeys;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import tw4.e1;

/* loaded from: classes11.dex */
public class u {

    /* renamed from: c, reason: collision with root package name */
    public static u f349635c;

    /* renamed from: d, reason: collision with root package name */
    public static Context f349636d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f349637e;

    /* renamed from: a, reason: collision with root package name */
    public final q3 f349638a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f349639b = false;

    public u() {
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("SLocationManager", 5);
        handlerThreadA.start();
        this.f349638a = new q3(handlerThreadA.getLooper());
        TencentExtraKeys.setContext(a3.f181960a);
        try {
            TencentExtraKeys.setTencentLogCallback(new v(this));
        } catch (Exception e16) {
            m2.o("MicroMsg.SLocationManager", "", e16);
        }
    }

    public static u a(Context context) {
        if (f349635c == null) {
            f349635c = new u();
        }
        f349636d = context;
        return f349635c;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(android.content.Context r10) {
        /*
            r9 = this;
            java.lang.String r0 = "executor.shutdownNow()"
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            r3 = 0
            r4 = 0
            java.lang.String r5 = "MicroMsg.SLocationManager"
            if (r1 >= r2) goto L23
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "SDK_INT "
            r10.<init>(r0)
            r10.append(r1)
            java.lang.String r0 = " < 31"
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
            return r3
        L23:
            java.lang.Class<h70.j> r1 = h70.j.class
            r2 = 1
            if (r10 != 0) goto L29
            goto L59
        L29:
            bv4.m r6 = bv4.n0.c(r1)
            h70.j r6 = (h70.j) r6
            java.lang.String r7 = "android.permission.ACCESS_FINE_LOCATION"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            g70.f r6 = (g70.f) r6
            r6.getClass()
            boolean r6 = pp4.u.h(r10, r7)
            if (r6 != 0) goto L59
            bv4.m r6 = bv4.n0.c(r1)
            h70.j r6 = (h70.j) r6
            java.lang.String r7 = "android.permission.ACCESS_COARSE_LOCATION"
            java.lang.String[] r7 = new java.lang.String[]{r7}
            g70.f r6 = (g70.f) r6
            r6.getClass()
            boolean r6 = pp4.u.h(r10, r7)
            if (r6 == 0) goto L59
            r6 = r2
            goto L5a
        L59:
            r6 = r3
        L5a:
            if (r6 == 0) goto L62
            java.lang.String r10 = "onlyCoarsePer"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
            return r2
        L62:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "notOnlyCoarsePer, "
            r6.<init>(r7)
            java.lang.String r7 = android.os.Build.MANUFACTURER
            java.lang.String r8 = r7.toUpperCase()
            r6.append(r8)
            java.lang.String r6 = r6.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            java.lang.String r6 = r7.toUpperCase()
            java.lang.String r8 = "HUAWEI"
            boolean r6 = r6.equals(r8)
            if (r6 == 0) goto La2
            bv4.m r0 = bv4.n0.c(r1)
            h70.j r0 = (h70.j) r0
            java.lang.String r1 = "com.huawei.permission.ACCESS_APPROXIMATELY_LOCATION"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            g70.f r0 = (g70.f) r0
            r0.getClass()
            boolean r10 = pp4.u.h(r10, r1)
            if (r10 == 0) goto Led
            java.lang.String r10 = "huaweiCoarse"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)
            return r2
        La2:
            java.lang.String r1 = r7.toUpperCase()
            java.lang.String r6 = "XIAOMI"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto Laf
            goto Led
        Laf:
            java.lang.String r1 = r7.toUpperCase()
            java.lang.String r6 = "VIVO"
            boolean r1 = r1.equals(r6)
            if (r1 == 0) goto Led
            java.util.concurrent.FutureTask r1 = new java.util.concurrent.FutureTask
            ru0.z r6 = new ru0.z
            r6.<init>(r9, r10)
            r1.<init>(r6)
            rd5.u0 r10 = rd5.t0.f344539d
            rd5.t0 r10 = (rd5.t0) r10
            r10.g(r1)
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Throwable -> Ldb java.lang.Exception -> Ldd
            r6 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r10 = r1.get(r6, r10)     // Catch: java.lang.Throwable -> Ldb java.lang.Exception -> Ldd
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> Ldb java.lang.Exception -> Ldd
            boolean r3 = r10.booleanValue()     // Catch: java.lang.Throwable -> Ldb java.lang.Exception -> Ldd
            goto Le5
        Ldb:
            r10 = move-exception
            goto Le9
        Ldd:
            r1.cancel(r2)     // Catch: java.lang.Throwable -> Ldb
            java.lang.String r10 = "check vivo coarse timeout"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r10, r4)     // Catch: java.lang.Throwable -> Ldb
        Le5:
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r4)
            return r3
        Le9:
            com.tencent.mm.sdk.platformtools.m2.j(r5, r0, r4)
            throw r10
        Led:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ru0.u.b(android.content.Context):boolean");
    }

    public boolean c() {
        if (System.currentTimeMillis() - pp4.u.f("android.permission.ACCESS_FINE_LOCATION", 64) >= 86400000) {
            return true;
        }
        m2.j("MicroMsg.SLocationManager", "request location permission is not satisfied in period", null);
        return false;
    }

    public void d(final Context context) {
        if (context == null) {
            return;
        }
        e1.B(context, context.getString(R.string.hkc), context.getString(R.string.hht), context.getString(R.string.g6z), context.getString(R.string.f46319sg), false, new DialogInterface.OnClickListener() { // from class: ru0.u$$a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i16) {
                m2.j("MicroMsg.SLocationManager", "need request location permission", null);
                ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
                pp4.u.g(context);
                pp4.u.m("android.permission.ACCESS_FINE_LOCATION", 64);
            }
        }, new u$$b());
        ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
        errorMsgInfoStruct.f53339e = 3100L;
        errorMsgInfoStruct.k();
    }

    public void e(TencentLocationListener tencentLocationListener, Context context, int i16, Looper looper) {
        this.f349638a.post(new y(this, context, tencentLocationListener, i16, looper));
    }
}
