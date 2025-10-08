package dj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d extends cj1.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f211889a;

    public d(n nVar) {
        this.f211889a = nVar;
    }

    @Override // cj1.c
    public void a(long j16, boolean z16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BC onConnected*** SessionId = " + j16 + " Connected = " + z16, null);
        nh5.a.g(null, n.a(this.f211889a, 4, 1, 0, new i(j16, z16)));
    }

    @Override // cj1.c
    public void b(long j16, int i16, String str) {
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BC onError*** SessionId = " + j16 + " errorCode = " + i16 + " errorInfo = " + str, null);
        nh5.a.g(null, n.a(this.f211889a, 5, 1, 0, new j(j16, i16, str)));
    }

    @Override // cj1.c
    public void c(long j16, boolean z16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BC onSend*** SessionId = " + j16 + " success = " + z16, null);
        nh5.a.g(null, n.a(this.f211889a, 0, 1, 0, new m(j16, z16)));
    }
}
