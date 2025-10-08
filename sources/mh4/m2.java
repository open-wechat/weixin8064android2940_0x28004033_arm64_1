package mh4;

import java.util.Comparator;
import wq4.ef4;

/* loaded from: classes8.dex */
public class m2 implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        double d16 = ((ef4) obj).f398167e;
        double d17 = ((ef4) obj2).f398167e;
        if (d16 > d17) {
            return 1;
        }
        return d16 < d17 ? -1 : 0;
    }
}
