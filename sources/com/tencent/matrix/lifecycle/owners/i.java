package com.tencent.matrix.lifecycle.owners;

import android.app.Service;
import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.ArrayMap;
import com.tencent.matrix.lifecycle.q0;
import java.lang.reflect.Field;
import java.lang.reflect.Proxy;
import java.util.Map;

/* loaded from: classes11.dex */
public final class i implements Handler.Callback {

    /* renamed from: d, reason: collision with root package name */
    public boolean f34162d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler.Callback f34163e;

    public i(Handler.Callback callback) {
        this.f34163e = callback;
    }

    public static final void a(i iVar) throws IllegalAccessException, IllegalArgumentException {
        iVar.getClass();
        ForegroundServiceLifecycleOwner foregroundServiceLifecycleOwner = ForegroundServiceLifecycleOwner.INSTANCE;
        ArrayMap arrayMap = ForegroundServiceLifecycleOwner.ActivityThreadmServices;
        if (arrayMap != null) {
            for (Map.Entry entry : arrayMap.entrySet()) {
                ForegroundServiceLifecycleOwner foregroundServiceLifecycleOwner2 = ForegroundServiceLifecycleOwner.INSTANCE;
                Field field = ForegroundServiceLifecycleOwner.fieldServicemActivityManager;
                Object obj = field != null ? field.get(entry.getValue()) : null;
                kotlin.jvm.internal.o.d(obj);
                if (!Proxy.isProxyClass(obj.getClass()) || !kotlin.jvm.internal.o.b(Proxy.getInvocationHandler(obj), ForegroundServiceLifecycleOwner.fgServiceHandler)) {
                    if (ForegroundServiceLifecycleOwner.fgServiceHandler == null) {
                        vi.j.c("Matrix.lifecycle.FgService", "first inject", new Object[0]);
                        ForegroundServiceLifecycleOwner.fgServiceHandler = new d(obj);
                    }
                    vi.j.c("Matrix.lifecycle.FgService", "going to inject " + entry.getValue(), new Object[0]);
                    Object value = entry.getValue();
                    if (value == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.app.Service");
                    }
                    Service service = (Service) value;
                    q0.f34198f.a().post(new e(iVar, new ComponentName(service, service.getClass().getName())));
                    Field field2 = ForegroundServiceLifecycleOwner.fieldServicemActivityManager;
                    if (field2 != null) {
                        Object value2 = entry.getValue();
                        ClassLoader classLoader = obj.getClass().getClassLoader();
                        Class<?>[] interfaces = obj.getClass().getInterfaces();
                        d dVar = ForegroundServiceLifecycleOwner.fgServiceHandler;
                        kotlin.jvm.internal.o.d(dVar);
                        field2.set(value2, Proxy.newProxyInstance(classLoader, interfaces, dVar));
                    }
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        if (this.f34162d) {
            vi.j.b("Matrix.lifecycle.FgService", "reentrant!!! ignore this msg: " + msg.what, new Object[0]);
            return false;
        }
        int i16 = msg.what;
        if (i16 == 114) {
            ForegroundServiceLifecycleOwner foregroundServiceLifecycleOwner = ForegroundServiceLifecycleOwner.INSTANCE;
            Handler handler = ForegroundServiceLifecycleOwner.ActivityThreadmH;
            if (handler != null) {
                handler.post(new f(this));
            }
        } else if (i16 == 116) {
            ForegroundServiceLifecycleOwner foregroundServiceLifecycleOwner2 = ForegroundServiceLifecycleOwner.INSTANCE;
            Handler handler2 = ForegroundServiceLifecycleOwner.ActivityThreadmH;
            if (handler2 != null) {
                handler2.post(new h(this));
            }
        }
        this.f34162d = true;
        Handler.Callback callback = this.f34163e;
        Boolean boolValueOf = callback != null ? Boolean.valueOf(callback.handleMessage(msg)) : null;
        this.f34162d = false;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }
}
