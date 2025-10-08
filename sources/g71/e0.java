package g71;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class e0 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        float f16 = ((f0) obj).f236467c;
        float f17 = ((f0) obj2).f236467c;
        if (f16 < f17) {
            return -1;
        }
        return f17 < f16 ? 1 : 0;
    }
}
