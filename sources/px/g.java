package px;

import bv4.m;
import bv4.n0;
import kotlin.jvm.internal.o;
import oh5.f0;
import ox.h2;
import rd5.t0;

/* loaded from: classes8.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f331618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f331619e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f331620f;

    public g(d dVar, d dVar2, d dVar3) {
        this.f331618d = dVar;
        this.f331619e = dVar2;
        this.f331620f = dVar3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVarC = n0.c(h2.class);
        o.f(mVarC, "getService(...)");
        h2.a8((h2) mVarC, "EcsNeedSyncWeAppContact", 0, null, 4, null);
        Object objA = this.f331619e.a(this.f331618d.a(f0.f319900a));
        ((t0) t0.f344539d).B(new f(this.f331620f, objA));
    }
}
