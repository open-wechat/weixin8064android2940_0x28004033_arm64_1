package fe2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f228147e = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l4(this.f228147e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((l4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228146d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l5 l5Var = this.f228147e;
            com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "iscollect", null);
            kotlinx.coroutines.flow.i2 i2Var = ((zd2.v0) l5Var.c(zd2.v0.class)).R;
            k4 k4Var = new k4(l5Var);
            this.f228146d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(k4Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
