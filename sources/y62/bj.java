package y62;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.c42;

/* loaded from: classes7.dex */
public final class bj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c42 f430309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f430310f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kj f430311g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(c42 c42Var, ViewGroup viewGroup, kj kjVar, Continuation continuation) {
        super(2, continuation);
        this.f430309e = c42Var;
        this.f430310f = viewGroup;
        this.f430311g = kjVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new bj(this.f430309e, this.f430310f, this.f430311g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((bj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430308d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long jMax = Math.max(this.f430309e.getInteger(2), 0) * 1000;
            this.f430308d = 1;
            if (kotlinx.coroutines.j1.b(jMax, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f430310f.setVisibility(8);
        kj.N3(this.f430311g);
        return oh5.f0.f319900a;
    }
}
