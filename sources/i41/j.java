package i41;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class j extends k41.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f266683n;

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f266684o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f266685p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f266686q;

    /* renamed from: r, reason: collision with root package name */
    public final String f266687r;

    /* renamed from: s, reason: collision with root package name */
    public i f266688s;

    public j(String deviceId, byte[] bArr, long j16, boolean z16, boolean z17) {
        o.g(deviceId, "deviceId");
        this.f266683n = deviceId;
        this.f266684o = bArr;
        this.f266685p = z16;
        this.f266686q = z17;
        this.f266687r = "MicroMsg.Ble.Action#" + hashCode();
        this.f286120i = j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // k41.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l() {
        /*
            r5 = this;
            boolean r0 = m41.b.b()
            java.lang.String r1 = "Bluetooth is not enable."
            java.lang.String r2 = r5.f266687r
            r3 = 0
            if (r0 != 0) goto L19
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r0)
            k41.m r0 = k41.m.f286148i
            r5.p(r0)
            r5.m()
            return
        L19:
            java.lang.String r0 = r5.f266683n
            boolean r4 = android.bluetooth.BluetoothAdapter.checkBluetoothAddress(r0)
            if (r4 != 0) goto L31
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "Invalid deviceId"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r0)
            k41.m r0 = k41.m.f286160u
            r5.p(r0)
            r5.m()
            return
        L31:
            android.bluetooth.BluetoothAdapter r4 = m41.b.d()
            if (r4 != 0) goto L45
            java.lang.Object[] r0 = new java.lang.Object[r3]
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r0)
            k41.m r0 = k41.m.f286148i
            r5.p(r0)
            r5.m()
            return
        L45:
            android.bluetooth.BluetoothDevice r0 = r4.getRemoteDevice(r0)
            boolean r1 = r5.f266685p
            if (r1 != 0) goto L6e
            java.util.Set r1 = r4.getBondedDevices()
            if (r1 == 0) goto L5b
            boolean r1 = r1.contains(r0)
            r4 = 1
            if (r4 != r1) goto L5b
            goto L5c
        L5b:
            r4 = r3
        L5c:
            if (r4 == 0) goto L6e
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "already paired"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r0)
            k41.m r0 = k41.m.f286144e
            r5.p(r0)
            r5.m()
            return
        L6e:
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r4 = "createBond"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r1)
            boolean r1 = r0.createBond()
            if (r1 != 0) goto L8f
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "startPairing is false"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r0)
            java.lang.String r0 = "createBond fail"
            k41.m r0 = k41.m.b(r0)
            r5.p(r0)
            r5.m()
            return
        L8f:
            h41.k r1 = r5.f286112a
            android.content.Context r1 = r1.f258904b
            if (r1 != 0) goto Lae
            java.lang.Object[] r0 = new java.lang.Object[r3]
            java.lang.String r1 = "context is null"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r0)
            k41.m r0 = new k41.m
            f51.d r1 = f51.f.f225949d
            r2 = 0
            r3 = -1
            java.lang.String r4 = "fail:internal error"
            r0.<init>(r3, r4, r1, r2)
            r5.p(r0)
            r5.m()
            return
        Lae:
            i41.i r2 = new i41.i
            r2.<init>(r5, r1, r0)
            r5.f266688s = r2
            i41.j r0 = r2.f266682c
            java.lang.String r0 = r0.f266687r
            java.lang.Object[] r1 = new java.lang.Object[r3]
            java.lang.String r3 = "pairReceiver.registerSelf"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r1)
            android.content.IntentFilter r0 = new android.content.IntentFilter
            r0.<init>()
            java.lang.String r1 = "android.bluetooth.device.action.PAIRING_REQUEST"
            r0.addAction(r1)
            java.lang.String r1 = "android.bluetooth.device.action.BOND_STATE_CHANGED"
            r0.addAction(r1)
            android.content.Context r1 = r2.f266680a
            r1.registerReceiver(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i41.j.l():void");
    }

    @Override // k41.c
    public String n() {
        return "PairAction";
    }

    @Override // k41.c
    public void o(k41.m mVar) {
        m2.j(this.f266687r, "onDone, result: " + mVar, new Object[0]);
        i iVar = this.f266688s;
        if (iVar != null) {
            m2.j(iVar.f266682c.f266687r, "pairReceiver.unregisterSelf", new Object[0]);
            iVar.f266680a.unregisterReceiver(iVar);
        }
        this.f266688s = null;
    }
}
