package dj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class e extends aj1.h {

    /* renamed from: a */
    public final /* synthetic */ n f211890a;

    public e(n nVar) {
        this.f211890a = nVar;
    }

    @Override // aj1.h
    public void a(long j16, boolean z16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BLE onConnected*** SessionId = " + j16 + " Connected = " + z16, null);
        nh5.a.g(null, n.a(this.f211890a, 4, 0, 0, new i(j16, z16)));
    }

    @Override // aj1.h
    public void b(long j16, boolean z16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKManager", "***BLE onSend*** SessionId = " + j16 + " success = " + z16, null);
        nh5.a.g(null, n.a(this.f211890a, 0, 0, 0, new m(j16, z16)));
    }
}
