package f73;

import com.tencent.mm.vfs.r6;
import java.util.Comparator;

/* loaded from: classes8.dex */
public class r1 implements Comparator {
    public r1(g2 g2Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long jY = ((r6) obj).y() - ((r6) obj2).y();
        if (jY > 0) {
            return 1;
        }
        return jY == 0 ? 0 : -1;
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        return true;
    }
}
