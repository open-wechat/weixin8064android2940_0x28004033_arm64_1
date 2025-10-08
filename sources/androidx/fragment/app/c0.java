package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public class c0 extends androidx.activity.result.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f6943a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f6944b;

    public c0(Fragment fragment, AtomicReference atomicReference, e0.b bVar) {
        this.f6944b = fragment;
        this.f6943a = atomicReference;
    }

    @Override // androidx.activity.result.c
    public void a(Object obj, s3.m mVar) {
        androidx.activity.result.c cVar = (androidx.activity.result.c) this.f6943a.get();
        if (cVar == null) {
            throw new IllegalStateException("Operation cannot be started before fragment is in created state");
        }
        cVar.a(obj, mVar);
    }

    @Override // androidx.activity.result.c
    public void b() {
        androidx.activity.result.c cVar = (androidx.activity.result.c) this.f6943a.getAndSet(null);
        if (cVar != null) {
            cVar.b();
        }
    }
}
