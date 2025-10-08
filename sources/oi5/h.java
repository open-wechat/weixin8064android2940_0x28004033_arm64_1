package oi5;

import java.lang.reflect.Proxy;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class h {
    public static final Object a(Class annotationClass, Map values, List methods) throws IllegalArgumentException {
        kotlin.jvm.internal.o.g(annotationClass, "annotationClass");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(methods, "methods");
        oh5.g gVarA = oh5.h.a(new e(values));
        Object objNewProxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new d(annotationClass, values, oh5.h.a(new g(annotationClass, values)), gVarA, methods));
        kotlin.jvm.internal.o.e(objNewProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return objNewProxyInstance;
    }
}
