package lj5;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f298434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar) {
        super(1);
        this.f298434d = gVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        yi5.c cVar;
        String str;
        String str2;
        String str3;
        q0 kotlinClass = (q0) obj;
        kotlin.jvm.internal.o.g(kotlinClass, "kotlinClass");
        g gVar = this.f298434d;
        gVar.getClass();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        d dVar = new d(gVar, map, kotlinClass, map3, map2);
        Class klass = ((yi5.g) kotlinClass).f437112a;
        kotlin.jvm.internal.o.g(klass, "klass");
        Method[] declaredMethods = klass.getDeclaredMethods();
        kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
        int length = declaredMethods.length;
        int i16 = 0;
        while (true) {
            cVar = yi5.c.f437109a;
            str = "toString(...)";
            str2 = "getParameterTypes(...)";
            str3 = "(";
            if (i16 >= length) {
                break;
            }
            Method method = declaredMethods[i16];
            sj5.g gVarK = sj5.g.k(method.getName());
            Method[] methodArr = declaredMethods;
            StringBuilder sb6 = new StringBuilder("(");
            Class<?>[] parameterTypes = method.getParameterTypes();
            kotlin.jvm.internal.o.f(parameterTypes, "getParameterTypes(...)");
            int i17 = length;
            for (Class<?> cls : parameterTypes) {
                kotlin.jvm.internal.o.d(cls);
                sb6.append(zi5.i.b(cls));
            }
            sb6.append(")");
            Class<?> returnType = method.getReturnType();
            kotlin.jvm.internal.o.f(returnType, "getReturnType(...)");
            sb6.append(zi5.i.b(returnType));
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            o0 o0VarA = dVar.a(gVarK, string);
            Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
            kotlin.jvm.internal.o.f(declaredAnnotations, "getDeclaredAnnotations(...)");
            int length2 = declaredAnnotations.length;
            int i18 = 0;
            while (i18 < length2) {
                Annotation annotation = declaredAnnotations[i18];
                kotlin.jvm.internal.o.d(annotation);
                Class clsB = ci5.a.b(ci5.a.a(annotation));
                Annotation[] annotationArr = declaredAnnotations;
                m0 m0VarB = ((c) o0VarA).b(zi5.i.a(clsB), new yi5.b(annotation));
                if (m0VarB != null) {
                    cVar.c(m0VarB, annotation, clsB);
                }
                i18++;
                declaredAnnotations = annotationArr;
            }
            Annotation[][] parameterAnnotations = method.getParameterAnnotations();
            kotlin.jvm.internal.o.f(parameterAnnotations, "getParameterAnnotations(...)");
            Annotation[][] annotationArr2 = parameterAnnotations;
            int length3 = annotationArr2.length;
            for (int i19 = 0; i19 < length3; i19++) {
                Annotation[] annotationArr3 = annotationArr2[i19];
                kotlin.jvm.internal.o.d(annotationArr3);
                int length4 = annotationArr3.length;
                int i26 = 0;
                while (i26 < length4) {
                    Annotation annotation2 = annotationArr3[i26];
                    Class clsB2 = ci5.a.b(ci5.a.a(annotation2));
                    Annotation[][] annotationArr4 = annotationArr2;
                    int i27 = length3;
                    Annotation[] annotationArr5 = annotationArr3;
                    m0 m0VarC = ((b) o0VarA).c(i19, zi5.i.a(clsB2), new yi5.b(annotation2));
                    if (m0VarC != null) {
                        cVar.c(m0VarC, annotation2, clsB2);
                    }
                    i26++;
                    annotationArr2 = annotationArr4;
                    length3 = i27;
                    annotationArr3 = annotationArr5;
                }
            }
            ((c) o0VarA).a();
            i16++;
            declaredMethods = methodArr;
            length = i17;
        }
        Constructor<?>[] declaredConstructors = klass.getDeclaredConstructors();
        kotlin.jvm.internal.o.f(declaredConstructors, "getDeclaredConstructors(...)");
        int length5 = declaredConstructors.length;
        int i28 = 0;
        while (i28 < length5) {
            Constructor<?> constructor = declaredConstructors[i28];
            sj5.g gVar2 = sj5.i.f356885e;
            kotlin.jvm.internal.o.d(constructor);
            StringBuilder sb7 = new StringBuilder(str3);
            Constructor<?>[] constructorArr = declaredConstructors;
            Class<?>[] parameterTypes2 = constructor.getParameterTypes();
            kotlin.jvm.internal.o.f(parameterTypes2, str2);
            int i29 = length5;
            int length6 = parameterTypes2.length;
            String str4 = str2;
            int i36 = 0;
            while (i36 < length6) {
                Class<?> cls2 = parameterTypes2[i36];
                kotlin.jvm.internal.o.d(cls2);
                sb7.append(zi5.i.b(cls2));
                i36++;
                parameterTypes2 = parameterTypes2;
            }
            sb7.append(")V");
            String string2 = sb7.toString();
            kotlin.jvm.internal.o.f(string2, str);
            o0 o0VarA2 = dVar.a(gVar2, string2);
            Annotation[] declaredAnnotations2 = constructor.getDeclaredAnnotations();
            kotlin.jvm.internal.o.f(declaredAnnotations2, "getDeclaredAnnotations(...)");
            int length7 = declaredAnnotations2.length;
            int i37 = 0;
            while (i37 < length7) {
                Annotation annotation3 = declaredAnnotations2[i37];
                kotlin.jvm.internal.o.d(annotation3);
                Annotation[] annotationArr6 = declaredAnnotations2;
                Class clsB3 = ci5.a.b(ci5.a.a(annotation3));
                int i38 = length7;
                String str5 = str;
                String str6 = str3;
                m0 m0VarB2 = ((c) o0VarA2).b(zi5.i.a(clsB3), new yi5.b(annotation3));
                if (m0VarB2 != null) {
                    cVar.c(m0VarB2, annotation3, clsB3);
                }
                i37++;
                length7 = i38;
                declaredAnnotations2 = annotationArr6;
                str = str5;
                str3 = str6;
            }
            String str7 = str;
            String str8 = str3;
            Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
            kotlin.jvm.internal.o.d(parameterAnnotations2);
            if (!(parameterAnnotations2.length == 0)) {
                int length8 = constructor.getParameterTypes().length - parameterAnnotations2.length;
                int length9 = parameterAnnotations2.length;
                for (int i39 = 0; i39 < length9; i39++) {
                    Annotation[] annotationArr7 = parameterAnnotations2[i39];
                    kotlin.jvm.internal.o.d(annotationArr7);
                    int length10 = annotationArr7.length;
                    int i46 = 0;
                    while (i46 < length10) {
                        Annotation[][] annotationArr8 = parameterAnnotations2;
                        Annotation annotation4 = annotationArr7[i46];
                        int i47 = length9;
                        Class clsB4 = ci5.a.b(ci5.a.a(annotation4));
                        Annotation[] annotationArr9 = annotationArr7;
                        int i48 = length8;
                        int i49 = length10;
                        HashMap map4 = map;
                        m0 m0VarC2 = ((b) o0VarA2).c(i39 + length8, zi5.i.a(clsB4), new yi5.b(annotation4));
                        if (m0VarC2 != null) {
                            cVar.c(m0VarC2, annotation4, clsB4);
                        }
                        i46++;
                        parameterAnnotations2 = annotationArr8;
                        annotationArr7 = annotationArr9;
                        length9 = i47;
                        length8 = i48;
                        length10 = i49;
                        map = map4;
                    }
                }
            }
            ((c) o0VarA2).a();
            i28++;
            declaredConstructors = constructorArr;
            length5 = i29;
            str2 = str4;
            str = str7;
            str3 = str8;
            map = map;
        }
        HashMap map5 = map;
        Field[] declaredFields = klass.getDeclaredFields();
        kotlin.jvm.internal.o.f(declaredFields, "getDeclaredFields(...)");
        int length11 = declaredFields.length;
        int i56 = 0;
        while (i56 < length11) {
            Field field = declaredFields[i56];
            sj5.g gVarK2 = sj5.g.k(field.getName());
            Class<?> type = field.getType();
            kotlin.jvm.internal.o.f(type, "getType(...)");
            String desc = zi5.i.b(type);
            kotlin.jvm.internal.o.g(desc, "desc");
            String strH = gVarK2.h();
            kotlin.jvm.internal.o.f(strH, "asString(...)");
            u0 u0Var = new u0(strH + '#' + desc, null);
            ArrayList arrayList = new ArrayList();
            Annotation[] declaredAnnotations3 = field.getDeclaredAnnotations();
            kotlin.jvm.internal.o.f(declaredAnnotations3, "getDeclaredAnnotations(...)");
            int length12 = declaredAnnotations3.length;
            int i57 = 0;
            while (i57 < length12) {
                Annotation annotation5 = declaredAnnotations3[i57];
                kotlin.jvm.internal.o.d(annotation5);
                Class clsB5 = ci5.a.b(ci5.a.a(annotation5));
                Field[] fieldArr = declaredFields;
                int i58 = length11;
                m0 m0VarR = dVar.f298418a.r(zi5.i.a(clsB5), new yi5.b(annotation5), arrayList);
                if (m0VarR != null) {
                    cVar.c(m0VarR, annotation5, clsB5);
                }
                i57++;
                declaredFields = fieldArr;
                length11 = i58;
            }
            Field[] fieldArr2 = declaredFields;
            int i59 = length11;
            if (!arrayList.isEmpty()) {
                dVar.f298419b.put(u0Var, arrayList);
            }
            i56++;
            declaredFields = fieldArr2;
            length11 = i59;
        }
        return new n(map5, map2, map3);
    }
}
