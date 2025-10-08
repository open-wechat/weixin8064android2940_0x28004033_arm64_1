package nd4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static long f310399a;

    /* renamed from: b, reason: collision with root package name */
    public static int f310400b;

    /* renamed from: c, reason: collision with root package name */
    public static long f310401c;

    public static void a(String str, String str2) {
        Thread.currentThread().getId();
    }

    public static void b(String str, String str2) {
        m2.e(str, "[" + Thread.currentThread().getId() + "]" + str2, null);
    }

    public static void c(String str, String str2) {
        m2.j(str, "[" + Thread.currentThread().getId() + "]" + str2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int d(Context context) {
        int i16;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context2 = a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context2, "android.permission.READ_PHONE_STATE", true)) {
            return 0;
        }
        try {
            int dataNetworkType = ((TelephonyManager) a3.f181960a.getSystemService("phone")).getDataNetworkType();
            switch (dataNetworkType) {
                case 0:
                    i16 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    i16 = 1;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    i16 = 3;
                    break;
                case 13:
                case 18:
                case 19:
                    i16 = 5;
                    break;
                case 20:
                    i16 = 6;
                    break;
                default:
                    i16 = 0;
                    break;
            }
            m2.j("MicroMsg.VoipHelper", "ratioType:%s, getMobileType(2G/3G/4G/...): %s ", Integer.valueOf(dataNetworkType), Integer.valueOf(i16));
            return i16;
        } catch (Exception e16) {
            m2.n("MicroMsg.VoipHelper", e16, "", new Object[0]);
            return 0;
        }
    }

    public static int e(Context context) {
        return f(((ConnectivityManager) a3.f181960a.getSystemService("connectivity")).getActiveNetworkInfo());
    }

    public static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return 2;
        }
        try {
            m2.j("MicroMsg.VoipHelper", "getNetType: %s %s", Integer.valueOf(networkInfo.getType()), Integer.valueOf(networkInfo.getSubtype()));
            int i16 = 4;
            if (networkInfo.getType() == 1) {
                return 4;
            }
            if (networkInfo.getType() == 9) {
                return 7;
            }
            if (networkInfo.getType() != 0) {
                return 2;
            }
            int subtype = networkInfo.getSubtype();
            switch (subtype) {
                case 0:
                    i16 = 2;
                    break;
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    i16 = 1;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    i16 = 3;
                    break;
                case 13:
                case 18:
                case 19:
                    i16 = 5;
                    break;
                case 20:
                    i16 = 6;
                    break;
                default:
                    m2.j("MicroMsg.VoipHelper", "NEWEST type, use wifi as default!", null);
                    break;
            }
            m2.j("MicroMsg.VoipHelper", "steve: subType:%s, getMobileType(2G/3G/4G/...): %s ", Integer.valueOf(subtype), Integer.valueOf(i16));
            return i16;
        } catch (NullPointerException e16) {
            m2.n("MicroMsg.VoipHelper", e16, "", new Object[0]);
            return 2;
        }
    }

    public static int g(String str) {
        return r4.H("static_cap_mmkv_key").getInt(str, 0);
    }

    public static void h(byte[] bArr, String str, int i16) {
        if (x8.M0(bArr)) {
            bArr = new byte[0];
        }
        String str2 = new String(bArr);
        if (i16 == 4) {
            m2.e(str, str2, null);
        } else if (i16 == 2) {
            m2.j(str, str2, null);
        }
        str.equals("MicroMsg.v2Core");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019 A[PHI: r0
  0x0019: PHI (r0v18 int) = (r0v4 int), (r0v21 int) binds: [B:17:0x002a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[PHI: r0
  0x001b: PHI (r0v6 int) = (r0v4 int), (r0v21 int) binds: [B:17:0x002a, B:9:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void i(int r8) {
        /*
            r0 = 26
            boolean r0 = eo.h.c(r0)
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L1d
            boolean r0 = ho.b.c()
            if (r0 == 0) goto L12
            r0 = r2
            goto L13
        L12:
            r0 = r1
        L13:
            boolean r3 = ho.b.i()
            if (r3 == 0) goto L1b
        L19:
            r3 = r2
            goto L2d
        L1b:
            r3 = r1
            goto L2d
        L1d:
            boolean r0 = ho.b.b()
            if (r0 == 0) goto L25
            r0 = r2
            goto L26
        L25:
            r0 = r1
        L26:
            boolean r3 = ho.b.h()
            if (r3 == 0) goto L1b
            goto L19
        L2d:
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 12
            java.lang.Object[] r5 = new java.lang.Object[r5]
            com.tencent.mm.plugin.voip.model.i2 r6 = yc4.v.fa()
            int r6 = r6.m()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 0
            r5[r7] = r6
            com.tencent.mm.plugin.voip.model.i2 r6 = yc4.v.fa()
            long r6 = r6.n()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r5[r2] = r6
            com.tencent.mm.plugin.voip.model.i2 r6 = yc4.v.fa()
            long r6 = r6.o()
            java.lang.Long r6 = java.lang.Long.valueOf(r6)
            r5[r1] = r6
            boolean r6 = nu0.b.f314681a
            if (r6 == 0) goto L64
            r6 = r2
            goto L65
        L64:
            r6 = r1
        L65:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 3
            r5[r7] = r6
            boolean r6 = ho.b.p()
            if (r6 == 0) goto L74
            r6 = r2
            goto L75
        L74:
            r6 = r1
        L75:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 4
            r5[r7] = r6
            boolean r6 = ho.b.q()
            if (r6 == 0) goto L84
            r6 = r2
            goto L85
        L84:
            r6 = r1
        L85:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 5
            r5[r7] = r6
            android.content.SharedPreferences r6 = ho.b.s()
            java.lang.String r7 = "settings_voip_show_detail"
            boolean r6 = r6.getBoolean(r7, r2)
            if (r6 == 0) goto L9b
            r6 = r2
            goto L9c
        L9b:
            r6 = r1
        L9c:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 6
            r5[r7] = r6
            r6 = 7
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r5[r6] = r0
            r0 = 8
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r5[r0] = r3
            boolean r0 = ho.b.d()
            if (r0 == 0) goto Lba
            r0 = r2
            goto Lbb
        Lba:
            r0 = r1
        Lbb:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3 = 9
            r5[r3] = r0
            boolean r0 = ho.b.e()
            if (r0 == 0) goto Lca
            r1 = r2
        Lca:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r1 = 10
            r5[r1] = r0
            r0 = 11
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r5[r0] = r8
            r8 = 16366(0x3fee, float:2.2934E-41)
            r4.q(r8, r2, r2, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nd4.d0.i(int):void");
    }

    public static void j(int i16, long j16, int i17, int i18) {
        if (yc4.v.fa().m() != 0 && yc4.v.fa().n() != 0) {
            f310399a = yc4.v.fa().o();
            f310400b = i16;
            f310401c = j16;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.q(16516, true, true, Long.valueOf(f310399a), Integer.valueOf(f310400b), Long.valueOf(f310401c), Integer.valueOf(i17), Integer.valueOf(i18));
        m2.j("MicroMsg.VoipHelper", "room type " + f310399a + "room id" + f310400b + "room key" + f310401c + "call type " + i17 + "type " + i18, null);
    }

    public static void k(int i16) throws InterruptedException {
        try {
            Thread.sleep(i16);
        } catch (InterruptedException e16) {
            m2.n("MicroMsg.VoipHelper", e16, "", new Object[0]);
        }
    }
}
