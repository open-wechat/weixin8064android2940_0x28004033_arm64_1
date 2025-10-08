package qb2;

/* loaded from: classes3.dex */
public final class ka implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final String f334575d;

    public ka(String battleId) {
        kotlin.jvm.internal.o.g(battleId, "battleId");
        this.f334575d = battleId;
    }

    @Override // java.lang.Runnable
    public void run() {
        h4 h4Var;
        h4 h4Var2;
        h4 h4Var3;
        StringBuilder sb6 = new StringBuilder("bindBattleId:");
        String str = this.f334575d;
        sb6.append(str);
        sb6.append(", curBattle:");
        nc ncVar = nc.f334681a;
        zd2.d4 d4Var = (zd2.d4) ncVar.i(zd2.d4.class);
        String str2 = null;
        sb6.append(d4Var != null ? d4Var.Y : null);
        sb6.append(", liveStart:");
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        sb6.append(v0Var != null ? Boolean.valueOf(v0Var.W4()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveService", sb6.toString(), null);
        zd2.d4 d4Var2 = (zd2.d4) ncVar.i(zd2.d4.class);
        if (d4Var2 != null && (h4Var3 = d4Var2.Y) != null) {
            str2 = h4Var3.f334434a;
        }
        if (kotlin.jvm.internal.o.b(str, str2)) {
            zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
            boolean z16 = false;
            if (v0Var2 != null && v0Var2.W4()) {
                zd2.d4 d4Var3 = (zd2.d4) ncVar.i(zd2.d4.class);
                if (d4Var3 != null && (h4Var2 = d4Var3.Y) != null) {
                    if (h4Var2.f334438e == 4) {
                        z16 = true;
                    }
                }
                if (z16) {
                    zd2.d4 d4Var4 = (zd2.d4) ncVar.i(zd2.d4.class);
                    if (d4Var4 != null && (h4Var = d4Var4.Y) != null) {
                        h4Var.f334438e = 2;
                    }
                    xi0.g gVar = xi0.k.f423962a;
                    if (gVar != null) {
                        gVar.onBattleStart();
                    }
                }
            }
        }
    }
}
