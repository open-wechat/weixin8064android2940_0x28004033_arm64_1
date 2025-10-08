package aj1;

import android.bluetooth.BluetoothDevice;

/* loaded from: classes8.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f3920d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3921e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f3922f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m0 f3923g;

    public j0(m0 m0Var, BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        this.f3923g = m0Var;
        this.f3920d = bluetoothDevice;
        this.f3921e = i16;
        this.f3922f = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = 0;
        while (true) {
            m0 m0Var = this.f3923g;
            if (i16 >= m0Var.f3935b.size()) {
                return;
            }
            g gVar = (g) ((l0) m0Var.f3935b.get(i16));
            gVar.getClass();
            BluetoothDevice bluetoothDevice = this.f3920d;
            bluetoothDevice.getName();
            bluetoothDevice.getAddress();
            ew1.i.h(bluetoothDevice.getAddress());
            gVar.f3880a.f3911d.post(new e(gVar, bluetoothDevice, this.f3921e, this.f3922f));
            i16++;
        }
    }
}
