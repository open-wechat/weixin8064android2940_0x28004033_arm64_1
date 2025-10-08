package j9;

import java.util.Comparator;

/* loaded from: classes15.dex */
public final class v implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        float f16 = ((w) obj).f278631c;
        float f17 = ((w) obj2).f278631c;
        if (f16 < f17) {
            return -1;
        }
        return f17 < f16 ? 1 : 0;
    }
}
