package np0;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f313112d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f313113e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f313114f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(pq0.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f313114f = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g1 g1Var = new g1(this.f313114f, continuation);
        g1Var.f313113e = obj;
        return g1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313112d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f313113e;
            ArrayList arrayList = new ArrayList();
            for (pq0.q qVar : this.f313114f.f329777g.f329859g) {
                if (!(!(qVar.f329844s.length == 0))) {
                    qVar.a(ho0.u.f263604h);
                    arrayList.add(kotlinx.coroutines.l.b(x0Var, null, null, new f1(qVar, null), 3, null));
                }
            }
            this.f313112d = 1;
            obj = kotlinx.coroutines.h.a(arrayList, this);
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
