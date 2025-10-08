package ae5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class c extends b {
    public c(long j16, int i16, int i17) {
        super(i16, i17);
    }

    @Override // be5.b
    public long d(h hVar, TimeUnit timeUnit) {
        return timeUnit.convert(1000L, TimeUnit.MILLISECONDS);
    }
}
