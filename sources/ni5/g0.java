package ni5;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import kotlin.coroutines.Continuation;

/* loaded from: classes11.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f311668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(k0 k0Var) {
        super(0);
        this.f311668d = k0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Type[] lowerBounds;
        k0 k0Var = this.f311668d;
        Type type = null;
        if (k0Var.isSuspend()) {
            Object objI0 = ph5.n0.i0(k0Var.i().a());
            ParameterizedType parameterizedType = objI0 instanceof ParameterizedType ? (ParameterizedType) objI0 : null;
            if (kotlin.jvm.internal.o.b(parameterizedType != null ? parameterizedType.getRawType() : null, Continuation.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                kotlin.jvm.internal.o.f(actualTypeArguments, "getActualTypeArguments(...)");
                Object objG0 = ph5.z.g0(actualTypeArguments);
                WildcardType wildcardType = objG0 instanceof WildcardType ? (WildcardType) objG0 : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    type = (Type) ph5.z.J(lowerBounds);
                }
            }
        }
        return type == null ? k0Var.i().getReturnType() : type;
    }
}
