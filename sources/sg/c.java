package sg;

import com.tencent.matrix.battery.accumulate.AccPowerStats;
import com.tencent.matrix.battery.accumulate.AccProcessStats;
import java.util.Map;

/* loaded from: classes11.dex */
public final class c implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AccPowerStats f355727a;

    public c(AccPowerStats accPowerStats) {
        this.f355727a = accPowerStats;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        String input = (String) obj;
        kotlin.jvm.internal.o.g(input, "input");
        AccPowerStats accPowerStats = this.f355727a;
        Map mapAsMutable = accPowerStats.asMutable(accPowerStats.getAccProcStats());
        Object accProcessStats = mapAsMutable.get(input);
        if (accProcessStats == null) {
            accProcessStats = new AccProcessStats();
            mapAsMutable.put(input, accProcessStats);
        }
        return (AccProcessStats) accProcessStats;
    }
}
