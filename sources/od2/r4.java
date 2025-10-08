package od2;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class r4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        qb2.w6 w6Var = qb2.w6.f335063a;
        Map map = qb2.w6.f335081s;
        Integer num = (Integer) map.get(((z52.h) obj).field_rewardProductId);
        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
        Integer num2 = (Integer) map.get(((z52.h) obj2).field_rewardProductId);
        return rh5.a.b(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
    }
}
