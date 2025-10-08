package pj0;

import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f327742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f327743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f327744f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar, d dVar, u uVar) {
        super(0);
        this.f327742d = oVar;
        this.f327743e = dVar;
        this.f327744f = uVar;
    }

    @Override // di5.a
    public Object invoke() {
        for (p pVar : this.f327742d.f327756d) {
            d dVar = this.f327743e;
            kotlin.jvm.internal.o.e(dVar, "null cannot be cast to non-null type T of com.tencent.mm.loader.loader.LoaderCore.dispatch.<no name provided>.invoke$lambda$0");
            pVar.a(dVar, this.f327744f);
        }
        return f0.f319900a;
    }
}
