package com.tencent.wcdb.database;

import android.text.TextUtils;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.DatabaseUtils;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.Log;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class SQLiteQueryBuilder {
    private static final String TAG = "WCDB.SQLiteQueryBuilder";
    private static final Pattern sLimitPattern = Pattern.compile("\\s*\\d+\\s*(,\\s*\\d+\\s*)?");
    private boolean mStrict;
    private Map<String, String> mProjectionMap = null;
    private String mTables = "";
    private StringBuilder mWhereClause = null;
    private boolean mDistinct = false;
    private SQLiteDatabase.CursorFactory mFactory = null;

    private static void appendClause(StringBuilder sb6, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        sb6.append(str);
        sb6.append(str2);
    }

    public static void appendColumns(StringBuilder sb6, String[] strArr) {
        int length = strArr.length;
        for (int i16 = 0; i16 < length; i16++) {
            String str = strArr[i16];
            if (str != null) {
                if (i16 > 0) {
                    sb6.append(", ");
                }
                sb6.append(str);
            }
        }
        sb6.append(' ');
    }

    public static String buildQueryString(boolean z16, String str, String[] strArr, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
            throw new IllegalArgumentException("HAVING clauses are only permitted when using a groupBy clause");
        }
        if (!TextUtils.isEmpty(str6) && !sLimitPattern.matcher(str6).matches()) {
            throw new IllegalArgumentException("invalid LIMIT clauses:" + str6);
        }
        StringBuilder sb6 = new StringBuilder(120);
        sb6.append("SELECT ");
        if (z16) {
            sb6.append("DISTINCT ");
        }
        if (strArr == null || strArr.length == 0) {
            sb6.append("* ");
        } else {
            appendColumns(sb6, strArr);
        }
        sb6.append("FROM ");
        sb6.append(str);
        appendClause(sb6, " WHERE ", str2);
        appendClause(sb6, " GROUP BY ", str3);
        appendClause(sb6, " HAVING ", str4);
        appendClause(sb6, " ORDER BY ", str5);
        appendClause(sb6, " LIMIT ", str6);
        return sb6.toString();
    }

    private String[] computeProjection(String[] strArr) {
        int i16 = 0;
        if (strArr == null || strArr.length <= 0) {
            Map<String, String> map = this.mProjectionMap;
            if (map == null) {
                return null;
            }
            Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
            String[] strArr2 = new String[setEntrySet.size()];
            for (Map.Entry<String, String> entry : setEntrySet) {
                if (!entry.getKey().equals("_count")) {
                    strArr2[i16] = entry.getValue();
                    i16++;
                }
            }
            return strArr2;
        }
        if (this.mProjectionMap == null) {
            return strArr;
        }
        String[] strArr3 = new String[strArr.length];
        int length = strArr.length;
        while (i16 < length) {
            String str = strArr[i16];
            String str2 = this.mProjectionMap.get(str);
            if (str2 != null) {
                strArr3[i16] = str2;
            } else {
                if (this.mStrict || !(str.contains(" AS ") || str.contains(" as "))) {
                    throw new IllegalArgumentException("Invalid column " + strArr[i16]);
                }
                strArr3[i16] = str;
            }
            i16++;
        }
        return strArr3;
    }

    private void validateQuerySql(SQLiteDatabase sQLiteDatabase, String str, CancellationSignal cancellationSignal) {
        sQLiteDatabase.getThreadSession().prepare(str, sQLiteDatabase.getThreadDefaultConnectionFlags(true), cancellationSignal, null);
    }

    public void appendWhere(CharSequence charSequence) {
        if (this.mWhereClause == null) {
            this.mWhereClause = new StringBuilder(charSequence.length() + 16);
        }
        if (this.mWhereClause.length() == 0) {
            this.mWhereClause.append('(');
        }
        this.mWhereClause.append(charSequence);
    }

    public void appendWhereEscapeString(String str) {
        if (this.mWhereClause == null) {
            this.mWhereClause = new StringBuilder(str.length() + 16);
        }
        if (this.mWhereClause.length() == 0) {
            this.mWhereClause.append('(');
        }
        DatabaseUtils.appendEscapedSQLString(this.mWhereClause, str);
    }

    public String buildQuery(String[] strArr, String str, String str2, String str3, String str4, String str5) {
        String[] strArrComputeProjection = computeProjection(strArr);
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = this.mWhereClause;
        boolean z16 = sb7 != null && sb7.length() > 0;
        if (z16) {
            sb6.append(this.mWhereClause.toString());
            sb6.append(')');
        }
        if (str != null && str.length() > 0) {
            if (z16) {
                sb6.append(" AND ");
            }
            sb6.append('(');
            sb6.append(str);
            sb6.append(')');
        }
        return buildQueryString(this.mDistinct, this.mTables, strArrComputeProjection, sb6.toString(), str2, str3, str4, str5);
    }

    public String buildUnionQuery(String[] strArr, String str, String str2) {
        StringBuilder sb6 = new StringBuilder(128);
        int length = strArr.length;
        String str3 = this.mDistinct ? " UNION " : " UNION ALL ";
        for (int i16 = 0; i16 < length; i16++) {
            if (i16 > 0) {
                sb6.append(str3);
            }
            sb6.append(strArr[i16]);
        }
        appendClause(sb6, " ORDER BY ", str);
        appendClause(sb6, " LIMIT ", str2);
        return sb6.toString();
    }

    public String buildUnionSubQuery(String str, String[] strArr, Set<String> set, int i16, String str2, String str3, String str4, String str5) {
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i17 = 0; i17 < length; i17++) {
            String str6 = strArr[i17];
            if (str6.equals(str)) {
                strArr2[i17] = "'" + str2 + "' AS " + str;
            } else if (i17 <= i16 || set.contains(str6)) {
                strArr2[i17] = str6;
            } else {
                strArr2[i17] = "NULL AS ".concat(str6);
            }
        }
        return buildQuery(strArr2, str3, str4, str5, null, null);
    }

    public String getTables() {
        return this.mTables;
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4) {
        return query(sQLiteDatabase, strArr, str, strArr2, str2, str3, str4, null, null);
    }

    public void setCursorFactory(SQLiteDatabase.CursorFactory cursorFactory) {
        this.mFactory = cursorFactory;
    }

    public void setDistinct(boolean z16) {
        this.mDistinct = z16;
    }

    public void setProjectionMap(Map<String, String> map) {
        this.mProjectionMap = map;
    }

    public void setStrict(boolean z16) {
        this.mStrict = z16;
    }

    public void setTables(String str) {
        this.mTables = str;
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        return query(sQLiteDatabase, strArr, str, strArr2, str2, str3, str4, str5, null);
    }

    public Cursor query(SQLiteDatabase sQLiteDatabase, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5, CancellationSignal cancellationSignal) {
        if (this.mTables == null) {
            return null;
        }
        if (this.mStrict && str != null && str.length() > 0) {
            validateQuerySql(sQLiteDatabase, buildQuery(strArr, "(" + str + ")", str2, str3, str4, str5), cancellationSignal);
        }
        String strBuildQuery = buildQuery(strArr, str, str2, str3, str4, str5);
        Log.d(TAG, "Performing query: " + strBuildQuery);
        return sQLiteDatabase.rawQueryWithFactory(this.mFactory, strBuildQuery, strArr2, SQLiteDatabase.findEditTable(this.mTables), cancellationSignal);
    }

    @Deprecated
    public String buildUnionSubQuery(String str, String[] strArr, Set<String> set, int i16, String str2, String str3, String[] strArr2, String str4, String str5) {
        return buildUnionSubQuery(str, strArr, set, i16, str2, str3, str4, str5);
    }

    @Deprecated
    public String buildQuery(String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5) {
        return buildQuery(strArr, str, str2, str3, str4, str5);
    }
}
