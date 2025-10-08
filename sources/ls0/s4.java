package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class s4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJMoviePlayer f299986d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(MJMoviePlayer mJMoviePlayer) {
        super(1);
        this.f299986d = mJMoviePlayer;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMoviePlayer.OnComplete onComplete = (MJMoviePlayer.OnComplete) obj;
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        StringBuilder sb6 = new StringBuilder("releaseMJMoviePlayer[");
        MJMoviePlayer mJMoviePlayer = this.f299986d;
        sb6.append(mJMoviePlayer.hashCode());
        sb6.append("]: ready tearDown");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", sb6.toString(), null);
        return mJMoviePlayer.tearDown(onComplete);
    }
}
