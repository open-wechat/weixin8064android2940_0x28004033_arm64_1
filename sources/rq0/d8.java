package rq0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.moviecomposing.PlaybackSession;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class d8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y8 f347881d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(y8 y8Var, Continuation continuation) {
        super(2, continuation);
        this.f347881d = y8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d8(this.f347881d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d8 d8Var = (d8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (ls0.g5.f299614a.t()) {
            PlaybackSession playbackSession = new PlaybackSession(new Handler(Looper.getMainLooper()));
            y8 y8Var = this.f347881d;
            playbackSession.setMediaTimeChangeListener(new a8(y8Var));
            playbackSession.setPlaybackFinishListener(new b8(y8Var));
            playbackSession.setPlaybackFailListener(c8.f347846a);
            y8Var.G = playbackSession;
        }
        return oh5.f0.f319900a;
    }
}
