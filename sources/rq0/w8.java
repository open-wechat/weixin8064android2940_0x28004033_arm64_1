package rq0;

import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f348459d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f348460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y8 f348461f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f348461f = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        w8 w8Var = new w8(this.f348461f, continuation);
        w8Var.f348460e = obj;
        return w8Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f348459d;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                PlaybackSession playbackSession = this.f348461f.G;
                if (playbackSession == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MovieComp.PlaybackControlUIC", "stopPlaying - playbackSession is null", null);
                    return Boolean.FALSE;
                }
                Result.Companion companion = Result.INSTANCE;
                this.f348459d = 1;
                th5.n nVar = new th5.n(uh5.f.b(this));
                playbackSession.stopPlaying(new ao0.b0(nVar));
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
            objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return Result.m317isFailureimpl(objM311constructorimpl) ? Boolean.FALSE : objM311constructorimpl;
    }
}
