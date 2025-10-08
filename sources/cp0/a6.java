package cp0;

import com.tencent.maas.base.MJID;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f204726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJID f204727e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(q6 q6Var, MJID mjid, Continuation continuation) {
        super(2, continuation);
        this.f204726d = q6Var;
        this.f204727e = mjid;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a6(this.f204726d, this.f204727e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a6 a6Var = (a6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oq0.g gVar;
        oq0.g gVar2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q6 q6Var = this.f204726d;
        pq0.a0 a0VarO4 = q6Var.o4();
        MJID mjid = this.f204727e;
        if (a0VarO4 != null && (gVar2 = a0VarO4.H) != null) {
            gVar2.f(mjid);
        }
        pq0.a0 a0VarO42 = q6Var.o4();
        if (a0VarO42 != null && (gVar = a0VarO42.H) != null) {
            gVar.b(mjid);
        }
        return oh5.f0.f319900a;
    }
}
