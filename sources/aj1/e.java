package aj1;

import android.bluetooth.BluetoothDevice;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BluetoothDevice f3874d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3875e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f3876f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f3877g;

    public e(g gVar, BluetoothDevice bluetoothDevice, int i16, byte[] bArr) {
        this.f3877g = gVar;
        this.f3874d = bluetoothDevice;
        this.f3875e = i16;
        this.f3876f = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        j.a(this.f3877g.f3880a, this.f3874d, this.f3875e, this.f3876f);
    }
}
