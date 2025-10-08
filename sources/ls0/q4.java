package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class q4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJMoviePlayer f299939d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(MJMoviePlayer mJMoviePlayer) {
        super(0);
        this.f299939d = mJMoviePlayer;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("releaseMJMoviePlayer[");
        MJMoviePlayer mJMoviePlayer = this.f299939d;
        sb6.append(mJMoviePlayer.hashCode());
        sb6.append("]: ready release");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", sb6.toString(), null);
        mJMoviePlayer.release();
        return null;
    }
}
