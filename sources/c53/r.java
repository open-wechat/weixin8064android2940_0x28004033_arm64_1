package c53;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f19682d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f19683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f19684f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, Continuation continuation) {
        super(2, continuation);
        this.f19684f = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(this.f19684f, continuation);
        rVar.f19683e = obj;
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        e eVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f19682d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (x0) this.f19683e;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (x0) this.f19683e;
            ResultKt.throwOnFailure(obj);
        }
        while (y0.h(x0Var)) {
            s sVar = this.f19684f;
            f53.a aVar2 = sVar.f19687q;
            if (aVar2 == null) {
                kotlin.jvm.internal.o.o("controller");
                throw null;
            }
            oh5.l lVarA = ((f53.i) aVar2).a();
            int iIntValue = ((Number) lVarA.f319907d).intValue();
            int iIntValue2 = ((Number) lVarA.f319908e).intValue();
            if (iIntValue2 > 0 && (eVar = (e) sVar.f19685o.a(e.class)) != null) {
                ((l) eVar).U(iIntValue, iIntValue2);
            }
            long jMin = Math.min(1000 - (iIntValue % 1000), 500L);
            this.f19683e = x0Var;
            this.f19682d = 1;
            if (j1.b(jMin, this) == aVar) {
                return aVar;
            }
        }
        return f0.f319900a;
    }
}
