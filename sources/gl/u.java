package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u extends ht4.f0 {

    /* renamed from: f, reason: collision with root package name */
    public static final lt4.i0 f252743f;

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f252744g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f252745h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f252746i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f252747m;

    /* renamed from: n, reason: collision with root package name */
    public static final ht4.e0 f252748n;

    /* renamed from: o, reason: collision with root package name */
    public static final kt4.e f252749o;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252750d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252751e = true;
    public String field_key;
    public String field_value;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandCommonKVData");
        f252743f = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252744g = new String[0];
        f252745h = 106079;
        f252746i = 111972721;
        f252747m = 108705909;
        f252748n = initAutoDBInfo(u.class);
        f252749o = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[2];
        String[] strArr = new String[3];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "value";
        e0Var.f264828d.put("value", "TEXT");
        e0Var.f264827c[2] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  value TEXT";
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
            if (f252745h == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f252750d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonKVData", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252746i == iHashCode) {
                try {
                    this.field_value = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonKVData", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252747m == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252750d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f252751e) {
            contentValues.put("value", this.field_value);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandCommonKVData", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandCommonKVData ( ");
        ht4.e0 e0Var = f252748n;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252744g) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandCommonKVData", "createTableSql %s", str2);
            i0Var.i("AppBrandCommonKVData", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandCommonKVData", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandCommonKVData", "updateTableSql %s", str3);
            i0Var.i("AppBrandCommonKVData", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandCommonKVData", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252748n;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252749o;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252743f;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252743f.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f252750d = true;
            }
        }
        if (contentValues.containsKey("value")) {
            this.field_value = contentValues.getAsString("value");
            if (z16) {
                this.f252751e = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
