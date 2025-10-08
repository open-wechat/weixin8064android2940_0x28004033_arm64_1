package com.tencent.mm.plugin.appbrand.debugger;

import android.content.SharedPreferences;
import android.os.Debug;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Random;
import org.json.JSONObject;
import wq4.hr6;
import wq4.ir6;
import wq4.yq6;

/* loaded from: classes8.dex */
public abstract class y1 {

    /* renamed from: a */
    public static int f73422a;

    /* renamed from: b */
    public static String f73423b;

    /* renamed from: c */
    public static Boolean f73424c;

    public static i1 a(ir6 ir6Var, com.tencent.mm.protobuf.g gVar, a1 a1Var, String str, boolean z16) {
        ir6Var.f401837g = gVar;
        if (z16) {
            ir6Var.f401838h = 1;
        }
        if (a1Var == null) {
            Debug.waitForDebugger();
            m2.e("MicroMsg.RemoteDebugUtil", "env = null ", null);
        }
        ir6Var.f401834d = a1Var.f73181h.incrementAndGet();
        if (a1Var.f73183j == 0) {
            ir6Var.f401835e = 0;
        } else {
            ir6Var.f401835e = (int) (System.currentTimeMillis() - a1Var.f73183j);
        }
        a1Var.f73183j = System.currentTimeMillis();
        ir6Var.f401836f = str;
        i1 i1Var = new i1();
        i1Var.f73344a = System.currentTimeMillis();
        int length = ir6Var.f401837g.f181696a.length;
        i1Var.f73346c = length;
        i1Var.f73345b = ir6Var;
        if (length > 131072) {
            m2.j("MicroMsg.RemoteDebugUtil", "parseDebugMessageToSend big message seq %d size %d", Integer.valueOf(ir6Var.f401834d), Integer.valueOf(i1Var.f73346c));
        }
        return i1Var;
    }

    public static hr6 b(int i16, com.tencent.mm.protobuf.f fVar) {
        com.tencent.mm.protobuf.g gVarB;
        hr6 hr6Var = new hr6();
        hr6Var.f400990d = i16;
        if (x8.K0(f73423b)) {
            f73423b = new Random(System.currentTimeMillis()).nextInt() + "-" + f73422a;
        }
        hr6Var.f400991e = f73423b + "-" + System.currentTimeMillis();
        try {
            gVarB = com.tencent.mm.protobuf.g.b(fVar.toByteArray());
        } catch (IOException e16) {
            m2.s("MicroMsg.RemoteDebugUtil", e16.getMessage(), null);
            gVarB = com.tencent.mm.protobuf.g.b(new byte[0]);
        }
        hr6Var.f400992f = gVarB;
        return hr6Var;
    }

    public static boolean c(a1 a1Var, hr6 hr6Var, yq6 yq6Var, l2 l2Var, n1 n1Var) {
        if (hr6Var == null) {
            m2.s("MicroMsg.RemoteDebugUtil", "handleError dataFormat is null", null);
            return false;
        }
        int i16 = hr6Var.f400990d;
        if (yq6Var == null) {
            m2.s("MicroMsg.RemoteDebugUtil", "handleError cmd id: %d resp is null", Integer.valueOf(i16));
            return false;
        }
        if (i16 == 1006) {
            if (-50011 == yq6Var.f415435d) {
                synchronized (a1Var) {
                    a1Var.f73187n = true;
                }
            } else {
                boolean zC = a1Var.c();
                synchronized (a1Var) {
                    a1Var.f73187n = false;
                }
                if (zC) {
                    n1Var.l();
                }
            }
        }
        if (yq6Var.f415435d == 0) {
            return true;
        }
        m2.j("MicroMsg.RemoteDebugUtil", "handleError cmd id: %d, uuid: %s, errorCode: %d, errMsg: %s", Integer.valueOf(i16), hr6Var.f400991e, Integer.valueOf(yq6Var.f415435d), yq6Var.f415436e);
        l2Var.getClass();
        x3.h(new i2(l2Var, i16, yq6Var));
        return false;
    }

