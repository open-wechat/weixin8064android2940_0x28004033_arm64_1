package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n6 extends ht4.f0 {

    /* renamed from: f */
    public static final lt4.i0 f251209f;

    /* renamed from: g */
    public static final String[] f251210g;

    /* renamed from: h */
    public static final int f251211h;

    /* renamed from: i */
    public static final int f251212i;

    /* renamed from: m */
    public static final int f251213m;

    /* renamed from: n */
    public static final ht4.e0 f251214n;

    /* renamed from: o */
    public static final kt4.e f251215o;

    /* renamed from: d */
    public boolean f251216d = true;

    /* renamed from: e */
    public boolean f251217e = true;
    public long field_liftTime;
    public int field_logId;

    static {
        lt4.i0 i0Var = new lt4.i0("JsLogBlockList");
        f251209f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251210g = new String[0];
        f251211h = 103148415;
        f251212i = 973469816;
        f251213m = 108705909;
        f251214n = initAutoDBInfo(n6.class);
        f251215o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "logId";
        e0Var.f264828d.put("logId", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "logId";
        e0Var.f264827c[1] = "liftTime";
        e0Var.f264828d.put("liftTime", "LONG");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " logId INTEGER PRIMARY KEY ,  liftTime LONG";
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
            if (f251211h == iHashCode) {
                try {
                    this.field_logId = cursor.getInt(i16);
                    this.f251216d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseJsLogBlockList", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251212i == iHashCode) {
                try {
                    this.field_liftTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseJsLogBlockList", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251213m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251216d) {
            contentValues.put("logId", Integer.valueOf(this.field_logId));
        }
        if (this.f251217e) {
            contentValues.put("liftTime", Long.valueOf(this.field_liftTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseJsLogBlockList", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS JsLogBlockList ( ");
        ht4.e0 e0Var = f251214n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251210g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseJsLogBlockList", "createTableSql %s", str2);
            i0Var.i("JsLogBlockList", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "JsLogBlockList", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseJsLogBlockList", "updateTableSql %s", str3);
            i0Var.i("JsLogBlockList", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseJsLogBlockList", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251214n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251215o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_logId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251209f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251209f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("logId")) {
            this.field_logId = contentValues.getAsInteger("logId").intValue();
            if (z16) {
                this.f251216d = true;
            }
        }
        if (contentValues.containsKey("liftTime")) {
            this.field_liftTime = contentValues.getAsLong("liftTime").longValue();
            if (z16) {
                this.f251217e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
