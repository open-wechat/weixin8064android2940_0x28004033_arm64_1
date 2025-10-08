package qi5;

import java.util.Map;

/* loaded from: classes14.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public final Map f337496a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f337497b;

    public n(Map map, Map map2, Map map3, k kVar) {
        if (map == null) {
            a(0);
            throw null;
        }
        if (map2 == null) {
            a(1);
            throw null;
        }
        if (map3 == null) {
            a(2);
            throw null;
        }
        this.f337496a = map;
        this.f337497b = map3;
    }

    public static /* synthetic */ void a(int i16) {
        Object[] objArr = new Object[3];
        if (i16 == 1) {
            objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
        } else if (i16 != 2) {
            objArr[0] = "primitiveTypeToArrayKotlinType";
        } else {
            objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }
}