    public static boolean d() {
        Boolean bool = f73424c;
        if (bool != null) {
            return bool.booleanValue();
        }
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("app_brand_global_sp", 0);
        if (sharedPreferences == null) {
            m2.s("MicroMsg.RemoteDebugUtil", "isHardCodeOpenGamePreload, sp is null.", null);
            return true;
        }
        boolean z16 = sharedPreferences.getBoolean("hard_code_open_game_preload", true);
        f73424c = Boolean.valueOf(z16);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x002d A[PHI: r5
  0x002d: PHI (r5v2 byte[]) = (r5v1 byte[]), (r5v6 byte[]), (r5v6 byte[]), (r5v6 byte[]) binds: [B:70:0x0024, B:57:0x000e, B:58:0x0010, B:64:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.LinkedList e(com.tencent.mm.protobuf.f r21, com.tencent.mm.plugin.appbrand.debugger.a1 r22, java.lang.String r23) {
        /*
            r1 = r22
            r2 = r23
            java.lang.String r3 = "MicroMsg.RemoteDebugUtil"
            r4 = 0
            byte[] r5 = r21.toByteArray()     // Catch: java.io.IOException -> L22
            int r0 = r5.length     // Catch: java.io.IOException -> L20
            r6 = 256(0x100, float:3.59E-43)
            if (r0 <= r6) goto L2d
            if (r1 == 0) goto L2d
            com.tencent.mm.plugin.appbrand.debugger.b1 r0 = r1.f73180g     // Catch: java.io.IOException -> L20
            int r0 = r0.f73208f     // Catch: java.io.IOException -> L20
            r6 = 1
            r0 = r0 & r6
            if (r0 == 0) goto L1c
            r0 = r6
            goto L1d
        L1c:
            r0 = r4
        L1d:
            if (r0 == 0) goto L2d
            goto L2e
        L20:
            r0 = move-exception
            goto L24
        L22:
            r0 = move-exception
            r5 = 0
        L24:
            java.lang.String r6 = "parseDebugMessageToSend %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r6, r0)
        L2d:
            r6 = r4
        L2e:
            if (r6 == 0) goto L34
            byte[] r5 = rj.y.a(r5)
        L34:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            if (r5 == 0) goto Lc6
            if (r1 != 0) goto L3f
            goto Lc6
        L3f:
            int r7 = r5.length
            r8 = 131072(0x20000, float:1.83671E-40)
            int r7 = r7 + r8
            int r7 = r7 + (-64)
            int r7 = r7 / r8
            boolean r9 = r1.f73198y
            if (r9 == 0) goto Lb6
            r9 = 2
            if (r7 >= r9) goto L4e
            goto Lb6
        L4e:
            java.lang.Integer r9 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            java.lang.String r10 = "splitRemoteDebugMessage messageInfoCount %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r9)
            int r9 = r5.length
            r10 = -1
            r12 = r8
            r11 = r10
            r10 = r9
            r9 = r4
        L61:
            if (r4 >= r7) goto Lc6
            wq4.ir6 r13 = new wq4.ir6
            r13.<init>()
            com.tencent.mm.protobuf.g r14 = new com.tencent.mm.protobuf.g
            r14.<init>(r5, r9, r12)
            com.tencent.mm.plugin.appbrand.debugger.i1 r13 = a(r13, r14, r1, r2, r6)
            if (r4 != 0) goto L77
            wq4.ir6 r11 = r13.f73345b
            int r11 = r11.f401834d
        L77:
            wq4.ir6 r15 = r13.f73345b
            r15.f401840m = r11
            r15.f401841n = r7
            r15.f401842o = r4
            r0.add(r13)
            wq4.ir6 r13 = r13.f73345b
            int r13 = r13.f401834d
            java.lang.Integer r15 = java.lang.Integer.valueOf(r13)
            java.lang.Integer r16 = java.lang.Integer.valueOf(r10)
            java.lang.Integer r17 = java.lang.Integer.valueOf(r12)
            java.lang.Integer r18 = java.lang.Integer.valueOf(r9)
            java.lang.Integer r19 = java.lang.Integer.valueOf(r4)
            byte[] r13 = r14.f181696a
            int r13 = r13.length
            java.lang.Integer r20 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r13 = new java.lang.Object[]{r15, r16, r17, r18, r19, r20}
            java.lang.String r14 = "splitRemoteDebugMessage seq %d, unHandleSize %d, messageSize %d,dataStartIndex %d, index %d dataSize %d"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r14, r13)
            int r10 = r10 - r12
            int r9 = r9 + r12
            int r4 = r4 + 1
            int r12 = r4 + 1
            if (r12 != r7) goto Lb4
            r12 = r10
            goto L61
        Lb4:
            r12 = r8
            goto L61
        Lb6:
            wq4.ir6 r3 = new wq4.ir6
            r3.<init>()
            com.tencent.mm.protobuf.g r4 = com.tencent.mm.protobuf.g.b(r5)
            com.tencent.mm.plugin.appbrand.debugger.i1 r1 = a(r3, r4, r1, r2, r6)
            r0.add(r1)
        Lc6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.debugger.y1.e(com.tencent.mm.protobuf.f, com.tencent.mm.plugin.appbrand.debugger.a1, java.lang.String):java.util.LinkedList");
    }

    public static b1 f(String str) {
        m2.j("MicroMsg.RemoteDebugUtil", "parseRemoteDebugInfo extInfo=%s", str);
        b1 b1Var = new b1();
        if (!x8.K0(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.optBoolean("open_remote", false);
                b1Var.f73203a = jSONObject.optString("room_id");
                b1Var.f73204b = jSONObject.optString("wxpkg_info");
                jSONObject.optString("qrcode_id");
                b1Var.f73205c = jSONObject.optInt("remote_network_type", 1);
                b1Var.f73207e = jSONObject.optBoolean("disable_url_check", true);
                b1Var.f73206d = jSONObject.optInt("remote_proxy_port", 9976);
                b1Var.f73208f = jSONObject.optInt("remote_support_compress_algo");
                try {
                    int iOptInt = new JSONObject(jSONObject.optString("debug_launch_info")).optInt("debug_type", -1);
                    m2.j("MicroMsg.RemoteDebugUtil", "debug_type:%d", Integer.valueOf(iOptInt));
                    if (iOptInt != -1) {
                        b1Var.f73209g = iOptInt;
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.RemoteDebugUtil", "parse debug_launch_info %s", e16);
                }
            } catch (Exception e17) {
                m2.e("MicroMsg.RemoteDebugUtil", "parseRemoteDebugInfo %s", e17);
            }
        }
        return b1Var;
    }

    public static void g(boolean z16) {
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("app_brand_global_sp", 0);
        if (sharedPreferences == null) {
            m2.s("MicroMsg.RemoteDebugUtil", "setHardCodeOpenGamePreload, sp is null.", null);
        } else {
            sharedPreferences.edit().putBoolean("hard_code_open_game_preload", z16).commit();
        }
    }
}
