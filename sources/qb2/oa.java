package qb2;

import wq4.jp1;

/* loaded from: classes3.dex */
public final class oa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f334746d;

    public oa(long j16) {
        this.f334746d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        jp1 jp1Var;
        nc ncVar = nc.f334681a;
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        boolean z16 = false;
        long j16 = (x0Var == null || (jp1Var = x0Var.f444317q) == null) ? 0L : jp1Var.getLong(0);
        tb2.e eVar = nc.E;
        long j17 = this.f334746d;
        if (eVar != null) {
            zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
            if (v0Var != null && v0Var.Q4()) {
                z16 = true;
            }
            if (!z16 && j16 == j17) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "keepAlive manual recovery liveId:" + j16, null);
                ah0.z.a(np2.b.f313277b, "liveKeepAliveBreak_manualRecovery", false, null, null, false, false, new na(j16), 60, null);
                ncVar.B(0L);
                return;
            }
        }
        StringBuilder sb6 = new StringBuilder("keepAlive manual recovery skipped. curLiveRoomData:");
        sb6.append(nc.E);
        sb6.append(" business(LiveCommonSlice::class.java)?.isLiveFinish():");
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        sb6.append(v0Var2 != null ? Boolean.valueOf(v0Var2.Q4()) : null);
        sb6.append(" liveId:");
        sb6.append(j16);
        sb6.append(" bindLiveId:");
        sb6.append(j17);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
    }
}
