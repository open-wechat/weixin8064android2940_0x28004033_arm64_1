package aj1;

import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes8.dex */
public class i0 extends f8 {

    /* renamed from: h */
    public final /* synthetic */ boolean f3905h;

    /* renamed from: i */
    public final /* synthetic */ l0 f3906i;

    /* renamed from: j */
    public final /* synthetic */ m0 f3907j;

    public i0(m0 m0Var, boolean z16, l0 l0Var) {
        this.f3907j = m0Var;
        this.f3905h = z16;
        this.f3906i = l0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0042  */
    @Override // com.tencent.mm.sdk.platformtools.f8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b() {
        /*
            r15 = this;
            aj1.m0 r0 = r15.f3907j
            android.content.Context r1 = r0.f3934a
            r2 = 0
            r3 = 0
            java.lang.String r4 = "MicroMsg.exdevice.NewBluetoothLEScanner"
            if (r1 != 0) goto L11
            java.lang.String r1 = "not found context"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r3)
            r1 = r2
            goto L1b
        L11:
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r5 = "android.hardware.bluetooth_le"
            boolean r1 = r1.hasSystemFeature(r5)
        L1b:
            if (r1 != 0) goto L25
            java.lang.String r0 = "this phone is not support BLE"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r3)
            goto Lce
        L25:
            android.bluetooth.le.BluetoothLeScanner r1 = r0.f3938e
            if (r1 != 0) goto L42
            android.bluetooth.BluetoothManager r1 = r0.f3937d
            android.bluetooth.BluetoothAdapter r1 = r1.getAdapter()
            if (r1 == 0) goto L3b
            android.bluetooth.le.BluetoothLeScanner r1 = r1.getBluetoothLeScanner()
            r0.f3938e = r1
            if (r1 != 0) goto L42
            goto Lce
        L3b:
            java.lang.String r0 = "not found BluetoothScannner"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r3)
            goto Lce
        L42:
            boolean r1 = ej1.a.e()
            r5 = 1
            if (r1 != 0) goto L50
            java.lang.String r0 = "Bluetooth state off"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            goto Lcd
        L50:
            boolean r1 = r15.f3905h
            aj1.l0 r6 = r15.f3906i
            if (r1 == 0) goto L9c
            java.lang.String r1 = "[BluetoothTrace] start scan"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r3)
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            java.lang.String r7 = "[BluetoothTrace] ble scan stacktrace"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r7, r2)
            boolean r1 = r0.f3936c
            if (r1 == 0) goto L74
            java.lang.String r1 = "ble has scan. just add callback and return"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r1, r3)
            r0.a(r6)
            goto Lcd
        L74:
            android.bluetooth.le.BluetoothLeScanner r7 = r0.f3938e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
            java.util.Collections.reverse(r1)
            java.lang.Object[] r8 = r1.toArray()
            java.lang.String r9 = "com/tencent/mm/plugin/bluetooth/sdk/ble/NewBluetoothLEScanner"
            java.lang.String r10 = "scanImpl"
            java.lang.String r11 = "(ZLcom/tencent/mm/plugin/bluetooth/sdk/ble/NewBluetoothLEScanner$NewBleScanCallback;)Z"
            java.lang.String r12 = "android/bluetooth/le/BluetoothLeScanner"
            java.lang.String r13 = "startScan"
            java.lang.String r14 = "(Landroid/bluetooth/le/ScanCallback;)V"
            ie0.a.k(r7, r8, r9, r10, r11, r12, r13, r14)
            r0.a(r6)
            r0.f3936c = r5
            goto Lcd
        L9c:
            boolean r1 = r0.f3936c
            java.util.ArrayList r7 = r0.f3935b
            if (r1 != 0) goto Lb5
            int r0 = r7.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "scan haven't started. just return, callback size = %d"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r1, r0)
            goto Lcd
        Lb5:
            if (r6 != 0) goto Lbd
            java.lang.String r1 = "callback is null"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r3)
            goto Lc0
        Lbd:
            r7.remove(r6)
        Lc0:
            int r1 = r7.size()
            if (r1 > 0) goto Lcd
            android.bluetooth.le.BluetoothLeScanner r1 = r0.f3938e
            r1.stopScan(r0)
            r0.f3936c = r2
        Lcd:
            r2 = r5
        Lce:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: aj1.i0.b():java.lang.Object");
    }
}
