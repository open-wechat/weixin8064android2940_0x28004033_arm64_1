package aj1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f3902d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3903e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f3904f;

    public i(j jVar, long j16, long j17) {
        this.f3904f = jVar;
        this.f3902d = 0L;
        this.f3903e = 0L;
        this.f3902d = j16;
        this.f3903e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f3904f;
        Context context = jVar.f3909b;
        long j16 = this.f3902d;
        t tVar = new t(j16, context, jVar);
        long j17 = tVar.f3952a;
        String strValueOf = String.valueOf(j17);
        m2.j("MicroMsg.exdevice.BluetoothLEManager", "BluetoothLESession hashCode = %d, macAddr = %d, mapKey = %s", Integer.valueOf(tVar.hashCode()), Long.valueOf(j16), strValueOf);
        HashMap map = jVar.f3910c;
        t tVar2 = (t) map.remove(strValueOf);
        if (tVar2 != null) {
            tVar2.a();
        }
        map.put(strValueOf, tVar);
        h hVar = jVar.f3908a;
        if (hVar != null) {
            long j18 = this.f3902d;
            long j19 = this.f3903e;
            dj1.e eVar = (dj1.e) hVar;
            eVar.getClass();
            m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BLE onSessionCreate*** sessionID = " + j17 + " deviceID = " + j18, null);
            nh5.a.g(null, dj1.n.a(eVar.f211890a, 6, 0, 0, new dj1.g(j17, j18, j19)));
        }
    }
}
