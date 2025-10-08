package s75;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class k implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((h) ((Map.Entry) obj2).getValue()).f353716a), Long.valueOf(((h) ((Map.Entry) obj).getValue()).f353716a));
    }
}
