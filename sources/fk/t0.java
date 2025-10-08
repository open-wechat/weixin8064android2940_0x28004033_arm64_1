package fk;

import com.eclipsesource.mmv8.V8Object;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class t0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f230110d;

    /* renamed from: e */
    public final /* synthetic */ String f230111e;

    /* renamed from: f */
    public final /* synthetic */ Class f230112f;

    /* renamed from: g */
    public final /* synthetic */ q0 f230113g;

    public t0(q0 q0Var, Object obj, String str, Class cls) {
        this.f230113g = q0Var;
        this.f230110d = obj;
        this.f230111e = str;
        this.f230112f = cls;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f230113g;
        q0Var.getClass();
        Object obj = this.f230110d;
        ArrayList arrayList = new ArrayList();
        for (Class<?> superclass = obj.getClass(); superclass != Object.class; superclass = superclass.getSuperclass()) {
            Iterator it = new ArrayList(Arrays.asList(superclass.getDeclaredMethods())).iterator();
            while (it.hasNext()) {
                Method method = (Method) it.next();
                Class<? extends Annotation> cls = this.f230112f;
                if (cls == null || method.isAnnotationPresent(cls)) {
                    arrayList.add(method);
                }
            }
        }
        V8Object v8ObjectNewV8Object = q0Var.e().newV8Object();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Method method2 = (Method) it5.next();
            v8ObjectNewV8Object.registerJavaMethod(obj, method2.getName(), method2.getName(), method2.getParameterTypes());
        }
        q0Var.e().add(this.f230111e, v8ObjectNewV8Object);
        v8ObjectNewV8Object.release();
    }
}
