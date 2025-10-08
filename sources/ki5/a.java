package ki5;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public final class a implements GenericArrayType, Type {

    /* renamed from: d */
    public final Type f290477d;

    public a(Type elementType) {
        kotlin.jvm.internal.o.g(elementType, "elementType");
        this.f290477d = elementType;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            if (kotlin.jvm.internal.o.b(this.f290477d, ((GenericArrayType) obj).getGenericComponentType())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public Type getGenericComponentType() {
        return this.f290477d;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return h0.a(this.f290477d) + "[]";
    }

    public int hashCode() {
        return this.f290477d.hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
