package ni5;

import java.util.Comparator;

/* loaded from: classes14.dex */
public class m1 implements Comparator {
    public m1(di5.p pVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        Integer numB = ti5.f0.b((ti5.g0) obj, (ti5.g0) obj2);
        return Integer.valueOf(numB == null ? 0 : numB.intValue()).intValue();
    }
}
