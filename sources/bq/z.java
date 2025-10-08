package bq;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes10.dex */
public abstract class z {

    /* renamed from: a */
    public static boolean f17359a;

    /* renamed from: b */
    public static boolean f17360b;

    /* renamed from: c */
    public static boolean f17361c;

    /* renamed from: d */
    public static boolean f17362d;

    /* renamed from: e */
    public static boolean f17363e;

    /* renamed from: f */
    public static boolean f17364f;

    public static int a() {
        return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("CustomEmojiMaxSize"), 999);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b() throws android.content.pm.PackageManager.NameNotFoundException {
        /*
            boolean r0 = bq.z.f17360b
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L7a
            java.lang.Class<eo4.e> r0 = eo4.e.class
            wg0.a r0 = rg0.j1.s(r0)
            eo4.e r0 = (eo4.e) r0
            com.tencent.mm.plugin.zero.a r0 = (com.tencent.mm.plugin.zero.a) r0
            ho.j r0 = r0.b()
            java.lang.String r3 = "EnableEmoticonExternUrl"
            int r0 = r0.b(r3, r2)
            int r3 = com.tencent.mm.plugin.gif.MMWXGFJNI.getErrorCode()
            r4 = 2
            r0 = r0 & r4
            if (r0 != r4) goto L61
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.lang.String r4 = "com.google.android.wearable.app.cn"
            r0.getPackageInfo(r4, r1)     // Catch: java.lang.Throwable -> L2f
            r0 = r1
            goto L30
        L2f:
            r0 = r2
        L30:
            if (r0 != 0) goto L51
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            java.lang.String r4 = "com.google.android.wearable.app"
            r0.getPackageInfo(r4, r1)     // Catch: java.lang.Throwable -> L3f
            r0 = r1
            goto L40
        L3f:
            r0 = r2
        L40:
            if (r0 != 0) goto L51
            bq.z.f17363e = r1
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 711(0x2c7, double:3.513E-321)
            r7 = 1
            r9 = 1
            r11 = 0
            r4.idkeyStat(r5, r7, r9, r11)
            goto L63
        L51:
            com.tencent.mm.plugin.report.service.g0 r12 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r13 = 711(0x2c7, double:3.513E-321)
            r15 = 0
            r17 = 1
            r19 = 0
            r12.idkeyStat(r13, r15, r17, r19)
            bq.z.f17363e = r2
            goto L63
        L61:
            bq.z.f17363e = r2
        L63:
            if (r3 >= 0) goto L67
            bq.z.f17363e = r2
        L67:
            bq.z.f17360b = r1
            boolean r0 = bq.z.f17363e
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r3 = "MicroMsg.emoji.EmotionDynamicConfigMgr"
            java.lang.String r4 = "isEnableHevcDecode:%b"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r0)
        L7a:
            boolean r0 = bq.z.f17363e
            if (r0 == 0) goto L8f
            java.lang.Class<xv.w> r0 = xv.w.class
            bv4.m r0 = bv4.n0.c(r0)
            xv.w r0 = (xv.w) r0
            wv.a r0 = (wv.a) r0
            boolean r0 = r0.Ca()
            if (r0 == 0) goto L8f
            goto L90
        L8f:
            r1 = r2
        L90:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: bq.z.b():boolean");
    }

    public static boolean c() {
        if (!f17361c) {
            if ((((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("EnableEmoticonExternUrl", 0) & 4) == 4) {
                f17364f = true;
            } else {
                f17364f = false;
            }
            f17361c = true;
        }
        m2.j("MicroMsg.emoji.EmotionDynamicConfigMgr", "isEnableHevcUpload:%b", Boolean.valueOf(f17364f));
        return f17364f && ((wv.a) ((xv.w) n0.c(xv.w.class))).Ca();
    }
}
