package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.segments.MovieTitleSegment;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class h9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k9 f348005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MovieTitleSegment f348006f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f348007g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(k9 k9Var, MovieTitleSegment movieTitleSegment, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f348005e = k9Var;
        this.f348006f = movieTitleSegment;
        this.f348007g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h9(this.f348005e, this.f348006f, this.f348007g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348004d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f348004d = 1;
            if (k9.O3(this.f348005e, this.f348006f, this.f348007g, this) == aVar) {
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
