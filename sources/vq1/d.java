package vq1;

import android.net.ConnectivityManager;

/* loaded from: classes12.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f385451d;

    public d(ConnectivityManager connectivityManager) {
        this.f385451d = connectivityManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r3 = this;
            android.net.ConnectivityManager r0 = r3.f385451d
            android.net.Network r1 = r0.getActiveNetwork()
            r2 = 0
            if (r1 == 0) goto L1d
            android.net.NetworkCapabilities r0 = r0.getNetworkCapabilities(r1)
            if (r0 == 0) goto L19
            r1 = 12
            boolean r0 = r0.hasCapability(r1)
            r1 = 1
            if (r0 != r1) goto L19
            goto L1a
        L19:
            r1 = r2
        L1a:
            if (r1 == 0) goto L1d
            return
        L1d:
            xq1.g r0 = xq1.g.f426907a
            java.util.concurrent.atomic.AtomicBoolean r0 = xq1.g.f426908b
            r0.set(r2)
            java.lang.String r0 = "MicroMsg.CgiReportService"
            java.lang.String r1 = "net work onLost"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vq1.d.run():void");
    }
}
