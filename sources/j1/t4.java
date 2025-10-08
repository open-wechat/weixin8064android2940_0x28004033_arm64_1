package j1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class t4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f275798d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f275799e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f275800f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f275801g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(di5.p pVar, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f275800f = pVar;
        this.f275801g = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t4 t4Var = new t4(this.f275800f, this.f275801g, continuation);
        t4Var.f275799e = obj;
        return t4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f275798d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f3 f3Var = new f3(this.f275801g, ((kotlinx.coroutines.x0) this.f275799e).getF7257e());
            this.f275798d = 1;
            if (this.f275800f.invoke(f3Var, this) == aVar) {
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
