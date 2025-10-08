package fl0;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class d6 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b((String) ((Map.Entry) obj).getKey(), (String) ((Map.Entry) obj2).getKey());
    }
}
