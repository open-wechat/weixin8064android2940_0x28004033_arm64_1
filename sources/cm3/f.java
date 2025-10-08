package cm3;

import java.util.NoSuchElementException;

/* loaded from: classes9.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final g a(int i16) {
        for (g gVar : g.f25270e) {
            if (gVar.ordinal() == i16) {
                return gVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
