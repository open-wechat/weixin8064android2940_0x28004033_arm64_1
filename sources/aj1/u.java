package aj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import yv1.l1;
import yv1.u1;

/* loaded from: classes10.dex */
public class u implements m {

    /* renamed from: a */
    public final /* synthetic */ a0 f3969a;

    public u(a0 a0Var) {
        this.f3969a = a0Var;
    }

    @Override // aj1.m
    public void a() {
        a0 a0Var = this.f3969a;
        z zVar = a0Var.f3855b;
        if (zVar != null) {
            l1 l1Var = (l1) zVar;
            l1Var.getClass();
            u1 u1Var = new u1(null);
            u1Var.f439981a = true;
            u1Var.f439982b = null;
            u1Var.f439983c = null;
            u1Var.f439984d = 0;
            u1Var.f439985e = null;
            q3 q3Var = l1Var.f439930a.f439874p;
            if (!q3Var.sendMessage(q3Var.obtainMessage(13, u1Var))) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, message what = %d", 13);
            }
        } else {
            m2.s("MicroMsg.exdevice.BluetoothLESimpleManager", "no SimpleBLEManagerCallback", null);
        }
        a0Var.f3861h.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    @Override // aj1.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.bluetooth.BluetoothDevice r16, int r17, byte[] r18) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: aj1.u.b(android.bluetooth.BluetoothDevice, int, byte[]):void");
    }
}
