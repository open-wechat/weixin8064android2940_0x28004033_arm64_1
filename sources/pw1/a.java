package pw1;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class a implements Comparator {
    public a(c cVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((ww1.a) obj).f417757a;
        int i17 = ((ww1.a) obj2).f417757a;
        if (i16 > i17) {
            return 1;
        }
        return i16 < i17 ? -1 : 0;
    }
}
