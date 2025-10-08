package hr0;

import jr0.z7;
import js0.m7;
import js0.u6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import yq0.r1;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f264500d;

    /* renamed from: e */
    public /* synthetic */ Object f264501e;

    /* renamed from: f */
    public final /* synthetic */ c0 f264502f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f264502f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f264502f, continuation);
        tVar.f264501e = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((r1) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264500d;
        c0 c0Var = this.f264502f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r1 r1Var = (r1) this.f264501e;
            z7 z7Var = c0Var.f264416g;
            this.f264500d = 1;
            if (z7Var.m0(r1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        r1 f65508f = c0Var.c().getF65508f();
        if (f65508f == null || (str = f65508f.f438612a) == null) {
            str = "";
        }
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new u6(m7Var, str, null), 3, null);
        return oh5.f0.f319900a;
    }
}
