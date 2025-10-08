package ls0;

import com.tencent.maas.instamovie.MJMovieSession;

/* loaded from: classes6.dex */
public final class w4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJMovieSession f300123d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(MJMovieSession mJMovieSession) {
        super(1);
        this.f300123d = mJMovieSession;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnComplete it = (MJMovieSession.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return this.f300123d.tearDown(it);
    }
}
