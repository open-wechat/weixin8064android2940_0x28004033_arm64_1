package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pg1;

/* loaded from: classes3.dex */
public final class ib extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ub f430899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pg1 f430900e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f430901f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(ub ubVar, pg1 pg1Var, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f430899d = ubVar;
        this.f430900e = pg1Var;
        this.f430901f = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ib(this.f430899d, this.f430900e, this.f430901f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ib) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.plugin.finder.live.plugin.d dVarP3 = this.f430899d.P3();
        if (dVarP3 == null) {
            return null;
        }
        dVarP3.y1(this.f430900e, this.f430901f, true);
        return oh5.f0.f319900a;
    }
}
