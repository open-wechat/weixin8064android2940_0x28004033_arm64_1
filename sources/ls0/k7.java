package ls0;

import com.tencent.maas.instamovie.MJMovieOptions;
import com.tencent.maas.instamovie.MJMovieSession;

/* loaded from: classes6.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f299762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJMovieOptions f299763e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(l7 l7Var, MJMovieOptions mJMovieOptions) {
        super(1);
        this.f299762d = l7Var;
        this.f299763e = mJMovieOptions;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnComplete it = (MJMovieSession.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return this.f299762d.f299793a.updateMovieOptions(this.f299763e, it);
    }
}
