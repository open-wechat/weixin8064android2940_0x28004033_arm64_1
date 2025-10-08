package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class p8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJTime f348257e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f348258f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f348259g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(y8 y8Var, MJTime mJTime, long j16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348256d = y8Var;
        this.f348257e = mJTime;
        this.f348258f = j16;
        this.f348259g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p8(this.f348256d, this.f348257e, this.f348258f, this.f348259g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJTime mJTimeSub;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            PlaybackSession playbackSession = this.f348256d.G;
            if (playbackSession == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MovieComp.PlaybackControlUIC", "stopPlaying - playbackSession is null", null);
                return Boolean.FALSE;
            }
            MJTime mJTime = this.f348257e;
            MJTime mJTimeC4 = this.f348256d.c4();
            if (mJTimeC4.isNumeric()) {
                mJTimeSub = mJTimeC4.sub(new MJTime(1L));
                kotlin.jvm.internal.o.d(mJTimeSub);
            } else {
                mJTimeSub = MJTime.ZeroTime;
                kotlin.jvm.internal.o.d(mJTimeSub);
            }
            MJTime mJTimeB = ao0.v.b(mJTime, mJTimeSub);
            long j16 = this.f348258f;
            ao0.w wVar = ((mJTimeB instanceof ao0.w) && ao0.v.c(mJTimeB, 1L)) ? new ao0.w(j16 | 1, mJTimeB) : new ao0.w(j16 | 1, mJTimeB);
            this.f348257e.toSeconds();
            playbackSession.skimTo(wVar, wVar.f8229d, this.f348259g);
            return Boolean.TRUE;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "skimTo - failed:" + e16.getMessage(), e16);
            return Boolean.FALSE;
        }
    }
}
