package lt1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class d0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f300314d;

    /* renamed from: e */
    public final /* synthetic */ g0 f300315e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f300315e = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d0(this.f300315e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300314d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0 g0Var = this.f300315e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.SpringLuckyEggViewModel", "load egg", null);
            o0 o0Var = p1.f293216c;
            c0 c0Var = new c0(g0Var, null);
            this.f300314d = 1;
            obj = kotlinx.coroutines.l.g(o0Var, c0Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        mv0.e eVar = (mv0.e) obj;
        if ((eVar != null ? eVar.f307209o : null) == null) {
            m2.e("MicroMsg.SpringLuckyEggViewModel", "couldn't find the luck egg", null);
            g0Var.f300332m.setValue(jt1.a.f284119g);
            return f0Var;
        }
        g0Var.f300337r.setValue(eVar.f307209o);
        g0Var.f300333n.setValue(eVar.f307209o.f307189n);
        g0Var.f300328f = eVar.f307209o.f307182d;
        this.f300314d = 2;
        return g0.A3(g0Var, this) == aVar ? aVar : f0Var;
    }
}
