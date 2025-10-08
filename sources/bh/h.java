package bh;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.health.HealthStats;
import android.os.health.TimerStat;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dh.n1;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import vi.j;
import yg.f1;
import yg.k1;
import yg.x2;

/* loaded from: classes11.dex */
public class h extends yg.a {
    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.HealthStats";
    }

    public g k() {
        Sensor sensor;
        n1 n1Var;
        double dE;
        double dE2;
        double power;
        long time;
        Sensor sensor2;
        g gVar = new g();
        HealthStats healthStatsM = i.m(this.f436284a.d());
        if (healthStatsM != null) {
            gVar.f15820e = healthStatsM;
            k1 k1Var = (k1) this.f436284a.i(k1.class);
            long time2 = 0;
            if (k1Var != null && (n1Var = k1Var.f436425k) != null && n1Var.l()) {
                long jN = i.n(healthStatsM, 10062) + i.n(healthStatsM, 10063);
                double dF = i.f(n1Var, jN) + 0.0d;
                k1 k1Var2 = (k1) wg.a.a(k1.class);
                if (k1Var2 != null && k1Var2.y()) {
                    f1 f1VarW = k1Var2.w();
                    dF = dF + i.g(n1Var, f1VarW, jN, false) + i.j(n1Var, f1VarW, jN, false);
                }
                if (dF <= 0.0d) {
                    dF = 0.0d;
                }
                gVar.f15824g = x2.b(Double.valueOf(dF));
                if (healthStatsM.hasTimers(10006)) {
                    Iterator<TimerStat> it = healthStatsM.getTimers(10006).values().iterator();
                    long time3 = 0;
                    while (it.hasNext()) {
                        time3 += it.next().getTime();
                    }
                    dE = (n1Var.e("cpu.idle") / 3600000.0d) * time3;
                } else {
                    dE = 0.0d;
                }
                gVar.f15826h = x2.b(Double.valueOf(dE));
                double dC = i.c(n1Var, healthStatsM);
                if (dC > 0.0d) {
                    j.c("HealthStatsHelper", "estimate Mobile by radioActive", new Object[0]);
                } else {
                    dC = 0.0d;
                }
                gVar.f15828i = x2.b(Double.valueOf(dC));
                double d16 = i.d(n1Var, healthStatsM);
                if (d16 > 0.0d) {
                    j.c("HealthStatsHelper", "estimate WIFI by controller", new Object[0]);
                } else {
                    d16 = 0.0d;
                }
                gVar.f15830j = x2.b(Double.valueOf(d16));
                double dE3 = ((n1Var.e("bluetooth.controller.idle") / 3600000.0d) * i.n(healthStatsM, 10020)) + 0.0d + ((n1Var.e("bluetooth.controller.rx") / 3600000.0d) * i.n(healthStatsM, 10021)) + ((n1Var.e("bluetooth.controller.tx") / 3600000.0d) * i.n(healthStatsM, 10022));
                if (dE3 <= 0.0d) {
                    dE3 = 0.0d;
                }
                gVar.f15832k = x2.b(Double.valueOf(dE3));
                long jO = i.o(healthStatsM, CdnLogic.kMediaTypeBeatificFile);
                if (jO > 0) {
                    dE2 = n1Var.e("gps.on");
                    if (dE2 <= 0.0d) {
                        int iH = n1Var.h("gps.signalqualitybased");
                        double dB = 0.0d;
                        for (int i16 = 0; i16 < iH; i16++) {
                            dB += n1Var.b("gps.signalqualitybased", i16);
                        }
                        dE2 = dB / iH;
                    }
                } else {
                    dE2 = 0.0d;
                }
                double d17 = (dE2 / 3600000.0d) * jO;
                if (d17 <= 0.0d) {
                    d17 = 0.0d;
                }
                gVar.f15834l = x2.b(Double.valueOf(d17));
                Context contextD = this.f436284a.d();
                if (healthStatsM.hasTimers(10012)) {
                    List<Sensor> sensorList = ((SensorManager) contextD.getSystemService("sensor")).getSensorList(-1);
                    HashMap map = new HashMap();
                    for (Sensor sensor3 : sensorList) {
                        try {
                            map.put(String.valueOf(((Integer) sensor3.getClass().getDeclaredMethod("getHandle", new Class[0]).invoke(sensor3, new Object[0])).intValue()), sensor3);
                        } catch (Throwable th6) {
                            j.f("HealthStatsHelper", "getSensorHandle err: " + th6.getMessage(), new Object[0]);
                        }
                    }
                    Iterator<Map.Entry<String, TimerStat>> it5 = healthStatsM.getTimers(10012).entrySet().iterator();
                    power = 0.0d;
                    while (it5.hasNext()) {
                        String key = it5.next().getKey();
                        power = (key.equals("-10000") || (sensor2 = (Sensor) map.get(key)) == null) ? power : power + ((sensor2.getPower() / 3600000.0d) * r6.getValue().getTime());
                    }
                } else {
                    power = 0.0d;
                }
                if (power <= 0.0d) {
                    power = 0.0d;
                }
                gVar.f15836m = x2.b(Double.valueOf(power));
                double dE4 = (n1Var.e("camera.avg") / 3600000.0d) * i.o(healthStatsM, 10035);
                if (dE4 <= 0.0d) {
                    dE4 = 0.0d;
                }
                gVar.f15838n = x2.b(Double.valueOf(dE4));
                double dE5 = (n1Var.e("camera.flashlight") / 3600000.0d) * i.o(healthStatsM, 10034);
                if (dE5 <= 0.0d) {
                    dE5 = 0.0d;
                }
                gVar.f15840o = x2.b(Double.valueOf(dE5));
                long jO2 = i.o(healthStatsM, 10032);
                double dE6 = n1Var.e("audio");
                if (dE6 == 0.0d) {
                    dE6 = n1Var.e("dsp.audio");
                }
                double d18 = (dE6 / 3600000.0d) * jO2;
                if (d18 <= 0.0d) {
                    d18 = 0.0d;
                }
                gVar.f15842p = x2.b(Double.valueOf(d18));
                long jO3 = i.o(healthStatsM, 10033);
                double dE7 = n1Var.e("video");
                if (dE7 == 0.0d) {
                    dE7 = n1Var.e("dsp.video");
                }
                double d19 = (dE7 / 3600000.0d) * jO3;
                if (d19 <= 0.0d) {
                    d19 = 0.0d;
                }
                gVar.f15844q = x2.b(Double.valueOf(d19));
                double dE8 = (n1Var.e("screen.on") / 3600000.0d) * Math.min(i.o(healthStatsM, 10038), i.o(healthStatsM, 10036));
                if (dE8 <= 0.0d) {
                    dE8 = 0.0d;
                }
                gVar.f15846r = x2.b(Double.valueOf(dE8));
                if (healthStatsM.hasTimers(10010)) {
                    Iterator<TimerStat> it6 = healthStatsM.getTimers(10010).values().iterator();
                    time = 0;
                    while (it6.hasNext()) {
                        time += it6.next().getTime();
                    }
                } else {
                    time = 0;
                }
                if (healthStatsM.hasTimers(10009)) {
                    Iterator<TimerStat> it7 = healthStatsM.getTimers(10009).values().iterator();
                    while (it7.hasNext()) {
                        time += it7.next().getTime();
                    }
                }
                double dF2 = i.f(n1Var, time) + 0.0d;
                k1 k1Var3 = (k1) wg.a.a(k1.class);
                if (k1Var3 != null && k1Var3.y()) {
                    f1 f1VarW2 = k1Var3.w();
                    dF2 = dF2 + i.g(n1Var, f1VarW2, time, false) + i.j(n1Var, f1VarW2, time, false);
                }
                if (dF2 <= 0.0d) {
                    dF2 = 0.0d;
                }
                gVar.f15848s = x2.b(Double.valueOf(dF2));
                double dE9 = ((n1Var.e("cpu.suspend") / 3600000.0d) * i.n(healthStatsM, 10001)) + ((n1Var.e("cpu.idle") / 3600000.0d) * i.n(healthStatsM, 10002));
                gVar.f15850t = x2.b(Double.valueOf(dE9 > 0.0d ? dE9 : 0.0d));
            }
            gVar.f15852u = x2.b(Long.valueOf(i.n(healthStatsM, 10064)));
            gVar.f15854v = x2.b(Long.valueOf(i.n(healthStatsM, 10062)));
            gVar.f15856w = x2.b(Long.valueOf(i.n(healthStatsM, 10063)));
            gVar.f15858x = x2.b(Long.valueOf(i.n(healthStatsM, 10001)));
            gVar.f15860y = x2.b(Long.valueOf(i.n(healthStatsM, 10002)));
            gVar.f15862z = x2.b(Long.valueOf(i.n(healthStatsM, CodecError.CONFIG_SURFACE_NULL)));
            gVar.A = x2.b(Long.valueOf(i.n(healthStatsM, CodecError.CONFIG_SURFACE_NOT_VALID)));
            gVar.B = x2.b(Long.valueOf(i.n(healthStatsM, 10027)));
            gVar.C = x2.b(Long.valueOf(i.o(healthStatsM, 10061) / 1000));
            gVar.D = x2.b(Long.valueOf(i.n(healthStatsM, 10024)));
            gVar.E = x2.b(Long.valueOf(i.n(healthStatsM, 10025)));
            gVar.F = x2.b(Long.valueOf(i.n(healthStatsM, 10026)));
            gVar.G = x2.b(Long.valueOf(i.n(healthStatsM, 10048)));
            gVar.H = x2.b(Long.valueOf(i.n(healthStatsM, 10049)));
            gVar.I = x2.b(Long.valueOf(i.n(healthStatsM, 10054)));
            gVar.f15814J = x2.b(Long.valueOf(i.n(healthStatsM, 10055)));
            gVar.K = x2.b(Long.valueOf(i.n(healthStatsM, 10019)));
            gVar.L = x2.b(Long.valueOf(i.n(healthStatsM, 10016)));
            gVar.M = x2.b(Long.valueOf(i.n(healthStatsM, 10017)));
            gVar.N = x2.b(Long.valueOf(i.n(healthStatsM, 10018)));
            gVar.O = x2.b(Long.valueOf(i.n(healthStatsM, 10028)));
            gVar.P = x2.b(Long.valueOf(i.n(healthStatsM, 10029)));
            gVar.Q = x2.b(Long.valueOf(i.o(healthStatsM, 10030)));
            gVar.R = x2.b(Long.valueOf(i.n(healthStatsM, 10031)));
            gVar.S = x2.b(Long.valueOf(i.n(healthStatsM, 10050)));
            gVar.T = x2.b(Long.valueOf(i.n(healthStatsM, 10051)));
            gVar.U = x2.b(Long.valueOf(i.n(healthStatsM, 10056)));
            gVar.V = x2.b(Long.valueOf(i.n(healthStatsM, 10057)));
            gVar.W = x2.b(Long.valueOf(i.n(healthStatsM, 10023)));
            gVar.X = x2.b(Long.valueOf(i.n(healthStatsM, 10020)));
            gVar.Y = x2.b(Long.valueOf(i.n(healthStatsM, 10021)));
            gVar.Z = x2.b(Long.valueOf(i.n(healthStatsM, 10022)));
            if (healthStatsM.hasTimers(10006)) {
                long j16 = 0;
                for (Map.Entry<String, TimerStat> entry : healthStatsM.getTimers(10006).entrySet()) {
                    String key2 = entry.getKey();
                    long time4 = entry.getValue().getTime();
                    if (gVar.f15861y0.isEmpty()) {
                        gVar.f15861y0 = new HashMap();
                    }
                    gVar.f15861y0.put(key2, x2.b(Long.valueOf(time4)));
                    j16 += time4;
                }
                gVar.f15815a0 = x2.b(Long.valueOf(j16));
            }
            if (healthStatsM.hasTimers(10005)) {
                long j17 = 0;
                for (Map.Entry<String, TimerStat> entry2 : healthStatsM.getTimers(10005).entrySet()) {
                    String key3 = entry2.getKey();
                    long time5 = entry2.getValue().getTime();
                    if (gVar.f15863z0.isEmpty()) {
                        gVar.f15863z0 = new HashMap();
                    }
                    gVar.f15863z0.put(key3, x2.b(Long.valueOf(time5)));
                    j17 += time5;
                }
                gVar.f15816b0 = x2.b(Long.valueOf(j17));
            }
            if (healthStatsM.hasTimers(CdnLogic.kMediaTypeFavoriteBigFile)) {
                Iterator<TimerStat> it8 = healthStatsM.getTimers(CdnLogic.kMediaTypeFavoriteBigFile).values().iterator();
                long time6 = 0;
                while (it8.hasNext()) {
                    time6 += it8.next().getTime();
                }
                gVar.f15817c0 = x2.b(Long.valueOf(time6));
            }
            if (healthStatsM.hasTimers(10008)) {
                Iterator<TimerStat> it9 = healthStatsM.getTimers(10008).values().iterator();
                long time7 = 0;
                while (it9.hasNext()) {
                    time7 += it9.next().getTime();
                }
                gVar.f15819d0 = x2.b(Long.valueOf(time7));
            }
            if (healthStatsM.hasStats(10013)) {
                long measurement = 0;
                for (HealthStats healthStats : healthStatsM.getStats(10013).values()) {
                    if (healthStats.hasMeasurement(20002)) {
                        measurement += healthStats.getMeasurement(20002);
                    }
                }
                gVar.f15821e0 = x2.b(Long.valueOf(measurement));
            }
            gVar.f15823f0 = x2.b(Long.valueOf(i.o(healthStatsM, CdnLogic.kMediaTypeBeatificFile)));
            if (healthStatsM.hasTimers(10012)) {
                List<Sensor> sensorList2 = ((SensorManager) this.f436284a.d().getSystemService("sensor")).getSensorList(-1);
                HashMap map2 = new HashMap();
                for (Sensor sensor4 : sensorList2) {
                    try {
                        map2.put(String.valueOf(((Integer) sensor4.getClass().getDeclaredMethod("getHandle", new Class[0]).invoke(sensor4, new Object[0])).intValue()), sensor4);
                    } catch (Throwable th7) {
                        j.f("Matrix.battery.HealthStats", "getSensorHandle err: " + th7.getMessage(), new Object[0]);
                    }
                }
                long power2 = 0;
                for (Map.Entry<String, TimerStat> entry3 : healthStatsM.getTimers(10012).entrySet()) {
                    String key4 = entry3.getKey();
                    long time8 = entry3.getValue().getTime();
                    if (!key4.equals("-10000") && (sensor = (Sensor) map2.get(key4)) != null) {
                        power2 = (long) (power2 + (sensor.getPower() * time8));
                    }
                }
                gVar.f15825g0 = x2.b(Long.valueOf(power2));
            }
            gVar.f15827h0 = x2.b(Long.valueOf(i.o(healthStatsM, 10035)));
            gVar.f15829i0 = x2.b(Long.valueOf(i.o(healthStatsM, 10034)));
            gVar.f15831j0 = x2.b(Long.valueOf(i.o(healthStatsM, 10032)));
            gVar.f15833k0 = x2.b(Long.valueOf(i.o(healthStatsM, 10033)));
            if (healthStatsM.hasTimers(10010)) {
                Iterator<TimerStat> it10 = healthStatsM.getTimers(10010).values().iterator();
                long time9 = 0;
                while (it10.hasNext()) {
                    time9 += it10.next().getTime();
                }
                gVar.f15835l0 = x2.b(Long.valueOf(time9));
            }
            if (healthStatsM.hasTimers(10009)) {
                Iterator<TimerStat> it11 = healthStatsM.getTimers(10009).values().iterator();
                while (it11.hasNext()) {
                    time2 += it11.next().getTime();
                }
                gVar.f15837m0 = x2.b(Long.valueOf(time2));
            }
            gVar.f15839n0 = x2.b(Long.valueOf(i.o(healthStatsM, 10036)));
            gVar.f15841o0 = x2.b(Long.valueOf(i.o(healthStatsM, 10038)));
            gVar.f15843p0 = x2.b(Long.valueOf(i.o(healthStatsM, 10040)));
            gVar.f15845q0 = x2.b(Long.valueOf(i.o(healthStatsM, 10041)));
            gVar.f15847r0 = x2.b(Long.valueOf(i.o(healthStatsM, 10039)));
            gVar.f15849s0 = x2.b(Long.valueOf(i.o(healthStatsM, 10042)));
            gVar.f15851t0 = x2.b(Long.valueOf(i.o(healthStatsM, 10043)));
            if (healthStatsM.hasStats(10014)) {
                for (Map.Entry<String, HealthStats> entry4 : healthStatsM.getStats(10014).entrySet()) {
                    String key5 = entry4.getKey();
                    HealthStats value = entry4.getValue();
                    if (value != null) {
                        if (gVar.f15853u0.isEmpty()) {
                            gVar.f15853u0 = new HashMap();
                        }
                        gVar.f15853u0.put(key5, x2.b(Long.valueOf(i.n(value, 30001))));
                        if (gVar.f15855v0.isEmpty()) {
                            gVar.f15855v0 = new HashMap();
                        }
                        gVar.f15855v0.put(key5, x2.b(Long.valueOf(i.n(value, 30002))));
                        if (gVar.f15857w0.isEmpty()) {
                            gVar.f15857w0 = new HashMap();
                        }
                        gVar.f15857w0.put(key5, x2.b(Long.valueOf(i.n(value, 30006))));
                        if (gVar.f15859x0.isEmpty()) {
                            gVar.f15859x0 = new HashMap();
                        }
                        gVar.f15859x0.put(key5, x2.b(Long.valueOf(i.n(value, CdnLogic.PCDNAppID.kGame))));
                    }
                }
            }
        }
        return gVar;
    }
}
