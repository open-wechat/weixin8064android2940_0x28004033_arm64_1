package ds1;

import android.os.AsyncTask;
import com.tencent.mm.R;
import com.tencent.mm.plugin.dbbackup.DBRecoveryUI;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.nb;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.DatabaseErrorHandler;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.database.SQLiteCipherSpec;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.repair.RecoverKit;
import com.tencent.wcdb.repair.RepairKit;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import rj.w;
import tw4.e1;

/* loaded from: classes10.dex */
public class i extends AsyncTask {
    public static final SQLiteCipherSpec B = new SQLiteCipherSpec().setPageSize(1024).setSQLCipherVersion(1);
    public static final String[] C = {"", " OR ROLLBACK", " OR ABORT", " OR FAIL", " OR IGNORE", " OR REPLACE"};
    public long A;

    /* renamed from: a */
    public SQLiteDatabase f215744a;

    /* renamed from: b */
    public String f215745b;

    /* renamed from: c */
    public String f215746c;

    /* renamed from: d */
    public String f215747d;

    /* renamed from: e */
    public String f215748e;

    /* renamed from: f */
    public List f215749f;

    /* renamed from: g */
    public List f215750g;

    /* renamed from: h */
    public List f215751h;

    /* renamed from: i */
    public byte[] f215752i;

    /* renamed from: j */
    public byte[] f215753j;

    /* renamed from: k */
    public List f215754k;

    /* renamed from: l */
    public List f215755l;

    /* renamed from: m */
    public n f215756m;

    /* renamed from: n */
    public boolean f215757n;

    /* renamed from: o */
    public l f215758o;

    /* renamed from: p */
    public boolean f215759p;

    /* renamed from: q */
    public int f215760q;

    /* renamed from: r */
    public long f215761r;

    /* renamed from: s */
    public long f215762s;

    /* renamed from: t */
    public final CancellationSignal f215763t = new CancellationSignal();

    /* renamed from: u */
    public long f215764u;

    /* renamed from: v */
    public long f215765v;

    /* renamed from: w */
    public RepairKit.Statistics f215766w;

    /* renamed from: x */
    public int f215767x;

    /* renamed from: y */
    public long f215768y;

    /* renamed from: z */
    public int f215769z;

    public i(j jVar) {
    }

