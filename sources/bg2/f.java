package bg2;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;
import wq4.al2;

/* loaded from: classes2.dex */
public final class f extends t52.b implements a {

    /* renamed from: g, reason: collision with root package name */
    public final al2 f15509g;

    /* renamed from: h, reason: collision with root package name */
    public final c65.c f15510h = new c65.c();

    /* renamed from: i, reason: collision with root package name */
    public e f15511i;

    public f(al2 al2Var) {
        this.f15509g = al2Var;
    }

    public final void l0(l request, e callback, g gVar) {
        kotlin.jvm.internal.o.g(request, "request");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f15511i = callback;
        sh2.c.f356463i.a(request.f15551d).f356468d = System.currentTimeMillis();
        qh2.s sVar = qh2.s.f337091a;
        StringBuilder sb6 = new StringBuilder("checkPullType: ");
        int i16 = request.f15548a;
        sb6.append(i16);
        m2.j("FinderNearbyLiveLoadingReporter", sb6.toString(), null);
        boolean z16 = (i16 == 1 || i16 == 0) ? false : true;
        int i17 = request.f15552e;
        if (z16) {
            qh2.s.f337097g.remove(Integer.valueOf(i17));
        } else {
            qh2.q qVarB = sVar.b(i17);
            if (qVarB != null) {
                m2.j("FinderNearbyLiveLoadingReporter", "startCgi tabType: " + i17, null);
                qVarB.f337073b = kc.c();
            }
        }
        new b(request, this, gVar, this.f15509g).j().m(this.f15510h);
        m2.j("Finder.FinderLiveFriendsFeedFetcher", "fetchInternal request:" + request, null);
    }
}
