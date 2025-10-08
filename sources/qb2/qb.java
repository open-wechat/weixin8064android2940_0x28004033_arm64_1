package qb2;

import wq4.al2;

/* loaded from: classes3.dex */
public final class qb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final qb f334829d = new qb();

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        k4 k4Var;
        xd2.q qVar;
        xd2.q qVar2;
        nc ncVar = nc.f334681a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "doKeepLive[" + nc.E + ']', null);
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        if ((v0Var == null || v0Var.f444128c2) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", "[doKeepLive] keepAliveSwitch = false", null);
            return;
        }
        zd2.x0 x0Var = (zd2.x0) ncVar.i(zd2.x0.class);
        if (x0Var != null) {
            int i16 = md2.k4.f304092a.A1() ? 1 : 2;
            al2 al2Var = new al2();
            xd2.n nVar = nc.D;
            al2Var.set(7, Integer.valueOf((nVar == null || (qVar2 = nVar.f422707c) == null) ? 0 : qVar2.f422755k));
            xd2.n nVar2 = nc.D;
            al2Var.set(5, Integer.valueOf((nVar2 == null || (qVar = nVar2.f422707c) == null) ? 0 : qVar.f422755k));
            xd2.n nVar3 = nc.D;
            if (nVar3 == null || (k4Var = nVar3.f422710f) == null || (str = k4Var.f334558x) == null) {
                str = "";
            }
            String str2 = str;
            long j16 = x0Var.f444317q.getLong(0);
            byte[] bArr = ((zd2.x0) x0Var.business(zd2.x0.class)).f444314n;
            String strF = np2.c.f(al2Var);
            long j17 = ((zd2.x0) x0Var.business(zd2.x0.class)).f444313m;
            String str3 = x0Var.f444321u;
            String str4 = x0Var.f444322v;
            ei0.v0 v0Var2 = nc.f334685c;
            new rb2.w(j16, bArr, strF, j17, i16, str3, str4, null, 0, al2Var, 0, null, v0Var2 != null ? v0Var2.Y : null, str2, 0, x0Var.f444324x, null, 0L, 1, null, null, null, false, 8080768, null).j().K(new jb(x0Var));
        }
    }
}
