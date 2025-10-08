package vb1;

import java.util.Comparator;

/* loaded from: classes8.dex */
public final class d implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final d f380748d = new d();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        k kVar = (k) obj;
        k kVar2 = (k) obj2;
        if (kotlin.jvm.internal.o.b(kVar, kVar2)) {
            return 0;
        }
        return kVar.hashCode() - kVar2.hashCode();
    }
}
