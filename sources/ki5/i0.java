package ki5;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class i0 implements WildcardType, Type {

    /* renamed from: f, reason: collision with root package name */
    public static final i0 f290494f = new i0(null, null);

    /* renamed from: d, reason: collision with root package name */
    public final Type f290495d;

    /* renamed from: e, reason: collision with root package name */
    public final Type f290496e;

    public i0(Type type, Type type2) {
        this.f290495d = type;
        this.f290496e = type2;
    }

    public boolean equals(Object obj) {
        if (obj instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) obj;
            if (Arrays.equals(getUpperBounds(), wildcardType.getUpperBounds()) && Arrays.equals(getLowerBounds(), wildcardType.getLowerBounds())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getLowerBounds() {
        Type type = this.f290496e;
        return type == null ? new Type[0] : new Type[]{type};
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        Type type = this.f290496e;
        if (type != null) {
            return "? super " + h0.a(type);
        }
        Type type2 = this.f290495d;
        if (type2 == null || kotlin.jvm.internal.o.b(type2, Object.class)) {
            return "?";
        }
        return "? extends " + h0.a(type2);
    }

    @Override // java.lang.reflect.WildcardType
    public Type[] getUpperBounds() {
        Type[] typeArr = new Type[1];
        Type type = this.f290495d;
        if (type == null) {
            type = Object.class;
        }
        typeArr[0] = type;
        return typeArr;
    }

    public int hashCode() {
        return Arrays.hashCode(getUpperBounds()) ^ Arrays.hashCode(getLowerBounds());
    }

    public String toString() {
        return getTypeName();
    }
}
