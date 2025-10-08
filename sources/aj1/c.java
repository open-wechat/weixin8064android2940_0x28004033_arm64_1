package aj1;

import android.bluetooth.BluetoothDevice;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f3867d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3868e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f3869f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f3870g;

    public c(d dVar, BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        this.f3870g = dVar;
        this.f3867d = bluetoothDevice;
        this.f3868e = i16;
        this.f3869f = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        j.a(this.f3870g.f3872a, this.f3867d, this.f3868e, this.f3869f);
    }
}
