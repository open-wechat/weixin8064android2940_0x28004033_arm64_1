package a62;

import java.util.Comparator;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final b f1398d = new b();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        f fVar = (f) obj;
        f fVar2 = (f) obj2;
        a aVar = a.f1397a;
        o.d(fVar);
        int iA = aVar.a(fVar);
        o.d(fVar2);
        return iA - aVar.a(fVar2);
    }
}
