package fe2;

import android.app.Activity;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import zd2.c6;

/* loaded from: classes3.dex */
public final class u5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f228350f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f228351g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(l5 l5Var, Activity activity, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f228349e = l5Var;
        this.f228350f = activity;
        this.f228351g = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u5(this.f228349e, this.f228350f, this.f228351g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((u5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228348d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l5 l5Var = this.f228349e;
            kotlinx.coroutines.flow.i2 i2Var = ((c6) l5Var.c(c6.class)).f443647h;
            t5 t5Var = new t5(l5Var, this.f228350f, this.f228351g);
            this.f228348d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(t5Var, this) == aVar) {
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
