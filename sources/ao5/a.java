package ao5;

import java.util.Comparator;

/* loaded from: classes14.dex */
public final class a implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        e eVar = (e) obj;
        e eVar2 = (e) obj2;
        long j16 = eVar.f8320a;
        long j17 = eVar2.f8320a;
        if (j16 != j17) {
            if (j16 >= j17) {
                if (j16 > j17) {
                    return 1;
                }
                return 0;
            }
            return -1;
        }
        long j18 = eVar.f8323d;
        long j19 = eVar2.f8323d;
        if (j18 >= j19) {
            if (j18 > j19) {
                return 1;
            }
            return 0;
        }
        return -1;
    }
}
