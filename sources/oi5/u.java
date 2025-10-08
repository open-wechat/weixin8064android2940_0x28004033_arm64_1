package oi5;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* loaded from: classes14.dex */
public abstract class u extends j0 {
    /* JADX WARN: Illegal instructions before constructor call */
    public u(Field field, boolean z16, kotlin.jvm.internal.i iVar) {
        Type genericType = field.getGenericType();
        kotlin.jvm.internal.o.f(genericType, "getGenericType(...)");
        super(field, genericType, z16 ? field.getDeclaringClass() : null, new Type[0], null);
    }

    @Override // oi5.k
    public Object call(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        c(args);
        return ((Field) this.f320117a).get(this.f320119c != null ? ph5.z.J(args) : null);
    }
}
