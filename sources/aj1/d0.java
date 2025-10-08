package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h0 f3873d;

    public d0(h0 h0Var) {
        this.f3873d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.exdevice.BluetoothLESimpleSession", "Connected timeout!!!, mac=%s, name=%s", ew1.i.f(this.f3873d.f3883a), ej1.a.c(this.f3873d.f3884b));
        if (3 == this.f3873d.f3896n) {
            m2.s("MicroMsg.exdevice.BluetoothLESimpleSession", "Bluetooth device is already disconnet or close, just leave", null);
        } else if (this.f3873d.f3896n == 1) {
            m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "Bluetooth device is already connected, just leave.", null);
        } else {
            this.f3873d.c();
        }
    }
}
