package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f3950d;

    public r(t tVar) {
        this.f3950d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.exdevice.BluetoothLESession", "Connected timeout!!!", null);
        t tVar = this.f3950d;
        if (3 == tVar.f3967p) {
            m2.s("MicroMsg.exdevice.BluetoothLESession", "Bluetooth device is aready disconnet or close, just leave", null);
            return;
        }
        tVar.f3960i.removeCallbacks(tVar.f3962k);
        tVar.f3967p = 2;
        j jVar = tVar.f3956e;
        if (jVar != null) {
            jVar.f3908a.a(tVar.f3952a, false);
        }
    }
}
