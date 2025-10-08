package t91;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class w0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final w0 f362715d = new w0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        di5.a aVar = (di5.a) obj;
        di5.a aVar2 = (di5.a) obj2;
        if (kotlin.jvm.internal.o.b(aVar, aVar2)) {
            return 0;
        }
        return aVar.hashCode() - aVar2.hashCode();
    }
}
