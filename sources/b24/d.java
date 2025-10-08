package b24;

import java.util.Comparator;

/* loaded from: classes4.dex */
public final class d implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(((e24.f) obj2).field_readTime), Long.valueOf(((e24.f) obj).field_readTime));
    }
}
