package dk5;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class k extends wj5.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f212246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f212247b;

    public k(ArrayList arrayList, l lVar) {
        this.f212246a = arrayList;
        this.f212247b = lVar;
    }

    @Override // wj5.p
    public void a(ti5.d fakeOverride) {
        kotlin.jvm.internal.o.g(fakeOverride, "fakeOverride");
        wj5.x.r(fakeOverride, null);
        this.f212246a.add(fakeOverride);
    }

    @Override // wj5.o
    public void c(ti5.d fromSuper, ti5.d fromCurrent) {
        kotlin.jvm.internal.o.g(fromSuper, "fromSuper");
        kotlin.jvm.internal.o.g(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.f212247b.f212249b + ": " + fromSuper + " vs " + fromCurrent).toString());
    }
}
