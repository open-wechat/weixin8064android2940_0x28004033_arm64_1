package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ix1;

/* loaded from: classes.dex */
public final class fr extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ix1 f430664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gr f430665f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr(ix1 ix1Var, gr grVar, Continuation continuation) {
        super(2, continuation);
        this.f430664e = ix1Var;
        this.f430665f = grVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fr(this.f430664e, this.f430665f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fr) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430663d;
        ix1 ix1Var = this.f430664e;
        gr grVar = this.f430665f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long integer = ix1Var.getInteger(1) * 1000;
            com.tencent.mm.sdk.platformtools.m2.j(grVar.f430760m, "launch delay job, delay = " + integer, null);
            this.f430663d = 1;
            if (kotlinx.coroutines.j1.b(integer, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        com.tencent.mm.sdk.platformtools.m2.j(grVar.f430760m, "doReportInternal after " + ix1Var.getInteger(1) + "s, report size = " + grVar.f430761n.size(), null);
        grVar.P3("after delay");
        return oh5.f0.f319900a;
    }
}
