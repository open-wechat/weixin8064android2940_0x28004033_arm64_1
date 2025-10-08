package gl0;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class l0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f254130d = new l0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return -kotlin.jvm.internal.o.j(((Number) obj).longValue(), ((Number) obj2).longValue());
    }
}
