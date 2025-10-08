package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTime f348121e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f348122f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l7(y8 y8Var, MJTime mJTime, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348120d = y8Var;
        this.f348121e = mJTime;
        this.f348122f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l7(this.f348120d, this.f348121e, this.f348122f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            PlaybackSession playbackSession = this.f348120d.G;
            if (playbackSession == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MovieComp.PlaybackControlUIC", "clipSkimTo - playbackSession is null", null);
                return Boolean.FALSE;
            }
            playbackSession.clipSkimToTime(this.f348121e, this.f348122f);
            return Boolean.TRUE;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "clipSkimTo - failed:" + e16.getMessage(), e16);
            return Boolean.FALSE;
        }
    }
}
