package j21;

import java.util.Comparator;

/* loaded from: classes8.dex */
public final class h implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final h f276191d = new h();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        g gVar = (g) obj;
        g gVar2 = (g) obj2;
        if (kotlin.jvm.internal.o.b(gVar, gVar2)) {
            return 0;
        }
        return gVar.hashCode() - gVar2.hashCode();
    }
}
