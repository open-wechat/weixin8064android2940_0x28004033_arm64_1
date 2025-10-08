package b1;

import j1.p4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f10732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f10733e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(l2 l2Var, Continuation continuation) {
        super(2, continuation);
        this.f10733e = l2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f10733e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10732d;
        l2 l2Var = this.f10733e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0.d dVar = l2Var.f10736b;
            i3.m mVar = new i3.m(l2Var.f10737c);
            this.f10732d = 1;
            if (dVar.d(mVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((p4) l2Var.f10738d).setValue(Boolean.FALSE);
        return oh5.f0.f319900a;
    }
}
