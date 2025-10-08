package com.tencent.mm.plugin.dbbackup;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.hp.tinker.TinkerPatchResultService;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.q3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.a7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.database.SQLiteCipherSpec;
import com.tencent.wcdb.repair.BackupKit;
import com.tencent.wcdb.repair.RecoverKit;
import com.tencent.wcdb.repair.RepairKit;
import dv0.g1;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import nt0.n8;
import rg0.j1;

@cv4.b
/* loaded from: classes10.dex */
public class e0 extends bv4.w {

    /* renamed from: m */
    public static final SQLiteCipherSpec f91480m = new SQLiteCipherSpec().setPageSize(1024).setSQLCipherVersion(1);

    /* renamed from: d */
    public volatile BackupKit f91481d;

    /* renamed from: e */
    public volatile RecoverKit f91482e;

    /* renamed from: f */
    public volatile RepairKit f91483f;

    /* renamed from: g */
    public volatile boolean f91484g = false;

    /* renamed from: h */
    public boolean f91485h = false;

    /* renamed from: i */
    public final SimpleDateFormat f91486i = new SimpleDateFormat("HH:mm:ss.SSS");

    public static boolean aa(e0 e0Var, String str, long[] jArr) throws Throwable {
        a7 a7Var;
        e0Var.getClass();
        a7 a7Var2 = null;
        try {
            try {
                a7Var = new a7(str + ".bcur");
                try {
                    for (long j16 : jArr) {
                        a7Var.write(Long.toString(j16) + "\n");
                    }
                    try {
                        a7Var.close();
                    } catch (IOException unused) {
                    }
                    return true;
                } catch (IOException e16) {
                    e = e16;
                    a7Var2 = a7Var;
                    m2.n("MicroMsg.SubCoreDBBackup", e, "Failed to write previous cursor '%s'", str);
                    if (a7Var2 == null) {
                        return false;
                    }
                    try {
                        a7Var2.close();
                        return false;
                    } catch (IOException unused2) {
                        return false;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    if (a7Var != null) {
                        try {
                            a7Var.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                a7Var = a7Var2;
            }
        } catch (IOException e17) {
            e = e17;
        }
    }

    public static void da() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Context context = a3.f181960a;
        try {
            m2.j("MicroMsg.SubCoreDBBackup", "try use tinker patch suicide strategy", null);
            pg5.a aVar = TinkerPatchResultService.f133934d;
            TinkerPatchResultService.class.getDeclaredMethod("prepareSuicide", new Class[0]).invoke(null, new Object[0]);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e16) {
            m2.n("MicroMsg.SubCoreDBBackup", e16, "Failed to prepare suicide", new Object[0]);
            new g1(context, new d0(context), false);
        }
    }

    public void fa(nt0.e eVar) {
        k8 k8Var = (k8) eVar.v();
        k8Var.getClass();
        j1.i();
        j1.u().d().w(348167, 1);
        k8Var.Hb();
        ((q3) eVar.s()).P();
        ((c30.i) ((d30.c0) n0.c(d30.c0.class))).getClass();
        c2.ya().c7();
        r2 r2VarQ = eVar.q();
        r2VarQ.x(y2.USERINFO_EMOJI_NEW_EMOJI_INT, 0);
        r2VarQ.x(y2.USERINFO_EMOJI_NEW_PANEL_INT, 0);
        r2VarQ.x(y2.USERINFO_EMOJI_NEW_SUGGEST_INT, 0);
    }

    public synchronized int ga(String str, a aVar) {
        x xVar = new x(this, n8.b(), str, x8.B(), aVar);
        this.f91484g = true;
        j1.e().n();
        j1.e().f(xVar);
        return 0;
    }

    public synchronized int ma(String str, a aVar) {
        nt0.e eVarB = n8.b();
        if (str == null) {
            eVarB.getClass();
            j1.i();
            str = j1.u().m();
        }
        long jB = x8.B();
        r6 r6Var = str == null ? null : new r6(z7.a(str));
        if (r6Var != null && r6Var.h()) {
            m2.j("MicroMsg.SubCoreDBBackup", "[Repair] inFileSize: %d, diskFreeSpace: %d", Long.valueOf(r6Var.z()), Long.valueOf(jB));
            if (jB < r6Var.z() * 1.5f) {
                return -2;
            }
            y yVar = new y(this, eVarB, str, aVar);
            this.f91484g = true;
            j1.e().n();
            j1.e().f(yVar);
            return 0;
        }
        return -3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0186, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DBRecoveryUtils", "Key information is already backed up.", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x018b, code lost:
    
        com.tencent.mm.sdk.platformtools.x8.v1(r12);
     */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02f2  */
    @Override // bv4.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAccountInitialized(android.content.Context r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 789
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.dbbackup.e0.onAccountInitialized(android.content.Context):void");
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        synchronized (this) {
            this.f91484g = false;
            if (this.f91481d != null) {
                this.f91481d.onCancel();
            }
        }
        so4.b.c("//recover-old", "//recover", "//post-recover", "//backupdb", "//recoverdb", "//repairdb", "//corruptdb", "//iotracedb", "//recover-status", "//dbbusy", "//fixdb", "//dbscanleaf");
    }
}
