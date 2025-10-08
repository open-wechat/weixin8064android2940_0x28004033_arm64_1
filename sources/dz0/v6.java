package dz0;

import java.util.Comparator;
import wq4.k04;

/* loaded from: classes7.dex */
public final class v6 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final v6 f217450d = new v6();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((k04) obj2).getLong(4), ((k04) obj).getLong(4));
    }
}
