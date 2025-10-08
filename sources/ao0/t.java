package ao0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import rq0.y8;

/* loaded from: classes6.dex */
public abstract class t {
    public static final MJTime a(p pVar, MJTimeRange range) {
        kotlin.jvm.internal.o.g(pVar, "<this>");
        kotlin.jvm.internal.o.g(range, "range");
        MJTime mJTimeA4 = pVar.G3().a4();
        if (range.containsTime(mJTimeA4)) {
            return mJTimeA4;
        }
        y8 y8VarG3 = pVar.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        MJTime startTime = range.getStartTime();
        kotlin.jvm.internal.o.f(startTime, "getStartTime(...)");
        y8VarG3.h4(startTime, true, 0L);
        MJTime startTime2 = range.getStartTime();
        kotlin.jvm.internal.o.f(startTime2, "getStartTime(...)");
        return startTime2;
    }
}
