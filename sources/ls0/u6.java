package ls0;

import com.tencent.maas.instamovie.MJMovieSession;

/* loaded from: classes6.dex */
public final class u6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f300048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(l7 l7Var) {
        super(1);
        this.f300048d = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnComplete it = (MJMovieSession.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return this.f300048d.f299793a.cancelMovieCreation(it);
    }
}
