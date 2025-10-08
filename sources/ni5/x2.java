package ni5;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f311810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(y2 y2Var) {
        super(0);
        this.f311810d = y2Var;
    }

    @Override // di5.a
    public final Object invoke() throws SecurityException, li5.b {
        y2 y2Var = this.f311810d;
        Object objP = y2Var.p();
        try {
            Object obj = q3.f311750s;
            Object objA = y2Var.o() ? oi5.s0.a(y2Var.f311754p, y2Var.l()) : null;
            if (!(objA != obj)) {
                objA = null;
            }
            y2Var.o();
            AccessibleObject accessibleObject = objP instanceof AccessibleObject ? (AccessibleObject) objP : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(mi5.a.a(y2Var));
            }
            if (objP == null) {
                return null;
            }
            if (objP instanceof Field) {
                return ((Field) objP).get(objA);
            }
            if (!(objP instanceof Method)) {
                throw new AssertionError("delegate field/method " + objP + " neither field nor method");
            }
            int length = ((Method) objP).getParameterTypes().length;
            if (length == 0) {
                return ((Method) objP).invoke(null, new Object[0]);
            }
            if (length == 1) {
                Method method = (Method) objP;
                Object[] objArr = new Object[1];
                if (objA == null) {
                    Class<?> cls = ((Method) objP).getParameterTypes()[0];
                    kotlin.jvm.internal.o.f(cls, "get(...)");
                    objA = o4.e(cls);
                }
                objArr[0] = objA;
                return method.invoke(null, objArr);
            }
            if (length == 2) {
                Method method2 = (Method) objP;
                Class<?> cls2 = ((Method) objP).getParameterTypes()[1];
                kotlin.jvm.internal.o.f(cls2, "get(...)");
                return method2.invoke(null, objA, o4.e(cls2));
            }
            throw new AssertionError("delegate method " + objP + " should take 0, 1, or 2 parameters");
        } catch (IllegalAccessException e16) {
            throw new li5.b(e16);
        }
    }
}
