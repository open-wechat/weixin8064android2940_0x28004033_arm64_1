package np0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import rq0.y8;

/* loaded from: classes6.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f313061d;

    /* renamed from: e */
    public final /* synthetic */ j2 f313062e;

    /* renamed from: f */
    public final /* synthetic */ pq0.q f313063f;

    /* renamed from: g */
    public final /* synthetic */ MJID f313064g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(j2 j2Var, pq0.q qVar, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f313062e = j2Var;
        this.f313063f = qVar;
        this.f313064g = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f313062e, this.f313063f, this.f313064g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f313061d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            pq0.q qVar = this.f313063f;
            j2 j2Var = this.f313062e;
            j2.g4(j2Var, qVar);
            j2.j4(j2Var, this.f313064g, ho0.w.f263610g);
            y8 y8VarG3 = j2Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            this.f313061d = 1;
            if (y8.T3(y8VarG3, null, null, false, this, 7, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
