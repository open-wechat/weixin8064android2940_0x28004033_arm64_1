package ni5;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;

/* loaded from: classes11.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w3 f311768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f311769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ oh5.g f311770f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(w3 w3Var, int i16, oh5.g gVar) {
        super(0);
        this.f311768d = w3Var;
        this.f311769e = i16;
        this.f311770f = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        w3 w3Var = this.f311768d;
        Type typeJ = w3Var.j();
        if (typeJ instanceof Class) {
            Class cls = (Class) typeJ;
            Class componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            kotlin.jvm.internal.o.d(componentType);
            return componentType;
        }
        boolean z16 = typeJ instanceof GenericArrayType;
        int i16 = this.f311769e;
        if (z16) {
            if (i16 == 0) {
                Type genericComponentType = ((GenericArrayType) typeJ).getGenericComponentType();
                kotlin.jvm.internal.o.d(genericComponentType);
                return genericComponentType;
            }
            throw new a4("Array type has been queried for a non-0th argument: " + w3Var);
        }
        if (!(typeJ instanceof ParameterizedType)) {
            throw new a4("Non-generic type has been queried for arguments: " + w3Var);
        }
        Type type = (Type) ((List) this.f311770f.getValue()).get(i16);
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            kotlin.jvm.internal.o.f(lowerBounds, "getLowerBounds(...)");
            Type type2 = (Type) ph5.z.L(lowerBounds);
            if (type2 == null) {
                Type[] upperBounds = wildcardType.getUpperBounds();
                kotlin.jvm.internal.o.f(upperBounds, "getUpperBounds(...)");
                type = (Type) ph5.z.J(upperBounds);
            } else {
                type = type2;
            }
        }
        kotlin.jvm.internal.o.d(type);
        return type;
    }
}
