package m7;

import java.io.File;
import java.util.Comparator;

/* loaded from: classes10.dex */
public final class e implements Comparator {
    public e(d dVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        long jLastModified = ((File) obj).lastModified();
        long jLastModified2 = ((File) obj2).lastModified();
        if (jLastModified < jLastModified2) {
            return -1;
        }
        return jLastModified == jLastModified2 ? 0 : 1;
    }
}
