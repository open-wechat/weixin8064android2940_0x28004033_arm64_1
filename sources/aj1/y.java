package aj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f3977e;

    public y(a0 a0Var, long j16) {
        this.f3977e = a0Var;
        this.f3976d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0Var = this.f3977e;
        HashMap map = a0Var.f3862i;
        long j16 = this.f3976d;
        h0 h0Var = (h0) map.remove(Long.valueOf(j16));
        if (h0Var == null) {
            m2.s("MicroMsg.exdevice.BluetoothLESimpleManager", "session not found! maybe ui don't handle session disconnect event correctly.", null);
            return;
        }
        m2.j("MicroMsg.exdevice.BluetoothLESimpleSession", "------close------, mac=%s, name=%s", ew1.i.f(h0Var.f3883a), ej1.a.c(h0Var.f3884b));
        q3 q3Var = h0Var.f3889g;
        if (!q3Var.sendMessage(q3Var.obtainMessage(2))) {
            m2.e("MicroMsg.exdevice.BluetoothLESimpleSession", "SendMessage Failed!!! MessageWhat = %d", 2);
        }
        a0Var.f3863j.put(Long.valueOf(j16), Boolean.TRUE);
    }
}
