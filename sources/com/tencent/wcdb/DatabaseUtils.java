package com.tencent.wcdb;

import android.content.ContentValues;
import android.content.Context;
import android.content.OperationApplicationException;
import android.os.Parcel;
import android.text.TextUtils;
import com.tencent.wcdb.database.SQLiteAbortException;
import com.tencent.wcdb.database.SQLiteCipherSpec;
import com.tencent.wcdb.database.SQLiteConstraintException;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDatabaseCorruptException;
import com.tencent.wcdb.database.SQLiteDiskIOException;
import com.tencent.wcdb.database.SQLiteException;
import com.tencent.wcdb.database.SQLiteFullException;
import com.tencent.wcdb.database.SQLiteProgram;
import com.tencent.wcdb.database.SQLiteStatement;
import com.tencent.wcdb.support.Log;
import com.tencent.wcdb.support.OperationCanceledException;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.text.Collator;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class DatabaseUtils {
    private static final boolean DEBUG = false;
    private static final int EX_HAS_REPLY_HEADER = -128;
    public static final int STATEMENT_ABORT = 6;
    public static final int STATEMENT_ATTACH = 3;
    public static final int STATEMENT_BEGIN = 4;
    public static final int STATEMENT_COMMIT = 5;
    public static final int STATEMENT_DDL = 8;
    public static final int STATEMENT_OTHER = 99;
    public static final int STATEMENT_PRAGMA = 7;
    public static final int STATEMENT_SELECT = 1;
    public static final int STATEMENT_UNPREPARED = 9;
    public static final int STATEMENT_UPDATE = 2;
    private static final String TAG = "WCDB.DatabaseUtils";
    private static final char[] DIGITS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static Collator mColl = null;

    @Deprecated
    public static class InsertHelper {
        public static final int TABLE_INFO_PRAGMA_COLUMNNAME_INDEX = 1;
        public static final int TABLE_INFO_PRAGMA_DEFAULT_INDEX = 4;
        private HashMap<String, Integer> mColumns;
        private final SQLiteDatabase mDb;
        private final String mTableName;
        private String mInsertSQL = null;
        private SQLiteStatement mInsertStatement = null;
        private SQLiteStatement mReplaceStatement = null;
        private SQLiteStatement mPreparedStatement = null;

        public InsertHelper(SQLiteDatabase sQLiteDatabase, String str) {
            this.mDb = sQLiteDatabase;
            this.mTableName = str;
        }

        private void buildSQL() {
            StringBuilder sb6 = new StringBuilder(128);
            sb6.append("INSERT INTO ");
            sb6.append(this.mTableName);
            sb6.append(" (");
            StringBuilder sb7 = new StringBuilder(128);
            sb7.append("VALUES (");
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = this.mDb.rawQuery("PRAGMA table_info(" + this.mTableName + ")", null);
                this.mColumns = new HashMap<>(cursorRawQuery.getCount());
                int i16 = 1;
                while (cursorRawQuery.moveToNext()) {
                    String string = cursorRawQuery.getString(1);
                    String string2 = cursorRawQuery.getString(4);
                    this.mColumns.put(string, Integer.valueOf(i16));
                    sb6.append("'");
                    sb6.append(string);
                    sb6.append("'");
                    if (string2 == null) {
                        sb7.append("?");
                    } else {
                        sb7.append("COALESCE(?, ");
                        sb7.append(string2);
                        sb7.append(")");
                    }
                    sb6.append(i16 == cursorRawQuery.getCount() ? ") " : ", ");
                    sb7.append(i16 == cursorRawQuery.getCount() ? ");" : ", ");
                    i16++;
                }
                cursorRawQuery.close();
                sb6.append((CharSequence) sb7);
                this.mInsertSQL = sb6.toString();
            } catch (Throwable th6) {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th6;
            }
        }

        private SQLiteStatement getStatement(boolean z16) {
            if (!z16) {
                if (this.mInsertStatement == null) {
                    if (this.mInsertSQL == null) {
                        buildSQL();
                    }
                    this.mInsertStatement = this.mDb.compileStatement(this.mInsertSQL);
                }
                return this.mInsertStatement;
            }
            if (this.mReplaceStatement == null) {
                if (this.mInsertSQL == null) {
                    buildSQL();
                }
                this.mReplaceStatement = this.mDb.compileStatement("INSERT OR REPLACE" + this.mInsertSQL.substring(6));
            }
            return this.mReplaceStatement;
        }

        private long insertInternal(ContentValues contentValues, boolean z16) {
            this.mDb.beginTransactionNonExclusive();
            try {
                try {
                    SQLiteStatement statement = getStatement(z16);
                    statement.clearBindings();
                    for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                        DatabaseUtils.bindObjectToProgram(statement, getColumnIndex(entry.getKey()), entry.getValue());
                    }
                    long jExecuteInsert = statement.executeInsert();
                    this.mDb.setTransactionSuccessful();
                    return jExecuteInsert;
                } catch (SQLException e16) {
                    Log.e(DatabaseUtils.TAG, "Error inserting " + contentValues + " into table  " + this.mTableName, e16);
                    this.mDb.endTransaction();
                    return -1L;
                }
            } finally {
                this.mDb.endTransaction();
            }
        }

        public void bind(int i16, double d16) {
            this.mPreparedStatement.bindDouble(i16, d16);
        }

        public void bindNull(int i16) {
            this.mPreparedStatement.bindNull(i16);
        }

        public void close() {
            SQLiteStatement sQLiteStatement = this.mInsertStatement;
            if (sQLiteStatement != null) {
                sQLiteStatement.close();
                this.mInsertStatement = null;
            }
            SQLiteStatement sQLiteStatement2 = this.mReplaceStatement;
            if (sQLiteStatement2 != null) {
                sQLiteStatement2.close();
                this.mReplaceStatement = null;
            }
            this.mInsertSQL = null;
            this.mColumns = null;
        }

        public long execute() {
            SQLiteStatement sQLiteStatement = this.mPreparedStatement;
            if (sQLiteStatement == null) {
                throw new IllegalStateException("you must prepare this inserter before calling execute");
            }
            try {
                try {
                    return sQLiteStatement.executeInsert();
                } catch (SQLException e16) {
                    Log.e(DatabaseUtils.TAG, "Error executing InsertHelper with table " + this.mTableName, e16);
                    this.mPreparedStatement = null;
                    return -1L;
                }
            } finally {
                this.mPreparedStatement = null;
            }
        }

        public int getColumnIndex(String str) {
            getStatement(false);
            Integer num = this.mColumns.get(str);
            if (num != null) {
                return num.intValue();
            }
            throw new IllegalArgumentException("column '" + str + "' is invalid");
        }

        public long insert(ContentValues contentValues) {
            return insertInternal(contentValues, false);
        }

        public void prepareForInsert() {
            SQLiteStatement statement = getStatement(false);
            this.mPreparedStatement = statement;
            statement.clearBindings();
        }

        public void prepareForReplace() {
            SQLiteStatement statement = getStatement(true);
            this.mPreparedStatement = statement;
            statement.clearBindings();
        }

        public long replace(ContentValues contentValues) {
            return insertInternal(contentValues, true);
        }

        public void bind(int i16, float f16) {
            this.mPreparedStatement.bindDouble(i16, f16);
        }

        public void bind(int i16, long j16) {
            this.mPreparedStatement.bindLong(i16, j16);
        }

        public void bind(int i16, int i17) {
            this.mPreparedStatement.bindLong(i16, i17);
        }

        public void bind(int i16, boolean z16) {
            this.mPreparedStatement.bindLong(i16, z16 ? 1L : 0L);
        }

        public void bind(int i16, byte[] bArr) {
            if (bArr == null) {
                this.mPreparedStatement.bindNull(i16);
            } else {
                this.mPreparedStatement.bindBlob(i16, bArr);
            }
        }

        public void bind(int i16, String str) {
            if (str == null) {
                this.mPreparedStatement.bindNull(i16);
            } else {
                this.mPreparedStatement.bindString(i16, str);
            }
        }
    }

    public static void appendEscapedSQLString(StringBuilder sb6, String str) {
        sb6.append('\'');
        if (str.indexOf(39) != -1) {
            int length = str.length();
            for (int i16 = 0; i16 < length; i16++) {
                char cCharAt = str.charAt(i16);
                if (cCharAt == '\'') {
                    sb6.append('\'');
                }
                sb6.append(cCharAt);
            }
        } else {
            sb6.append(str);
        }
        sb6.append('\'');
    }

    public static String[] appendSelectionArgs(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0) {
            return strArr2;
        }
        String[] strArr3 = new String[strArr.length + strArr2.length];
        System.arraycopy(strArr, 0, strArr3, 0, strArr.length);
        System.arraycopy(strArr2, 0, strArr3, strArr.length, strArr2.length);
        return strArr3;
    }

    public static final void appendValueToSql(StringBuilder sb6, Object obj) {
        if (obj == null) {
            sb6.append("NULL");
            return;
        }
        if (!(obj instanceof Boolean)) {
            appendEscapedSQLString(sb6, obj.toString());
        } else if (((Boolean) obj).booleanValue()) {
            sb6.append('1');
        } else {
            sb6.append('0');
        }
    }

    public static void bindObjectToProgram(SQLiteProgram sQLiteProgram, int i16, Object obj) {
        if (obj == null) {
            sQLiteProgram.bindNull(i16);
            return;
        }
        if ((obj instanceof Double) || (obj instanceof Float)) {
            sQLiteProgram.bindDouble(i16, ((Number) obj).doubleValue());
            return;
        }
        if (obj instanceof Number) {
            sQLiteProgram.bindLong(i16, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                sQLiteProgram.bindLong(i16, 1L);
                return;
            } else {
                sQLiteProgram.bindLong(i16, 0L);
                return;
            }
        }
        if (obj instanceof byte[]) {
            sQLiteProgram.bindBlob(i16, (byte[]) obj);
        } else {
            sQLiteProgram.bindString(i16, obj.toString());
        }
    }

    public static String concatenateWhere(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        return "(" + str + ") AND (" + str2 + ")";
    }

    public static void createDbFromSqlStatements(Context context, String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, int i16, String str2) {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = com.tencent.wcdb.support.Context.openOrCreateDatabase(context, str, bArr, sQLiteCipherSpec, 0, null);
        for (String str3 : TextUtils.split(str2, ";\n")) {
            if (!TextUtils.isEmpty(str3)) {
                sQLiteDatabaseOpenOrCreateDatabase.execSQL(str3);
            }
        }
        sQLiteDatabaseOpenOrCreateDatabase.setVersion(i16);
        sQLiteDatabaseOpenOrCreateDatabase.close();
    }

    public static void cursorDoubleToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        int columnIndex = cursor.getColumnIndex(str);
        if (cursor.isNull(columnIndex)) {
            contentValues.put(str2, (Double) null);
        } else {
            contentValues.put(str2, Double.valueOf(cursor.getDouble(columnIndex)));
        }
    }

    public static void cursorDoubleToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return;
        }
        contentValues.put(str, Double.valueOf(cursor.getDouble(columnIndex)));
    }

    public static void cursorDoubleToCursorValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorDoubleToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorFillWindow(Cursor cursor, int i16, CursorWindow cursorWindow) {
        boolean zPutNull;
        if (i16 < 0 || i16 >= cursor.getCount()) {
            return;
        }
        int position = cursor.getPosition();
        int columnCount = cursor.getColumnCount();
        cursorWindow.clear();
        cursorWindow.setStartPosition(i16);
        cursorWindow.setNumColumns(columnCount);
        if (cursor.moveToPosition(i16)) {
            while (cursorWindow.allocRow()) {
                int i17 = 0;
                while (true) {
                    if (i17 >= columnCount) {
                        break;
                    }
                    int type = cursor.getType(i17);
                    if (type == 0) {
                        zPutNull = cursorWindow.putNull(i16, i17);
                    } else if (type == 1) {
                        zPutNull = cursorWindow.putLong(cursor.getLong(i17), i16, i17);
                    } else if (type == 2) {
                        zPutNull = cursorWindow.putDouble(cursor.getDouble(i17), i16, i17);
                    } else if (type != 4) {
                        String string = cursor.getString(i17);
                        zPutNull = string != null ? cursorWindow.putString(string, i16, i17) : cursorWindow.putNull(i16, i17);
                    } else {
                        byte[] blob = cursor.getBlob(i17);
                        zPutNull = blob != null ? cursorWindow.putBlob(blob, i16, i17) : cursorWindow.putNull(i16, i17);
                    }
                    if (!zPutNull) {
                        cursorWindow.freeLastRow();
                        break;
                    }
                    i17++;
                }
                i16++;
                if (!cursor.moveToNext()) {
                    break;
                }
            }
        }
        cursor.moveToPosition(position);
    }

    public static void cursorFloatToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return;
        }
        contentValues.put(str, Float.valueOf(cursor.getFloat(columnIndex)));
    }

    public static void cursorIntToContentValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorIntToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorIntToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return;
        }
        contentValues.put(str, Integer.valueOf(cursor.getInt(columnIndex)));
    }

    public static void cursorLongToContentValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorLongToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorLongToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return;
        }
        contentValues.put(str, Long.valueOf(cursor.getLong(columnIndex)));
    }

    public static int cursorPickFillWindowStartPosition(int i16, int i17) {
        return Math.max(i16 - (i17 / 3), 0);
    }

    public static void cursorRowToContentValues(Cursor cursor, ContentValues contentValues) {
        AbstractWindowedCursor abstractWindowedCursor = cursor instanceof AbstractWindowedCursor ? (AbstractWindowedCursor) cursor : null;
        String[] columnNames = cursor.getColumnNames();
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (abstractWindowedCursor == null || !abstractWindowedCursor.isBlob(i16)) {
                contentValues.put(columnNames[i16], cursor.getString(i16));
            } else {
                contentValues.put(columnNames[i16], cursor.getBlob(i16));
            }
        }
    }

    public static void cursorShortToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return;
        }
        contentValues.put(str, Short.valueOf(cursor.getShort(columnIndex)));
    }

    public static void cursorStringToContentValues(Cursor cursor, String str, ContentValues contentValues) {
        cursorStringToContentValues(cursor, str, contentValues, str);
    }

    public static void cursorStringToContentValuesIfPresent(Cursor cursor, ContentValues contentValues, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex == -1 || cursor.isNull(columnIndex)) {
            return;
        }
        contentValues.put(str, cursor.getString(columnIndex));
    }

    public static void cursorStringToInsertHelper(Cursor cursor, String str, InsertHelper insertHelper, int i16) {
        insertHelper.bind(i16, cursor.getString(cursor.getColumnIndexOrThrow(str)));
    }

    public static void dumpCurrentRow(Cursor cursor) {
        dumpCurrentRow(cursor, System.out);
    }

    public static String dumpCurrentRowToString(Cursor cursor) {
        StringBuilder sb6 = new StringBuilder();
        dumpCurrentRow(cursor, sb6);
        return sb6.toString();
    }

    public static void dumpCursor(Cursor cursor) {
        dumpCursor(cursor, System.out);
    }

    public static String dumpCursorToString(Cursor cursor) {
        StringBuilder sb6 = new StringBuilder();
        dumpCursor(cursor, sb6);
        return sb6.toString();
    }

    private static char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i16 = 0;
        for (byte b16 : bArr) {
            int i17 = i16 + 1;
            char[] cArr2 = DIGITS;
            cArr[i16] = cArr2[(b16 & 240) >>> 4];
            i16 = i17 + 1;
            cArr[i17] = cArr2[b16 & 15];
        }
        return cArr;
    }

    private static int extractSqlCode(String str) {
        int i16 = 0;
        for (int i17 = 0; i17 < 3; i17++) {
            int iCharAt = str.charAt(i17);
            if (iCharAt >= 97 && iCharAt <= 122) {
                iCharAt = (iCharAt - 97) + 65;
            } else if (iCharAt >= 128) {
                return 0;
            }
            i16 |= (iCharAt & 127) << (i17 * 8);
        }
        return i16;
    }

    public static int findRowIdColumnIndex(String[] strArr) {
        int length = strArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            if (strArr[i16].equals("_id")) {
                return i16;
            }
        }
        return -1;
    }

    public static String getCollationKey(String str) {
        byte[] collationKeyInBytes = getCollationKeyInBytes(str);
        try {
            return new String(collationKeyInBytes, 0, getKeyLen(collationKeyInBytes), "ISO8859_1");
        } catch (Exception unused) {
            return "";
        }
    }

    private static byte[] getCollationKeyInBytes(String str) {
        if (mColl == null) {
            Collator collator = Collator.getInstance();
            mColl = collator;
            collator.setStrength(0);
        }
        return mColl.getCollationKey(str).toByteArray();
    }

    public static String getHexCollationKey(String str) {
        byte[] collationKeyInBytes = getCollationKeyInBytes(str);
        return new String(encodeHex(collationKeyInBytes), 0, getKeyLen(collationKeyInBytes) * 2);
    }

    private static int getKeyLen(byte[] bArr) {
        return bArr[bArr.length + (-1)] != 0 ? bArr.length : bArr.length - 1;
    }

    public static int getSqlStatementType(String str) {
        String strTrim = str.trim();
        if (strTrim.length() < 3) {
            return 99;
        }
        switch (extractSqlCode(strTrim)) {
            case 4279873:
            case 5522756:
                break;
            case 4280912:
                break;
            case 4476485:
            case 5066563:
                break;
            case 4477013:
            case 4998468:
            case 5260626:
            case 5459529:
                break;
            case 4543043:
            case 5198404:
            case 5524545:
                break;
            case 4670786:
                break;
            case 4998483:
                break;
            case 5001042:
                break;
            case 5526593:
                break;
        }
        return 99;
    }

    public static int getTypeOfObject(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return 4;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return 2;
        }
        return ((obj instanceof Long) || (obj instanceof Integer) || (obj instanceof Short) || (obj instanceof Byte)) ? 1 : 3;
    }

    public static long longForQuery(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(str);
        try {
            return longForQuery(sQLiteStatementCompileStatement, strArr);
        } finally {
            sQLiteStatementCompileStatement.close();
        }
    }

    public static boolean objectEquals(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static boolean queryIsEmpty(SQLiteDatabase sQLiteDatabase, String str) {
        StringBuilder sb6 = new StringBuilder("select exists(select 1 from ");
        sb6.append(str);
        sb6.append(")");
        return longForQuery(sQLiteDatabase, sb6.toString(), null) == 0;
    }

    public static long queryNumEntries(SQLiteDatabase sQLiteDatabase, String str) {
        return queryNumEntries(sQLiteDatabase, str, null, null);
    }

    private static final int readExceptionCode(Parcel parcel) {
        int i16 = parcel.readInt();
        if (i16 != EX_HAS_REPLY_HEADER) {
            return i16;
        }
        if (parcel.readInt() != 0) {
            return 0;
        }
        Log.e(TAG, "Unexpected zero-sized Parcel reply header.");
        return 0;
    }

    public static final void readExceptionFromParcel(Parcel parcel) {
        int exceptionCode = readExceptionCode(parcel);
        if (exceptionCode == 0) {
            return;
        }
        readExceptionFromParcel(parcel, parcel.readString(), exceptionCode);
    }

    public static void readExceptionWithFileNotFoundExceptionFromParcel(Parcel parcel) throws FileNotFoundException {
        int exceptionCode = readExceptionCode(parcel);
        if (exceptionCode == 0) {
            return;
        }
        String string = parcel.readString();
        if (exceptionCode == 1) {
            throw new FileNotFoundException(string);
        }
        readExceptionFromParcel(parcel, string, exceptionCode);
    }

    public static void readExceptionWithOperationApplicationExceptionFromParcel(Parcel parcel) throws OperationApplicationException {
        int exceptionCode = readExceptionCode(parcel);
        if (exceptionCode == 0) {
            return;
        }
        String string = parcel.readString();
        if (exceptionCode == 10) {
            throw new OperationApplicationException(string);
        }
        readExceptionFromParcel(parcel, string, exceptionCode);
    }

    public static String sqlEscapeString(String str) {
        StringBuilder sb6 = new StringBuilder();
        appendEscapedSQLString(sb6, str);
        return sb6.toString();
    }

    public static String stringForQuery(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(str);
        try {
            return stringForQuery(sQLiteStatementCompileStatement, strArr);
        } finally {
            sQLiteStatementCompileStatement.close();
        }
    }

    public static final void writeExceptionToParcel(Parcel parcel, Exception exc) {
        int i16;
        boolean z16 = false;
        int i17 = 1;
        if (!(exc instanceof FileNotFoundException)) {
            if (exc instanceof IllegalArgumentException) {
                i16 = 2;
            } else if (exc instanceof UnsupportedOperationException) {
                i16 = 3;
            } else if (exc instanceof SQLiteAbortException) {
                i16 = 4;
            } else if (exc instanceof SQLiteConstraintException) {
                i16 = 5;
            } else if (exc instanceof SQLiteDatabaseCorruptException) {
                i16 = 6;
            } else if (exc instanceof SQLiteFullException) {
                i16 = 7;
            } else if (exc instanceof SQLiteDiskIOException) {
                i16 = 8;
            } else if (exc instanceof SQLiteException) {
                i16 = 9;
            } else if (exc instanceof OperationApplicationException) {
                i16 = 10;
            } else {
                if (!(exc instanceof OperationCanceledException)) {
                    parcel.writeException(exc);
                    Log.e(TAG, "Writing exception to parcel", exc);
                    return;
                }
                i17 = 11;
            }
            z16 = true;
            i17 = i16;
        }
        parcel.writeInt(i17);
        parcel.writeString(exc.getMessage());
        if (z16) {
            Log.e(TAG, "Writing exception to parcel", exc);
        }
    }

    public static void cursorIntToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        int columnIndex = cursor.getColumnIndex(str);
        if (cursor.isNull(columnIndex)) {
            contentValues.put(str2, (Integer) null);
        } else {
            contentValues.put(str2, Integer.valueOf(cursor.getInt(columnIndex)));
        }
    }

    public static void cursorLongToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        int columnIndex = cursor.getColumnIndex(str);
        if (cursor.isNull(columnIndex)) {
            contentValues.put(str2, (Long) null);
        } else {
            contentValues.put(str2, Long.valueOf(cursor.getLong(columnIndex)));
        }
    }

    public static void cursorStringToContentValues(Cursor cursor, String str, ContentValues contentValues, String str2) {
        contentValues.put(str2, cursor.getString(cursor.getColumnIndexOrThrow(str)));
    }

    public static void dumpCurrentRow(Cursor cursor, PrintStream printStream) {
        String string;
        String[] columnNames = cursor.getColumnNames();
        printStream.println("" + cursor.getPosition() + " {");
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            try {
                string = cursor.getString(i16);
            } catch (SQLiteException unused) {
                string = "<unprintable>";
            }
            printStream.println("   " + columnNames[i16] + '=' + string);
        }
        printStream.println("}");
    }

    public static void dumpCursor(Cursor cursor, PrintStream printStream) {
        printStream.println(">>>>> Dumping cursor " + cursor);
        if (cursor != null) {
            int position = cursor.getPosition();
            cursor.moveToPosition(-1);
            while (cursor.moveToNext()) {
                dumpCurrentRow(cursor, printStream);
            }
            cursor.moveToPosition(position);
        }
        printStream.println("<<<<<");
    }

    public static long queryNumEntries(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        return queryNumEntries(sQLiteDatabase, str, str2, null);
    }

    public static long queryNumEntries(SQLiteDatabase sQLiteDatabase, String str, String str2, String[] strArr) {
        String str3;
        if (TextUtils.isEmpty(str2)) {
            str3 = "";
        } else {
            str3 = " where " + str2;
        }
        return longForQuery(sQLiteDatabase, "select count(*) from " + str + str3, strArr);
    }

    private static final void readExceptionFromParcel(Parcel parcel, String str, int i16) {
        switch (i16) {
            case 2:
                throw new IllegalArgumentException(str);
            case 3:
                throw new UnsupportedOperationException(str);
            case 4:
                throw new SQLiteAbortException(str);
            case 5:
                throw new SQLiteConstraintException(str);
            case 6:
                throw new SQLiteDatabaseCorruptException(str);
            case 7:
                throw new SQLiteFullException(str);
            case 8:
                throw new SQLiteDiskIOException(str);
            case 9:
                throw new SQLiteException(str);
            case 10:
            default:
                parcel.readException(i16, str);
                return;
            case 11:
                throw new OperationCanceledException(str);
        }
    }

    public static long longForQuery(SQLiteStatement sQLiteStatement, String[] strArr) {
        sQLiteStatement.bindAllArgsAsStrings(strArr);
        return sQLiteStatement.simpleQueryForLong();
    }

    public static String stringForQuery(SQLiteStatement sQLiteStatement, String[] strArr) {
        sQLiteStatement.bindAllArgsAsStrings(strArr);
        return sQLiteStatement.simpleQueryForString();
    }

    public static void createDbFromSqlStatements(Context context, String str, int i16, String str2) {
        createDbFromSqlStatements(context, str, null, null, i16, str2);
    }

    public static void dumpCurrentRow(Cursor cursor, StringBuilder sb6) {
        String string;
        String[] columnNames = cursor.getColumnNames();
        sb6.append("" + cursor.getPosition() + " {\n");
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            try {
                string = cursor.getString(i16);
            } catch (SQLiteException unused) {
                string = "<unprintable>";
            }
            sb6.append("   " + columnNames[i16] + '=' + string + "\n");
        }
        sb6.append("}\n");
    }

    public static void dumpCursor(Cursor cursor, StringBuilder sb6) {
        sb6.append(">>>>> Dumping cursor " + cursor + "\n");
        if (cursor != null) {
            int position = cursor.getPosition();
            cursor.moveToPosition(-1);
            while (cursor.moveToNext()) {
                dumpCurrentRow(cursor, sb6);
            }
            cursor.moveToPosition(position);
        }
        sb6.append("<<<<<\n");
    }
}
