package to;

import java.io.Serializable;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public final class n implements Comparator, Serializable {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iC;
        uo.a aVar = (uo.a) obj;
        uo.a aVar2 = (uo.a) obj2;
        AtomicInteger atomicInteger = uo.a.f374522z;
        if (aVar != aVar2) {
            if (aVar != null) {
                if (aVar2 != null) {
                    if (!aVar.equals(aVar2)) {
                        long j16 = aVar.f374528f - aVar2.f374528f;
                        if (j16 <= 0) {
                            if (j16 >= 0) {
                                int i16 = aVar.f374538p - aVar2.f374538p;
                                if (i16 <= 0) {
                                    if (i16 >= 0) {
                                        long j17 = aVar.f374525c - aVar2.f374525c;
                                        if (j17 <= 0) {
                                            if (j17 >= 0 && (iC = aVar.c() - aVar2.c()) <= 0) {
                                                if (iC >= 0) {
                                                    return iC;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return 1;
            }
            return -1;
        }
        return 0;
    }
}
