package wj5;

import java.util.Comparator;
import ti5.d2;
import ti5.n0;
import ti5.o1;

/* loaded from: classes14.dex */
public class n implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final n f392530d = new n();

    public static int a(ti5.m mVar) {
        if (i.n(mVar)) {
            return 8;
        }
        if (mVar instanceof ti5.l) {
            return 7;
        }
        if (mVar instanceof o1) {
            return ((o1) mVar).a0() == null ? 6 : 5;
        }
        if (mVar instanceof n0) {
            return ((n0) mVar).a0() == null ? 4 : 3;
        }
        if (mVar instanceof ti5.g) {
            return 2;
        }
        return mVar instanceof d2 ? 1 : 0;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Integer numValueOf;
        ti5.m mVar = (ti5.m) obj;
        ti5.m mVar2 = (ti5.m) obj2;
        int iA = a(mVar2) - a(mVar);
        if (iA != 0) {
            numValueOf = Integer.valueOf(iA);
        } else if (i.n(mVar) && i.n(mVar2)) {
            numValueOf = 0;
        } else {
            int iCompareTo = mVar.getName().f356877d.compareTo(mVar2.getName().f356877d);
            numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
