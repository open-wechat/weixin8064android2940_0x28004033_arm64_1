package we3;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.database.SQLiteStatement;
import r53.i3;
import rg0.j1;
import wq4.tb;

/* loaded from: classes7.dex */
public class q extends kf3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f391494d;

    /* renamed from: e, reason: collision with root package name */
    public final long f391495e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f391496f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f391497g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f391498h;

    public q(x xVar, boolean z16, String str, long j16, boolean z17, boolean z18) {
        this.f391498h = z16;
        this.f391494d = str;
        this.f391495e = j16;
        this.f391496f = z17;
        this.f391497g = z18;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.onC2CFileDownloadedTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        if (nVar.f391486w != null) {
            n nVar2 = (n) n0.c(n.class);
            nVar2.requireAccountInitialized();
            nVar2.f391486w.getClass();
            String str = this.f391494d;
            long j16 = this.f391495e;
            if (!this.f391496f) {
                if (this.f391497g) {
                    m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "updateStatus download cancel %s %s", str, Long.valueOf(j16));
                    n nVar3 = (n) n0.c(n.class);
                    nVar3.requireAccountInitialized();
                    nVar3.f391479p.e(str, j16, 1);
                    return;
                }
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "updateStatus download fail %s %s", str, Long.valueOf(j16));
                n nVar4 = (n) n0.c(n.class);
                nVar4.requireAccountInitialized();
                nVar4.f391479p.e(str, j16, 4);
                return;
            }
            n nVar5 = (n) n0.c(n.class);
            nVar5.requireAccountInitialized();
            tb tbVarB = nVar5.f391479p.b(str, j16);
            if (tbVarB == null) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "sender file %s %s", str, Long.valueOf(j16));
                return;
            }
            int i17 = tbVarB.f410635m;
            if (i17 != 1 && i17 != 2 && i17 != 4) {
                m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileLogic", "already auto download msgid %s %s", str, Long.valueOf(j16));
                return;
            }
            if (this.f391498h) {
                ff3.h hVarE = ff3.k.f228714a.e(((u1) ((i3) j1.s(i3.class))).Ka().H2(tbVarB.f410630e, tbVarB.f410637o).G);
                ((bf3.e) ((jp1.s) n0.c(jp1.s.class))).ga(4L, tbVarB.f410637o, tbVarB.f410630e, bf3.i.b(tbVarB.f410641s), hVarE.f228706b, hVarE.f228707c, tbVarB.f410633h);
                i16 = 3;
            } else {
                i16 = 5;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            bf3.i.d(1, jCurrentTimeMillis, i16, tbVarB);
            n nVar6 = (n) n0.c(n.class);
            nVar6.requireAccountInitialized();
            ef3.f fVar = nVar6.f391479p;
            String str2 = tbVarB.f410629d;
            long j17 = tbVarB.f410637o;
            SQLiteStatement sQLiteStatement = fVar.f220884g;
            sQLiteStatement.bindLong(1, jCurrentTimeMillis);
            sQLiteStatement.bindLong(2, i16);
            sQLiteStatement.bindString(3, str2);
            sQLiteStatement.bindLong(4, j17);
            m2.j("MicroMsg.Priority.C2CMsgAutoDownloadFileStorage", "updateStatusAndDownloadTime %s res %s %s %s %s", Integer.valueOf(sQLiteStatement.executeUpdateDelete()), str2, Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(i16));
        }
    }
}
