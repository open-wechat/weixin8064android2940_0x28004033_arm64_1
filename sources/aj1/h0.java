package aj1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class h0 {

    /* renamed from: t, reason: collision with root package name */
    public static int f3882t;

    /* renamed from: a, reason: collision with root package name */
    public final long f3883a;

    /* renamed from: b, reason: collision with root package name */
    public final BluetoothDevice f3884b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f3885c;

    /* renamed from: d, reason: collision with root package name */
    public BluetoothGatt f3886d;

    /* renamed from: e, reason: collision with root package name */
    public f0 f3887e;

    /* renamed from: f, reason: collision with root package name */
    public final a f3888f;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f3889g;

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f3890h;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f3891i;

    /* renamed from: j, reason: collision with root package name */
    public final Runnable f3892j;

    /* renamed from: n, reason: collision with root package name */
    public volatile int f3896n;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3900r;

    /* renamed from: l, reason: collision with root package name */
    public final LinkedList f3894l = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f3895m = false;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f3897o = new HashMap();

    /* renamed from: p, reason: collision with root package name */
    public long f3898p = 0;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f3899q = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final BluetoothGattCallback f3901s = new b0(this);

    /* renamed from: k, reason: collision with root package name */
    public final h0 f3893k = this;

    public h0(long j16, Context context, f0 f0Var) {
        this.f3887e = f0Var;
        this.f3885c = context;
        BluetoothAdapter adapter = ((BluetoothManager) context.getSystemService("bluetooth")).getAdapter();
        this.f3883a = j16;
        this.f3896n = 3;
        this.f3884b = adapter.getRemoteDevice(ew1.i.f(j16));
        this.f3888f = new a(20);
        this.f3900r = false;
        this.f3889g = new g0(ee5.b.a("BluetoothLESimpleSession_handlerThread"), this);
        this.f3890h = new c0(this);
        this.f3891i = new d0(this);
        this.f3892j = new e0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011b  */
    /* JADX WARN: Type inference failed for: r3v111 */
    /* JADX WARN: Type inference failed for: r3v115, types: [java.lang.Object[], yv1.l1] */
    /* JADX WARN: Type inference failed for: r3v116 */
    /* JADX WARN: Type inference failed for: r3v117 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v119 */
    /* JADX WARN: Type inference failed for: r3v120 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(aj1.h0 r22, android.bluetooth.BluetoothGattCharacteristic r23) {
        /*
            Method dump skipped, instructions count: 1379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aj1.h0.a(aj1.h0, android.bluetooth.BluetoothGattCharacteristic):void");
    }

    public boolean b() {
        m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "------connect------, mac=%s, name=%s", ew1.i.f(this.f3883a), ej1.a.c(this.f3884b));
        q3 q3Var = this.f3889g;
        return q3Var.sendMessage(q3Var.obtainMessage(0));
    }

    public void c() {
        m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "markSessionDisconnected, mac=%s, name=%s", ew1.i.f(this.f3883a), ej1.a.c(this.f3884b));
        this.f3896n = 2;
        this.f3889g.removeCallbacks(this.f3891i);
        this.f3889g.removeCallbacks(this.f3892j);
        d();
        e();
    }

    public final void d() {
        f0 f0Var = this.f3887e;
        BluetoothDevice bluetoothDevice = this.f3884b;
        long j16 = this.f3883a;
        if (f0Var == null) {
            m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "------notifySessionClose------ don't need to notify, mac=%s, name=%s", ew1.i.f(j16), ej1.a.c(bluetoothDevice));
            return;
        }
        m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "------notifySessionClose------, mac=%s, name=%s", ew1.i.f(j16), ej1.a.c(bluetoothDevice));
        f0 f0Var2 = this.f3887e;
        if (f0Var2 != null) {
            f0Var2.a(this.f3883a, false, this.f3898p);
        }
        this.f3887e = null;
    }

    public final void e() {
        BluetoothGatt bluetoothGatt = this.f3886d;
        BluetoothDevice bluetoothDevice = this.f3884b;
        long j16 = this.f3883a;
        if (bluetoothGatt == null) {
            m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "------releaseResources------ nothing to release, objid=%d, mac=%s, name=%s", Integer.valueOf(hashCode()), ew1.i.f(j16), ej1.a.c(bluetoothDevice));
            return;
        }
        f3882t--;
        m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "------releaseResources------, objid=%d, resourceCount=%d, mac=%s, name=%s", Integer.valueOf(hashCode()), Integer.valueOf(f3882t), ew1.i.f(j16), ej1.a.c(bluetoothDevice));
        this.f3900r = false;
        this.f3886d.close();
        this.f3889g.quitSafely();
        this.f3886d = null;
    }

    public final void f() {
        if (this.f3894l.isEmpty()) {
            this.f3895m = false;
            return;
        }
        bj1.a aVarB = bj1.a.b((byte[]) this.f3894l.pop());
        byte[] bArrA = aVarB.a();
        String str = aVarB.f16426e;
        int i16 = aVarB.f16427f;
        String strB = bj1.f.b(aVarB.f16425d);
        HashMap map = (HashMap) this.f3897o.get(strB);
        if (map == null) {
            m2.e("MicroMsg.exdevice.BluetoothLESimpleSession", "service(%s) not found, mac=%s, name=%s", strB, ew1.i.f(this.f3883a), ej1.a.c(this.f3884b));
            f0 f0Var = this.f3887e;
            if (f0Var != null) {
                f0Var.b(this.f3883a, false);
                return;
            }
            return;
        }
        BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) map.get(str);
        if (bluetoothGattCharacteristic == null) {
            Object[] objArr = new Object[3];
            if (str == null) {
                str = "null";
            }
            objArr[0] = str;
            objArr[1] = ew1.i.f(this.f3883a);
            objArr[2] = ej1.a.c(this.f3884b);
            m2.e("MicroMsg.exdevice.BluetoothLESimpleSession", "characteristic(%s) not found, mac=%s, name=%s", objArr);
            f0 f0Var2 = this.f3887e;
            if (f0Var2 != null) {
                f0Var2.b(this.f3883a, false);
                return;
            }
            return;
        }
        if (i16 != 8) {
            ew1.i.f(this.f3883a);
            ej1.a.c(this.f3884b);
            f0 f0Var3 = this.f3887e;
            if (f0Var3 != null) {
                f0Var3.b(this.f3883a, false);
                return;
            }
            return;
        }
        a aVar = this.f3888f;
        aVar.f3853d = bluetoothGattCharacteristic;
        if (bArrA == null) {
            aVar.f3850a = null;
            aVar.f3852c = 0;
            aVar.f3851b = 0;
        } else {
            byte[] bArr = new byte[bArrA.length];
            aVar.f3850a = bArr;
            System.arraycopy(bArrA, 0, bArr, 0, bArrA.length);
            aVar.f3852c = bArrA.length;
            aVar.f3851b = 0;
        }
        byte[] bArrA2 = this.f3888f.a();
        ew1.i.a(bArrA2);
        ew1.i.f(this.f3883a);
        ej1.a.c(this.f3884b);
        bluetoothGattCharacteristic.setValue(bArrA2);
        this.f3889g.postDelayed(this.f3890h, 5000L);
        if (this.f3886d.writeCharacteristic(bluetoothGattCharacteristic)) {
            this.f3895m = true;
            return;
        }
        m2.e("MicroMsg.exdevice.BluetoothLESimpleSession", "mBluetoothGatt.writeCharacteristic Failed!!!, mac=%s, name=%s", ew1.i.f(this.f3883a), ej1.a.c(this.f3884b));
        f0 f0Var4 = this.f3887e;
        if (f0Var4 != null) {
            f0Var4.b(this.f3883a, false);
        }
    }
}
