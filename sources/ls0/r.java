package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f299961d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(a0 a0Var) {
        super(1);
        this.f299961d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMoviePlayer.OnComplete onComplete = (MJMoviePlayer.OnComplete) obj;
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        a0 a0Var = this.f299961d;
        com.tencent.mm.sdk.platformtools.m2.j(a0Var.f299419c, "shutdownPlayback: ready", null);
        return a0Var.f299417a.shutdownPlayback(onComplete);
    }
}
