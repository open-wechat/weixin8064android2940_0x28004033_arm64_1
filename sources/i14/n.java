package i14;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import rd5.t0;

/* loaded from: classes10.dex */
public abstract class n {

    /* renamed from: a */
    public static int f266260a = -1;

    /* renamed from: b */
    public static int f266261b = -1;

    public static void a(int i16, int i17) {
        Throwable th6 = new Throwable();
        boolean z16 = x8.f182599a;
        String strC = c4.c(th6);
        m2.j("MicroMsg.FingerpirntReporter", "soter cLog report, sceneType: %d, detailScene: %d, content: %s", Integer.valueOf(i16), Integer.valueOf(i17), strC);
        HashMap map = new HashMap();
        map.put("sceneType", String.valueOf(i16));
        map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, String.valueOf(i17));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.i("Soter", "Fingerprint pay add authentication task failed: " + strC, map);
    }

    public static void b() {
        f266261b = (int) (System.currentTimeMillis() / 1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(int r10, int r11, long r12) {
        /*
            r0 = -3
            r1 = 1
            r2 = -1
            if (r11 == r0) goto L44
            r0 = -2
            if (r11 == r0) goto L3f
            r0 = 4
            if (r11 == r0) goto L34
            r1 = 6
            r3 = 3
            if (r11 == r1) goto L32
            r1 = 1001(0x3e9, float:1.403E-42)
            if (r11 == r1) goto L30
            r1 = 1023(0x3ff, float:1.434E-42)
            if (r11 == r1) goto L2c
            r10 = 1003(0x3eb, float:1.406E-42)
            if (r11 == r10) goto L20
            r10 = 1004(0x3ec, float:1.407E-42)
            if (r11 == r10) goto L4a
            goto L49
        L20:
            vn.u1 r10 = vn.v1.f384940h
            boolean r10 = r10.f384922a
            if (r10 == 0) goto L29
            r0 = 9
            goto L4a
        L29:
            r0 = 10
            goto L4a
        L2c:
            if (r10 != r3) goto L49
            r0 = 0
            goto L4a
        L30:
            r0 = 5
            goto L4a
        L32:
            r0 = r3
            goto L4a
        L34:
            vn.u1 r10 = vn.v1.f384940h
            boolean r10 = r10.f384922a
            if (r10 == 0) goto L3c
            r0 = 7
            goto L4a
        L3c:
            r0 = 8
            goto L4a
        L3f:
            if (r10 != r1) goto L49
            r0 = 11
            goto L4a
        L44:
            if (r10 != r1) goto L49
            r0 = 12
            goto L4a
        L49:
            r0 = r2
        L4a:
            if (r0 == r2) goto L70
            r10 = 672(0x2a0, float:9.42E-43)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r0)
            java.lang.Long r1 = java.lang.Long.valueOf(r12)
            java.lang.Object[] r10 = new java.lang.Object[]{r10, r11, r1}
            java.lang.String r11 = "MicroMsg.FingerpirntReporter"
            java.lang.String r1 = "soter idkey report id: %d, key: %d, value: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r1, r10)
            com.tencent.mm.plugin.report.service.g0 r2 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r3 = 672(0x2a0, double:3.32E-321)
            long r5 = (long) r0
            r9 = 0
            r7 = r12
            r2.idkeyStat(r3, r5, r7, r9)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i14.n.c(int, int, long):void");
    }

    public static void d(int i16) {
        if (f266261b == -1) {
            m2.e("MicroMsg.FingerpirntReporter", "hy: no current pay session", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16995, Integer.valueOf(f266261b), Integer.valueOf(i16));
            f266261b = -1;
        }
    }

    public static void e(int i16, int i17, int i18, String str) {
        if (f266260a == -1) {
            m2.e("MicroMsg.FingerpirntReporter", "hy: current open scene not set", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16992, Integer.valueOf(f266260a), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        }
    }

    public static void f(int i16) {
        if (f266261b == -1) {
            m2.e("MicroMsg.FingerpirntReporter", "hy: no current pay session", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12927, Integer.valueOf(f266261b), Integer.valueOf(i16));
            f266261b = -1;
        }
    }

    public static void g(int i16, int i17, int i18, String str) {
        if (f266260a == -1) {
            m2.e("MicroMsg.FingerpirntReporter", "hy: current open scene not set", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13413, Integer.valueOf(f266260a), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
            f266260a = -1;
        }
    }

    public static void h() {
        if (f266260a == -1) {
            m2.e("MicroMsg.FingerpirntReporter", "hy: current open scene not set", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12926, Integer.valueOf(f266260a));
        }
    }

    public static void i(int i16, int i17) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14381, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public static void j() {
        if (f266260a == -1) {
            m2.e("MicroMsg.FingerpirntReporter", "hy: current open scene not set", null);
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12925, Integer.valueOf(f266260a));
        }
    }

    public static void k() {
        ((t0) t0.f344539d).g(new m());
    }
}
