package ho0;

import java.util.Comparator;

/* loaded from: classes12.dex */
public final class q implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((l) obj).f263556b.getTimeRange().getStartTime().getFlicks()), Long.valueOf(((l) obj2).f263556b.getTimeRange().getStartTime().getFlicks()));
    }
}
