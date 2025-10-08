package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class za extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f254049f;

    /* renamed from: g */
    public static final String[] f254050g;

    /* renamed from: h */
    public static final int f254051h;

    /* renamed from: i */
    public static final int f254052i;

    /* renamed from: m */
    public static final int f254053m;

    /* renamed from: n */
    public static final ht4.e0 f254054n;

    /* renamed from: o */
    public static final kt4.e f254055o;

    /* renamed from: d */
    public boolean f254056d = true;

    /* renamed from: e */
    public boolean f254057e = true;
    public int field_tableHash;
    public String field_tableSQLMD5;

    static {
        lt4.i0 i0Var = new lt4.i0("TablesVersion");
        f254049f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f254050g = new String[0];
        f254051h = -1988896260;
        f254052i = 230099550;
        f254053m = 108705909;
        f254054n = initAutoDBInfo(za.class);
        f254055o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "tableHash";
        e0Var.f264828d.put("tableHash", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "tableHash";
        e0Var.f264827c[1] = "tableSQLMD5";
        e0Var.f264828d.put("tableSQLMD5", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " tableHash INTEGER PRIMARY KEY ,  tableSQLMD5 TEXT";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    @Override // ht4.f0
    public void convertFrom(Cursor cursor) {
        String[] columnNames = cursor.getColumnNames();
        if (columnNames == null) {
            return;
        }
        int length = columnNames.length;
        for (int i16 = 0; i16 < length; i16++) {
            int iHashCode = columnNames[i16].hashCode();
            if (f254051h == iHashCode) {
                try {
                    this.field_tableHash = cursor.getInt(i16);
                    this.f254056d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTablesVersion", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254052i == iHashCode) {
                try {
                    this.field_tableSQLMD5 = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseTablesVersion", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f254053m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f254056d) {
            contentValues.put("tableHash", Integer.valueOf(this.field_tableHash));
        }
        if (this.f254057e) {
            contentValues.put("tableSQLMD5", this.field_tableSQLMD5);
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void createMyTable(ht4.i0 i0Var) {
        if (i0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseTablesVersion", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TablesVersion ( ");
        ht4.e0 e0Var = f254054n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f254050g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTablesVersion", "createTableSql %s", str2);
            i0Var.i("TablesVersion", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "TablesVersion", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTablesVersion", "updateTableSql %s", str3);
            i0Var.i("TablesVersion", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseTablesVersion", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f254054n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f254055o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_tableHash);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f254049f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f254049f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("tableHash")) {
            this.field_tableHash = contentValues.getAsInteger("tableHash").intValue();
            if (z16) {
                this.f254056d = true;
            }
        }
        if (contentValues.containsKey("tableSQLMD5")) {
            this.field_tableSQLMD5 = contentValues.getAsString("tableSQLMD5");
            if (z16) {
                this.f254057e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
