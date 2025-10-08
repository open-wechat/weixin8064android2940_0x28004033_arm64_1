package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class k8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Timeline f348094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f348095f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y8 f348096g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(Timeline timeline, MJTime mJTime, y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f348094e = timeline;
        this.f348095f = mJTime;
        this.f348096g = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k8(this.f348094e, this.f348095f, this.f348096g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348093d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            SynthSpecWrapper synthSpecWrapperO = this.f348094e.o(this.f348095f);
            y8 y8Var = this.f348096g;
            th5.l lVar = y8Var.f348522x;
            j8 j8Var = new j8(synthSpecWrapperO, y8Var, this.f348094e, this.f348095f, null);
            this.f348093d = 1;
            if (kotlinx.coroutines.l.g(lVar, j8Var, this) == aVar) {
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
