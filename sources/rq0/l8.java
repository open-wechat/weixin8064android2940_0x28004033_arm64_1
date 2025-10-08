package rq0;

import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class l8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f348123d = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l8(this.f348123d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        PlaybackSession playbackSession = this.f348123d.G;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (playbackSession == null) {
            return f0Var;
        }
        try {
            playbackSession.unbindRenderView();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "release - unbindRenderView failed:" + e16.getMessage(), e16);
        }
        try {
            playbackSession.release();
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "release - failed:" + e17.getMessage(), e17);
        }
        this.f348123d.G = null;
        return f0Var;
    }
}
