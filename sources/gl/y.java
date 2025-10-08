package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f253677h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f253678i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f253679m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f253680n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f253681o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f253682p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253683q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f253684r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f253685s;
    public String field_data;
    public String field_dataType;
    public String field_key;
    public int field_size;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253686d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253687e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253688f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253689g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandKVData");
        f253677h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253678i = new String[0];
        f253679m = 106079;
        f253680n = 3076010;
        f253681o = 1789070852;
        f253682p = 3530753;
        f253683q = 108705909;
        f253684r = initAutoDBInfo(y.class);
        f253685s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "data";
        e0Var.f264828d.put("data", "TEXT");
        e0Var.f264827c[2] = "dataType";
        e0Var.f264828d.put("dataType", "TEXT");
        e0Var.f264827c[3] = "size";
        e0Var.f264828d.put("size", "INTEGER");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  data TEXT,  dataType TEXT,  size INTEGER";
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
            if (f253679m == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f253686d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandKVData", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253680n == iHashCode) {
                try {
                    this.field_data = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandKVData", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253681o == iHashCode) {
                try {
                    this.field_dataType = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandKVData", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253682p == iHashCode) {
                try {
                    this.field_size = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandKVData", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253683q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253686d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f253687e) {
            contentValues.put("data", this.field_data);
        }
        if (this.f253688f) {
            contentValues.put("dataType", this.field_dataType);
        }
        if (this.f253689g) {
            contentValues.put("size", Integer.valueOf(this.field_size));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandKVData", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandKVData ( ");
        ht4.e0 e0Var = f253684r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253678i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandKVData", "createTableSql %s", str2);
            i0Var.i("AppBrandKVData", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandKVData", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandKVData", "updateTableSql %s", str3);
            i0Var.i("AppBrandKVData", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandKVData", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253684r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253685s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253677h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253677h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f253686d = true;
            }
        }
        if (contentValues.containsKey("data")) {
            this.field_data = contentValues.getAsString("data");
            if (z16) {
                this.f253687e = true;
            }
        }
        if (contentValues.containsKey("dataType")) {
            this.field_dataType = contentValues.getAsString("dataType");
            if (z16) {
                this.f253688f = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsInteger("size").intValue();
            if (z16) {
                this.f253689g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
