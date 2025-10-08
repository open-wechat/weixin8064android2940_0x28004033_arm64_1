package com.tencent.mm.plugin.dbbackup;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.repair.BackupKit;
import com.tencent.wcdb.repair.RepairKit;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.util.Date;
import rg0.j1;
import vn.w0;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f91516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f91517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f91518f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SQLiteDatabase f91519g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f91520h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f91521i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f91522m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long[] f91523n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long[] f91524o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f91525p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String[] f91526q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f91527r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ e0 f91528s;

    public w(e0 e0Var, a aVar, String str, boolean z16, SQLiteDatabase sQLiteDatabase, String str2, String str3, String str4, long[] jArr, long[] jArr2, int i16, String[] strArr, String str5) {
        this.f91528s = e0Var;
        this.f91516d = aVar;
        this.f91517e = str;
        this.f91518f = z16;
        this.f91519g = sQLiteDatabase;
        this.f91520h = str2;
        this.f91521i = str3;
        this.f91522m = str4;
        this.f91523n = jArr;
        this.f91524o = jArr2;
        this.f91525p = i16;
        this.f91526q = strArr;
        this.f91527r = str5;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        long j17;
        int i16;
        int i17;
        char c16;
        String str;
        if (!this.f91528s.f91484g) {
            a aVar = this.f91516d;
            if (aVar != null) {
                aVar.onResult(1);
                return;
            }
            return;
        }
        this.f91528s.f91481d = null;
        try {
            try {
                long jNanoTime = System.nanoTime();
                byte[] bArrH = rj.k.h((w0.g(true) + j1.b().h()).getBytes());
                r6 r6Var = new r6(this.f91517e);
                if (!this.f91518f || !r6Var.m()) {
                    boolean zSave = RepairKit.MasterInfo.save(this.f91519g, rj.w.a(this.f91520h, true), bArrH);
                    r6 r6Var2 = new r6(this.f91520h);
                    if (zSave) {
                        r6Var.l();
                        zSave = r6Var2.I(r6Var);
                    } else {
                        r6Var2.l();
                    }
                    long jNanoTime2 = System.nanoTime() - jNanoTime;
                    Object[] objArr = new Object[2];
                    objArr[0] = zSave ? "SUCCEEDED" : "FAILED";
                    objArr[1] = Float.valueOf(jNanoTime2 / 1.0E9f);
                    m2.j("MicroMsg.SubCoreDBBackup", "Master table backup %s, elapsed %.3f", objArr);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(181L, zSave ? 24L : 25L, 1L, false);
                }
                z7 z7VarA = z7.a(this.f91521i);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!z7VarA.f199965f.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (z2VarO.a()) {
                    x1 x1VarM = z2VarO.f199952a.m(z2VarO.f199953b);
                    j16 = x1VarM == null ? 0L : x1VarM.f199919c;
                } else {
                    j16 = 0;
                }
                z7 z7VarA2 = z7.a(this.f91522m);
                String str3 = z7VarA2.f199965f;
                if (str3 != null) {
                    String strK2 = e8.k(str3, false, false);
                    if (!z7VarA2.f199965f.equals(strK2)) {
                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                    }
                }
                z2 z2VarO2 = a3.f199467a.o(z7VarA2, null);
                if (z2VarO2.a()) {
                    x1 x1VarM2 = z2VarO2.f199952a.m(z2VarO2.f199953b);
                    j17 = x1VarM2 == null ? 0L : x1VarM2.f199919c;
                } else {
                    j17 = 0;
                }
                Object[] objArr2 = new Object[3];
                String str4 = "incremental";
                objArr2[0] = this.f91518f ? "incremental" : "new";
                long[] jArr = this.f91523n;
                objArr2[1] = Long.valueOf(jArr != null ? jArr[0] : 0L);
                objArr2[2] = Long.valueOf(this.f91524o[0]);
                m2.j("MicroMsg.SubCoreDBBackup", "Backup started [%s, cursor: %d ~ %d]", objArr2);
                int i18 = this.f91518f ? CdnLogic.kMediaTypeBeatificFile : 10000;
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.c(11098, Integer.valueOf(i18), String.format("%d|%d|%s", Long.valueOf(j16), Long.valueOf(j17), this.f91528s.f91486i.format(new Date())));
                this.f91528s.f91481d = new BackupKit(this.f91519g, this.f91522m, bArrH, this.f91525p, this.f91526q);
                int iRun = this.f91528s.f91481d.run();
                long jNanoTime3 = System.nanoTime() - jNanoTime;
                r6 r6Var3 = new r6(this.f91522m);
                long jZ = r6Var3.z();
                if (iRun == 0) {
                    e0.aa(this.f91528s, this.f91521i, this.f91524o);
                    r6 r6Var4 = new r6(this.f91527r);
                    r6Var4.l();
                    r6Var3.I(r6Var4);
                    if (this.f91518f) {
                        i16 = 10012;
                        i17 = 19;
                    } else {
                        i16 = 10001;
                        i17 = 16;
                    }
                } else {
                    r6Var3.l();
                    if (iRun == 1) {
                        if (this.f91518f) {
                            i16 = 10013;
                            i17 = 20;
                        } else {
                            i16 = 10002;
                            i17 = 17;
                        }
                    } else if (this.f91518f) {
                        i16 = 10014;
                        i17 = 21;
                    } else {
                        i16 = CodecError.CONFIG_SURFACE_NULL;
                        i17 = 18;
                    }
                }
                Object[] objArr3 = new Object[3];
                if (!this.f91518f) {
                    str4 = "new";
                }
                objArr3[0] = str4;
                if (iRun == 0) {
                    str = "succeeded";
                    c16 = 1;
                } else {
                    c16 = 1;
                    str = iRun == 1 ? "canceled" : StateEvent.ProcessResult.FAILED;
                }
                objArr3[c16] = str;
                objArr3[2] = Float.valueOf(jNanoTime3 / 1.0E9f);
                m2.j("MicroMsg.SubCoreDBBackup", "Database %s backup %s, elapsed %.2f seconds.", objArr3);
                g0Var.idkeyStat(181L, i17, 1L, false);
                g0Var.c(11098, Integer.valueOf(i16), String.format("%d|%d|%d|%d|%d|%s", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(jZ), Integer.valueOf(this.f91528s.f91481d.statementCount()), Long.valueOf(jNanoTime3 / 1000000), this.f91528s.f91486i.format(new Date())));
                a aVar2 = this.f91516d;
                if (aVar2 != null) {
                    aVar2.onResult(iRun);
                }
                this.f91528s.f91481d.release();
                this.f91528s.f91481d = null;
                StringBuilder sb6 = new StringBuilder();
                j1.i();
                sb6.append(j1.u().e());
                sb6.append("dbback");
                w6.v(sb6.toString());
                String str5 = this.f91517e;
                StringBuilder sb7 = new StringBuilder();
                j1.i();
                sb7.append(j1.u().e());
                sb7.append("dbback/EnMicroMsg.db.sm");
                w6.c(str5, sb7.toString());
            } catch (Exception e16) {
                m2.n("MicroMsg.SubCoreDBBackup", e16, "Failed to start database backup, path: %s", this.f91521i);
                a aVar3 = this.f91516d;
                if (aVar3 != null) {
                    aVar3.onResult(-1);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(181L, this.f91518f ? 18L : 21L, 1L, false);
                if (this.f91528s.f91481d != null) {
                    this.f91528s.f91481d.release();
                    this.f91528s.f91481d = null;
                }
            }
        } finally {
            if (this.f91528s.f91481d != null) {
                this.f91528s.f91481d.release();
                this.f91528s.f91481d = null;
            }
            this.f91528s.f91484g = false;
        }
    }
}
