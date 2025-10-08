package com.tencent.matrix.lifecycle.owners;

import android.content.ComponentName;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes11.dex */
public final class d implements InvocationHandler {

    /* renamed from: a */
    public final oh5.g f34125a = oh5.h.a(c.f34123d);

    /* renamed from: b */
    public final Object f34126b;

    public d(Object obj) {
        this.f34126b = obj;
    }

    public final HashSet a() {
        return (HashSet) ((oh5.n) this.f34125a).getValue();
    }

    public final void b(ComponentName componentName) {
        boolean z16;
        kotlin.jvm.internal.o.g(componentName, "componentName");
        synchronized (a()) {
            vi.j.c("Matrix.lifecycle.FgService", "hack onStartForeground: " + componentName, new Object[0]);
            if (a().isEmpty()) {
                vi.j.c("Matrix.lifecycle.FgService", "should turn ON", new Object[0]);
                z16 = true;
            } else {
                z16 = false;
            }
            a().add(componentName);
        }
        if (z16) {
            vi.j.c("Matrix.lifecycle.FgService", "do turn ON", new Object[0]);
            ForegroundServiceLifecycleOwner.INSTANCE.turnOn();
        }
    }

    public final void c(ComponentName componentName) {
        boolean z16;
        kotlin.jvm.internal.o.g(componentName, "componentName");
        synchronized (a()) {
            vi.j.c("Matrix.lifecycle.FgService", "hack onStopForeground: " + componentName, new Object[0]);
            a().remove(componentName);
            if (a().isEmpty()) {
                vi.j.c("Matrix.lifecycle.FgService", "should turn OFF", new Object[0]);
                z16 = true;
            } else {
                z16 = false;
            }
        }
        if (z16) {
            vi.j.c("Matrix.lifecycle.FgService", "do turn OFF", new Object[0]);
            ForegroundServiceLifecycleOwner.INSTANCE.turnOff();
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object... args) {
        Object objInvoke;
        kotlin.jvm.internal.o.g(args, "args");
        if (method != null) {
            try {
                objInvoke = method.invoke(this.f34126b, Arrays.copyOf(args, args.length));
            } catch (Throwable th6) {
                vi.j.d("Matrix.lifecycle.FgService", th6, "", new Object[0]);
                return null;
            }
        } else {
            objInvoke = null;
        }
        if (kotlin.jvm.internal.o.b(method != null ? method.getName() : null, "setServiceForeground")) {
            String string = Arrays.toString(args);
            kotlin.jvm.internal.o.f(string, "java.util.Arrays.toString(this)");
            vi.j.c("Matrix.lifecycle.FgService", "real invoked setServiceForeground: ".concat(string), new Object[0]);
            if (args.length <= 3 || args[3] != null) {
                Object obj2 = args[0];
                if (obj2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.ComponentName");
                }
                b((ComponentName) obj2);
            } else {
                Object obj3 = args[0];
                if (obj3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.content.ComponentName");
                }
                c((ComponentName) obj3);
            }
        }
        return objInvoke;
    }
}
