package fj5;

import cj5.l0;

/* loaded from: classes14.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f229864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ui5.k f229865e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, ui5.k kVar) {
        super(0);
        this.f229864d = lVar;
        this.f229865e = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f229864d;
        kotlin.jvm.internal.o.g(lVar, "<this>");
        ui5.k additionalAnnotations = this.f229865e;
        kotlin.jvm.internal.o.g(additionalAnnotations, "additionalAnnotations");
        return lVar.f229900a.f229882q.b((l0) lVar.f229903d.getValue(), additionalAnnotations);
    }
}
