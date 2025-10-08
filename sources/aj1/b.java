package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f3865d;

    public b(j jVar) {
        this.f3865d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f3865d.f3913f = false;
        this.f3865d.b(false);
        m2.j("MicroMsg.exdevice.BluetoothLEManager", "Time out for discovering. Stop it", null);
        this.f3865d.e();
        h hVar = this.f3865d.f3908a;
        if (hVar != null) {
            m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BLE onDiscoverFinished***", null);
            dj1.n nVar = ((dj1.e) hVar).f211890a;
            nVar.f211908e.clear();
            nh5.a.g(null, dj1.n.a(nVar, 2, 0, 0, null));
        }
    }
}
