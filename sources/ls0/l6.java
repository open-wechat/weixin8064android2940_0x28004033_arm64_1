package ls0;

import com.tencent.maas.instamovie.MJMovieSession;

/* loaded from: classes6.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f299792d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(l7 l7Var) {
        super(1);
        this.f299792d = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMovieSession.OnComplete it = (MJMovieSession.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        g5 g5Var = g5.f299614a;
        if (g5.f299628o) {
            return this.f299792d.f299793a.cancelRecreation(it);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "recreateWithMusicID: skip cancelRecreation, session released", null);
        return null;
    }
}
