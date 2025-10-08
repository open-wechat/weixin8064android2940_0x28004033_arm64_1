package aj1;

import android.bluetooth.BluetoothDevice;

/* loaded from: classes10.dex */
public class d implements m {

    /* renamed from: a */
    public final /* synthetic */ j f3872a;

    public d(j jVar) {
        this.f3872a = jVar;
    }

    @Override // aj1.m
    public void a() {
    }

    @Override // aj1.m
    public void b(BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        bluetoothDevice.getName();
        bluetoothDevice.getAddress();
        ew1.i.h(bluetoothDevice.getAddress());
        this.f3872a.f3911d.post(new c(this, bluetoothDevice, i16, bArr));
    }
}
