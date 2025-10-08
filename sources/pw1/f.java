package pw1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Comparator;

/* loaded from: classes8.dex */
public class f implements Comparator {
    public f(n nVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long jU = x8.U(((ww1.b) obj).f417760a, 0L);
        long jU2 = x8.U(((ww1.b) obj2).f417760a, 0L);
        if (jU > jU2) {
            return 1;
        }
        return jU < jU2 ? -1 : 0;
    }
}
