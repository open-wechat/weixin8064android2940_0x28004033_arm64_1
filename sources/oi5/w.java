package oi5;

import java.lang.reflect.Field;

/* loaded from: classes14.dex */
public final class w extends a0 implements i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Field field, boolean z16) {
        super(field, z16, false, null);
        kotlin.jvm.internal.o.g(field, "field");
    }

    @Override // oi5.a0, oi5.k
    public Object call(Object[] args) throws IllegalAccessException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(args, "args");
        c(args);
        ((Field) this.f320117a).set(null, ph5.z.a0(args));
        return oh5.f0.f319900a;
    }
}
