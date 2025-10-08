package rg;

import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.view.Choreographer;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class z0 implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f345440a = oh5.h.b(oh5.i.f319903d, y0.f345431d);

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f345441b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k1 f345442c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f345443d;

    public z0(Object obj, k1 k1Var, Class cls) {
        this.f345441b = obj;
        this.f345442c = k1Var;
        this.f345443d = cls;
    }

    public final Object a(Method method, Object[] objArr) {
        Object obj = this.f345441b;
        if (obj != null) {
            return objArr == null ? method.invoke(obj, new Object[0]) : method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        }
        return null;
    }

    public final boolean b() {
        boolean zBooleanValue;
        boolean zB;
        Map map = (Map) this.f345440a.getValue();
        k1 k1Var = this.f345442c;
        synchronized (map) {
            Map map2 = (Map) this.f345440a.getValue();
            Integer numValueOf = Integer.valueOf(Process.myTid());
            Object objValueOf = map2.get(numValueOf);
            if (objValueOf == null) {
                if (!k1Var.A()) {
                    if (Looper.getMainLooper() == Looper.myLooper()) {
                        zB = k1Var.B();
                    } else {
                        String name = Thread.currentThread().getName();
                        Collection<String> collection = k1Var.f436284a.f423264d.f423233w;
                        if (collection == null) {
                            collection = ph5.p0.f327427d;
                        }
                        if (!collection.isEmpty()) {
                            for (String str : collection) {
                                kotlin.jvm.internal.o.d(name);
                                if (wk5.n0.y(name, str, false)) {
                                }
                            }
                        }
                        zB = false;
                    }
                    objValueOf = Boolean.valueOf(zB);
                    map2.put(numValueOf, objValueOf);
                }
                zB = true;
                objValueOf = Boolean.valueOf(zB);
                map2.put(numValueOf, objValueOf);
            }
            zBooleanValue = ((Boolean) objValueOf).booleanValue();
        }
        return zBooleanValue;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws SecurityException {
        Object[] array;
        Object obj2;
        Object obj3;
        Runnable callback;
        Object[] array2;
        Object obj4;
        Object obj5;
        Runnable callback2;
        kotlin.jvm.internal.o.g(method, "method");
        int i16 = 0;
        try {
            wi.e.f392165a.g("Matrix.battery.LooperTaskMonitorFeatureKt", 100, new x0(method, objArr));
            String name = method.getName();
            if (name != null) {
                int iHashCode = name.hashCode();
                k1 k1Var = this.f345442c;
                String str = "";
                if (iHashCode == -1879582208) {
                    if (name.equals("messageDispatched")) {
                        if (objArr != null && objArr.length >= 2) {
                            int length = objArr.length;
                            int i17 = 0;
                            while (true) {
                                if (i17 >= length) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = objArr[i17];
                                if (obj2 instanceof g1) {
                                    break;
                                }
                                i17++;
                            }
                            g1 g1Var = obj2 instanceof g1 ? (g1) obj2 : null;
                            int length2 = objArr.length;
                            int i18 = 0;
                            while (true) {
                                if (i18 >= length2) {
                                    obj3 = null;
                                    break;
                                }
                                obj3 = objArr[i18];
                                if (obj3 instanceof Message) {
                                    break;
                                }
                                i18++;
                            }
                            Message message = obj3 instanceof Message ? (Message) obj3 : null;
                            if (g1Var != null && message != null) {
                                g1Var.f345289a = message.getTarget().getClass().getName();
                                Runnable callback3 = message.getCallback();
                                bt4.a aVar = callback3 instanceof bt4.a ? (bt4.a) callback3 : null;
                                if (aVar == null || (callback = ((com.tencent.mm.sdk.platformtools.p3) aVar).f182420d) == null) {
                                    callback = message.getCallback();
                                }
                                String name2 = callback != null ? callback.getClass().getName() : null;
                                if (name2 != null) {
                                    str = name2;
                                }
                                g1Var.f345290b = str;
                                g1Var.f345291c = message.what;
                                k1.y(k1Var, g1Var);
                            }
                        }
                        if (objArr != null) {
                            ArrayList arrayList = new ArrayList(objArr.length);
                            for (Object obj6 : objArr) {
                                if (obj6 instanceof g1) {
                                    obj6 = ((g1) obj6).f345292d;
                                }
                                arrayList.add(obj6);
                            }
                            array = arrayList.toArray(new Object[0]);
                        } else {
                            array = null;
                        }
                        return a(method, array);
                    }
                } else if (iHashCode == 43687879) {
                    if (name.equals("dispatchingThrewException")) {
                        if (objArr != null && objArr.length >= 2) {
                            int length3 = objArr.length;
                            int i19 = 0;
                            while (true) {
                                if (i19 >= length3) {
                                    obj4 = null;
                                    break;
                                }
                                obj4 = objArr[i19];
                                if (obj4 instanceof g1) {
                                    break;
                                }
                                i19++;
                            }
                            g1 g1Var2 = obj4 instanceof g1 ? (g1) obj4 : null;
                            int length4 = objArr.length;
                            int i26 = 0;
                            while (true) {
                                if (i26 >= length4) {
                                    obj5 = null;
                                    break;
                                }
                                obj5 = objArr[i26];
                                if (obj5 instanceof Message) {
                                    break;
                                }
                                i26++;
                            }
                            Message message2 = obj5 instanceof Message ? (Message) obj5 : null;
                            if (g1Var2 != null && message2 != null) {
                                g1Var2.f345289a = message2.getTarget().getClass().getName();
                                Runnable callback4 = message2.getCallback();
                                bt4.a aVar2 = callback4 instanceof bt4.a ? (bt4.a) callback4 : null;
                                if (aVar2 == null || (callback2 = ((com.tencent.mm.sdk.platformtools.p3) aVar2).f182420d) == null) {
                                    callback2 = message2.getCallback();
                                }
                                String name3 = callback2 != null ? callback2.getClass().getName() : null;
                                if (name3 != null) {
                                    str = name3;
                                }
                                g1Var2.f345290b = str;
                                g1Var2.f345291c = message2.what;
                                k1.y(k1Var, g1Var2);
                            }
                        }
                        if (objArr != null) {
                            ArrayList arrayList2 = new ArrayList(objArr.length);
                            for (Object obj7 : objArr) {
                                if (obj7 instanceof g1) {
                                    obj7 = ((g1) obj7).f345292d;
                                }
                                arrayList2.add(obj7);
                            }
                            array2 = arrayList2.toArray(new Object[0]);
                        } else {
                            array2 = null;
                        }
                        return a(method, array2);
                    }
                } else if (iHashCode == 901629185 && name.equals("messageDispatchStarting")) {
                    Object objA = a(method, objArr);
                    if (!b()) {
                        return objA;
                    }
                    if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
                        i0 i0Var = i0.f345307a;
                        Choreographer choreographer = Choreographer.getInstance();
                        kotlin.jvm.internal.o.f(choreographer, "getInstance(...)");
                        i0Var.b(choreographer);
                    }
                    g1 g1VarA = g1.f345286f.a("", "", 0, objA);
                    String str2 = "stub#" + g1VarA.f345293e;
                    kotlin.jvm.internal.o.g(str2, "<set-?>");
                    g1VarA.f345290b = str2;
                    k1.z(k1Var, g1VarA);
                    return g1VarA;
                }
            }
            return a(method, objArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Matrix.battery.LooperTaskMonitorFeatureKt", e16, "invoke Looper.Observer failed", new Object[0]);
            if (!k1.f345319n) {
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (objArr != null) {
                int length5 = objArr.length;
                int i27 = 0;
                int i28 = 0;
                while (i27 < length5) {
                    linkedHashMap.put("arg-" + i28, String.valueOf(objArr[i27]));
                    i27++;
                    i28++;
                }
            }
            Object obj8 = this.f345441b;
            if (obj8 != null) {
                linkedHashMap.put("originObserver-type", obj8.getClass().getName());
                Class cls = this.f345443d;
                Class<?>[] interfaces = cls.getInterfaces();
                kotlin.jvm.internal.o.f(interfaces, "getInterfaces(...)");
                int length6 = interfaces.length;
                int i29 = 0;
                int i36 = 0;
                while (i29 < length6) {
                    int i37 = i36 + 1;
                    Method[] declaredMethods = interfaces[i29].getDeclaredMethods();
                    kotlin.jvm.internal.o.f(declaredMethods, "getDeclaredMethods(...)");
                    int length7 = declaredMethods.length;
                    int i38 = i16;
                    while (i16 < length7) {
                        String string = declaredMethods[i16].toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        linkedHashMap.put("originObserver-i" + i36 + "-m" + i38, string);
                        i16++;
                        i38++;
                    }
                    i29++;
                    i36 = i37;
                    i16 = 0;
                }
                Method[] declaredMethods2 = cls.getDeclaredMethods();
                kotlin.jvm.internal.o.f(declaredMethods2, "getDeclaredMethods(...)");
                int length8 = declaredMethods2.length;
                int i39 = 0;
                int i46 = 0;
                while (i46 < length8) {
                    String string2 = declaredMethods2[i46].toString();
                    kotlin.jvm.internal.o.f(string2, "toString(...)");
                    linkedHashMap.put("originObserver-m" + i39, string2);
                    i46++;
                    i39++;
                }
            }
            String name4 = method.getName();
            String string3 = Arrays.toString(objArr);
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            zn.a.a(1, "errHookLooper", e16, linkedHashMap, "invokeObserver", name4, string3);
            return null;
        }
    }
}
