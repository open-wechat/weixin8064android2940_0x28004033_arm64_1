package y62;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f431399d;

    /* renamed from: e */
    public final /* synthetic */ t9 f431400e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f431401f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(t9 t9Var, ViewGroup viewGroup, Continuation continuation) {
        super(2, continuation);
        this.f431400e = t9Var;
        this.f431401f = viewGroup;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o9(this.f431400e, this.f431401f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((o9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431399d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            t9 t9Var = this.f431400e;
            kotlinx.coroutines.flow.h2 h2Var = ((zd2.x) t9Var.business(zd2.x.class)).f444305f;
            n9 n9Var = new n9(t9Var, this.f431401f);
            this.f431399d = 1;
            kotlinx.coroutines.flow.p2 p2Var = (kotlinx.coroutines.flow.p2) h2Var;
            p2Var.getClass();
            if (kotlinx.coroutines.flow.p2.k(p2Var, n9Var, this) == aVar) {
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
