package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;

/* loaded from: classes6.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final MJMoviePlayer f299417a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f299418b;

    /* renamed from: c, reason: collision with root package name */
    public final String f299419c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f299420d;

    /* renamed from: e, reason: collision with root package name */
    public kotlinx.coroutines.q2 f299421e;

    /* renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.q2 f299422f;

    public a0(MJMoviePlayer moviePlayer, kotlinx.coroutines.x0 scope) {
        kotlin.jvm.internal.o.g(moviePlayer, "moviePlayer");
        kotlin.jvm.internal.o.g(scope, "scope");
        this.f299417a = moviePlayer;
        this.f299418b = scope;
        this.f299419c = "MicroMsg.Maas.MJMoviePlayerController#" + moviePlayer.hashCode();
    }

    public final boolean a() {
        MJMoviePlayer mJMoviePlayer = this.f299417a;
        boolean z16 = mJMoviePlayer.getCurrentState() == 5;
        boolean z17 = mJMoviePlayer.getCurrentState() == 2;
        com.tencent.mm.sdk.platformtools.m2.j(this.f299419c, "enableStartPlay: isPlaying=" + z16 + ", isReady=" + z17 + ", hadOpenWithBundle=" + this.f299420d, null);
        return !z16 && z17 && this.f299420d;
    }
}
