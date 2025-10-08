package com.tencent.liteav.audio2.route;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.media.AudioManager;
import android.os.Process;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.util.List;

/* loaded from: classes13.dex */
public final class b implements BluetoothProfile.ServiceListener {

    /* renamed from: a, reason: collision with root package name */
    final BluetoothAdapter f27803a;

    /* renamed from: b, reason: collision with root package name */
    BluetoothProfile f27804b = null;

    /* renamed from: c, reason: collision with root package name */
    final Object f27805c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final Context f27806d;

    /* renamed from: e, reason: collision with root package name */
    private AudioManager f27807e;

    public b(Context context) {
        this.f27806d = context;
        BluetoothAdapter bluetoothAdapterC = c();
        this.f27803a = bluetoothAdapterC;
        if (bluetoothAdapterC != null) {
            try {
                bluetoothAdapterC.getProfileProxy(context, this, 1);
            } catch (Throwable th6) {
                Log.w("BluetoothHeadsetListener", "Get profile proxy exception " + th6.getMessage(), new Object[0]);
            }
        } else {
            Log.i("BluetoothHeadsetListener", "Bluetooth adapter is null", new Object[0]);
        }
        this.f27807e = (AudioManager) this.f27806d.getSystemService("audio");
    }

    private static BluetoothAdapter c() {
        try {
            return BluetoothAdapter.getDefaultAdapter();
        } catch (Throwable th6) {
            Log.w("BluetoothHeadsetListener", "Get default adapter exception " + th6.getMessage(), new Object[0]);
            return null;
        }
    }

    private List<BluetoothDevice> d() {
        try {
            return this.f27804b.getConnectedDevices();
        } catch (Throwable th6) {
            Log.w("BluetoothHeadsetListener", "Get connected devices exception " + th6.getMessage(), new Object[0]);
            return null;
        }
    }

