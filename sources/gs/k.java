package gs;

import com.tencent.mm.storage.i8;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class k implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((i8) obj).getCreateTime()), Long.valueOf(((i8) obj2).getCreateTime()));
    }
}
