package c1;

import j1.a2;

/* loaded from: classes12.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f18994d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f18995e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(f fVar, l lVar) {
        super(1);
        this.f18994d = fVar;
        this.f18995e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        kotlin.jvm.internal.o.g(DisposableEffect, "$this$DisposableEffect");
        f fVar = this.f18994d;
        k1.i iVar = ((h) fVar).f18991a;
        l lVar = this.f18995e;
        iVar.b(lVar);
        return new i(fVar, lVar);
    }
}
