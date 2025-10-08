package com.tencent.mm.booter;

/* loaded from: classes6.dex */
public class c3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d3 f60405d;

    public c3(d3 d3Var) {
        this.f60405d = d3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.SecurityException, java.io.IOException, java.lang.IllegalArgumentException {
        /*
            r11 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.System.currentTimeMillis()
            r0 = 10
            android.os.Process.setThreadPriority(r0)
            com.tencent.mm.booter.d3 r0 = r11.f60405d
            r0.getClass()
            int r1 = com.tencent.mm.sdk.platformtools.a0.f181947b
            java.lang.String r2 = vn.w0.k()
            int r3 = tq4.lf.f366626g
            java.lang.String r4 = com.tencent.mm.sdk.platformtools.k2.d()
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.a3.e()
            android.content.Context r6 = r0.f60416a
            r7 = 0
            android.content.SharedPreferences r5 = r6.getSharedPreferences(r5, r7)
            java.lang.String r8 = "last_reportdevice_channel"
            int r5 = r5.getInt(r8, r7)
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.a3.e()
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r9, r7)
            java.lang.String r9 = "last_reportdevice_clientversion"
            int r6 = r6.getInt(r9, r7)
            r10 = 0
            if (r5 != 0) goto L41
            if (r6 != 0) goto L41
            r1 = r7
            goto L48
        L41:
            if (r5 != r1) goto L47
            if (r6 != r3) goto L47
            r1 = r10
            goto L80
        L47:
            r1 = 1
        L48:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = com.tencent.mm.booter.d3.f60415b
            r5.append(r6)
            java.lang.String r6 = "?channel="
            r5.append(r6)
            int r6 = com.tencent.mm.sdk.platformtools.a0.f181947b
            r5.append(r6)
            java.lang.String r6 = "&deviceid="
            r5.append(r6)
            r5.append(r2)
            java.lang.String r2 = "&clientversion="
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = "&platform=0&lang="
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = "&installtype="
            r5.append(r2)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
        L80:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            java.lang.String r2 = r2.getName()
            int r3 = android.os.Process.myTid()
            int r3 = android.os.Process.getThreadPriority(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r3, r1}
            java.lang.String r3 = "MicroMsg.StartupReport"
            java.lang.String r4 = "tryReport thread:%s pri:%d  Url[%s] "
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r2 == 0) goto La7
            return
        La7:
            com.tencent.mm.network.f2 r10 = com.tencent.mm.network.n.d(r1, r10)     // Catch: java.lang.Exception -> Le9
            r2 = 10000(0x2710, float:1.4013E-41)
            r10.d(r2)     // Catch: java.lang.Exception -> Le9
            r10.h(r2)     // Catch: java.lang.Exception -> Le9
            r10.i()     // Catch: java.lang.Exception -> Le9
            int r2 = r10.b()     // Catch: java.lang.Exception -> Le9
            r4 = 200(0xc8, float:2.8E-43)
            if (r2 != r4) goto Le5
            int r2 = com.tencent.mm.sdk.platformtools.a0.f181947b     // Catch: java.lang.Exception -> Le9
            int r4 = tq4.lf.f366626g     // Catch: java.lang.Exception -> Le9
            r0.getClass()     // Catch: java.lang.Exception -> Le9
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.a3.e()     // Catch: java.lang.Exception -> Le9
            android.content.Context r0 = r0.f60416a     // Catch: java.lang.Exception -> Le9
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r5, r7)     // Catch: java.lang.Exception -> Le9
            android.content.SharedPreferences$Editor r5 = r0.edit()     // Catch: java.lang.Exception -> Le9
            android.content.SharedPreferences$Editor r2 = r5.putInt(r8, r2)     // Catch: java.lang.Exception -> Le9
            r2.commit()     // Catch: java.lang.Exception -> Le9
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch: java.lang.Exception -> Le9
            android.content.SharedPreferences$Editor r0 = r0.putInt(r9, r4)     // Catch: java.lang.Exception -> Le9
            r0.commit()     // Catch: java.lang.Exception -> Le9
        Le5:
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Le9
            goto Lfb
        Le9:
            r0 = move-exception
            java.lang.String r2 = ""
            java.lang.Object[] r4 = new java.lang.Object[r7]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r2, r4)
            java.lang.String r0 = "tryReport error url[%s]"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r1)
        Lfb:
            if (r10 == 0) goto L100
            r10.disconnect()
        L100:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.c3.run():void");
    }
}
