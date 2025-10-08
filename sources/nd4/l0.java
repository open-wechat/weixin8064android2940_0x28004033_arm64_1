package nd4;

import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u7;

/* loaded from: classes13.dex */
public final class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f310449d;

    public l0(m0 m0Var) {
        this.f310449d = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0 m0Var = this.f310449d;
        if (m0Var.f310454b != null) {
            m2.o("MicroMsg.VoIP.VoIPAudioManager", "removeSensorCallBack", new Object[0]);
            SensorController sensorController = m0Var.f310454b;
            if (sensorController != null) {
                sensorController.a();
            }
            m0Var.f310454b = null;
            m0Var.f310460h = false;
            m0Var.f310461i = 0L;
            m0Var.f310459g = -1L;
        }
        u7 u7Var = m0Var.f310455c;
        if (u7Var != null) {
            u7Var.b();
        }
        m0Var.f310463k = -1L;
        m0Var.f310456d = -1L;
    }
}
