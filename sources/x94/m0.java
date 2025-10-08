package x94;

import com.tencent.mm.vfs.r6;
import java.util.Comparator;

/* loaded from: classes11.dex */
public class m0 implements Comparator {
    public m0(n0 n0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((r6) obj2).y(), ((r6) obj).y());
    }
}
