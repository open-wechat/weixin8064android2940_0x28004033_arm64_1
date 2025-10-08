package xu4;

import android.os.Build;
import android.os.CancellationSignal;
import com.tencent.mm.plugin.sns.storage.a2$$a;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.base.Value;
import com.tencent.wcdb.core.Database;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.PreparedStatement;
import com.tencent.wcdb.core.Transaction;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.database.SQLiteDoneException;
import com.tencent.wcdb.database.SQLiteStatement;
import ht4.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f427782a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f427783b;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f427784c;

    static {
        boolean z16 = true;
        if (Build.VERSION.SDK_INT == 28 && Build.BRAND.equals("samsung")) {
            String lowerCase = Build.HARDWARE.toLowerCase();
            lowerCase.getClass();
            switch (lowerCase) {
                case "exynos7884a":
                case "exynos7884b":
                case "exynos7884":
                case "exynos7885":
                case "exynos7904":
                case "exynos7905":
                    z16 = false;
                    break;
            }
        }
        f427782a = z16;
        f427783b = new String[]{"", " OR ROLLBACK", " OR ABORT", " OR FAIL", " OR IGNORE", " OR REPLACE"};
        f427784c = new String[]{"", "-journal", "-wal"};
    }

    public static int a(Database database, Database database2, final String str, int i16, boolean z16, boolean z17, String[] strArr, String str2, CancellationSignal cancellationSignal) {
        List listAsList;
        Handle handle = database.getHandle(false);
        try {
            Handle handle2 = database2.getHandle(true);
            try {
                ca5.a.a(handle2, cancellationSignal);
                Value valueFromSQL = handle.getValueFromSQL("SELECT sql FROM sqlite_master WHERE name = " + DatabaseUtils.sqlEscapeString(str));
                if (valueFromSQL == null) {
                    m2.e("MicroMsg.DBUtils", "There is no table named '%s' to copy.", str);
                    if (handle2 != null) {
                        handle2.close();
                    }
                    handle.close();
                    return -1;
                }
                String text = valueFromSQL.getText();
                if (z16) {
                    handle2.execute(text.replaceFirst("(?i)^CREATE TABLE (?!IF NOT EXISTS )", "CREATE TABLE IF NOT EXISTS "));
                }
                if (!z17) {
                    if (handle2 != null) {
                        handle2.close();
                    }
                    handle.close();
                    return 0;
                }
                final PreparedStatement preparedStatementPreparedWithMainStatement = handle.preparedWithMainStatement(str2 == null ? "SELECT * FROM " + str : str2);
                int columnCount = preparedStatementPreparedWithMainStatement.getColumnCount();
                final String[] strArr2 = new String[columnCount];
                for (int i17 = 0; i17 < columnCount; i17++) {
                    strArr2[i17] = preparedStatementPreparedWithMainStatement.getColumnName(i17);
                }
                if (strArr == null || strArr.length == 0) {
                    listAsList = Arrays.asList(strArr2);
                } else {
                    ArrayList arrayList = new ArrayList(Arrays.asList(strArr2));
                    arrayList.removeAll(Arrays.asList(strArr));
                    listAsList = arrayList;
                }
                final int[] iArr = new int[columnCount];
                for (int i18 = 0; i18 < listAsList.size(); i18++) {
                    String str3 = (String) listAsList.get(i18);
                    int i19 = 0;
                    while (true) {
                        if (i19 >= columnCount) {
                            break;
                        }
                        if (strArr2[i19].equals(str3)) {
                            iArr[i19] = i18 + 1;
                            break;
                        }
                        i19++;
                    }
                }
                final StringBuilder sb6 = new StringBuilder(1024);
                sb6.append("INSERT");
                sb6.append(f427783b[i16]);
                sb6.append(" INTO ");
                sb6.append(str);
                sb6.append(" (");
                Iterator it = listAsList.iterator();
                while (it.hasNext()) {
                    sb6.append((String) it.next());
                    sb6.append(',');
                }
                sb6.setCharAt(sb6.length() - 1, ')');
                sb6.append(" VALUES (");
                for (int i26 = 0; i26 < listAsList.size(); i26++) {
                    sb6.append("?,");
                }
                sb6.setCharAt(sb6.length() - 1, ')');
                final int[] iArr2 = new int[1];
                handle2.runTransaction(new Transaction() { // from class: xu4.b$$a
                    @Override // com.tencent.wcdb.core.Transaction
                    public final boolean insideTransaction(Handle handle3) {
                        PreparedStatement preparedStatementPreparedWithMainStatement2 = handle3.preparedWithMainStatement(sb6.toString());
                        PreparedStatement preparedStatement = preparedStatementPreparedWithMainStatement;
                        preparedStatement.step();
                        int i27 = 0;
                        while (!preparedStatement.isDone()) {
                            for (int i28 = 0; i28 < strArr2.length; i28++) {
                                int i29 = iArr[i28];
                                if (i29 > 0) {
                                    int i36 = c.f427791a[preparedStatement.getColumnType(i28).ordinal()];
                                    if (i36 == 1) {
                                        preparedStatementPreparedWithMainStatement2.bindNull(i29);
                                    } else if (i36 == 2) {
                                        preparedStatementPreparedWithMainStatement2.bindInteger(preparedStatement.getLong(i28), i29);
                                    } else if (i36 == 3) {
                                        preparedStatementPreparedWithMainStatement2.bindDouble(preparedStatement.getDouble(i28), i29);
                                    } else if (i36 == 4) {
                                        preparedStatementPreparedWithMainStatement2.bindText(preparedStatement.getText(i28), i29);
                                    } else if (i36 == 5) {
                                        preparedStatementPreparedWithMainStatement2.bindBLOB(preparedStatement.getBLOB(i28), i29);
                                    }
                                }
                            }
                            do {
                                preparedStatementPreparedWithMainStatement2.step();
                            } while (!preparedStatementPreparedWithMainStatement2.isDone());
                            preparedStatementPreparedWithMainStatement2.reset();
                            i27++;
                            preparedStatement.step();
                        }
                        m2.j("MicroMsg.DBUtils", "Merged %d entries from table %s", Integer.valueOf(i27), str);
                        iArr2[0] = i27;
                        return true;
                    }
                });
                int i27 = iArr2[0];
                handle2.close();
                handle.close();
                return i27;
            } finally {
                if (handle2 == null) {
                    throw th;
                }
                try {
                    handle2.close();
                    throw th;
                } catch (Throwable th6) {
                    th.addSuppressed(th6);
                }
            }
        } catch (Throwable th7) {
            if (handle != null) {
                try {
                    handle.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        }
    }

    public static int b(SQLiteDatabase sQLiteDatabase, SQLiteDatabase sQLiteDatabase2, String str, int i16, boolean z16, boolean z17, String[] strArr, String str2, CancellationSignal cancellationSignal) throws Throwable {
        com.tencent.wcdb.support.CancellationSignal cancellationSignal2;
        Throwable th6;
        SQLiteStatement sQLiteStatement;
        List listAsList;
        Cursor cursor = null;
        SQLiteStatement sQLiteStatementCompileStatement = null;
        if (cancellationSignal == null) {
            cancellationSignal2 = null;
        } else {
            com.tencent.wcdb.support.CancellationSignal cancellationSignal3 = new com.tencent.wcdb.support.CancellationSignal();
            cancellationSignal.setOnCancelListener(new a2$$a(cancellationSignal3));
            if (cancellationSignal.isCanceled()) {
                cancellationSignal3.cancel();
            }
            cancellationSignal2 = cancellationSignal3;
        }
        try {
            try {
                String strStringForQuery = DatabaseUtils.stringForQuery(sQLiteDatabase, "SELECT sql FROM sqlite_master WHERE name = ?", new String[]{str});
                if (strStringForQuery == null || strStringForQuery.isEmpty()) {
                    throw new SQLiteDoneException();
                }
                if (z16) {
                    sQLiteDatabase2.execSQL(strStringForQuery.replaceFirst("(?i)^CREATE TABLE (?!IF NOT EXISTS )", "CREATE TABLE IF NOT EXISTS "), null, cancellationSignal2);
                }
                if (!z17) {
                    if (sQLiteDatabase2.inTransaction()) {
                        sQLiteDatabase2.endTransaction();
                    }
                    return 0;
                }
                Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, str2 == null ? "SELECT * FROM " + str : str2, null, str, cancellationSignal2);
                try {
                    String[] columnNames = cursorRawQueryWithFactory.getColumnNames();
                    if (strArr == null || strArr.length == 0) {
                        listAsList = Arrays.asList(columnNames);
                    } else {
                        ArrayList arrayList = new ArrayList(Arrays.asList(columnNames));
                        arrayList.removeAll(Arrays.asList(strArr));
                        listAsList = arrayList;
                    }
                    int[] iArr = new int[columnNames.length];
                    for (int i17 = 0; i17 < listAsList.size(); i17++) {
                        String str3 = (String) listAsList.get(i17);
                        int i18 = 0;
                        while (true) {
                            if (i18 >= columnNames.length) {
                                break;
                            }
                            if (columnNames[i18].equals(str3)) {
                                iArr[i18] = i17 + 1;
                                break;
                            }
                            i18++;
                        }
                    }
                    StringBuilder sb6 = new StringBuilder(1024);
                    sb6.append("INSERT");
                    sb6.append(f427783b[i16]);
                    sb6.append(" INTO ");
                    sb6.append(str);
                    sb6.append(" (");
                    Iterator it = listAsList.iterator();
                    while (it.hasNext()) {
                        sb6.append((String) it.next());
                        sb6.append(',');
                    }
                    sb6.setCharAt(sb6.length() - 1, ')');
                    sb6.append(" VALUES (");
                    for (int i19 = 0; i19 < listAsList.size(); i19++) {
                        sb6.append("?,");
                    }
                    sb6.setCharAt(sb6.length() - 1, ')');
                    sQLiteStatementCompileStatement = sQLiteDatabase2.compileStatement(sb6.toString());
                    sQLiteDatabase2.beginTransaction();
                    int i26 = 0;
                    while (cursorRawQueryWithFactory.moveToNext()) {
                        sQLiteStatementCompileStatement.clearBindings();
                        for (int i27 = 0; i27 < columnNames.length; i27++) {
                            int i28 = iArr[i27];
                            if (i28 > 0) {
                                int type = cursorRawQueryWithFactory.getType(i27);
                                if (type == 0) {
                                    sQLiteStatementCompileStatement.bindNull(i28);
                                } else if (type == 1) {
                                    sQLiteStatementCompileStatement.bindLong(i28, cursorRawQueryWithFactory.getLong(i27));
                                } else if (type == 2) {
                                    sQLiteStatementCompileStatement.bindDouble(i28, cursorRawQueryWithFactory.getDouble(i27));
                                } else if (type == 3) {
                                    sQLiteStatementCompileStatement.bindString(i28, cursorRawQueryWithFactory.getString(i27));
                                } else if (type == 4) {
                                    sQLiteStatementCompileStatement.bindBlob(i28, cursorRawQueryWithFactory.getBlob(i27));
                                }
                            }
                        }
                        sQLiteStatementCompileStatement.executeInsert(cancellationSignal2);
                        i26++;
                    }
                    sQLiteDatabase2.setTransactionSuccessful();
                    m2.j("MicroMsg.DBUtils", "Merged %d entries from table %s", Integer.valueOf(i26), str);
                    if (!cursorRawQueryWithFactory.isClosed()) {
                        cursorRawQueryWithFactory.close();
                    }
                    if (sQLiteDatabase2.inTransaction()) {
                        sQLiteDatabase2.endTransaction();
                    }
                    if (sQLiteStatementCompileStatement != null) {
                        sQLiteStatementCompileStatement.close();
                    }
                    return i26;
                } catch (Throwable th7) {
                    th6 = th7;
                    sQLiteStatement = sQLiteStatementCompileStatement;
                    cursor = cursorRawQueryWithFactory;
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    if (sQLiteDatabase2.inTransaction()) {
                        sQLiteDatabase2.endTransaction();
                    }
                    if (sQLiteStatement == null) {
                        throw th6;
                    }
                    sQLiteStatement.close();
                    throw th6;
                }
            } catch (SQLiteDoneException unused) {
                m2.e("MicroMsg.DBUtils", "There is no table named '%s' to copy.", str);
                if (!sQLiteDatabase2.inTransaction()) {
                    return -1;
                }
                sQLiteDatabase2.endTransaction();
                return -1;
            }
        } catch (Throwable th8) {
            th6 = th8;
            sQLiteStatement = null;
        }
    }

    public static android.database.Cursor c(i0 i0Var, String str, Object[] objArr) {
        String[] strArr = null;
        if (i0Var instanceof z) {
            return new ca5.b(ca5.a.c(((z) i0Var).f427856a.getInnerDB(), str, objArr, null, ca5.a.f21469a));
        }
        if (i0Var instanceof a0) {
            return ((a0) i0Var).r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, str, objArr, "");
        }
        if (objArr != null) {
            strArr = new String[objArr.length];
            for (int i16 = 0; i16 < objArr.length; i16++) {
                strArr[i16] = objArr[i16].toString();
            }
        }
        return i0Var.j(str, strArr);
    }
}
