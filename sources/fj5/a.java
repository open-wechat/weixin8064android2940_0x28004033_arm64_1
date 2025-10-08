package fj5;

import cj5.l0;

/* loaded from: classes14.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f229862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ti5.i f229863e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(l lVar, ti5.i iVar) {
        super(0);
        this.f229862d = lVar;
        this.f229863e = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        ui5.k additionalAnnotations = this.f229863e.getAnnotations();
        l lVar = this.f229862d;
        kotlin.jvm.internal.o.g(lVar, "<this>");
        kotlin.jvm.internal.o.g(additionalAnnotations, "additionalAnnotations");
        return lVar.f229900a.f229882q.b((l0) lVar.f229903d.getValue(), additionalAnnotations);
    }
}
