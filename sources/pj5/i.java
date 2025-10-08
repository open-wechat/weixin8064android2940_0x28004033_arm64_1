package pj5;

import java.util.List;
import kotlin.jvm.internal.o;
import uj5.n;
import uj5.s;
import uj5.t;
import uj5.u;

/* loaded from: classes14.dex */
public abstract class i {
    public static final Object a(s sVar, u extension) {
        o.g(sVar, "<this>");
        o.g(extension, "extension");
        if (sVar.g(extension)) {
            return sVar.f(extension);
        }
        return null;
    }

    public static final Object b(s sVar, u extension, int i16) {
        o.g(sVar, "<this>");
        o.g(extension, "extension");
        sVar.k(extension);
        n nVar = sVar.f373513d;
        nVar.getClass();
        t tVar = extension.f373526d;
        if (!tVar.f373518f) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE = nVar.e(tVar);
        if (i16 >= (objE == null ? 0 : ((List) objE).size())) {
            return null;
        }
        sVar.k(extension);
        nVar.getClass();
        if (!tVar.f373518f) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objE2 = nVar.e(tVar);
        if (objE2 != null) {
            return extension.a(((List) objE2).get(i16));
        }
        throw new IndexOutOfBoundsException();
    }
}
