package h62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import qb2.w6;
import wq4.jo1;
import wq4.nb4;

/* loaded from: classes3.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f259297d;

    /* renamed from: e, reason: collision with root package name */
    public int f259298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nb4 f259299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t f259300g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(nb4 nb4Var, t tVar, Continuation continuation) {
        super(2, continuation);
        this.f259299f = nb4Var;
        this.f259300g = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f259299f, this.f259300g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        t tVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f259298e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jo1 jo1Var = this.f259299f.f405560f;
            if (jo1Var != null) {
                w6 w6Var = w6.f335063a;
                t tVar2 = this.f259300g;
                this.f259297d = tVar2;
                this.f259298e = 1;
                if (w6Var.k(jo1Var, this) == aVar) {
                    return aVar;
                }
                tVar = tVar2;
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        tVar = (t) this.f259297d;
        ResultKt.throwOnFailure(obj);
        tVar.D3();
        return f0.f319900a;
    }
}
