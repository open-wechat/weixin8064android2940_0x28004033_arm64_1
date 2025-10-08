package a90;

import com.tencent.mm.network.AccInfo;
import com.tencent.mm.network.g1;
import com.tencent.mm.network.u2;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.plugin.normsg.api.CameraStatus;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.hs6;
import wq4.nh5;

/* loaded from: classes11.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AudioModeStatus f1706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p0 f1708f;

    public g0(p0 p0Var, AudioModeStatus audioModeStatus, int i16) {
        this.f1708f = p0Var;
        this.f1706d = audioModeStatus;
        this.f1707e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        AccInfo accInfo;
        CameraStatus cameraStatus;
        p0 p0Var = this.f1708f;
        try {
            g1 g1VarC = u2.c();
            if (g1VarC != null && (accInfo = g1VarC.f67861n) != null && accInfo.isLogin()) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                CameraStatus cameraStatus2 = cd3.a0.INSTANCE.f23040d;
                synchronized (cameraStatus2) {
                    cameraStatus = new CameraStatus();
                    cameraStatus.a(cameraStatus2);
                }
                byte[] bArrD7 = xc3.r.INSTANCE.D7(jCurrentTimeMillis, cameraStatus, this.f1706d, p0Var.f1735f, p0Var.f1733d, p0Var.f1734e);
                hs6 hs6Var = new hs6();
                nh5 nh5Var = new nh5();
                nh5Var.d(bArrD7);
                hs6Var.f401021w = nh5Var;
                p0Var.da(this.f1707e, hs6Var.toByteArray(), false);
                p0Var.f1733d.a(cameraStatus);
                AudioModeStatus audioModeStatus = p0Var.f1734e;
                AudioModeStatus audioModeStatus2 = this.f1706d;
                audioModeStatus.getClass();
                audioModeStatus.f143572d = audioModeStatus2.f143572d;
                audioModeStatus.f143573e = audioModeStatus2.f143573e;
                audioModeStatus.f143574f = audioModeStatus2.f143574f;
                audioModeStatus.f143575g = audioModeStatus2.f143575g;
                p0Var.f1735f = jCurrentTimeMillis;
                m2.j("MicroMsg.SecInfoReporterImpl", "[+] report cai suc", null);
            }
        } catch (Throwable th6) {
            m2.j("MicroMsg.SecInfoReporterImpl", "[+] report cai error, msg:" + th6, null);
        }
    }
}
