package gl0;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class k2 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final k2 f254127d = new k2();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return -kotlin.jvm.internal.o.j(((Number) obj).longValue(), ((Number) obj2).longValue());
    }
}
