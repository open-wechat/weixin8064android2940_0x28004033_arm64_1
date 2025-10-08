package de2;

import com.tencent.mm.feature.finder.live.v4;

/* loaded from: classes3.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f210328d;

    public b(f fVar) {
        this.f210328d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd2.h hVar = (dd2.h) ((oh5.n) ((v4) bv4.n0.c(v4.class)).f63103u).getValue();
        String liveId = String.valueOf(((zd2.x0) ((zd2.v0) this.f210328d.c(zd2.v0.class)).business(zd2.x0.class)).f444317q.getLong(0));
        hVar.getClass();
        kotlin.jvm.internal.o.g(liveId, "liveId");
        hVar.f210252e.i("FinderLiveLastRewardInfo", "DELETE FROM FinderLiveLastRewardInfo WHERE liveId = '" + liveId + '\'');
    }
}
