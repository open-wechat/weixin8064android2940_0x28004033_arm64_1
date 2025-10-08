package aj1;

import android.bluetooth.BluetoothDevice;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BluetoothDevice f3929d;

    /* renamed from: e */
    public final /* synthetic */ int f3930e;

    /* renamed from: f */
    public final /* synthetic */ byte[] f3931f;

    /* renamed from: g */
    public final /* synthetic */ n f3932g;

    public l(n nVar, BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        this.f3932g = nVar;
        this.f3929d = bluetoothDevice;
        this.f3930e = i16;
        this.f3931f = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = 0;
        while (true) {
            n nVar = this.f3932g;
            if (i16 >= nVar.f3942e.size()) {
                return;
            }
            ((m) nVar.f3942e.get(i16)).b(this.f3929d, this.f3930e, this.f3931f);
            i16++;
        }
    }
}
