package vj;

import java.util.NoSuchElementException;

/* loaded from: classes9.dex */
public final class ja {
    public ja(kotlin.jvm.internal.i iVar) {
    }

    public final ka a(int i16) {
        for (ka kaVar : ka.values()) {
            if (kaVar.f383156d == i16) {
                return kaVar;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
