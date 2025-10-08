package rg;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class c3 implements Comparator {
    public c3(String str, String str2) {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Map.Entry entry = (Map.Entry) obj;
        Integer num = 1;
        Integer num2 = wk5.i0.n((String) entry.getKey(), "Bad", true) ? 2 : wk5.i0.n((String) entry.getKey(), "Miss", true) ? num : 0;
        Map.Entry entry2 = (Map.Entry) obj2;
        if (wk5.i0.n((String) entry2.getKey(), "Bad", true)) {
            num = 2;
        } else if (!wk5.i0.n((String) entry2.getKey(), "Miss", true)) {
            num = 0;
        }
        return rh5.a.b(num2, num);
    }
}
