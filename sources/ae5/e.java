package ae5;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class e extends b {
    @Override // be5.b
    public long d(h hVar, TimeUnit timeUnit) {
        Object obj = hVar.f2761a.get("INCREMENT");
        long jLongValue = obj == null ? 1L : ((Long) obj).longValue();
        HashMap map = hVar.f2761a;
        Object obj2 = map.get("LAST_INCREMENT");
        long jLongValue2 = (obj2 == null ? 0L : ((Long) obj2).longValue()) + jLongValue;
        map.put("LAST_INCREMENT", Long.valueOf(jLongValue));
        map.put("INCREMENT", Long.valueOf(jLongValue2));
        return timeUnit.convert(jLongValue2, TimeUnit.MILLISECONDS);
    }
}
