package nd4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u7;

/* loaded from: classes13.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f310416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f310417e;

    public h0(m0 m0Var, di5.l lVar) {
        this.f310416d = m0Var;
        this.f310417e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        SensorController sensorController = new SensorController(context);
        m0 m0Var = this.f310416d;
        m0Var.f310454b = sensorController;
        m2.j("MicroMsg.VoIP.VoIPAudioManager", "initMgr setSensorCallBack context is " + context, null);
        f0 f0Var = new f0(m0Var);
        SensorController sensorController2 = m0Var.f310454b;
        if (sensorController2 != null) {
            sensorController2.b(f0Var);
        }
        if (m0Var.f310455c == null) {
            u7 u7Var = new u7(context);
            m0Var.f310456d = u7Var.a(new g0(m0Var)) ? 0L : -1L;
            m0Var.f310455c = u7Var;
        }
        m0Var.f310458f = this.f310417e;
    }
}
