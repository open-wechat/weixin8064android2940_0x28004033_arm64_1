package oi5;

import java.lang.reflect.Field;

/* loaded from: classes14.dex */
public final class v extends a0 implements i {

    /* renamed from: f, reason: collision with root package name */
    public final Object f320143f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Field field, boolean z16, Object obj) {
        super(field, z16, false, null);
        kotlin.jvm.internal.o.g(field, "field");
        this.f320143f = obj;
    }

    @Override // oi5.a0, oi5.k
    public Object call(Object[] args) throws IllegalAccessException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(args, "args");
        c(args);
        ((Field) this.f320117a).set(this.f320143f, ph5.z.J(args));
        return oh5.f0.f319900a;
    }
}
