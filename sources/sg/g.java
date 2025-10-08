package sg;

import com.tencent.matrix.battery.accumulate.AccPowerStats;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import wk5.n0;

/* loaded from: classes11.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AccPowerStats f355739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AccPowerStats accPowerStats) {
        super(0);
        this.f355739d = accPowerStats;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("accStatsPower ");
        AccPowerStats accPowerStats = this.f355739d;
        sb6.append(accPowerStats.getAccName());
        sb6.append(": ");
        StringBuilder sb7 = new StringBuilder("accStatsMeta ");
        sb7.append(accPowerStats.getAccName());
        sb7.append(": count=");
        sb7.append(accPowerStats.getAccCount());
        sb7.append(",pidJiffies=");
        sb7.append(accPowerStats.getAccPidJiffies());
        sb7.append(",uidJiffies=");
        sb7.append(accPowerStats.getAccUidJiffies());
        sb7.append("");
        boolean z16 = false;
        int i16 = 0;
        for (Map.Entry<String, Map<String, Double>> entry : accPowerStats.getAccPowerStats().entrySet()) {
            String key = entry.getKey();
            Map<String, Double> value = entry.getValue();
            if (wk5.i0.x(key, "power-", z16, 2, null)) {
                String strSubstring = key.substring(n0.I(key, "power-", 0, false, 6, null) + 6);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                for (Map.Entry<String, Double> entry2 : value.entrySet()) {
                    String key2 = entry2.getKey();
                    double dDoubleValue = entry2.getValue().doubleValue();
                    if (kotlin.jvm.internal.o.b(key2, "power")) {
                        sb6.append(i16 == 0 ? "" : ",");
                        sb6.append(strSubstring);
                        sb6.append("Power=");
                        sb6.append(bh.i.p(dDoubleValue, 2));
                    } else {
                        sb7.append(",");
                        sb7.append(strSubstring);
                        sb7.append(yh.i.a(key2));
                        sb7.append("=");
                        sb7.append((long) dDoubleValue);
                    }
                }
            }
            i16++;
            z16 = false;
        }
        m2.j("MicroMsg.PowerAccMonitor", sb6.toString(), null);
        m2.j("MicroMsg.PowerAccMonitor", sb7.toString(), null);
        return oh5.f0.f319900a;
    }
}
