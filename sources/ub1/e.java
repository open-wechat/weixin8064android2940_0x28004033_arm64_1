package ub1;

import java.util.Comparator;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final e f371806d = new e();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        d dVar = (d) obj;
        d dVar2 = (d) obj2;
        if (o.b(dVar, dVar2)) {
            return 0;
        }
        return dVar.hashCode() - dVar2.hashCode();
    }
}
