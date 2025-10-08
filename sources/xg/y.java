package xg;

import java.util.Comparator;
import yg.e3;

/* loaded from: classes11.dex */
public class y implements Comparator {
    public y(z zVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Integer.compare(((e3) obj2).b(), ((e3) obj).b());
    }
}
