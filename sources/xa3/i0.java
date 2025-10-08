package xa3;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes.dex */
public final class i0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f421919d = new i0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Map.Entry entry = (Map.Entry) obj;
        Map.Entry entry2 = (Map.Entry) obj2;
        if (((Number) entry.getValue()).longValue() > ((Number) entry2.getValue()).longValue()) {
            return -1;
        }
        return ((Number) entry.getValue()).longValue() < ((Number) entry2.getValue()).longValue() ? 1 : 0;
    }
}
