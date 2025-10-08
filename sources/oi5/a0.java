package oi5;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* loaded from: classes14.dex */
public abstract class a0 extends j0 {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f320093e;

    /* JADX WARN: Illegal instructions before constructor call */
    public a0(Field field, boolean z16, boolean z17, kotlin.jvm.internal.i iVar) {
        Class TYPE = Void.TYPE;
        kotlin.jvm.internal.o.f(TYPE, "TYPE");
        Class<?> declaringClass = z17 ? field.getDeclaringClass() : null;
        Type genericType = field.getGenericType();
        kotlin.jvm.internal.o.f(genericType, "getGenericType(...)");
        super(field, TYPE, declaringClass, new Type[]{genericType}, null);
        this.f320093e = z16;
    }

    @Override // oi5.j0
    public void c(Object[] args) {
        kotlin.jvm.internal.o.g(args, "args");
        j.a(this, args);
        if (this.f320093e && ph5.z.a0(args) == null) {
            throw new IllegalArgumentException("null is not allowed as a value for this property.");
        }
    }

    @Override // oi5.k
    public Object call(Object[] args) throws IllegalAccessException, IllegalArgumentException {
        kotlin.jvm.internal.o.g(args, "args");
        c(args);
        ((Field) this.f320117a).set(this.f320119c != null ? ph5.z.J(args) : null, ph5.z.a0(args));
        return oh5.f0.f319900a;
    }
}
