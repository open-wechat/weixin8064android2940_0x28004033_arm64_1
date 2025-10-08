package ix4;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class d0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b((Long) ((Map.Entry) obj).getValue(), (Long) ((Map.Entry) obj2).getValue());
    }
}
