package g9;

import com.google.android.exoplayer2.Format;
import java.util.Comparator;

/* loaded from: classes15.dex */
public final class d implements Comparator {
    public d(c cVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((Format) obj2).f25705e - ((Format) obj).f25705e;
    }
}
