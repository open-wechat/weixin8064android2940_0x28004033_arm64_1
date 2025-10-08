package aj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import yv1.l1;
import yv1.q1;

/* loaded from: classes10.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f3971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3972f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w f3973g;

    public v(w wVar, long j16, boolean z16, long j17) {
        this.f3973g = wVar;
        this.f3970d = j16;
        this.f3971e = z16;
        this.f3972f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f3973g;
        HashMap map = wVar.f3974a.f3862i;
        long j16 = this.f3970d;
        h0 h0Var = (h0) map.get(Long.valueOf(j16));
        boolean z16 = this.f3971e;
        boolean z17 = !z16;
        if (h0Var == null && !z17) {
            m2.e("MicroMsg.exdevice.BluetoothLESimpleManager", "no seesion(mac=%s) found", ew1.i.f(j16));
            return;
        }
        z zVar = wVar.f3974a.f3855b;
        if (zVar != null) {
            l1 l1Var = (l1) zVar;
            l1Var.getClass();
            q1 q1Var = new q1(null);
            q1Var.f439958a = j16;
            q1Var.f439960c = z16 ? 2 : 4;
            q1Var.f439959b = 1;
            q1Var.f439961d = 0;
            q1Var.f439962e = this.f3972f;
            q3 q3Var = l1Var.f439930a.f439874p;
            if (!q3Var.sendMessage(q3Var.obtainMessage(9, q1Var))) {
                m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, message what = %d", 9);
            }
            if (z17) {
                ew1.i.f(j16);
            }
        }
        if (z17) {
            ew1.i.f(j16);
            wVar.f3974a.f3862i.remove(Long.valueOf(j16));
            wVar.f3974a.f3863j.remove(Long.valueOf(j16));
        }
    }
}
