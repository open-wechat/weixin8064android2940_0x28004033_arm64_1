package bh;

import java.util.HashMap;
import vi.j;

/* loaded from: classes11.dex */
public class f {

    /* renamed from: a */
    public long f15811a;

    /* renamed from: b */
    public g f15812b;

    /* renamed from: c */
    public final g f15813c;

    public f(g gVar) {
        long j16 = gVar.f436353a;
        this.f15812b = gVar;
        g gVar2 = new g();
        this.f15813c = gVar2;
        gVar2.f15853u0 = new HashMap();
        gVar2.f15855v0 = new HashMap();
        gVar2.f15857w0 = new HashMap();
        gVar2.f15859x0 = new HashMap();
        gVar2.f15861y0 = new HashMap();
        gVar2.f15863z0 = new HashMap();
    }

    public static void a(String str, long j16, long j17) {
        if (j16 <= j17) {
            return;
        }
        throw new IllegalStateException("negative stats: " + str);
    }

    public static boolean b(g gVar, g gVar2) {
        try {
            a("cpuPowerMams", ((Long) gVar.f15852u.f436542a).longValue(), ((Long) gVar2.f15852u.f436542a).longValue());
            a("cpuUsrTimeMs", ((Long) gVar.f15854v.f436542a).longValue(), ((Long) gVar2.f15854v.f436542a).longValue());
            a("cpuSysTimeMs", ((Long) gVar.f15856w.f436542a).longValue(), ((Long) gVar2.f15856w.f436542a).longValue());
            a("realTimeMs", ((Long) gVar.f15858x.f436542a).longValue(), ((Long) gVar2.f15858x.f436542a).longValue());
            a("upTimeMs", ((Long) gVar.f15860y.f436542a).longValue(), ((Long) gVar2.f15860y.f436542a).longValue());
            a("offRealTimeMs", ((Long) gVar.f15862z.f436542a).longValue(), ((Long) gVar2.f15862z.f436542a).longValue());
            a("offUpTimeMs", ((Long) gVar.A.f436542a).longValue(), ((Long) gVar2.A.f436542a).longValue());
            a("mobilePowerMams", ((Long) gVar.B.f436542a).longValue(), ((Long) gVar2.B.f436542a).longValue());
            a("mobileRadioActiveMs", ((Long) gVar.C.f436542a).longValue(), ((Long) gVar2.C.f436542a).longValue());
            a("mobileIdleMs", ((Long) gVar.D.f436542a).longValue(), ((Long) gVar2.D.f436542a).longValue());
            a("mobileRxMs", ((Long) gVar.E.f436542a).longValue(), ((Long) gVar2.E.f436542a).longValue());
            a("mobileTxMs", ((Long) gVar.F.f436542a).longValue(), ((Long) gVar2.F.f436542a).longValue());
            a("mobileRxBytes", ((Long) gVar.G.f436542a).longValue(), ((Long) gVar2.G.f436542a).longValue());
            a("mobileTxBytes", ((Long) gVar.H.f436542a).longValue(), ((Long) gVar2.H.f436542a).longValue());
            a("mobileRxPackets", ((Long) gVar.I.f436542a).longValue(), ((Long) gVar2.I.f436542a).longValue());
            a("mobileTxPackets", ((Long) gVar.f15814J.f436542a).longValue(), ((Long) gVar2.f15814J.f436542a).longValue());
            a("wifiPowerMams", ((Long) gVar.K.f436542a).longValue(), ((Long) gVar2.K.f436542a).longValue());
            a("wifiIdleMs", ((Long) gVar.L.f436542a).longValue(), ((Long) gVar2.L.f436542a).longValue());
            a("wifiRxMs", ((Long) gVar.M.f436542a).longValue(), ((Long) gVar2.M.f436542a).longValue());
            a("wifiTxMs", ((Long) gVar.N.f436542a).longValue(), ((Long) gVar2.N.f436542a).longValue());
            a("wifiRunningMs", ((Long) gVar.O.f436542a).longValue(), ((Long) gVar2.O.f436542a).longValue());
            a("wifiLockMs", ((Long) gVar.P.f436542a).longValue(), ((Long) gVar2.P.f436542a).longValue());
            a("wifiScanMs", ((Long) gVar.Q.f436542a).longValue(), ((Long) gVar2.Q.f436542a).longValue());
            a("wifiMulticastMs", ((Long) gVar.R.f436542a).longValue(), ((Long) gVar2.R.f436542a).longValue());
            a("wifiRxBytes", ((Long) gVar.S.f436542a).longValue(), ((Long) gVar2.S.f436542a).longValue());
            a("wifiTxBytes", ((Long) gVar.T.f436542a).longValue(), ((Long) gVar2.T.f436542a).longValue());
            a("wifiRxPackets", ((Long) gVar.U.f436542a).longValue(), ((Long) gVar2.U.f436542a).longValue());
            a("wifiTxPackets", ((Long) gVar.V.f436542a).longValue(), ((Long) gVar2.V.f436542a).longValue());
            a("blueToothPowerMams", ((Long) gVar.W.f436542a).longValue(), ((Long) gVar2.W.f436542a).longValue());
            a("blueToothIdleMs", ((Long) gVar.X.f436542a).longValue(), ((Long) gVar2.X.f436542a).longValue());
            a("blueToothRxMs", ((Long) gVar.Y.f436542a).longValue(), ((Long) gVar2.Y.f436542a).longValue());
            a("blueToothTxMs", ((Long) gVar.Z.f436542a).longValue(), ((Long) gVar2.Z.f436542a).longValue());
            a("wakelocksPartialMs", ((Long) gVar.f15815a0.f436542a).longValue(), ((Long) gVar2.f15815a0.f436542a).longValue());
            a("wakelocksFullMs", ((Long) gVar.f15816b0.f436542a).longValue(), ((Long) gVar2.f15816b0.f436542a).longValue());
            a("wakelocksWindowMs", ((Long) gVar.f15817c0.f436542a).longValue(), ((Long) gVar2.f15817c0.f436542a).longValue());
            a("wakelocksDrawMs", ((Long) gVar.f15819d0.f436542a).longValue(), ((Long) gVar2.f15819d0.f436542a).longValue());
            a("wakelocksPidSum", ((Long) gVar.f15821e0.f436542a).longValue(), ((Long) gVar2.f15821e0.f436542a).longValue());
            a("gpsMs", ((Long) gVar.f15823f0.f436542a).longValue(), ((Long) gVar2.f15823f0.f436542a).longValue());
            a("sensorsPowerMams", ((Long) gVar.f15825g0.f436542a).longValue(), ((Long) gVar2.f15825g0.f436542a).longValue());
            a("cameraMs", ((Long) gVar.f15827h0.f436542a).longValue(), ((Long) gVar2.f15827h0.f436542a).longValue());
            a("flashLightMs", ((Long) gVar.f15829i0.f436542a).longValue(), ((Long) gVar2.f15829i0.f436542a).longValue());
            a("audioMs", ((Long) gVar.f15831j0.f436542a).longValue(), ((Long) gVar2.f15831j0.f436542a).longValue());
            a("videoMs", ((Long) gVar.f15833k0.f436542a).longValue(), ((Long) gVar2.f15833k0.f436542a).longValue());
            a("jobsMs", ((Long) gVar.f15835l0.f436542a).longValue(), ((Long) gVar2.f15835l0.f436542a).longValue());
            a("syncMs", ((Long) gVar.f15837m0.f436542a).longValue(), ((Long) gVar2.f15837m0.f436542a).longValue());
            return true;
        } catch (Exception e16) {
            j.f("Matrix.battery.HealthStats", "skip, " + e16.getMessage(), new Object[0]);
            return false;
        }
    }
}
