package im0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph5.c0;

/* loaded from: classes3.dex */
public final class q implements d {

    /* renamed from: a, reason: collision with root package name */
    public long f270917a = 33;

    @Override // im0.d
    public void a(long j16, List frames, int i16, int i17, Map parents, Map outPts) {
        kotlin.jvm.internal.o.g(frames, "frames");
        kotlin.jvm.internal.o.g(parents, "parents");
        kotlin.jvm.internal.o.g(outPts, "outPts");
        m2.j("DecodeStrategy", "use simple vfr decode strategy", null);
        this.f270917a = 1000000 / (i17 != 0 ? i17 : i16);
        Iterator it = frames.iterator();
        long j17 = -1;
        long j18 = -1;
        long j19 = -1;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue >= j16) {
                if (j18 == j17) {
                    j18 = jLongValue;
                }
                int size = parents.size() + 1;
                if (((size == 0 || size == 1) ? Float.MAX_VALUE : (jLongValue - j18) / size) >= this.f270917a) {
                    parents.put(Long.valueOf(jLongValue), Long.valueOf(j19));
                    outPts.put(Long.valueOf(jLongValue), c0.k(Long.valueOf(jLongValue)));
                    j19 = jLongValue;
                }
            }
            j17 = -1;
        }
    }
}
