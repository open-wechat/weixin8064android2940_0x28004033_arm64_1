package dd3;

import android.content.Intent;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f210279d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f210280e;

    public a(b bVar, Intent intent) {
        this.f210280e = bVar;
        this.f210279d = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ac A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #0 {all -> 0x00b2, blocks: (B:3:0x0012, B:7:0x0029, B:8:0x0030, B:10:0x0036, B:11:0x003d, B:13:0x0043, B:14:0x004a, B:16:0x0056, B:17:0x0068, B:19:0x0070, B:20:0x0076, B:22:0x007c, B:25:0x0081, B:27:0x0095, B:34:0x00ac, B:28:0x009b, B:30:0x00a3), top: B:39:0x0012 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r8 = this;
            dd3.b r0 = r8.f210280e
            dd3.c r0 = r0.f210281a
            android.content.Intent r1 = r8.f210279d
            dd3.c r2 = dd3.c.INSTANCE
            r0.getClass()
            java.lang.String r0 = "sendData"
            java.lang.String r2 = "MicroMsg.ORIM"
            java.lang.String r3 = "ret error:"
            r4 = 0
            java.lang.Class<iw1.e0> r5 = iw1.e0.class
            bv4.m r5 = bv4.n0.c(r5)     // Catch: java.lang.Throwable -> Lb2
            iw1.e0 r5 = (iw1.e0) r5     // Catch: java.lang.Throwable -> Lb2
            iw1.d0 r6 = iw1.d0.clicfg_disable_receive_oppo_app_feature     // Catch: java.lang.Throwable -> Lb2
            oy1.e r5 = (oy1.e) r5     // Catch: java.lang.Throwable -> Lb2
            r7 = 0
            int r5 = r5.sa(r6, r7)     // Catch: java.lang.Throwable -> Lb2
            r6 = 1
            if (r5 <= 0) goto L27
            r7 = r6
        L27:
            if (r7 == 0) goto L30
            java.lang.String r0 = "disable orim"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r4)     // Catch: java.lang.Throwable -> Lb2
            goto Lc4
        L30:
            android.os.Bundle r1 = r1.getBundleExtra(r0)     // Catch: java.lang.Throwable -> Lb2
            if (r1 != 0) goto L3d
            java.lang.String r0 = "sendData is null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)     // Catch: java.lang.Throwable -> Lb2
            goto Lc4
        L3d:
            byte[] r0 = r1.getByteArray(r0)     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L4a
            java.lang.String r0 = "sendData is empty"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)     // Catch: java.lang.Throwable -> Lb2
            goto Lc4
        L4a:
            wq4.pq4 r1 = new wq4.pq4     // Catch: java.lang.Throwable -> Lb2
            r1.<init>()     // Catch: java.lang.Throwable -> Lb2
            r1.parseFrom(r0)     // Catch: java.lang.Throwable -> Lb2
            int r0 = r1.f407572d     // Catch: java.lang.Throwable -> Lb2
            if (r0 == r6) goto L68
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lb2
            r0.<init>(r3)     // Catch: java.lang.Throwable -> Lb2
            int r1 = r1.f407572d     // Catch: java.lang.Throwable -> Lb2
            r0.append(r1)     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lb2
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)     // Catch: java.lang.Throwable -> Lb2
            goto Lc4
        L68:
            java.lang.String r0 = r1.f407574f     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Lb2
            if (r0 == 0) goto L76
            java.lang.String r0 = "id is empty"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)     // Catch: java.lang.Throwable -> Lb2
            goto Lc4
        L76:
            com.tencent.mm.network.g1 r0 = com.tencent.mm.network.u2.c()     // Catch: java.lang.Throwable -> Lb2
            if (r0 == 0) goto Lc4
            com.tencent.mm.network.AccInfo r0 = r0.f67861n     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L81
            goto Lc4
        L81:
            java.lang.String r0 = r1.f407574f     // Catch: java.lang.Throwable -> Lb2
            java.lang.String r1 = "content://com.oplus.phonemanager.AppRiskProvider"
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> Lb2
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> Lb2
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch: java.lang.Throwable -> Lb2
            android.os.Bundle r0 = r3.call(r1, r0, r4, r4)     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto L9b
            java.lang.String r0 = "return null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)     // Catch: java.lang.Throwable -> Lb2
            goto La8
        L9b:
            java.lang.String r1 = "outputData"
            byte[] r0 = r0.getByteArray(r1)     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto La9
            java.lang.String r0 = "result is null"
            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r4)     // Catch: java.lang.Throwable -> Lb2
        La8:
            r0 = r4
        La9:
            if (r0 != 0) goto Lac
            goto Lc4
        Lac:
            yo3.l r1 = yo3.l.INSTANCE     // Catch: java.lang.Throwable -> Lb2
            r1.U6(r0)     // Catch: java.lang.Throwable -> Lb2
            goto Lc4
        Lb2:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "error: "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r4)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dd3.a.run():void");
    }
}
