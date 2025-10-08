package ki5;

import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes11.dex */
public final class d0 implements ParameterizedType, Type {

    /* renamed from: d */
    public final Class f290488d;

    /* renamed from: e */
    public final Type f290489e;

    /* renamed from: f */
    public final Type[] f290490f;

    public d0(Class rawType, Type type, List typeArguments) {
        kotlin.jvm.internal.o.g(rawType, "rawType");
        kotlin.jvm.internal.o.g(typeArguments, "typeArguments");
        this.f290488d = rawType;
        this.f290489e = type;
        this.f290490f = (Type[]) typeArguments.toArray(new Type[0]);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (kotlin.jvm.internal.o.b(this.f290488d, parameterizedType.getRawType()) && kotlin.jvm.internal.o.b(this.f290489e, parameterizedType.getOwnerType())) {
                if (Arrays.equals(this.f290490f, parameterizedType.getActualTypeArguments())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type[] getActualTypeArguments() {
        return this.f290490f;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getOwnerType() {
        return this.f290489e;
    }

    @Override // java.lang.reflect.ParameterizedType
    public Type getRawType() {
        return this.f290488d;
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() throws IOException {
        StringBuilder sb6 = new StringBuilder();
        Class cls = this.f290488d;
        Type type = this.f290489e;
        if (type != null) {
            sb6.append(h0.a(type));
            sb6.append("$");
            sb6.append(cls.getSimpleName());
        } else {
            sb6.append(h0.a(cls));
        }
        Type[] typeArr = this.f290490f;
        if (!(typeArr.length == 0)) {
            ph5.z.U(typeArr, sb6, null, "<", ">", 0, null, c0.f290487d, 50, null);
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public int hashCode() {
        int iHashCode = this.f290488d.hashCode();
        Type type = this.f290489e;
        return (iHashCode ^ (type != null ? type.hashCode() : 0)) ^ Arrays.hashCode(this.f290490f);
    }

    public String toString() {
        return getTypeName();
    }
}
