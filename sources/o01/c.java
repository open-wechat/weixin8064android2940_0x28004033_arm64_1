package o01;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import wq4.t6;
import wq4.u6;

/* loaded from: classes.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f315806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f315807e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f315808f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f315807e = str;
        this.f315808f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f315807e, this.f315808f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f315806d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t6 t6Var = new t6();
            t6Var.f410520d = this.f315807e;
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66577d = 6663;
            lVar.f66576c = "/cgi-bin/micromsg-bin/analysercptinfo";
            lVar.f66574a = t6Var;
            lVar.f66575b = new u6();
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
            iVar.k(oVarA);
            this.f315806d = 1;
            obj = ch0.h.b(iVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                if (i16 == 3) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean zB = fVar.b();
        di5.l lVar2 = this.f315808f;
        if (!zB) {
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            a aVar2 = new a(fVar, lVar2, null);
            this.f315806d = 2;
            return kotlinx.coroutines.l.g(f3Var, aVar2, this) == aVar ? aVar : f0Var;
        }
        u6 u6Var = (u6) fVar.f66523d;
        o0 o0Var2 = p1.f293214a;
        f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        b bVar = new b(lVar2, u6Var, null);
        this.f315806d = 3;
        return kotlinx.coroutines.l.g(f3Var2, bVar, this) == aVar ? aVar : f0Var;
    }
}
