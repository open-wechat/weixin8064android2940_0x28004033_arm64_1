package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class s8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f348332d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348333e;

    /* renamed from: f, reason: collision with root package name */
    public int f348334f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y8 f348335g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MJTime f348336h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(y8 y8Var, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f348335g = y8Var;
        this.f348336h = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s8(this.f348335g, this.f348336h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348334f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            PlaybackSession playbackSession = this.f348335g.G;
            if (playbackSession == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "commitUpdate - playbackSession is null", null);
                return null;
            }
            MJTime mJTime = this.f348336h;
            this.f348332d = playbackSession;
            this.f348333e = mJTime;
            this.f348334f = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            playbackSession.snapshotAtTime(mJTime, new r8(nVar));
            obj = nVar.a();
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
