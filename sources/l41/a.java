package l41;

import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanResultCompat;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ScanResultCompat f295640a;

    public a(ScanResultCompat theResult) {
        kotlin.jvm.internal.o.g(theResult, "theResult");
        this.f295640a = theResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            if (r5 != r6) goto L4
            return r0
        L4:
            java.lang.Class<l41.a> r1 = l41.a.class
            if (r6 == 0) goto Ld
            java.lang.Class r2 = r6.getClass()
            goto Le
        Ld:
            r2 = 0
        Le:
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.BleScanPrinter.Companion.ScanResult"
            kotlin.jvm.internal.o.e(r6, r1)
            l41.a r6 = (l41.a) r6
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanResultCompat r1 = r5.f295640a
            android.bluetooth.BluetoothDevice r3 = r1.a()
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanResultCompat r6 = r6.f295640a
            android.bluetooth.BluetoothDevice r4 = r6.a()
            boolean r3 = l41.w.b(r3, r4)
            if (r3 == 0) goto L4c
            l41.z r1 = r1.f75603e
            l41.z r6 = r6.f75603e
            if (r1 != 0) goto L37
            if (r6 == 0) goto L45
        L37:
            if (r1 == 0) goto L47
            if (r6 == 0) goto L47
            byte[] r1 = r1.f295683g
            byte[] r6 = r6.f295683g
            boolean r6 = java.util.Arrays.equals(r1, r6)
            if (r6 == 0) goto L47
        L45:
            r6 = r0
            goto L48
        L47:
            r6 = r2
        L48:
            if (r6 == 0) goto L4c
            r6 = r0
            goto L4d
        L4c:
            r6 = r2
        L4d:
            if (r6 != 0) goto L50
            return r2
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l41.a.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        Object[] objArr = new Object[2];
        ScanResultCompat scanResultCompat = this.f295640a;
        objArr[0] = scanResultCompat.a();
        z zVar = scanResultCompat.f75603e;
        objArr[1] = Integer.valueOf(Arrays.hashCode(zVar != null ? zVar.f295683g : null));
        return Arrays.hashCode(objArr);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("{rssi: ");
        ScanResultCompat scanResultCompat = this.f295640a;
        sb6.append(scanResultCompat.f75604f);
        sb6.append(", timestampNanos: ");
        sb6.append(scanResultCompat.f75605g);
        sb6.append('}');
        return sb6.toString();
    }
}
