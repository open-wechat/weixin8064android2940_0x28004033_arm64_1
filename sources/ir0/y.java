package ir0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272166d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f272167e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f272168f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f272168f = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        y yVar = new y(this.f272168f, continuation);
        yVar.f272167e = obj;
        return yVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        x0 x0Var2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272166d;
        d0 d0Var = this.f272168f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (x0) this.f272167e;
            i iVar = d0Var.f272090f;
            hi3.q qVar = d0Var.f272089e;
            this.f272167e = x0Var;
            this.f272166d = 1;
            if (iVar.c(qVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x0 x0Var3 = (x0) this.f272167e;
                ResultKt.throwOnFailure(obj);
                x0Var2 = x0Var3;
                o0 o0Var = p1.f293214a;
                kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.internal.b0.f293133a, null, new x(d0Var, (List) obj, null), 2, null);
                return oh5.f0.f319900a;
            }
            x0 x0Var4 = (x0) this.f272167e;
            ResultKt.throwOnFailure(obj);
            x0Var = x0Var4;
        }
        i iVar2 = d0Var.f272090f;
        hi3.q qVar2 = d0Var.f272089e;
        this.f272167e = x0Var;
        this.f272166d = 2;
        Object objA = iVar2.a(qVar2, this);
        if (objA == aVar) {
            return aVar;
        }
        x0Var2 = x0Var;
        obj = objA;
        o0 o0Var2 = p1.f293214a;
        kotlinx.coroutines.l.d(x0Var2, kotlinx.coroutines.internal.b0.f293133a, null, new x(d0Var, (List) obj, null), 2, null);
        return oh5.f0.f319900a;
    }
}