    public static List n(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "PRAGMA table_info(" + str + ");", null, null);
        try {
            if (!cursorRawQueryWithFactory.moveToFirst()) {
                cursorRawQueryWithFactory.close();
                return null;
            }
            ArrayList arrayList = new ArrayList();
            do {
                arrayList.add(new m(cursorRawQueryWithFactory.getString(1), cursorRawQueryWithFactory.getString(2), cursorRawQueryWithFactory.getInt(3) != 0, cursorRawQueryWithFactory.getString(4), cursorRawQueryWithFactory.getInt(5) != 0));
            } while (cursorRawQueryWithFactory.moveToNext());
            cursorRawQueryWithFactory.close();
            return arrayList;
        } catch (Throwable th6) {
            if (cursorRawQueryWithFactory != null) {
                try {
                    cursorRawQueryWithFactory.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public static void o(int i16, String str, Throwable th6) {
        String string;
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = str;
        if (th6 == null) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder("\n");
            boolean z16 = x8.f182599a;
            sb6.append(c4.c(th6));
            string = sb6.toString();
        }
        objArr[2] = string;
        fVar.i("DBRepairNew", String.format("[Stage: %d] %s%s", objArr), null);
    }

    public static void p(int i16) {
        ql3.f.INSTANCE.idkeyStat(181L, i16, 1L, true);
    }

    public final int c(SQLiteDatabase sQLiteDatabase, String str) {
        List listN = n(sQLiteDatabase, str);
        List listN2 = n(this.f215744a, str);
        if (listN == null) {
            m2.e("MicroMsg.DBRecoveryTask", "ALTER TABLE detection for '%s' failed because no such table in source DB.", null);
            return -1;
        }
        if (listN2 == null) {
            m2.e("MicroMsg.DBRecoveryTask", "ALTER TABLE detection for '%s' failed because no such table in target DB.", null);
            return -1;
        }
        ArrayList arrayList = (ArrayList) listN2;
        ArrayList arrayList2 = (ArrayList) listN;
        if (arrayList.size() >= arrayList2.size()) {
            return 0;
        }
        try {
            this.f215744a.beginTransaction();
            StringBuilder sb6 = new StringBuilder();
            int i16 = 0;
            for (int size = arrayList.size(); size < arrayList2.size(); size++) {
                m mVar = (m) arrayList2.get(size);
                sb6.setLength(0);
                sb6.append("ALTER TABLE ");
                sb6.append(str);
                sb6.append(" ADD COLUMN ");
                sb6.append(mVar.f215797a);
                sb6.append(' ');
                sb6.append(mVar.f215798b);
                if (mVar.f215799c) {
                    sb6.append(" NOT NULL");
                }
                String str2 = mVar.f215800d;
                if (str2 != null && !str2.isEmpty()) {
                    sb6.append(" DEFAULT (");
                    sb6.append(str2);
                    sb6.append(')');
                }
                sb6.append(';');
                String string = sb6.toString();
                this.f215744a.execSQL(string, null, this.f215763t);
                m2.j("MicroMsg.DBRecoveryTask", ">>> " + string, null);
                i16++;
            }
            this.f215744a.setTransactionSuccessful();
            return i16;
        } finally {
            if (this.f215744a.inTransaction()) {
                this.f215744a.endTransaction();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x004b A[Catch: all -> 0x0209, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0209, blocks: (B:146:0x0011, B:148:0x001d, B:162:0x004b, B:239:0x0203, B:240:0x0208, B:244:0x020e), top: B:264:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0240  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int d(com.tencent.wcdb.database.SQLiteDatabase r19, java.lang.String r20, int r21, boolean r22, boolean r23, int r24, java.lang.String[] r25, ds1.o r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 580
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.i.d(com.tencent.wcdb.database.SQLiteDatabase, java.lang.String, int, boolean, boolean, int, java.lang.String[], ds1.o):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0116 A[PHI: r0 r34
  0x0116: PHI (r0v20 java.lang.Integer) = 
  (r0v15 int)
  (r0v19 int)
  (r0v25 java.lang.Integer)
  (r0v32 java.lang.Integer)
  (r0v33 java.lang.Integer)
  (r0v36 java.lang.Integer)
 binds: [B:263:0x03c3, B:276:0x0435, B:176:0x0114, B:242:0x0342, B:224:0x0291, B:202:0x01ee] A[DONT_GENERATE, DONT_INLINE]
  0x0116: PHI (r34v7 android.os.PowerManager$WakeLock) = 
  (r34v4 android.os.PowerManager$WakeLock)
  (r34v6 android.os.PowerManager$WakeLock)
  (r34v11 android.os.PowerManager$WakeLock)
  (r34v12 android.os.PowerManager$WakeLock)
  (r34v12 android.os.PowerManager$WakeLock)
  (r34v12 android.os.PowerManager$WakeLock)
 binds: [B:263:0x03c3, B:276:0x0435, B:176:0x0114, B:242:0x0342, B:224:0x0291, B:202:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x04c7  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v11, types: [int] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    @Override // android.os.AsyncTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object doInBackground(java.lang.Object[] r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.i.doInBackground(java.lang.Object[]):java.lang.Object");
    }

    public final void e(SQLiteDatabase sQLiteDatabase, int i16) {
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT id,type,value FROM userinfo WHERE id=?", new String[]{Integer.toString(i16)}, "userinfo", this.f215763t);
        try {
            if (cursorRawQueryWithFactory.moveToFirst()) {
                this.f215744a.execSQL("INSERT OR REPLACE INTO userinfo (id,type,value) VALUES (?,?,?)", new Object[]{Integer.valueOf(cursorRawQueryWithFactory.getInt(0)), Integer.valueOf(cursorRawQueryWithFactory.getInt(1)), cursorRawQueryWithFactory.getString(2)}, this.f215763t);
            }
            cursorRawQueryWithFactory.close();
        } catch (Throwable th6) {
            if (cursorRawQueryWithFactory != null) {
                try {
                    cursorRawQueryWithFactory.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
            }
            throw th6;
        }
    }

    public final int f() {
        RecoverKit recoverKit;
        Exception e16;
        CancellationSignal cancellationSignal = this.f215763t;
        cancellationSignal.throwIfCanceled();
        m2.j("MicroMsg.DBRecoveryTask", "Begin backup recovery.", null);
        RecoverKit recoverKit2 = null;
        for (String str : this.f215751h) {
            try {
                recoverKit = new RecoverKit(this.f215744a, str, (byte[]) this.f215754k.get(0));
                try {
                    m2.j("MicroMsg.DBRecoveryTask", "Loaded backup data: " + str, null);
                } catch (Exception e17) {
                    e16 = e17;
                    m2.e("MicroMsg.DBRecoveryTask", "Load backup data failed: " + e16.getMessage(), null);
                    recoverKit2 = recoverKit;
                }
            } catch (Exception e18) {
                recoverKit = recoverKit2;
                e16 = e18;
            }
            recoverKit2 = recoverKit;
        }
        try {
            if (recoverKit2 == null) {
                return -1;
            }
            try {
                try {
                    int iRun = recoverKit2.run(false, cancellationSignal);
                    if (iRun == 0) {
                        m2.j("MicroMsg.DBRecoveryTask", "Backup recovery succeeded.", null);
                    } else if (iRun == 1) {
                        m2.j("MicroMsg.DBRecoveryTask", "Backup recovery cancelled.", null);
                        cancellationSignal.throwIfCanceled();
                    } else {
                        m2.e("MicroMsg.DBRecoveryTask", "Backup recovery failed.", null);
                    }
                    recoverKit2.release();
                    return iRun;
                } catch (Exception e19) {
                    m2.e("MicroMsg.DBRecoveryTask", "Failed to repair database: " + e19.getMessage(), null);
                    o(4, "Failed to recover backup database", e19);
                    recoverKit2.release();
                    return -1;
                }
            } catch (OperationCanceledException e26) {
                throw e26;
            }
        } catch (Throwable th6) {
            recoverKit2.release();
            throw th6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(boolean r14) {
        /*
            r13 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Close and rename target database: "
            r0.<init>(r1)
            java.lang.String r1 = r13.f215745b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.DBRecoveryTask"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            com.tencent.wcdb.database.SQLiteDatabase r0 = r13.f215744a
            r3 = -1
            if (r0 != 0) goto L1c
            return r3
        L1c:
            com.tencent.mm.vfs.r6 r4 = new com.tencent.mm.vfs.r6
            java.lang.String r0 = r0.getPath()
            r4.<init>(r0)
            com.tencent.wcdb.database.SQLiteDatabase r0 = r13.f215744a
            boolean r0 = r0.isOpen()
            if (r0 == 0) goto L32
            com.tencent.wcdb.database.SQLiteDatabase r0 = r13.f215744a
            r0.close()
        L32:
            r0 = 0
            if (r14 == 0) goto L9b
            java.lang.String r14 = r13.f215745b
            short[] r5 = com.tencent.mm.vfs.AccessControlFileSystem.f199366h
            com.tencent.mm.vfs.z7 r14 = com.tencent.mm.vfs.z7.a(r14)
            r5 = 8
            com.tencent.mm.vfs.AccessControlFileSystem.c(r5, r14)
            java.lang.String r14 = r13.f215745b
            com.tencent.mm.vfs.z7 r14 = com.tencent.mm.vfs.z7.a(r14)
            java.lang.String r6 = r14.f199965f
            if (r6 == 0) goto L65
            java.lang.String r10 = com.tencent.mm.vfs.e8.k(r6, r0, r0)
            boolean r6 = r6.equals(r10)
            if (r6 != 0) goto L65
            com.tencent.mm.vfs.z7 r6 = new com.tencent.mm.vfs.z7
            java.lang.String r8 = r14.f199963d
            java.lang.String r9 = r14.f199964e
            java.lang.String r11 = r14.f199966g
            java.lang.String r12 = r14.f199967h
            r7 = r6
            r7.<init>(r8, r9, r10, r11, r12)
            r14 = r6
        L65:
            com.tencent.mm.vfs.z2 r6 = r4.J()
            com.tencent.mm.vfs.b3 r7 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r14 = r7.o(r14, r2)
            boolean r2 = r6.a()
            if (r2 == 0) goto L89
            boolean r2 = r14.a()
            if (r2 != 0) goto L7c
            goto L89
        L7c:
            com.tencent.mm.vfs.q2 r2 = r14.f199952a     // Catch: java.io.IOException -> L89
            java.lang.String r14 = r14.f199953b     // Catch: java.io.IOException -> L89
            com.tencent.mm.vfs.q2 r7 = r6.f199952a     // Catch: java.io.IOException -> L89
            java.lang.String r6 = r6.f199953b     // Catch: java.io.IOException -> L89
            boolean r14 = r2.v(r14, r7, r6)     // Catch: java.io.IOException -> L89
            goto L8a
        L89:
            r14 = r0
        L8a:
            com.tencent.mm.vfs.AccessControlFileSystem.e(r5)
            if (r14 != 0) goto La7
            java.lang.String r14 = r13.f215745b
            java.lang.Object[] r14 = new java.lang.Object[]{r4, r14}
            java.lang.String r0 = "Cannot rename %s to %s"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r14)
            return r3
        L9b:
            java.lang.String r14 = "Delete temporary database file %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r4}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r14, r2)
            r4.l()
        La7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.i.g(boolean):int");
    }

    public final int h() throws Exception {
        SQLiteDatabase sQLiteDatabase = this.f215744a;
        if (sQLiteDatabase != null) {
            if (sQLiteDatabase.isOpen()) {
                this.f215744a.close();
            }
            this.f215744a = null;
        }
        this.f215763t.throwIfCanceled();
        String str = this.f215745b + '-' + x8.X(6);
        m2.j("MicroMsg.DBRecoveryTask", "Open target database: " + str, null);
        try {
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(str, this.f215752i, B, (SQLiteDatabase.CursorFactory) null, (DatabaseErrorHandler) null, 1);
            this.f215744a = sQLiteDatabaseOpenOrCreateDatabase;
            DatabaseUtils.stringForQuery(sQLiteDatabaseOpenOrCreateDatabase, "PRAGMA journal_mode=OFF;", null);
            this.f215744a.execSQL("PRAGMA synchronous=OFF;");
            return 0;
        } catch (Exception e16) {
            m2.e("MicroMsg.DBRecoveryTask", "Cannot open target database '%s': %s", str, e16.getMessage());
            o(1, "Cannot open target database", e16);
            throw e16;
        }
    }

    public final int i() throws Throwable {
        if (this.f215756m != null) {
            m2.j("MicroMsg.DBRecoveryTask", "Load keys from KeyLoader", null);
            com.tencent.mm.plugin.dbbackup.q qVar = (com.tencent.mm.plugin.dbbackup.q) this.f215756m;
            qVar.a();
            ArrayList arrayList = new ArrayList();
            Iterator it = qVar.f91510a.iterator();
            while (it.hasNext()) {
                arrayList.add(rj.k.h((((String) it.next()) + qVar.f91511b).getBytes()));
            }
            this.f215754k.addAll(arrayList);
            com.tencent.mm.plugin.dbbackup.q qVar2 = (com.tencent.mm.plugin.dbbackup.q) this.f215756m;
            qVar2.a();
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = qVar2.f91510a.iterator();
            while (it5.hasNext()) {
                arrayList2.add(rj.k.g((((String) it5.next()) + qVar2.f91511b).getBytes()).substring(0, 7).getBytes());
            }
            this.f215755l.addAll(arrayList2);
        }
        if (this.f215754k.isEmpty()) {
            this.f215754k.add(null);
        }
        if (this.f215755l.isEmpty()) {
            this.f215755l.add(null);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:329:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x04f6  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int j() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ds1.i.j():int");
    }

    public final int k() throws JSONException {
        long j16;
        long jL;
        m2.j("MicroMsg.DBRecoveryTask", "Load and check database statistics.", null);
        String str = this.f215745b;
        if (str == null || str.isEmpty()) {
            return -1;
        }
        this.f215759p = false;
        this.f215760q = 300000;
        String str2 = this.f215748e;
        long j17 = 0;
        if (str2 != null) {
            try {
                JSONObject jSONObject = new JSONObject(w6.N(str2));
                this.f215760q = jSONObject.getInt(StateEvent.Name.MESSAGE);
                this.f215759p = true;
                j16 = jSONObject.getLong("dbSize");
            } catch (FileNotFoundException unused) {
                m2.j("MicroMsg.DBRecoveryTask", "Statistics file not found: " + this.f215748e, null);
            } catch (Exception e16) {
                m2.n("MicroMsg.DBRecoveryTask", e16, "Cannot read statistics from file.", new Object[0]);
            }
        } else {
            j16 = 0;
        }
        String str3 = this.f215747d;
        if (str3 != null) {
            jL = w6.l(str3);
            this.f215765v = jL;
        } else {
            jL = 0;
        }
        long jMax = Math.max(j16, jL);
        this.f215761r = jMax;
        this.f215761r = jMax + Math.max(jMax / 10, 67108864L);
        r6 r6Var = new r6(z7.a(this.f215745b));
        if (!r6Var.w()) {
            r6Var = r6Var.r();
        }
        while (true) {
            long jU = r6Var.u();
            if (jU > 0) {
                j17 = jU;
                break;
            }
            r6Var = r6Var.r();
            if (r6Var == null) {
                break;
            }
        }
        this.f215762s = j17;
        long j18 = this.f215761r;
        if (j18 > j17) {
            m2.e("MicroMsg.DBRecoveryTask", "Space not enough for recovery (%d required, %d available)", Long.valueOf(j18), Long.valueOf(this.f215762s));
            return -2;
        }
        m2.j("MicroMsg.DBRecoveryTask", "Statistics check OK, required space: %d, available space %d, message count: %d, corrupted db size: %d, latest statistic db size: %d", Long.valueOf(j18), Long.valueOf(this.f215762s), Integer.valueOf(this.f215760q), Long.valueOf(jL), Long.valueOf(j16));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [com.tencent.wcdb.repair.RepairKit$MasterInfo] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    public final int l() throws Throwable {
        ?? K;
        ?? r132;
        ?? r133;
        RepairKit repairKit;
        CancellationSignal cancellationSignal = this.f215763t;
        cancellationSignal.throwIfCanceled();
        String[] strArr = {StateEvent.Name.MESSAGE, "ImgInfo2", "videoinfo2", "EmojiInfo", "rconversation", "appattach"};
        long jNanoTime = System.nanoTime();
        Iterator it = this.f215749f.iterator();
        RepairKit repairKit2 = null;
        RepairKit.MasterInfo masterInfoMake = null;
        loop0: while (true) {
            boolean z16 = false;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            K = w6.k(str);
            if (K == 0) {
                m2.j("MicroMsg.DBRecoveryTask", "Saved master file not exist: " + str, null);
            } else {
                K = masterInfoMake;
                int i16 = 0;
                while (i16 < this.f215754k.size()) {
                    try {
                        K = RepairKit.MasterInfo.load(w.a(str, z16), (byte[]) this.f215754k.get(i16), strArr);
                        m2.j("MicroMsg.DBRecoveryTask", "Loaded saved master: " + str + ", key: #" + i16, null);
                        masterInfoMake = K;
                        break loop0;
                    } catch (Exception e16) {
                        m2.e("MicroMsg.DBRecoveryTask", "Failed to load saved master: " + e16.getMessage() + ", path: " + str + ", key: #" + i16, null);
                        i16++;
                        z16 = false;
                        K = K;
                    }
                }
                masterInfoMake = K;
            }
        }
        if (masterInfoMake == null) {
            masterInfoMake = RepairKit.MasterInfo.make(strArr);
            m2.s("MicroMsg.DBRecoveryTask", "Saved master not available.", null);
            r132 = K;
        } else {
            m2.j("MicroMsg.DBRecoveryTask", "Use backup saved master.", null);
            long j16 = this.f215764u | 1;
            this.f215764u = j16;
            r132 = j16;
        }
        RepairKit.MasterInfo masterInfo = masterInfoMake;
        RepairKit.LeafInfo leafInfoLoad = null;
        for (String str2 : this.f215750g) {
            if (w6.k(str2)) {
                try {
                    leafInfoLoad = RepairKit.LeafInfo.load(str2);
                    m2.j("MicroMsg.DBRecoveryTask", "Loaded leaf info: " + str2, null);
                    break;
                } catch (Exception e17) {
                    r132 = "Failed to load leaf info: ";
                    m2.e("MicroMsg.DBRecoveryTask", "Failed to load leaf info: " + e17.getMessage() + ", path: " + str2, null);
                }
            } else {
                m2.j("MicroMsg.DBRecoveryTask", "Leaf info file not exist: " + str2, null);
            }
        }
        if (leafInfoLoad == null) {
            m2.s("MicroMsg.DBRecoveryTask", "Leaf info not available.", null);
            r133 = r132;
        } else {
            m2.j("MicroMsg.DBRecoveryTask", "Use backup leaf info.", null);
            r133 = 2;
            this.f215764u |= 2;
        }
        int[] iArr = {0};
        try {
        } catch (Throwable th6) {
            th = th6;
            repairKit2 = r133;
        }
        try {
            try {
                m2.j("MicroMsg.DBRecoveryTask", "Begin repair: " + this.f215747d, null);
                int i17 = 0;
                while (true) {
                    if (i17 >= this.f215755l.size()) {
                        repairKit = null;
                        break;
                    }
                    repairKit = new RepairKit(this.f215747d, (byte[]) this.f215755l.get(i17), B, masterInfo, leafInfoLoad);
                    try {
                        if (!repairKit.isHeaderCorrupted()) {
                            m2.j("MicroMsg.DBRecoveryTask", "Opened corrupted database with key #" + i17, null);
                            break;
                        }
                        m2.s("MicroMsg.DBRecoveryTask", "Header check failed with key #" + i17, null);
                        i17++;
                    } catch (OperationCanceledException e18) {
                        repairKit2 = repairKit;
                        throw e18;
                    } catch (RuntimeException e19) {
                        e = e19;
                        m2.e("MicroMsg.DBRecoveryTask", "Failed to repair database: " + e.getMessage(), null);
                        o(2, "Failed to repair database => statFlags: " + this.f215764u, e);
                        if (repairKit != null) {
                            repairKit.release();
                        }
                        this.f215768y = (System.nanoTime() - jNanoTime) / 1000000;
                        return -1;
                    }
                }
                if (repairKit == null) {
                    m2.j("MicroMsg.DBRecoveryTask", "No correct key found, assume #0", null);
                    repairKit = new RepairKit(this.f215747d, (byte[]) this.f215755l.get(0), B, masterInfo, leafInfoLoad);
                }
                repairKit.setCallback(new j(this, iArr));
                int iOutput = repairKit.output(this.f215744a, 0, cancellationSignal);
                this.f215766w = repairKit.getStatistics();
                if (iOutput == 0) {
                    if (repairKit.isHeaderCorrupted() && repairKit.isDataCorrupted()) {
                        throw new RuntimeException("No data is successfully recovered.");
                    }
                    RepairKit.Statistics statistics = this.f215766w;
                    m2.j("MicroMsg.DBRecoveryTask", "Repair succeeded, total: %d, valid: %d, parsed: %d, corrupted: %d", Integer.valueOf(statistics.totalPages), Integer.valueOf(statistics.validPages), Integer.valueOf(statistics.parsedPages), Integer.valueOf(statistics.damagedPages));
                } else {
                    if (iOutput != 1) {
                        throw new RuntimeException("Repair failed.");
                    }
                    m2.j("MicroMsg.DBRecoveryTask", "Repair cancelled.", null);
                    cancellationSignal.throwIfCanceled();
                }
                if (this.f215759p) {
                    int i18 = iArr[0];
                    int i19 = this.f215760q;
                    if (i18 / i19 <= 1.5f) {
                        ql3.f.INSTANCE.k(181, 181, 62, 63, i19, i18, true);
                    }
                }
                this.f215767x = iArr[0];
                repairKit.release();
                this.f215768y = (System.nanoTime() - jNanoTime) / 1000000;
                return iOutput;
            } catch (OperationCanceledException e26) {
                throw e26;
            } catch (RuntimeException e27) {
                e = e27;
                repairKit = null;
            }
        } catch (Throwable th7) {
            th = th7;
            if (repairKit2 != null) {
                repairKit2.release();
            }
            this.f215768y = (System.nanoTime() - jNanoTime) / 1000000;
            throw th;
        }
    }

    public final int m() {
        try {
            this.f215744a.execSQL("DELETE FROM rconversation WHERE typeof(flag) <> 'integer';", null, this.f215763t);
            return 0;
        } catch (OperationCanceledException e16) {
            throw e16;
        } catch (Exception e17) {
            m2.n("MicroMsg.DBRecoveryTask", e17, "Verification failed", new Object[0]);
            return -1;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        Integer num = (Integer) obj;
        if (this.f215758o != null) {
            int iIntValue = num.intValue();
            if (iIntValue == -2) {
                l lVar = this.f215758o;
                long j16 = this.f215762s;
                long j17 = this.f215761r;
                DBRecoveryUI dBRecoveryUI = (DBRecoveryUI) lVar;
                dBRecoveryUI.f91428p = false;
                dBRecoveryUI.f91420e = null;
                dBRecoveryUI.L6();
                e1.F(dBRecoveryUI, dBRecoveryUI.getString(R.string.bn_, Long.valueOf((j17 / 1024) / 1024), Long.valueOf((j16 / 1024) / 1024)), null, false, dBRecoveryUI.f91429q);
                return;
            }
            if (iIntValue == 0) {
                final DBRecoveryUI dBRecoveryUI2 = (DBRecoveryUI) this.f215758o;
                dBRecoveryUI2.f91428p = false;
                dBRecoveryUI2.f91420e = null;
                m2.j("MicroMsg.DBRecoveryUI", "Recovery succeeded", null);
                final g0 g0VarO = e1.o(dBRecoveryUI2, R.string.bna, 0, false, new com.tencent.mm.plugin.dbbackup.r(dBRecoveryUI2));
                x3.i(new Runnable() { // from class: com.tencent.mm.plugin.dbbackup.DBRecoveryUI$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr = DBRecoveryUI.f91419r;
                        DBRecoveryUI dBRecoveryUI3 = dBRecoveryUI2;
                        com.tencent.mm.ui.widget.dialog.g0 g0Var = g0VarO;
                        if (g0Var != null) {
                            dBRecoveryUI3.getClass();
                            g0Var.dismiss();
                        }
                        dBRecoveryUI3.finish();
                        SQLiteCipherSpec sQLiteCipherSpec = e0.f91480m;
                        nb.h(true);
                    }
                }, 5000L);
                return;
            }
            if (iIntValue != 1) {
                DBRecoveryUI dBRecoveryUI3 = (DBRecoveryUI) this.f215758o;
                dBRecoveryUI3.f91428p = false;
                dBRecoveryUI3.f91420e = null;
                m2.e("MicroMsg.DBRecoveryUI", "Recovery failed.", null);
                dBRecoveryUI3.L6();
                e1.o(dBRecoveryUI3, R.string.bn8, 0, false, dBRecoveryUI3.f91429q);
                return;
            }
            DBRecoveryUI dBRecoveryUI4 = (DBRecoveryUI) this.f215758o;
            dBRecoveryUI4.f91428p = false;
            dBRecoveryUI4.f91420e = null;
            m2.j("MicroMsg.DBRecoveryUI", "Recovery cancelled.", null);
            dBRecoveryUI4.L6();
            e1.o(dBRecoveryUI4, R.string.bn7, 0, false, dBRecoveryUI4.f91429q);
        }
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(Object[] objArr) {
        Integer[] numArr = (Integer[]) objArr;
        if (this.f215758o == null) {
            return;
        }
        int iIntValue = numArr.length >= 1 ? numArr[0].intValue() : 0;
        int iIntValue2 = numArr.length >= 2 ? numArr[1].intValue() : 0;
        int iIntValue3 = numArr.length >= 3 ? numArr[2].intValue() : 0;
        DBRecoveryUI dBRecoveryUI = (DBRecoveryUI) this.f215758o;
        dBRecoveryUI.getClass();
        if (iIntValue <= 0 || iIntValue > 6) {
            return;
        }
        int[] iArr = DBRecoveryUI.f91419r;
        if (iIntValue3 > 0) {
            int i16 = iArr[iIntValue - 1];
            int i17 = iArr[iIntValue] - i16;
            float f16 = iIntValue2 / iIntValue3;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            dBRecoveryUI.f91423h.setProgress((int) (i16 + (f16 * i17)));
        } else if (dBRecoveryUI.f91427o != iIntValue) {
            dBRecoveryUI.f91423h.setProgress(iArr[iIntValue - 1]);
        }
        dBRecoveryUI.f91427o = iIntValue;
        dBRecoveryUI.f91424i.setText(String.format(dBRecoveryUI.getResources().getStringArray(R.array.n)[iIntValue - 1], Integer.valueOf(iIntValue2)));
    }
}
