package gk5;

import java.util.List;

/* loaded from: classes11.dex */
public final class b0 implements c0 {
    public static /* synthetic */ void c(int i16) {
        Object[] objArr = new Object[3];
        if (i16 != 1) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "unresolvedSuperClasses";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
        if (i16 != 2) {
            objArr[2] = "reportIncompleteHierarchy";
        } else {
            objArr[2] = "reportCannotInferVisibility";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // gk5.c0
    public void a(ti5.g gVar, List list) {
        if (gVar == null) {
            c(0);
            throw null;
        }
        if (list != null) {
            return;
        }
        c(1);
        throw null;
    }

    @Override // gk5.c0
    public void b(ti5.d dVar) {
        if (dVar != null) {
            return;
        }
        c(2);
        throw null;
    }
}
