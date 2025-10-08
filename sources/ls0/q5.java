package ls0;

import com.tencent.maas.instamovie.MJMovieSession;

/* loaded from: classes6.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Integer f299940d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l7 f299941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(Integer num, l7 l7Var) {
        super(1);
        this.f299940d = num;
        this.f299941e = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnComplete it = (MJMovieSession.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        g5 g5Var = g5.f299614a;
        if (!g5.f299628o) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "recreateWithMusicID: skip cancelRecreation, session released", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "start cancelBuildTemplate, musicTask:" + this.f299940d, null);
        l7 l7Var = this.f299941e;
        Integer num = this.f299940d;
        if (num == null) {
            l7Var.getClass();
        } else {
            l7Var.f299793a.cancelMusicRecommend(num.intValue());
        }
        return this.f299941e.f299793a.cancelBuildTemplate(it);
    }
}
