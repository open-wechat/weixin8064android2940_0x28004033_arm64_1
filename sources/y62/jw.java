package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ye4;

/* loaded from: classes3.dex */
public final class jw extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ rw f431050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ye4 f431051f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw(rw rwVar, ye4 ye4Var, Continuation continuation) {
        super(2, continuation);
        this.f431050e = rwVar;
        this.f431051f = ye4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new jw(this.f431050e, this.f431051f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((jw) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431049d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rw rwVar = this.f431050e;
            String str = rwVar.f431654m;
            StringBuilder sb6 = new StringBuilder("receive moneyoff info ");
            ye4 ye4Var = this.f431051f;
            sb6.append(ye4Var != null ? ye4Var.toJSON() : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            this.f431049d = 1;
            if (rw.N3(rwVar, ye4Var, this) == aVar) {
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
