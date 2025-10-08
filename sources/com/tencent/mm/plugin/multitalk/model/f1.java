package com.tencent.mm.plugin.multitalk.model;

import android.content.BroadcastReceiver;

/* loaded from: classes13.dex */
public class f1 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f141150a;

    public f1(v0 v0Var) {
        this.f141150a = v0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a1, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.String] */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r5, android.content.Intent r6) {
        /*
            r4 = this;
            com.tencent.mm.plugin.multitalk.model.v0 r5 = r4.f141150a
            boolean r0 = r5.x()
            if (r0 != 0) goto L9
            return
        L9:
            java.lang.String r0 = r6.getAction()
            java.lang.String r1 = "android.net.conn.CONNECTIVITY_CHANGE"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L29
            com.tencent.mm.sdk.platformtools.q3 r6 = r5.f141371t1
            r0 = 0
            r6.removeCallbacksAndMessages(r0)
            com.tencent.mm.sdk.platformtools.q3 r5 = r5.f141371t1
            com.tencent.mm.plugin.multitalk.model.c1 r6 = new com.tencent.mm.plugin.multitalk.model.c1
            r6.<init>(r4)
            r0 = 8000(0x1f40, double:3.9525E-320)
            r5.postDelayed(r6, r0)
            goto Ld0
        L29:
            java.lang.String r5 = "state"
            java.lang.String r5 = r6.getStringExtra(r5)
            r6 = 2
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L53
            java.lang.String r2 = "IDLE"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L40
            r6 = r1
            goto Lae
        L40:
            java.lang.String r2 = "RINGING"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L4a
            r6 = r0
            goto Lae
        L4a:
            java.lang.String r2 = "OFFHOOK"
            boolean r5 = r5.equals(r2)
            if (r5 == 0) goto L53
            goto Lae
        L53:
            java.lang.String r5 = "MicroMsg.PhoneStatusWatcher"
            r2 = 31
            boolean r2 = eo.h.a(r2)     // Catch: java.lang.Throwable -> L92
            if (r2 != 0) goto L83
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L92
            android.content.pm.ApplicationInfo r2 = r2.getApplicationInfo()     // Catch: java.lang.Throwable -> L92
            int r2 = r2.targetSdkVersion     // Catch: java.lang.Throwable -> L92
            r3 = 30
            if (r2 > r3) goto L6a
            goto L83
        L6a:
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L92
            java.lang.String r3 = "audio"
            java.lang.Object r2 = r2.getSystemService(r3)     // Catch: java.lang.Throwable -> L92
            android.media.AudioManager r2 = (android.media.AudioManager) r2     // Catch: java.lang.Throwable -> L92
            int r3 = r2.getMode()     // Catch: java.lang.Throwable -> L92
            if (r3 != r0) goto L7c
            r6 = r0
            goto La1
        L7c:
            int r0 = r2.getMode()     // Catch: java.lang.Throwable -> L92
            if (r0 != r6) goto La0
            goto La1
        L83:
            android.content.Context r6 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Throwable -> L92
            java.lang.String r0 = "phone"
            java.lang.Object r6 = r6.getSystemService(r0)     // Catch: java.lang.Throwable -> L92
            android.telephony.TelephonyManager r6 = (android.telephony.TelephonyManager) r6     // Catch: java.lang.Throwable -> L92
            int r6 = r6.getCallState()     // Catch: java.lang.Throwable -> L92
            goto La1
        L92:
            r6 = move-exception
            java.lang.Throwable r6 = r6.fillInStackTrace()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r0 = "getCallingState failed %s,"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r0, r6)
        La0:
            r6 = r1
        La1:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "calling state: %d"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r1, r0)
        Lae:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            java.lang.String r0 = "MicroMsg.MT.MultiTalkManager"
            java.lang.String r1 = "phone state %d"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)
            if (r6 != 0) goto Lc8
            com.tencent.mm.plugin.multitalk.model.d1 r5 = new com.tencent.mm.plugin.multitalk.model.d1
            r5.<init>(r4)
            com.tencent.mm.sdk.platformtools.x3.h(r5)
            goto Ld0
        Lc8:
            com.tencent.mm.plugin.multitalk.model.e1 r5 = new com.tencent.mm.plugin.multitalk.model.e1
            r5.<init>(r4)
            com.tencent.mm.sdk.platformtools.x3.h(r5)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitalk.model.f1.onReceive(android.content.Context, android.content.Intent):void");
    }
}
