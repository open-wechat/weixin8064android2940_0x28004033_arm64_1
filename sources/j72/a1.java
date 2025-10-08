package j72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.hb4;
import y62.fl;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o1 f278101e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hb4 f278102f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(o1 o1Var, hb4 hb4Var, Continuation continuation) {
        super(2, continuation);
        this.f278101e = o1Var;
        this.f278102f = hb4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f278101e, this.f278102f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278100d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fl flVar = this.f278101e.f278289b;
            hb4 hb4Var = this.f278102f;
            String str = hb4Var != null ? hb4Var.f400713m : null;
            this.f278100d = 1;
            if (flVar.O3(str, true, this) == aVar) {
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
