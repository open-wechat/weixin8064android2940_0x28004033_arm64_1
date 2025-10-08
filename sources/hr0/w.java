package hr0;

import jr0.t6;
import jr0.z7;
import js0.m7;
import js0.v6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import yq0.i2;

/* loaded from: classes6.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f264513d;

    /* renamed from: e */
    public /* synthetic */ Object f264514e;

    /* renamed from: f */
    public final /* synthetic */ c0 f264515f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f264515f = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w wVar = new w(this.f264515f, continuation);
        wVar.f264514e = obj;
        return wVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((i2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f264513d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0 c0Var = this.f264515f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i2 i2Var = (i2) this.f264514e;
            z7 z7Var = c0Var.f264416g;
            this.f264513d = 1;
            kotlinx.coroutines.l.d(z7Var.f283093J, null, null, new t6(i2Var, z7Var, null), 3, null);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        i2 f65516g = c0Var.d().getF65516g();
        if (f65516g == null || (str = f65516g.f438533a) == null) {
            str = "";
        }
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new v6(m7Var, str, null), 3, null);
        return f0Var;
    }
}
