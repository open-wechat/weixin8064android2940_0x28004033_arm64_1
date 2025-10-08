package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes7.dex */
public final class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RoamServiceInitializer$wifiEventReceiver$1 f87196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f87197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Intent f87198f;

    public h2(RoamServiceInitializer$wifiEventReceiver$1 roamServiceInitializer$wifiEventReceiver$1, Context context, Intent intent) {
        this.f87196d = roamServiceInitializer$wifiEventReceiver$1;
        this.f87197e = context;
        this.f87198f = intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0098  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r9 = this;
            int r0 = com.tencent.mm.plugin.backup.roambackup.RoamServiceInitializer$wifiEventReceiver$1.f87136b
            com.tencent.mm.plugin.backup.roambackup.RoamServiceInitializer$wifiEventReceiver$1 r0 = r9.f87196d
            r0.getClass()
            android.content.Intent r1 = r9.f87198f
            java.lang.String r2 = r1.getAction()
            if (r2 == 0) goto Lf2
            int r3 = r2.hashCode()
            r4 = -1875733435(0xffffffff90329445, float:-3.5218533E-29)
            r5 = 0
            r6 = 0
            java.lang.String r7 = "MM.RoamBackup.RoamServiceInitializer"
            r8 = 1
            if (r3 == r4) goto L71
            r4 = -343630553(0xffffffffeb849d27, float:-3.2064068E26)
            if (r3 == r4) goto L24
            goto Lf2
        L24:
            java.lang.String r3 = "android.net.wifi.STATE_CHANGE"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L2e
            goto Lf2
        L2e:
            java.lang.String r2 = "networkInfo"
            android.os.Parcelable r1 = r1.getParcelableExtra(r2)
            if (r1 != 0) goto L3d
            java.lang.String r0 = "Fail to get network info from intent"
            com.tencent.mm.sdk.platformtools.m2.s(r7, r0, r6)
            goto Lf2
        L3d:
            android.net.NetworkInfo r1 = (android.net.NetworkInfo) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Affroam network change: type="
            r2.<init>(r3)
            int r3 = r1.getType()
            r2.append(r3)
            java.lang.String r3 = ", state="
            r2.append(r3)
            android.net.NetworkInfo$State r3 = r1.getState()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r6)
            int r2 = r1.getType()
            if (r2 == r8) goto L68
            goto Lf2
        L68:
            android.net.NetworkInfo$State r1 = r1.getState()
            android.net.NetworkInfo$State r2 = android.net.NetworkInfo.State.CONNECTED
            if (r1 != r2) goto L98
            goto L96
        L71:
            java.lang.String r3 = "android.net.wifi.WIFI_STATE_CHANGED"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L7b
            goto Lf2
        L7b:
            java.lang.String r2 = "wifi_state"
            int r1 = r1.getIntExtra(r2, r8)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Affroam network change: wifiState="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r6)
            r2 = 3
            if (r1 != r2) goto L98
        L96:
            r1 = r8
            goto L99
        L98:
            r1 = r5
        L99:
            if (r1 == 0) goto La4
            yg1.l r2 = yg1.l.f436611a
            android.content.Context r3 = r9.f87197e
            java.lang.String r2 = r2.a(r3)
            goto La6
        La4:
            java.lang.String r2 = ""
        La6:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Notify affroam network changed, isConnected="
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r4 = ", curSsid="
            r3.append(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r3, r6)
            if (r1 == 0) goto Ld7
            java.lang.String r3 = "<unknown ssid>"
            boolean r3 = kotlin.jvm.internal.o.b(r2, r3)
            if (r3 == 0) goto Ld1
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r2 = r2.toString()
        Ld1:
            kotlin.jvm.internal.o.d(r2)
            r0.f87137a = r2
            goto Ld9
        Ld7:
            java.lang.String r2 = r0.f87137a
        Ld9:
            kotlin.jvm.internal.o.d(r2)
            com.tencent.wechat.aff.affroam.e0 r0 = new com.tencent.wechat.aff.affroam.e0
            r0.<init>()
            r0.f202429g = r5
            r0.f202426d = r8
            r0.f202428f = r2
            r0.f202427e = r1
            com.tencent.mm.plugin.backup.roambackup.u r1 = com.tencent.mm.plugin.backup.roambackup.u.f87310a
            com.tencent.wechat.aff.affroam.t1 r1 = r1.d()
            r1.j(r0)
        Lf2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.backup.roambackup.h2.run():void");
    }
}
