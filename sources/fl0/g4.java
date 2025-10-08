package fl0;

import android.app.ApplicationExitInfo;
import java.util.Comparator;

/* loaded from: classes11.dex */
public final class g4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((ApplicationExitInfo) obj).getTimestamp()), Long.valueOf(((ApplicationExitInfo) obj2).getTimestamp()));
    }
}
