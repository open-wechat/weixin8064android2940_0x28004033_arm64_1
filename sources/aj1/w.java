package aj1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.concurrent.locks.ReentrantLock;
import yv1.l1;
import yv1.v1;

/* loaded from: classes10.dex */
public class w extends f0 {

    /* renamed from: a */
    public final /* synthetic */ a0 f3974a;

    public w(a0 a0Var) {
        this.f3974a = a0Var;
    }

    @Override // aj1.f0
    public void a(long j16, boolean z16, long j17) {
        ew1.i.f(j16);
        v vVar = new v(this, j16, z16, j17);
        a0 a0Var = this.f3974a;
        ReentrantLock reentrantLock = a0Var.f3857d;
        reentrantLock.lock();
        vVar.run();
        reentrantLock.unlock();
        a0Var.f3862i.size();
    }

    @Override // aj1.f0
    public void b(long j16, boolean z16) {
        ew1.i.f(j16);
        z zVar = this.f3974a.f3855b;
        if (zVar != null) {
            l1 l1Var = (l1) zVar;
            l1Var.getClass();
            v1 v1Var = new v1(null);
            v1Var.f439993a = j16;
            if (z16) {
                v1Var.f439994b = 0;
                v1Var.f439995c = 0;
            } else {
                v1Var.f439994b = -1;
                v1Var.f439995c = -1;
            }
            v1Var.f439996d = "";
            q3 q3Var = l1Var.f439930a.f439874p;
            if (q3Var.sendMessage(q3Var.obtainMessage(11, v1Var))) {
                return;
            }
            m2.e("MicroMsg.exdevice.RemoteBTDeviceAdapter", "mHandler.sendMessage failed!!!, message what = %d", 11);
        }
    }
}
