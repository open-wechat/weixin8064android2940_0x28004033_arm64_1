package gl0;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class m0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f254140d = new m0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return -kotlin.jvm.internal.o.j(((Number) obj).longValue(), ((Number) obj2).longValue());
    }
}
