package nh;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class u0$$a0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Map.Entry entry = (Map.Entry) obj2;
        Object value = ((Map.Entry) obj).getValue();
        double dDoubleValue = value instanceof Double ? ((Double) value).doubleValue() : 0.0d;
        Object value2 = entry.getValue();
        double dDoubleValue2 = dDoubleValue - (value2 instanceof Double ? ((Double) value2).doubleValue() : 0.0d);
        if (dDoubleValue2 == 0.0d) {
            return 0;
        }
        return dDoubleValue2 > 0.0d ? -1 : 1;
    }
}