    private boolean e() {
        try {
            return this.f27803a.isEnabled();
        } catch (Throwable th6) {
            Log.w("BluetoothHeadsetListener", "Get bluetooth adapter status exception " + th6.getMessage(), new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f A[Catch: all -> 0x0094, TryCatch #1 {all -> 0x0094, blocks: (B:19:0x0056, B:21:0x005f, B:23:0x006a, B:25:0x0074, B:28:0x007c, B:29:0x007f, B:31:0x0087, B:33:0x008d), top: B:48:0x0056, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007f A[Catch: all -> 0x0094, TryCatch #1 {all -> 0x0094, blocks: (B:19:0x0056, B:21:0x005f, B:23:0x006a, B:25:0x0074, B:28:0x007c, B:29:0x007f, B:31:0x0087, B:33:0x008d), top: B:48:0x0056, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a() {
        /*
            r9 = this;
            android.bluetooth.BluetoothAdapter r0 = r9.f27803a
            r1 = 0
            if (r0 == 0) goto Lc5
            boolean r0 = r9.e()
            if (r0 != 0) goto Ld
            goto Lc5
        Ld:
            java.lang.Object r0 = r9.f27805c
            monitor-enter(r0)
            android.bluetooth.BluetoothProfile r2 = r9.f27804b     // Catch: java.lang.Throwable -> Lc2
            if (r2 != 0) goto L56
            java.lang.String r2 = "BluetoothHeadsetListener"
            java.lang.String r3 = "mBluetoothHeadsetProfile is null ,wait for 1000ms"
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L25
            com.tencent.liteav.base.Log.i(r2, r3, r4)     // Catch: java.lang.Throwable -> L25
            java.lang.Object r2 = r9.f27805c     // Catch: java.lang.Throwable -> L25
            r3 = 1000(0x3e8, double:4.94E-321)
            r2.wait(r3)     // Catch: java.lang.Throwable -> L25
            goto L3f
        L25:
            r2 = move-exception
            java.lang.String r3 = "BluetoothHeadsetListener"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r5 = "Wait exception "
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> Lc2
            r4.append(r2)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> Lc2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lc2
            com.tencent.liteav.base.Log.w(r3, r2, r4)     // Catch: java.lang.Throwable -> Lc2
        L3f:
            android.bluetooth.BluetoothProfile r2 = r9.f27804b     // Catch: java.lang.Throwable -> Lc2
            if (r2 != 0) goto L4d
            java.lang.String r2 = "BluetoothHeadsetListener"
            java.lang.String r3 = "mBluetoothHeadsetProfile is still null"
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lc2
            com.tencent.liteav.base.Log.i(r2, r3, r4)     // Catch: java.lang.Throwable -> Lc2
            goto L56
        L4d:
            java.lang.String r2 = "BluetoothHeadsetListener"
            java.lang.String r3 = "mBluetoothHeadsetProfile service is connected now"
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lc2
            com.tencent.liteav.base.Log.i(r2, r3, r4)     // Catch: java.lang.Throwable -> Lc2
        L56:
            int r2 = com.tencent.liteav.base.system.LiteavSystemInfo.getSystemOSVersionInt()     // Catch: java.lang.Throwable -> L94
            r3 = 30
            r4 = 1
            if (r2 <= r3) goto L7f
            android.media.AudioManager r2 = r9.f27807e     // Catch: java.lang.Throwable -> L94
            r3 = 2
            android.media.AudioDeviceInfo[] r2 = r2.getDevices(r3)     // Catch: java.lang.Throwable -> L94
            int r3 = r2.length     // Catch: java.lang.Throwable -> L94
            r5 = r1
        L68:
            if (r5 >= r3) goto Lae
            r6 = r2[r5]     // Catch: java.lang.Throwable -> L94
            int r7 = r6.getType()     // Catch: java.lang.Throwable -> L94
            r8 = 8
            if (r7 == r8) goto Laf
            int r6 = r6.getType()     // Catch: java.lang.Throwable -> L94
            r7 = 7
            if (r6 != r7) goto L7c
            goto Laf
        L7c:
            int r5 = r5 + 1
            goto L68
        L7f:
            android.content.Context r2 = r9.f27806d     // Catch: java.lang.Throwable -> L94
            boolean r2 = a(r2)     // Catch: java.lang.Throwable -> L94
            if (r2 == 0) goto Lae
            java.util.List r2 = r9.d()     // Catch: java.lang.Throwable -> L94
            if (r2 == 0) goto Lae
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L94
            if (r2 <= 0) goto Lae
            goto Laf
        L94:
            r2 = move-exception
            java.lang.String r3 = "BluetoothHeadsetListener"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r5 = "get connected bluetooth devices failed."
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> Lc2
            r4.append(r2)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Throwable -> Lc2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> Lc2
            com.tencent.liteav.base.Log.e(r3, r2, r4)     // Catch: java.lang.Throwable -> Lc2
        Lae:
            r4 = r1
        Laf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc2
            java.lang.String r0 = "BluetoothHeadsetListener"
            java.lang.String r2 = "find bluetooth device "
            java.lang.String r3 = java.lang.String.valueOf(r4)
            java.lang.String r2 = r2.concat(r3)
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.liteav.base.Log.i(r0, r2, r1)
            return r4
        Lc2:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lc2
            throw r1
        Lc5:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.audio2.route.b.a():boolean");
    }

    public final void b() {
        try {
            this.f27803a.closeProfileProxy(1, this.f27804b);
        } catch (Throwable th6) {
            Log.w("BluetoothHeadsetListener", "Close profile proxy exception " + th6.getMessage(), new Object[0]);
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceConnected(int i16, BluetoothProfile bluetoothProfile) {
        BluetoothProfile bluetoothProfile2;
        if (i16 != 1) {
            return;
        }
        synchronized (this.f27805c) {
            if (this.f27803a != null && (bluetoothProfile2 = this.f27804b) != null) {
                Log.i("BluetoothHeadsetListener", "Bluetooth Headset proxy changed from %s to %s", bluetoothProfile2, bluetoothProfile);
                b();
            }
            this.f27804b = bluetoothProfile;
            this.f27805c.notifyAll();
        }
    }

    @Override // android.bluetooth.BluetoothProfile.ServiceListener
    public final void onServiceDisconnected(int i16) {
        if (i16 != 1) {
            return;
        }
        synchronized (this.f27805c) {
            if (this.f27803a != null && this.f27804b != null) {
                b();
                this.f27804b = null;
            }
        }
    }

    public static boolean a(Context context) {
        if (context == null || LiteavSystemInfo.getSystemOSVersionInt() < 31) {
            return true;
        }
        try {
            return context.checkPermission("android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th6) {
            Log.w("BluetoothHeadsetListener", "checkPermission exception " + th6.getMessage(), new Object[0]);
            return true;
        }
    }
}
