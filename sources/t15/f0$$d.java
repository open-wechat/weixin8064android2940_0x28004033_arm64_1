package t15;

import java.util.concurrent.TimeUnit;
import o0.a;

/* loaded from: classes9.dex */
public final /* synthetic */ class f0$$d implements a {
    @Override // o0.a
    public final Object apply(Object obj) {
        Long l16 = (Long) obj;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long days = timeUnit.toDays(l16.longValue());
        Long lValueOf = Long.valueOf(l16.longValue() - TimeUnit.DAYS.toMillis(days));
        long hours = timeUnit.toHours(lValueOf.longValue());
        Long lValueOf2 = Long.valueOf(lValueOf.longValue() - TimeUnit.HOURS.toMillis(hours));
        long minutes = timeUnit.toMinutes(lValueOf2.longValue());
        return days + "-" + hours + ":" + minutes + ":" + timeUnit.toSeconds(Long.valueOf(lValueOf2.longValue() - TimeUnit.MINUTES.toMillis(minutes)).longValue());
    }
}
