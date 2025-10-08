package ls0;

import com.tencent.maas.instamovie.MJMoviePlayer;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class l implements MJMoviePlayer.OnComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a0 f299777a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MJMoviePlayer.OnComplete f299778b;

    public l(a0 a0Var, MJMoviePlayer.OnComplete onComplete) {
        this.f299777a = a0Var;
        this.f299778b = onComplete;
    }

    @Override // com.tencent.maas.instamovie.MJMoviePlayer.OnComplete
    public final void onComplete(MJError mJError) {
        this.f299777a.f299420d = mJError == null;
        this.f299778b.onComplete(mJError);
    }
}
