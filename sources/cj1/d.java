package cj1;

import com.tencent.mm.sdk.platformtools.m2;
import dj1.n;
import java.io.IOException;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f23988d;

    /* renamed from: e, reason: collision with root package name */
    public final long f23989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f23990f;

    public d(e eVar, long j16, long j17) {
        this.f23990f = eVar;
        this.f23988d = 0L;
        this.f23989e = 0L;
        this.f23988d = j16;
        this.f23989e = j17;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        long j16 = this.f23988d;
        e eVar = this.f23990f;
        eVar.getClass();
        f fVar = new f(j16);
        HashMap map = eVar.f23995c;
        f fVar2 = (f) map.remove(Long.valueOf(j16));
        if (fVar2 != null) {
            fVar2.a();
        }
        map.put(Long.valueOf(j16), fVar);
        c cVar = eVar.f23993a;
        if (cVar != null) {
            long j17 = this.f23988d;
            long j18 = this.f23989e;
            dj1.d dVar = (dj1.d) cVar;
            dVar.getClass();
            m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BC onSessionCreate*** sessionID = " + j16 + " deviceID = " + j17, null);
            nh5.a.g(null, n.a(dVar.f211889a, 6, 1, 0, new dj1.g(j16, j17, j18)));
        }
    }
}
