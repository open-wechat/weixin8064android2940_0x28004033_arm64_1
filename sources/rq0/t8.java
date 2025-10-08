package rq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class t8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348351d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTime f348352e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(y8 y8Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f348351d = y8Var;
        this.f348352e = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t8(this.f348351d, this.f348352e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        y8 y8Var = this.f348351d;
        return kotlinx.coroutines.l.e(y8Var.f348522x, new s8(y8Var, this.f348352e, null));
    }
}
