package rq0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f347989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f347990f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(float f16, float f17, Continuation continuation) {
        super(2, continuation);
        this.f347989e = f16;
        this.f347990f = f17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f347989e, this.f347990f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347988d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f347988d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            g1 g1Var = new g1(rVar);
            com.tencent.mm.sdk.platformtools.m2.j("LocationUIC", "pushLocationAddr: start", null);
            o20.f fVarAa = ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa();
            o20.h hVar = new o20.h(this.f347989e, this.f347990f);
            hVar.f316081g = true;
            hVar.f316077c = 6;
            ((ru0.g) fVarAa).b(hVar, g1Var);
            rVar.l(new f1(g1Var));
            obj = rVar.i();
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
