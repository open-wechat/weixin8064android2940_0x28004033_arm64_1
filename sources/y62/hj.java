package y62;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.a42;

/* loaded from: classes7.dex */
public final class hj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a42 f430828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f430829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kj f430830g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hj(a42 a42Var, ViewGroup viewGroup, kj kjVar, Continuation continuation) {
        super(2, continuation);
        this.f430828e = a42Var;
        this.f430829f = viewGroup;
        this.f430830g = kjVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new hj(this.f430828e, this.f430829f, this.f430830g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((hj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430827d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long jMax = Math.max(this.f430828e.getInteger(3), 0) * 1000;
            this.f430827d = 1;
            if (kotlinx.coroutines.j1.b(jMax, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f430829f.setVisibility(8);
        kj.N3(this.f430830g);
        return oh5.f0.f319900a;
    }
}
