package md2;

import java.util.Comparator;
import wq4.xz3;

/* loaded from: classes3.dex */
public final class i4 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final i4 f304067d = new i4();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return (int) (((xz3) obj).getLong(1) - ((xz3) obj2).getLong(1));
    }
}
