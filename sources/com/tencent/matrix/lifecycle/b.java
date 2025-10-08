package com.tencent.matrix.lifecycle;

/* loaded from: classes11.dex */
public abstract class b {
    public static void a(IBackgroundStatefulOwner iBackgroundStatefulOwner, androidx.lifecycle.y lifecycleOwner, g callback) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(callback, "callback");
        d dVar = new d(callback);
        callback.f34109a = dVar;
        iBackgroundStatefulOwner.observeWithLifecycle(lifecycleOwner, dVar);
    }

    public static void b(IBackgroundStatefulOwner iBackgroundStatefulOwner, g callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        c cVar = new c(callback);
        callback.f34109a = cVar;
        iBackgroundStatefulOwner.observeForever(cVar);
    }

    public static void c(IBackgroundStatefulOwner iBackgroundStatefulOwner, g callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        k kVar = callback.f34109a;
        if (kVar != null) {
            iBackgroundStatefulOwner.removeObserver(kVar);
        }
    }
}
