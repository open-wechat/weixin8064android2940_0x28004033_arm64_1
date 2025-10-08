package v6;

import androidx.lifecycle.x;
import androidx.lifecycle.y;

/* loaded from: classes12.dex */
public final class g extends androidx.lifecycle.o {

    /* renamed from: b, reason: collision with root package name */
    public static final g f379151b = new g();

    /* renamed from: c, reason: collision with root package name */
    public static final y f379152c = new g$$a();

    @Override // androidx.lifecycle.o
    public void a(x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
        if (!(observer instanceof androidx.lifecycle.f)) {
            throw new IllegalArgumentException((observer + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        androidx.lifecycle.f fVar = (androidx.lifecycle.f) observer;
        y yVar = f379152c;
        fVar.onCreate(yVar);
        fVar.onStart(yVar);
        fVar.onResume(yVar);
    }

    @Override // androidx.lifecycle.o
    public androidx.lifecycle.n b() {
        return androidx.lifecycle.n.RESUMED;
    }

    @Override // androidx.lifecycle.o
    public void c(x observer) {
        kotlin.jvm.internal.o.g(observer, "observer");
    }

    public String toString() {
        return "coil.request.GlobalLifecycle";
    }
}
