package dh;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public class y1 implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2 f211473a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f211474b;

    public y1(a2 a2Var, Object obj) {
        this.f211473a = a2Var;
        this.f211474b = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        Object obj2 = this.f211474b;
        a2 a2Var = this.f211473a;
        if (a2Var != null) {
            a2Var.b(method, objArr);
            Object objA = a2Var.a(obj2, method, objArr);
            if (objA != null) {
                return objA;
            }
        }
        return method.invoke(obj2, objArr);
    }
}
