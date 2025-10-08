package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f299926d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(a0 a0Var) {
        super(1);
        this.f299926d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMoviePlayer.OnComplete onComplete = (MJMoviePlayer.OnComplete) obj;
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        return this.f299926d.f299417a.startupPlayback(onComplete);
    }
}
