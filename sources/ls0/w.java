package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f300096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(a0 a0Var) {
        super(1);
        this.f300096d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMoviePlayer.OnComplete onComplete = (MJMoviePlayer.OnComplete) obj;
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        a0 a0Var = this.f300096d;
        String str = a0Var.f299419c;
        return a0Var.f299417a.stopPlaying(onComplete);
    }
}
