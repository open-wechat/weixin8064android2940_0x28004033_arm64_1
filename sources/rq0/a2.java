package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347750d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c5 f347751e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f347752f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f347753g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(c5 c5Var, pq0.a0 a0Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f347751e = c5Var;
        this.f347752f = a0Var;
        this.f347753g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f347751e, this.f347752f, this.f347753g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347750d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8VarG3 = this.f347751e.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            Timeline timeline = this.f347752f.f329772b;
            MJTime mJTime = this.f347753g;
            this.f347750d = 1;
            if (y8.T3(y8VarG3, timeline, mJTime, false, this, 4, null) == aVar) {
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
