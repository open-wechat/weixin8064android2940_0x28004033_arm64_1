package qb2;

/* loaded from: classes3.dex */
public final class zb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final zb f335195d = new zb();

    @Override // java.lang.Runnable
    public final void run() {
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "doRefreshMic[" + nc.E + ']', null);
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var != null) {
            int i16 = md2.k4.f304092a.A1() ? 1 : 2;
            long j16 = x0Var.f444317q.getLong(0);
            long j17 = x0Var.f444313m;
            String str = x0Var.f444321u;
            byte[] bArr = x0Var.f444314n;
            String strK5 = ((zd2.v0) x0Var.business(zd2.v0.class)).k5();
            kb kbVar = new kb(x0Var);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "refreshLinkMic liveId:" + j16 + ", objectId:" + j17 + ", nonceId:" + str + ", scene:" + i16 + ", sdkUserId:" + strK5, null);
            new rb2.t1(j16, j17, str, bArr, i16, strK5, kbVar).j();
        }
    }
}
