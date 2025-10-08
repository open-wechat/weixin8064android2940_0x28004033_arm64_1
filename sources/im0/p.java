package im0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph5.c0;

/* loaded from: classes3.dex */
public final class p implements d {
    @Override // im0.d
    public void a(long j16, List frames, int i16, int i17, Map parents, Map outPts) {
        kotlin.jvm.internal.o.g(frames, "frames");
        kotlin.jvm.internal.o.g(parents, "parents");
        kotlin.jvm.internal.o.g(outPts, "outPts");
        m2.j("DecodeStrategy", "use passthrough decode strategy", null);
        Iterator it = frames.iterator();
        long j17 = -1;
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue >= j16) {
                parents.put(Long.valueOf(jLongValue), Long.valueOf(j17));
                outPts.put(Long.valueOf(jLongValue), c0.k(Long.valueOf(jLongValue)));
                j17 = jLongValue;
            }
        }
    }
}
