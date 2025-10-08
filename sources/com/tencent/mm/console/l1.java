package com.tencent.mm.console;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;

/* loaded from: classes10.dex */
public class l1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        final SQLiteDatabase sQLiteDatabaseR;
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            final String stringExtra = intent.getStringExtra("sql");
            final String stringExtra2 = intent.getStringExtra("file");
            String stringExtra3 = intent.getStringExtra("dbName");
            if (stringExtra3 != null && stringExtra3.equals(oa.b.INDEX)) {
                sQLiteDatabaseR = vl1.x.f384279a.l().K1();
            } else if (stringExtra3 != null && stringExtra3.equals("backup")) {
                com.tencent.mm.plugin.backup.roambackup.u1 u1Var = com.tencent.mm.plugin.backup.roambackup.u1.f87319a;
                sQLiteDatabaseR = xu4.f.s(com.tencent.mm.plugin.backup.roambackup.u1.f87325g, false).f427815b;
            } else if (stringExtra3 == null || !stringExtra3.equals("dupcheck")) {
                sQLiteDatabaseR = rg0.j1.u().f345459f.r();
            } else {
                sQLiteDatabaseR = xu4.f.s(rg0.j1.u().h() + "DupCheck-1.db", false).f427815b;
            }
            if (stringExtra != null && !stringExtra.isEmpty()) {
                ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: com.tencent.mm.console.l1$$a
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        Cursor cursorRawQuery;
                        SQLiteDatabase sQLiteDatabase = sQLiteDatabaseR;
                        String str = stringExtra;
                        Cursor cursor = null;
                        try {
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
                                try {
                                    String[] columnNames = cursorRawQuery.getColumnNames();
                                    int length = columnNames == null ? 0 : columnNames.length;
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "Executing SQL from shell: " + str, null);
                                    if (length > 0) {
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", " > " + TextUtils.join(APLogFileUtil.SEPARATOR_LOG, columnNames), null);
                                    }
                                    StringBuilder sb6 = new StringBuilder(1024);
                                    while (cursorRawQuery.moveToNext()) {
                                        sb6.setLength(0);
                                        sb6.append(" > ");
                                        for (int i16 = 0; i16 < length; i16++) {
                                            int type = cursorRawQuery.getType(i16);
                                            if (type == 0) {
                                                sb6.append("(null)");
                                            } else if (type != 4) {
                                                sb6.append(cursorRawQuery.getString(i16));
                                            } else {
                                                sb6.append("(blob)");
                                            }
                                            sb6.append(APLogFileUtil.SEPARATOR_LOG);
                                        }
                                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", sb6.toString(), null);
                                    }
                                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "Finish executing SQL in %d ms: %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), str);
                                    cursorRawQuery.close();
                                } catch (RuntimeException e16) {
                                    e = e16;
                                    cursor = cursorRawQuery;
                                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Failed to execute SQL '%s': %s", str, e.getMessage());
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                cursorRawQuery = cursor;
                            }
                        } catch (RuntimeException e17) {
                            e = e17;
                        }
                    }
                });
            } else {
                if (stringExtra2 == null || stringExtra2.isEmpty()) {
                    return;
                }
                ((rd5.t0) rd5.t0.f344539d).a(new Runnable() { // from class: com.tencent.mm.console.l1$$b
                    /* JADX WARN: Not initialized variable reg: 8, insn: 0x009b: MOVE (r5 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:33:0x009b */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x0096 A[PHI: r5
  0x0096: PHI (r5v6 java.io.BufferedReader) = (r5v4 java.io.BufferedReader), (r5v0 java.io.BufferedReader), (r5v0 java.io.BufferedReader) binds: [B:22:0x0073, B:29:0x0094, B:11:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final void run() throws java.lang.Throwable {
                        /*
                            r12 = this;
                            java.lang.String r0 = r1
                            com.tencent.wcdb.database.SQLiteDatabase r1 = r2
                            java.lang.String r2 = "MicroMsg.Shell"
                            java.lang.String r3 = "Executing SQL from file: "
                            r4 = 0
                            r5 = 0
                            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53 java.io.FileNotFoundException -> L76
                            java.io.BufferedReader r8 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53 java.io.FileNotFoundException -> L76
                            com.tencent.mm.vfs.z6 r9 = new com.tencent.mm.vfs.z6     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53 java.io.FileNotFoundException -> L76
                            r9.<init>(r0)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53 java.io.FileNotFoundException -> L76
                            r8.<init>(r9)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L53 java.io.FileNotFoundException -> L76
                            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            r9.<init>(r3)     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            r9.append(r0)     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            java.lang.String r3 = r9.toString()     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r5)     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                        L27:
                            java.lang.String r3 = r8.readLine()     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            if (r3 == 0) goto L31
                            r1.execSQL(r3)     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            goto L27
                        L31:
                            java.lang.String r3 = "Finish executing SQL in %d ms"
                            r9 = 1
                            java.lang.Object[] r9 = new java.lang.Object[r9]     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            long r10 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            long r10 = r10 - r6
                            java.lang.Long r6 = java.lang.Long.valueOf(r10)     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            r9[r4] = r6     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r9)     // Catch: java.lang.Exception -> L4e java.io.FileNotFoundException -> L77 java.lang.Throwable -> L9a
                            r8.close()     // Catch: java.io.IOException -> L47
                        L47:
                            boolean r0 = r1.inTransaction()
                            if (r0 == 0) goto L99
                            goto L96
                        L4e:
                            r3 = move-exception
                            r5 = r8
                            goto L54
                        L51:
                            r0 = move-exception
                            goto L9c
                        L53:
                            r3 = move-exception
                        L54:
                            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L51
                            r6.<init>()     // Catch: java.lang.Throwable -> L51
                            java.lang.String r7 = "Failed to execute file: "
                            r6.append(r7)     // Catch: java.lang.Throwable -> L51
                            r6.append(r0)     // Catch: java.lang.Throwable -> L51
                            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> L51
                            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L51
                            com.tencent.mm.sdk.platformtools.m2.n(r2, r3, r0, r4)     // Catch: java.lang.Throwable -> L51
                            if (r5 == 0) goto L6f
                            r5.close()     // Catch: java.io.IOException -> L6f
                        L6f:
                            boolean r0 = r1.inTransaction()
                            if (r0 == 0) goto L99
                            goto L96
                        L76:
                            r8 = r5
                        L77:
                            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
                            r3.<init>()     // Catch: java.lang.Throwable -> L9a
                            java.lang.String r4 = "Cannot find file to execute: "
                            r3.append(r4)     // Catch: java.lang.Throwable -> L9a
                            r3.append(r0)     // Catch: java.lang.Throwable -> L9a
                            java.lang.String r0 = r3.toString()     // Catch: java.lang.Throwable -> L9a
                            com.tencent.mm.sdk.platformtools.m2.e(r2, r0, r5)     // Catch: java.lang.Throwable -> L9a
                            if (r8 == 0) goto L90
                            r8.close()     // Catch: java.io.IOException -> L90
                        L90:
                            boolean r0 = r1.inTransaction()
                            if (r0 == 0) goto L99
                        L96:
                            r1.endTransaction()
                        L99:
                            return
                        L9a:
                            r0 = move-exception
                            r5 = r8
                        L9c:
                            if (r5 == 0) goto La1
                            r5.close()     // Catch: java.io.IOException -> La1
                        La1:
                            boolean r2 = r1.inTransaction()
                            if (r2 == 0) goto Laa
                            r1.endTransaction()
                        Laa:
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.console.l1$$b.run():void");
                    }
                });
            }
        }
    }
}
