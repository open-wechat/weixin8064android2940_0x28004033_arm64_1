package ht4;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public abstract class l0 extends q0 implements g0 {
    private static final String TAG = "MicroMsg.SDK.MAutoStorage";

    /* renamed from: db */
    private final i0 f264830db;
    private final e0 dbInfo;
    public int field_MARK_CURSOR_CHECK_IGNORE = 1;
    private final String table;

    public l0(i0 i0Var, e0 e0Var, String str, String[] strArr) {
        this.f264830db = i0Var;
        this.dbInfo = e0Var;
        e0Var.f264826b = x8.K0(e0Var.f264826b) ? "rowid" : e0Var.f264826b;
        this.table = str;
        if (i0Var == null) {
            return;
        }
        i0Var.i(str, getCreateSQLs(e0Var, str));
        List<String> updateSQLs = getUpdateSQLs(e0Var, getTableName(), i0Var);
        for (int i16 = 0; i16 < updateSQLs.size(); i16++) {
            if (!this.f264830db.i(this.table, updateSQLs.get(i16))) {
                m2.j(TAG, "updateColumnSQLs table failed %s, sql %s", this.table, updateSQLs.get(i16));
            }
        }
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        for (String str2 : strArr) {
            this.f264830db.i(this.table, str2);
        }
    }

    public static String getCreateSQLs(e0 e0Var, String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("CREATE TABLE IF NOT EXISTS " + str + " ( ");
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        return sb6.toString();
    }

    public static List<String> getUpdateSQLs(e0 e0Var, String str, i0 i0Var) {
        ArrayList arrayList = new ArrayList();
        if (i0Var == null || str == null) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(i0Var == null);
            objArr[1] = str;
            m2.e(TAG, "dk getUpdateSQLs db==null :%b  table:%s", objArr);
            return arrayList;
        }
        Cursor cursorA = i0Var.a("PRAGMA table_info( " + str + " )", new String[0], 2);
        if (cursorA == null) {
            return arrayList;
        }
        HashMap map = new HashMap();
        int columnIndex = cursorA.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        int columnIndex2 = cursorA.getColumnIndex("type");
        while (cursorA.moveToNext()) {
            map.put(cursorA.getString(columnIndex), cursorA.getString(columnIndex2));
        }
        cursorA.close();
        for (Map.Entry entry : ((HashMap) e0Var.f264828d).entrySet()) {
            String str2 = (String) entry.getValue();
            String str3 = (String) entry.getKey();
            if (str2 != null && str2.length() > 0) {
                String str4 = (String) map.get(str3);
                if (str4 == null) {
                    arrayList.add("ALTER TABLE " + str + " ADD COLUMN " + str3 + " " + str2 + ";");
                    map.remove(str3);
                } else if (!str2.toLowerCase().startsWith(str4.toLowerCase())) {
                    m2.e(TAG, "conflicting alter table on column: " + str3 + ", " + str4 + "<o-n>" + str2, null);
                    map.remove(str3);
                }
            }
        }
        return arrayList;
    }

    public static StringBuilder q0(ContentValues contentValues, String... strArr) {
        StringBuilder sb6 = new StringBuilder();
        for (String str : strArr) {
            sb6.append(str + " = ? AND ");
            if (contentValues.get(str) == null) {
                return null;
            }
        }
        sb6.append(" 1=1");
        return sb6;
    }

    public static String[] t0(String[] strArr, ContentValues contentValues) {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i16 = 0; i16 < length; i16++) {
            String asString = contentValues.getAsString(strArr[i16]);
            boolean z16 = x8.f182599a;
            if (asString == null) {
                asString = "";
            }
            strArr2[i16] = asString;
        }
        return strArr2;
    }

    public boolean delete(f0 f0Var, boolean z16, String... strArr) {
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (contentValuesConvertTo == null || contentValuesConvertTo.size() <= 0) {
            e0("delete failed, value.size <= 0");
            return false;
        }
        if (strArr != null && strArr.length > 0) {
            StringBuilder sbQ0 = q0(contentValuesConvertTo, strArr);
            if (sbQ0 == null) {
                e0("delete failed, check keys failed");
                return false;
            }
            if (this.f264830db.delete(getTableName(), sbQ0.toString(), t0(strArr, contentValuesConvertTo)) <= 0 || !z16) {
                e0("delete failed");
                return false;
            }
            doNotify(contentValuesConvertTo.getAsString(this.dbInfo.f264826b), 5, f0Var);
            return true;
        }
        getTableName();
        i0 i0Var = this.f264830db;
        String tableName = getTableName();
        String str = this.dbInfo.f264826b + " = ?";
        String[] strArr2 = new String[1];
        String asString = contentValuesConvertTo.getAsString(this.dbInfo.f264826b);
        boolean z17 = x8.f182599a;
        if (asString == null) {
            asString = "";
        }
        strArr2[0] = asString;
        boolean z18 = i0Var.delete(tableName, str, strArr2) > 0;
        if (z18 && z16) {
            doNotify(contentValuesConvertTo.getAsString(this.dbInfo.f264826b), 5, f0Var);
        }
        return z18;
    }

    public boolean deleteNotify(long j16, boolean z16) {
        i0 i0Var = this.f264830db;
        String tableName = getTableName();
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z17 = i0Var.delete(tableName, "rowid = ?", new String[]{sb6.toString()}) > 0;
        if (z17 && z16) {
            doNotify("*", 5, null);
        }
        return z17;
    }

    public final void e0(String str) {
        m2.e(TAG, getTableName() + ":" + str, null);
    }

    public boolean execSQL(String str, String str2) {
        if (str == null || str.length() == 0) {
            e0("null or nill table");
            return false;
        }
        if (str2 != null && str2.length() != 0) {
            return this.f264830db.i(str, str2);
        }
        e0("null or nill sql");
        return false;
    }

    public boolean get(long j16, f0 f0Var) {
        Cursor cursorK = this.f264830db.k(getTableName(), this.dbInfo.f264827c, "rowid = ?", new String[]{"" + j16}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            cursorK.close();
            return false;
        }
        f0Var.convertFrom(cursorK);
        cursorK.close();
        return true;
    }

    public Cursor getAll() {
        return this.f264830db.l(getTableName(), this.dbInfo.f264827c, null, null, null, null, null);
    }

    public int getCount() {
        Cursor cursorRawQuery = rawQuery("select count(*) from " + getTableName(), new String[0]);
        if (cursorRawQuery == null) {
            return 0;
        }
        cursorRawQuery.moveToFirst();
        int i16 = cursorRawQuery.getInt(0);
        cursorRawQuery.close();
        return i16;
    }

    public String getPrimaryKey() {
        return this.dbInfo.f264826b;
    }

    public String getTableName() {
        return this.table;
    }

    public boolean insert(f0 f0Var) {
        return insertNotify(f0Var, true);
    }

    public boolean insertNotify(f0 f0Var, boolean z16) {
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (contentValuesConvertTo == null || contentValuesConvertTo.size() <= 0) {
            e0("insert failed, value.size <= 0");
            return false;
        }
        long jC = this.f264830db.c(getTableName(), this.dbInfo.f264826b, contentValuesConvertTo);
        f0Var.systemRowid = jC;
        if (jC <= 0 && (!(f0Var.getPrimaryKeyValue() instanceof Integer) || f0Var.systemRowid != ((Integer) f0Var.getPrimaryKeyValue()).intValue())) {
            e0("insert failed");
            return false;
        }
        contentValuesConvertTo.put("rowid", Long.valueOf(f0Var.systemRowid));
        if (!z16) {
            return true;
        }
        doNotify(contentValuesConvertTo.getAsString(this.dbInfo.f264826b), 2, f0Var);
        return true;
    }

    public Cursor rawQuery(String str, String... strArr) {
        return this.f264830db.j(str, strArr);
    }

    public boolean replace(f0 f0Var) {
        return replace(f0Var, true);
    }

    public final boolean s0(ContentValues contentValues) {
        i0 i0Var = this.f264830db;
        String tableName = getTableName();
        String[] strArr = this.dbInfo.f264827c;
        String str = this.dbInfo.f264826b + " = ?";
        String[] strArr2 = new String[1];
        String asString = contentValues.getAsString(this.dbInfo.f264826b);
        boolean z16 = x8.f182599a;
        if (asString == null) {
            asString = "";
        }
        strArr2[0] = asString;
        Cursor cursorL = i0Var.l(tableName, strArr, str, strArr2, null, null, null);
        boolean zCheckIOEqual = f0.checkIOEqual(contentValues, cursorL);
        cursorL.close();
        return zCheckIOEqual;
    }

    public int update(String str, ContentValues contentValues, String str2, String[] strArr) {
        return this.f264830db.e(str, contentValues, str2, strArr);
    }

    public boolean updateNotify(f0 f0Var, boolean z16, String... strArr) {
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (contentValuesConvertTo == null || contentValuesConvertTo.size() <= 0) {
            e0("update failed, value.size <= 0");
            return false;
        }
        if (strArr != null && strArr.length > 0) {
            StringBuilder sbQ0 = q0(contentValuesConvertTo, strArr);
            if (sbQ0 == null) {
                e0("update failed, check keys failed");
                return false;
            }
            if (this.f264830db.e(getTableName(), contentValuesConvertTo, sbQ0.toString(), t0(strArr, contentValuesConvertTo)) <= 0) {
                e0("update failed");
                return false;
            }
            if (z16) {
                doNotify(contentValuesConvertTo.getAsString(this.dbInfo.f264826b), 3, f0Var);
            }
            return true;
        }
        getTableName();
        if (s0(contentValuesConvertTo)) {
            getTableName();
            return true;
        }
        i0 i0Var = this.f264830db;
        String tableName = getTableName();
        String str = this.dbInfo.f264826b + " = ?";
        String[] strArr2 = new String[1];
        String asString = contentValuesConvertTo.getAsString(this.dbInfo.f264826b);
        boolean z17 = x8.f182599a;
        if (asString == null) {
            asString = "";
        }
        strArr2[0] = asString;
        boolean z18 = i0Var.e(tableName, contentValuesConvertTo, str, strArr2) > 0;
        if (z18 && z16) {
            doNotify(contentValuesConvertTo.getAsString(this.dbInfo.f264826b), 3, f0Var);
        }
        return z18;
    }

    public boolean replace(f0 f0Var, boolean z16) {
        nh5.a.g("replace primaryKey == null", !x8.K0(this.dbInfo.f264826b));
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (contentValuesConvertTo == null || contentValuesConvertTo.size() != f0Var.getDBInfo().f264825a.length + (contentValuesConvertTo.containsKey("rowid") ? 1 : 0)) {
            e0("replace failed, cv.size() != item.fields().length");
            return false;
        }
        if (s0(contentValuesConvertTo)) {
            getTableName();
            return true;
        }
        long jD = this.f264830db.d(getTableName(), this.dbInfo.f264826b, contentValuesConvertTo);
        f0Var.systemRowid = jD;
        boolean z17 = jD > 0;
        if (z17 && z16) {
            doNotify(this.dbInfo.f264826b, 4, f0Var);
            return true;
        }
        if (!z17) {
            e0("replace failed");
        }
        return z17;
    }

    public boolean update(long j16, f0 f0Var, boolean z16) {
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (contentValuesConvertTo == null || contentValuesConvertTo.size() <= 0) {
            e0("update failed, value.size <= 0");
            return false;
        }
        Cursor cursorL = this.f264830db.l(getTableName(), this.dbInfo.f264827c, "rowid = ?", new String[]{"" + j16}, null, null, null);
        if (f0.checkIOEqual(contentValuesConvertTo, cursorL)) {
            cursorL.close();
            getTableName();
            return true;
        }
        cursorL.close();
        i0 i0Var = this.f264830db;
        String tableName = getTableName();
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(j16);
        boolean z17 = i0Var.e(tableName, contentValuesConvertTo, "rowid = ?", new String[]{sb6.toString()}) > 0;
        if (z17 && z16) {
            doNotify("*", 3, f0Var);
        }
        return z17;
    }

    public boolean get(f0 f0Var, String... strArr) {
        ContentValues contentValuesConvertTo = f0Var.convertTo();
        if (contentValuesConvertTo != null && contentValuesConvertTo.size() > 0) {
            if (strArr != null && strArr.length > 0) {
                StringBuilder sbQ0 = q0(contentValuesConvertTo, strArr);
                if (sbQ0 == null) {
                    e0("get failed, check keys failed");
                    return false;
                }
                Cursor cursorK = this.f264830db.k(getTableName(), this.dbInfo.f264827c, sbQ0.toString(), t0(strArr, contentValuesConvertTo), null, null, null, 2);
                if (cursorK.moveToFirst()) {
                    f0Var.convertFrom(cursorK);
                    cursorK.close();
                    return true;
                }
                cursorK.close();
                getTableName();
                return false;
            }
            i0 i0Var = this.f264830db;
            String tableName = getTableName();
            String[] strArr2 = this.dbInfo.f264827c;
            String str = this.dbInfo.f264826b + " = ?";
            String[] strArr3 = new String[1];
            String asString = contentValuesConvertTo.getAsString(this.dbInfo.f264826b);
            boolean z16 = x8.f182599a;
            if (asString == null) {
                asString = "";
            }
            strArr3[0] = asString;
            Cursor cursorK2 = i0Var.k(tableName, strArr2, str, strArr3, null, null, null, 2);
            if (cursorK2.moveToFirst()) {
                f0Var.convertFrom(cursorK2);
                cursorK2.close();
                return true;
            }
            cursorK2.close();
            return false;
        }
        e0("get failed, value.size <= 0");
        return false;
    }

    public boolean update(long j16, f0 f0Var) {
        return update(j16, f0Var, true);
    }

    public boolean delete(f0 f0Var, String... strArr) {
        return delete(f0Var, true, strArr);
    }

    public boolean update(f0 f0Var, String... strArr) {
        return updateNotify(f0Var, true, strArr);
    }

    public int delete(String str, String str2, String[] strArr) {
        return this.f264830db.delete(str, str2, strArr);
    }

    public boolean delete(long j16) {
        return deleteNotify(j16, true);
    }
}
