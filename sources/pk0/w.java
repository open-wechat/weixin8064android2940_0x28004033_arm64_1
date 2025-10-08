package pk0;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class w implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((MagicSclViewContainer) obj).getActiveTime()), Long.valueOf(((MagicSclViewContainer) obj2).getActiveTime()));
    }
}
