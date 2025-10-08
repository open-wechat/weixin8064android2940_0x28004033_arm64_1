package oi5;

import java.lang.reflect.Field;

/* loaded from: classes14.dex */
public final class s extends u {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Field field) {
        super(field, true, null);
        kotlin.jvm.internal.o.g(field, "field");
    }

    @Override // oi5.j0
    public void c(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        d(ph5.z.L(args));
    }
}
