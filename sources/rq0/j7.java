package rq0;

import android.view.SurfaceView;
import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class j7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f348058d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SurfaceView f348059e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j7(y8 y8Var, SurfaceView surfaceView, Continuation continuation) {
        super(2, continuation);
        this.f348058d = y8Var;
        this.f348059e = surfaceView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j7(this.f348058d, this.f348059e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        oh5.f0 f0Var = oh5.f0.f319900a;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            PlaybackSession playbackSession = this.f348058d.G;
            if (playbackSession == null) {
                return null;
            }
            playbackSession.bindRenderView(this.f348059e);
            return f0Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MovieComp.PlaybackControlUIC", "bindRenderView - failed:" + e16.getMessage(), e16);
            return f0Var;
        }
    }
}
