package androidx.fragment.app;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public class b0 extends f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0.a f6933a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f6934b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e0.b f6935c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.activity.result.b f6936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fragment f6937e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(Fragment fragment, o0.a aVar, AtomicReference atomicReference, e0.b bVar, androidx.activity.result.b bVar2) {
        super(null);
        this.f6937e = fragment;
        this.f6933a = aVar;
        this.f6934b = atomicReference;
        this.f6935c = bVar;
        this.f6936d = bVar2;
    }

    @Override // androidx.fragment.app.f0
    public void a() {
        Fragment fragment = this.f6937e;
        this.f6934b.set(((androidx.activity.result.h) this.f6933a.apply(null)).d(fragment.generateActivityResultKey(), fragment, this.f6935c, this.f6936d));
    }
}
