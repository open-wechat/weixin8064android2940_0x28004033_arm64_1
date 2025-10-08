package rq0;

import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class n8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f348188e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(y8 y8Var, MJTimeRange mJTimeRange, Continuation continuation) {
        super(2, continuation);
        this.f348187d = y8Var;
        this.f348188e = mJTimeRange;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n8(this.f348187d, this.f348188e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        PlaybackSession playbackSession = this.f348187d.G;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (playbackSession == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "commitUpdate - playbackSession is null", null);
            return f0Var;
        }
        playbackSession.updatePlaybackOptions(this.f348188e, 999999, true);
        return f0Var;
    }
}
