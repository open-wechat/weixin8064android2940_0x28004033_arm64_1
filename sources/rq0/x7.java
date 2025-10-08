package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.SynthSpecWrapper;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f348483d;

    /* renamed from: e, reason: collision with root package name */
    public Object f348484e;

    /* renamed from: f, reason: collision with root package name */
    public Object f348485f;

    /* renamed from: g, reason: collision with root package name */
    public int f348486g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y8 f348487h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ SynthSpecWrapper f348488i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MJTime f348489m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f348490n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(y8 y8Var, SynthSpecWrapper synthSpecWrapper, MJTime mJTime, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f348487h = y8Var;
        this.f348488i = synthSpecWrapper;
        this.f348489m = mJTime;
        this.f348490n = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x7(this.f348487h, this.f348488i, this.f348489m, this.f348490n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348486g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            PlaybackSession playbackSession = this.f348487h.G;
            if (playbackSession == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "commitUpdate - playbackSession is null", null);
                return Boolean.FALSE;
            }
            SynthSpecWrapper synthSpecWrapper = this.f348488i;
            MJTime mJTime = this.f348489m;
            boolean z16 = this.f348490n;
            this.f348483d = playbackSession;
            this.f348484e = synthSpecWrapper;
            this.f348485f = mJTime;
            this.f348486g = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            playbackSession.commitUpdate(synthSpecWrapper, mJTime, z16, new w7(synthSpecWrapper, nVar));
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
