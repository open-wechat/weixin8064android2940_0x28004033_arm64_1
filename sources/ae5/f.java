package ae5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class f extends b {
    public f(long j16, float f16, int i16, int i17) {
        super(i16, i17);
    }

    @Override // be5.b
    public long d(h hVar, TimeUnit timeUnit) {
        Object obj = hVar.f2761a.get("incrementCount");
        int iIntValue = obj == null ? 1 : ((Integer) obj).intValue();
        long j16 = (long) (1000 + (iIntValue * 500.0f));
        hVar.f2761a.put("incrementCount", Integer.valueOf(iIntValue + 1));
        return timeUnit.convert(j16, TimeUnit.MILLISECONDS);
    }
}
