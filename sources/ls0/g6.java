package ls0;

import com.tencent.maas.instamovie.MJMovieSession;

/* loaded from: classes6.dex */
public final class g6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f299638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299639e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(l7 l7Var, String str) {
        super(2);
        this.f299638d = l7Var;
        this.f299639e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJMovieSession.OnTaskProgress onProgress = (MJMovieSession.OnTaskProgress) obj;
        MJMovieSession.OnComplete onComplete = (MJMovieSession.OnComplete) obj2;
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "recreateWithBlankTemplate", null);
        l7 l7Var = this.f299638d;
        return l7Var.f299793a.recreateUsingBlankTemplate(this.f299639e, l7Var.f299795c, onProgress, onComplete);
    }
}
