package te2;

import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.d4;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f364062d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f364063e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(MMActivity mMActivity, Continuation continuation) {
        super(2, continuation);
        this.f364063e = mMActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f364063e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f364062d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d4 d4Var = d4.f334257a;
            MMActivity mMActivity = this.f364063e;
            this.f364062d = 1;
            obj = d4.j(d4Var, mMActivity, false, this, 2, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
