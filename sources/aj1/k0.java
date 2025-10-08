package aj1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f3928e;

    public k0(m0 m0Var, int i16) {
        this.f3928e = m0Var;
        this.f3927d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = 0;
        while (true) {
            m0 m0Var = this.f3928e;
            if (i16 >= m0Var.f3935b.size()) {
                return;
            }
            g gVar = (g) ((l0) m0Var.f3935b.get(i16));
            gVar.getClass();
            int i17 = this.f3927d;
            m2.j("MicroMsg.exdevice.BluetoothLEManager", "(API21)start ble scan failed, errorCode = %d", Integer.valueOf(i17));
            if (i17 != 1) {
                gVar.f3880a.f3911d.post(new f(gVar));
            }
            i16++;
        }
    }
}
