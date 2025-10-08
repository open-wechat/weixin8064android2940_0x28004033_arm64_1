package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class h7 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r8, com.tencent.mm.plugin.sns.ui.vs r9, wq4.q1 r10) {
        /*
            java.lang.String r0 = "fillActionContent"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.OpenActionContent"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            r2 = 0
            if (r10 == 0) goto Lca
            wq4.m1 r3 = r10.f407899m
            if (r3 == 0) goto Lca
            java.lang.Class<ds.i0> r3 = ds.i0.class
            bv4.m r3 = bv4.n0.c(r3)
            ds.i0 r3 = (ds.i0) r3
            wq4.m1 r4 = r10.f407899m
            java.lang.String r4 = r4.f404578d
            cs.c r3 = (cs.c) r3
            boolean r3 = r3.da(r4)
            if (r3 == 0) goto Lca
            r9.X = r2
            java.lang.String r3 = ""
            wq4.e8 r4 = r10.f407903q
            if (r4 == 0) goto L77
            wq4.e8 r4 = r10.f407904r
            if (r4 == 0) goto L77
            java.lang.Class<vr.v1> r3 = vr.v1.class
            bv4.m r3 = bv4.n0.c(r3)
            vr.v1 r3 = (vr.v1) r3
            ur.d r3 = (ur.d) r3
            qo4.q1 r3 = r3.aa()
            wq4.m1 r4 = r10.f407899m
            java.lang.String r4 = r4.f404578d
            com.tencent.mm.app.f7 r3 = (com.tencent.mm.app.f7) r3
            boolean r8 = r3.fa(r8, r4)
            if (r8 == 0) goto L4b
            wq4.e8 r8 = r10.f407903q
            goto L4d
        L4b:
            wq4.e8 r8 = r10.f407904r
        L4d:
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.k2.d()
            java.lang.String r4 = "zh_CN"
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L5e
            java.lang.String r8 = r8.f398006e
        L5c:
            r3 = r8
            goto L97
        L5e:
            java.lang.String r4 = "zh_TW"
            boolean r4 = r3.equals(r4)
            if (r4 != 0) goto L74
            java.lang.String r4 = "zh_HK"
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L71
            goto L74
        L71:
            java.lang.String r8 = r8.f398005d
            goto L5c
        L74:
            java.lang.String r8 = r8.f398007f
            goto L5c
        L77:
            java.lang.String r4 = c(r8, r10)
            boolean r5 = com.tencent.mm.sdk.platformtools.x8.K0(r4)     // Catch: java.lang.Exception -> L97
            if (r5 != 0) goto L97
            android.content.res.Resources r5 = r8.getResources()     // Catch: java.lang.Exception -> L97
            java.lang.String r6 = "string"
            java.lang.String r7 = r8.getPackageName()     // Catch: java.lang.Exception -> L97
            int r4 = r5.getIdentifier(r4, r6, r7)     // Catch: java.lang.Exception -> L97
            if (r4 <= 0) goto L97
            java.lang.String r8 = r8.getString(r4)     // Catch: java.lang.Exception -> L97
            goto L5c
        L97:
            int r8 = r10.f407893d
            r4 = 4
            r5 = 1
            if (r8 == r4) goto Lb4
            r4 = 5
            if (r8 == r4) goto Lab
            r10 = 6
            if (r8 == r10) goto La6
            r9.X = r2
            goto Lb8
        La6:
            r9.Y = r3
            r9.X = r5
            goto Lb8
        Lab:
            int r8 = r10.f407895f
            if (r8 != r5) goto Lb8
            r9.Y = r3
            r9.X = r5
            goto Lb8
        Lb4:
            r9.Y = r3
            r9.X = r5
        Lb8:
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r8 == 0) goto Lcc
            r8 = 0
            java.lang.String r10 = "MicroMsg.OpenActionContent"
            java.lang.String r3 = "text can not load ?"
            com.tencent.mm.sdk.platformtools.m2.e(r10, r3, r8)
            r9.X = r2
            goto Lcc
        Lca:
            r9.X = r2
        Lcc:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.h7.a(android.content.Context, com.tencent.mm.plugin.sns.ui.vs, wq4.q1):void");
    }

    public static int b(Context context, wq4.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
        if (q1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return 0;
        }
        if (q1Var.f407893d != 6) {
            int i16 = q1Var.f407895f;
            SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return i16;
        }
        if (q1Var.f407901o == null) {
            SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return 0;
        }
        if (q1Var.f407899m == null) {
            SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return 0;
        }
        if (((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).fa(context, q1Var.f407899m.f404578d)) {
            int i17 = q1Var.f407901o.f403809d;
            SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return i17;
        }
        int i18 = q1Var.f407901o.f403810e;
        SnsMethodCalculate.markEndTimeMs("getScene", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
        return i18;
    }

    public static String c(Context context, wq4.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("getWordingKey", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
        if (q1Var == null) {
            SnsMethodCalculate.markEndTimeMs("getWordingKey", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return "";
        }
        if (q1Var.f407893d != 6) {
            String str = q1Var.f407900n;
            SnsMethodCalculate.markEndTimeMs("getWordingKey", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return str;
        }
        if (q1Var.f407902p == null) {
            SnsMethodCalculate.markEndTimeMs("getWordingKey", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return "";
        }
        if (((com.tencent.mm.app.f7) ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).aa()).fa(context, q1Var.f407899m.f404578d)) {
            String str2 = q1Var.f407902p.f398858d;
            SnsMethodCalculate.markEndTimeMs("getWordingKey", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
            return str2;
        }
        String str3 = q1Var.f407902p.f398859e;
        SnsMethodCalculate.markEndTimeMs("getWordingKey", "com.tencent.mm.plugin.sns.ui.OpenActionContent");
        return str3;
    }
}
