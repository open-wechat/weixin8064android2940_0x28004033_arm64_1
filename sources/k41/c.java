package k41;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public abstract class c implements h41.l {

    /* renamed from: a, reason: collision with root package name */
    public h41.k f286112a;

    /* renamed from: b, reason: collision with root package name */
    public h41.d f286113b;

    /* renamed from: c, reason: collision with root package name */
    public d f286114c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f286115d = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f286116e = new a(this);

    /* renamed from: f, reason: collision with root package name */
    public boolean f286117f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f286118g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f286119h;

    /* renamed from: i, reason: collision with root package name */
    public long f286120i;

    /* renamed from: j, reason: collision with root package name */
    public final long f286121j;

    /* renamed from: k, reason: collision with root package name */
    public m f286122k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f286123l;

    /* renamed from: m, reason: collision with root package name */
    public final int f286124m;

    public c() {
        g41.b.a().getClass();
        this.f286117f = false;
        g41.b.a().getClass();
        this.f286118g = true;
        g41.b.a().getClass();
        this.f286119h = true;
        g41.b.a().getClass();
        this.f286120i = 33000L;
        g41.b.a().getClass();
        this.f286121j = 10;
        this.f286123l = false;
        this.f286124m = hashCode();
    }

    @Override // h41.l
    public void a(BluetoothGatt bluetoothGatt, int i16, int i17) {
    }

    @Override // h41.l
    public void b(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
    }

    @Override // h41.l
    public void c(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i16) {
    }

    @Override // h41.l
    public void d(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
    }

    @Override // h41.l
    public void e(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
    }

    @Override // h41.l
    public void f(BluetoothGatt bluetoothGatt, int i16) {
    }

    @Override // h41.l
    public void g(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i16) {
    }

    @Override // h41.l
    public void h(BluetoothGatt bluetoothGatt, int i16, int i17) {
    }

    @Override // h41.l
    public void i(BluetoothGatt bluetoothGatt, int i16, int i17) {
    }

    @Override // h41.l
    public void j(BluetoothGatt bluetoothGatt, int i16) {
    }

    public void k() {
        nh5.a.d(null, this.f286112a);
        nh5.a.d(null, this.f286113b);
        nh5.a.d(null, this.f286114c);
        this.f286115d.postDelayed(this.f286116e, this.f286120i);
        l();
    }

    public abstract void l();

    public void m() {
        this.f286115d.removeCallbacks(this.f286116e);
        this.f286123l = true;
        o(this.f286122k);
        h41.d dVar = this.f286113b;
        Object obj = this.f286122k;
        dVar.getClass();
        Object[] objArr = new Object[2];
        objArr[0] = this;
        if (obj == null) {
            obj = "";
        }
        objArr[1] = obj;
        m2.j("MicroMsg.Ble.BleConnectDispatcher", "actionCompleteCallback action:%s result:%s", objArr);
        if (this.f286119h) {
            dVar.k();
            return;
        }
        List list = dVar.f258892c;
        if (list != null) {
            ((ArrayList) list).remove(this);
        } else {
            m2.j("MicroMsg.Ble.BleConnectDispatcher", "actionCompleteCallback, runActions is null", new Object[0]);
        }
    }

    public abstract String n();

    public void o(m mVar) {
    }

    public void p(m mVar) {
        this.f286122k = mVar;
        if (this.f286118g) {
            this.f286115d.post(new b(this, mVar));
        } else {
            this.f286114c.a(mVar);
        }
    }

    public String toString() {
        return "Action#" + this.f286124m + "{action='" + n() + "', debug=" + this.f286117f + ", mainThread=" + this.f286118g + ", serial=" + this.f286119h + '}';
    }
}
