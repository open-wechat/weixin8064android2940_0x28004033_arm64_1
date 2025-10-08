package e72;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class q implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f219542d;

    public q(r rVar) {
        this.f219542d = rVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iIntValue;
        h hVar = (h) obj;
        boolean z16 = hVar instanceof j;
        int iIntValue2 = Integer.MAX_VALUE;
        r rVar = this.f219542d;
        if (z16) {
            Integer numValueOf = Integer.valueOf(rVar.f219549s.indexOf(Integer.valueOf(hVar.type())));
            if (!(numValueOf.intValue() >= 0)) {
                numValueOf = null;
            }
            iIntValue = numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE;
        } else {
            iIntValue = Integer.MIN_VALUE;
        }
        Integer numValueOf2 = Integer.valueOf(iIntValue);
        h hVar2 = (h) obj2;
        if (hVar2 instanceof j) {
            Integer numValueOf3 = Integer.valueOf(rVar.f219549s.indexOf(Integer.valueOf(hVar2.type())));
            Integer num = numValueOf3.intValue() >= 0 ? numValueOf3 : null;
            if (num != null) {
                iIntValue2 = num.intValue();
            }
        } else {
            iIntValue2 = Integer.MIN_VALUE;
        }
        return rh5.a.b(numValueOf2, Integer.valueOf(iIntValue2));
    }
}
