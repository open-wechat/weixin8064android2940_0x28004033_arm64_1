package cf3;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes7.dex */
public class b implements Comparator {
    public b(c cVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((Double) ((Map.Entry) obj2).getValue()).compareTo((Double) ((Map.Entry) obj).getValue());
    }
}
