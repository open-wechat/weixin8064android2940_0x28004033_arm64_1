package px2;

import com.tencent.mm.plugin.handoff.model.HandOff;
import java.util.Comparator;

/* loaded from: classes6.dex */
public final class p implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(-((HandOff) obj).getCreateTime()), Long.valueOf(-((HandOff) obj2).getCreateTime()));
    }
}
