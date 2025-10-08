package nh;

import android.os.health.HealthStats;
import android.os.health.TimerStat;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes11.dex */
public final /* synthetic */ class u0$$d0 implements o0.a {
    @Override // o0.a
    public final Object apply(Object obj) {
        String str;
        String str2;
        int i16;
        String str3;
        String str4;
        f4.d dVar = (f4.d) obj;
        String str5 = (String) dVar.f225778a;
        HealthStats healthStats = (HealthStats) dVar.f225779b;
        StringBuilder sb6 = new StringBuilder();
        int measurementKeyCount = healthStats.getMeasurementKeyCount();
        int i17 = 0;
        while (true) {
            str = "";
            str2 = ",";
            if (i17 >= measurementKeyCount) {
                break;
            }
            int measurementKeyAt = healthStats.getMeasurementKeyAt(i17);
            if (healthStats.hasMeasurement(measurementKeyAt)) {
                long measurement = healthStats.getMeasurement(measurementKeyAt);
                sb6.append(sb6.length() != 0 ? "," : "");
                sb6.append(measurementKeyAt);
                sb6.append("=");
                sb6.append(measurement);
            }
            i17++;
        }
        if (sb6.length() > 0) {
            m2.j("HealthStatsHelper", healthStats.getDataType() + " " + str5 + " measure: " + ((Object) sb6), null);
        }
        StringBuilder sb7 = new StringBuilder();
        int measurementsKeyCount = healthStats.getMeasurementsKeyCount();
        for (int i18 = 0; i18 < measurementsKeyCount; i18++) {
            int measurementsKeyAt = healthStats.getMeasurementsKeyAt(i18);
            if (healthStats.hasMeasurements(measurementsKeyAt)) {
                StringBuilder sb8 = new StringBuilder();
                for (Map.Entry<String, Long> entry : healthStats.getMeasurements(measurementsKeyAt).entrySet()) {
                    sb8.append(sb8.length() == 0 ? "" : ",");
                    sb8.append(entry.getKey());
                    sb8.append("=");
                    sb8.append(entry.getValue());
                }
                sb7.append(sb7.length() == 0 ? "" : ",");
                sb7.append(measurementsKeyAt);
                sb7.append("=");
                sb7.append("[");
                sb7.append((CharSequence) sb8);
                sb7.append("]");
            }
        }
        if (sb7.length() > 0) {
            m2.j("HealthStatsHelper", healthStats.getDataType() + " " + str5 + " measureList: " + ((Object) sb7), null);
        }
        StringBuilder sb9 = new StringBuilder();
        int timerKeyCount = healthStats.getTimerKeyCount();
        for (int i19 = 0; i19 < timerKeyCount; i19++) {
            int timerKeyAt = healthStats.getTimerKeyAt(i19);
            if (healthStats.hasTimer(timerKeyAt)) {
                TimerStat timer = healthStats.getTimer(timerKeyAt);
                sb9.append(sb9.length() == 0 ? "" : ",");
                sb9.append(timerKeyAt);
                sb9.append("=");
                sb9.append(timer.getCount());
                sb9.append(":");
                sb9.append(timer.getTime());
            }
        }
        if (sb9.length() > 0) {
            m2.j("HealthStatsHelper", healthStats.getDataType() + " " + str5 + " timer: " + ((Object) sb9), null);
        }
        StringBuilder sb10 = new StringBuilder();
        int timersKeyCount = healthStats.getTimersKeyCount();
        int i26 = 0;
        while (i26 < timersKeyCount) {
            int timersKeyAt = healthStats.getTimersKeyAt(i26);
            if (healthStats.hasTimers(timersKeyAt)) {
                StringBuilder sb11 = new StringBuilder();
                for (Map.Entry<String, TimerStat> entry2 : healthStats.getTimers(timersKeyAt).entrySet()) {
                    int i27 = timersKeyCount;
                    sb11.append(sb11.length() == 0 ? str : str2);
                    sb11.append(entry2.getKey());
                    sb11.append("=");
                    sb11.append(entry2.getValue().getCount());
                    sb11.append(":");
                    sb11.append(entry2.getValue().getTime());
                    timersKeyCount = i27;
                    str = str;
                    str2 = str2;
                }
                i16 = timersKeyCount;
                str3 = str;
                str4 = str2;
                sb10.append(sb10.length() == 0 ? str3 : str4);
                sb10.append(timersKeyAt);
                sb10.append("=");
                sb10.append("[");
                sb10.append((CharSequence) sb11);
                sb10.append("]");
            } else {
                i16 = timersKeyCount;
                str3 = str;
                str4 = str2;
            }
            i26++;
            timersKeyCount = i16;
            str = str3;
            str2 = str4;
        }
        if (sb10.length() > 0) {
            m2.j("HealthStatsHelper", healthStats.getDataType() + " " + str5 + " timerList: " + ((Object) sb10), null);
        }
        return Boolean.FALSE;
    }
}
