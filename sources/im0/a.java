package im0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public long f270840a = 33;

    @Override // im0.d
    public void a(long j16, List frames, int i16, int i17, Map parents, Map outPts) {
        kotlin.jvm.internal.o.g(frames, "frames");
        kotlin.jvm.internal.o.g(parents, "parents");
        kotlin.jvm.internal.o.g(outPts, "outPts");
        m2.j("DecodeStrategy", "use cfr decode strategy", null);
        this.f270840a = 1000000 / (i17 != 0 ? i17 : i16);
        Iterator it = frames.iterator();
        long j17 = 0;
        long j18 = -1;
        long j19 = -1;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue >= j16) {
                if (j18 == -1) {
                    j17 = jLongValue;
                    j18 = j17;
                }
                if (jLongValue >= j17) {
                    parents.put(Long.valueOf(jLongValue), Long.valueOf(j19));
                    while (jLongValue >= j17) {
                        Long lValueOf = Long.valueOf(jLongValue);
                        Object arrayList = outPts.get(lValueOf);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            outPts.put(lValueOf, arrayList);
                        }
                        ((List) arrayList).add(Long.valueOf(j17));
                        j17 += this.f270840a;
                    }
                    j19 = jLongValue;
                }
            }
        }
    }
}
