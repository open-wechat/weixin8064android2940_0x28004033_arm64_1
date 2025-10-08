package cz2;

import java.util.Comparator;

/* loaded from: classes10.dex */
public class b implements Comparator {
    public b(a aVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((String) obj).length() - ((String) obj2).length();
    }
}
