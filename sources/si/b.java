package si;

import java.util.Comparator;

/* loaded from: classes11.dex */
public class b implements Comparator {
    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        pi.a aVar = (pi.a) obj;
        pi.a aVar2 = (pi.a) obj2;
        return Integer.compare((aVar2.f327456c + 1) * aVar2.f327455b, (aVar.f327456c + 1) * aVar.f327455b);
    }
}
