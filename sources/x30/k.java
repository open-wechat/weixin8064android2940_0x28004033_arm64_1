package x30;

import bv4.n0;
import dv0.k1;
import dv0.n1;
import dv0.p1;
import dv0.u1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import r53.w3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f419720d;

    /* renamed from: e, reason: collision with root package name */
    public int f419721e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f419722f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelimage.g f419723g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(com.tencent.mm.modelimage.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f419723g = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k kVar = new k(this.f419723g, continuation);
        kVar.f419722f = obj;
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        n1 n1VarA;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419721e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f419722f = (x0) this.f419722f;
            com.tencent.mm.modelimage.g gVar = this.f419723g;
            this.f419720d = gVar;
            this.f419721e = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            com.tencent.mm.modelbase.f fVar = new com.tencent.mm.modelbase.f();
            gVar.f66917u = new j(fVar, rVar, gVar);
            ((k1) ((w3) n0.c(w3.class))).getClass();
            p1 p1Var = u1.f216446a;
            if (p1Var == null || (n1VarA = ((ti1.l) p1Var).a(gVar)) == null) {
                fVar.f66520a = 3;
                fVar.f66521b = -1;
                rVar.resumeWith(Result.m311constructorimpl(fVar));
            } else {
                j1.d().g(n1VarA.f216387a);
            }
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
