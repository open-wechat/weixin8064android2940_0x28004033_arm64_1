package com.tencent.mm.console;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;

/* loaded from: classes10.dex */
public class e1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) throws Throwable {
        Cursor cursorRawQueryWithFactory;
        String stringExtra = intent.getStringExtra("sql");
        if (stringExtra == null) {
            return;
        }
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
        SQLiteDatabase sQLiteDatabaseR = r44.f0.f341985a.a().r();
        Cursor cursor = null;
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                cursorRawQueryWithFactory = sQLiteDatabaseR.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, stringExtra, null, null);
                try {
                    String[] columnNames = cursorRawQueryWithFactory.getColumnNames();
                    int length = columnNames != null ? columnNames.length : 0;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "Executing SQL from shell: ".concat(stringExtra), null);
                    if (length > 0) {
                        StringBuilder sb6 = new StringBuilder(" > ");
                        kotlin.jvm.internal.o.d(columnNames);
                        sb6.append(TextUtils.join(APLogFileUtil.SEPARATOR_LOG, columnNames));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusFeatureService", sb6.toString(), null);
                    }
                    StringBuilder sb7 = new StringBuilder(1024);
                    while (cursorRawQueryWithFactory.moveToNext()) {
                        sb7.setLength(0);
                        sb7.append(" > ");
                        for (int i16 = 0; i16 < length; i16++) {
                            int type = cursorRawQueryWithFactory.getType(i16);
                            if (type == 0) {
                                sb7.append("(null)");
                            } else if (type != 4) {
                                sb7.append(cursorRawQueryWithFactory.getString(i16));
                            } else {
                                sb7.append("(blob)");
                            }
                            sb7.append(APLogFileUtil.SEPARATOR_LOG);
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusFeatureService", sb7.toString(), null);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusFeatureService", "Finish executing SQL in %d ms: %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), stringExtra);
                    cursorRawQueryWithFactory.close();
                } catch (RuntimeException e16) {
                    e = e16;
                    cursor = cursorRawQueryWithFactory;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TextStatus.TextStatusFeatureService", "Failed to execute SQL '%s': %s", stringExtra, e.getMessage());
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th6) {
                    th = th6;
                    if (cursorRawQueryWithFactory != null) {
                        cursorRawQueryWithFactory.close();
                    }
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                cursorRawQueryWithFactory = cursor;
            }
        } catch (RuntimeException e17) {
            e = e17;
        }
    }
}
