package gc;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Method f237192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ic.c f237193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f237194f;

    public e(Method method, ic.c cVar, Object[] objArr) {
        this.f237192d = method;
        this.f237193e = cVar;
        this.f237194f = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method method = this.f237192d;
            kotlin.jvm.internal.o.d(method);
            method.invoke(this.f237193e, this.f237194f);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
