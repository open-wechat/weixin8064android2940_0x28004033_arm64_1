package lm;

import java.util.Comparator;

/* loaded from: classes7.dex */
public class a implements Comparator {
    public a(b bVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((String) obj).compareToIgnoreCase((String) obj2);
    }
}
