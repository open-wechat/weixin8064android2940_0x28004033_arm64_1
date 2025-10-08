package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f3949d;

    public q(t tVar) {
        this.f3949d = tVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e("MicroMsg.exdevice.BluetoothLESession", "Write descriptor timeout!!!", null);
        t tVar = this.f3949d;
        if (3 == tVar.f3967p) {
            m2.s("MicroMsg.exdevice.BluetoothLESession", "Bluetooth device is aready disconnet or close, just leave", null);
            return;
        }
        tVar.f3960i.removeCallbacks(tVar.f3963l);
        tVar.f3967p = 2;
        j jVar = tVar.f3956e;
        if (jVar != null) {
            jVar.f3908a.a(tVar.f3952a, false);
        }
    }
}
