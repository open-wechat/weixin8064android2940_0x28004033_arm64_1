package dh;

import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public abstract class c2 {

    /* renamed from: a, reason: collision with root package name */
    public ThreadLocal f211325a;

    public abstract Object a();

    public Object b() {
        WeakReference weakReference;
        Object obj;
        ThreadLocal threadLocal = this.f211325a;
        if (threadLocal != null && (weakReference = (WeakReference) threadLocal.get()) != null && (obj = weakReference.get()) != null) {
            return obj;
        }
        Object objA = a();
        WeakReference weakReference2 = new WeakReference(objA);
        ThreadLocal threadLocal2 = new ThreadLocal();
        this.f211325a = threadLocal2;
        threadLocal2.set(weakReference2);
        return objA;
    }
}
