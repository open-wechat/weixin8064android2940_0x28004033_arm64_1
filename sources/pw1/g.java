package pw1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Comparator;

/* loaded from: classes8.dex */
public class g implements Comparator {
    public g(n nVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long jU = x8.U(((ww1.c) obj).f417774a, 0L);
        long jU2 = x8.U(((ww1.c) obj2).f417774a, 0L);
        if (jU > jU2) {
            return 1;
        }
        return jU < jU2 ? -1 : 0;
    }
}
