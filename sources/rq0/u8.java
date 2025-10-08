package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f348384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJTime f348385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f348386g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTimeRange f348387h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f348388i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(y8 y8Var, MJTime mJTime, int i16, MJTimeRange mJTimeRange, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348384e = y8Var;
        this.f348385f = mJTime;
        this.f348386g = i16;
        this.f348387h = mJTimeRange;
        this.f348388i = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u8(this.f348384e, this.f348385f, this.f348386g, this.f348387h, this.f348388i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        MJTime mJTimeL;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348383d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                PlaybackSession playbackSession = this.f348384e.G;
                Timeline timeline = this.f348384e.f348520J;
                MJTime mJTimeSub = (timeline == null || (mJTimeL = timeline.l()) == null) ? null : mJTimeL.sub(new MJTime(1L));
                if (playbackSession == null || mJTimeSub == null) {
                    return Boolean.FALSE;
                }
                this.f348384e.R = false;
                MJTime mJTimeB = this.f348385f.isValid() ? ao0.v.b(this.f348385f, mJTimeSub) : this.f348384e.S;
                y8 y8Var = this.f348384e;
                int i17 = y8Var.I;
                if (i17 <= 0) {
                    i17 = this.f348386g;
                }
                int i18 = i17;
                MJTimeRange mJTimeRange = this.f348387h;
                MJTimeRange mJTimeRange2 = mJTimeRange == null ? y8Var.H : mJTimeRange;
                kotlin.jvm.internal.o.d(mJTimeRange2);
                boolean z16 = this.f348388i;
                this.f348383d = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                playbackSession.startPlaying(mJTimeRange2, mJTimeB, i18, z16, new ao0.a0(nVar));
                Object objA = nVar.a();
                if (objA != aVar) {
                    objA = oh5.f0.f319900a;
                }
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            js0.m7 m7Var = (js0.m7) this.f348384e.E3().O3();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new js0.l4(m7Var, null), 3, null);
            y8 y8Var2 = this.f348384e;
            y8Var2.getClass();
            MJTime InvalidTime = MJTime.InvalidTime;
            kotlin.jvm.internal.o.f(InvalidTime, "InvalidTime");
            y8Var2.S = InvalidTime;
            return Boolean.TRUE;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "startPlaying - failed:" + e16.getMessage(), e16);
            return Boolean.FALSE;
        }
    }
}
