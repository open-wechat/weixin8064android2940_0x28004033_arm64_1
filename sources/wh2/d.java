package wh2;

import com.tencent.mm.modelbase.f;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import wq4.dr2;
import zg2.g;

/* loaded from: classes9.dex */
public final class d extends l implements p {

    /* renamed from: d */
    public int f392079d;

    /* renamed from: e */
    public /* synthetic */ Object f392080e;

    /* renamed from: f */
    public final /* synthetic */ String f392081f;

    /* renamed from: g */
    public final /* synthetic */ ug2.c f392082g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, ug2.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f392081f = str;
        this.f392082g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f392081f, this.f392082g, continuation);
        dVar.f392080e = obj;
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        dr2 dr2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f392079d;
        String str = this.f392081f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f392080e;
            c cVar = new c(this.f392082g, str);
            th5.l f7257e = x0Var.getF7257e();
            int i17 = q2.K0;
            g gVar = new g(cVar, (q2) f7257e.get(p2.f293217d), null, str);
            this.f392079d = 1;
            obj = iq1.l.h(gVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        f fVar = (f) obj;
        if (fVar != null && (dr2Var = (dr2) fVar.f66523d) != null) {
            e.f392084b.E3(dr2Var.f397540w * 1000);
        }
        e.f392085c.remove(str);
        return f0.f319900a;
    }
}
