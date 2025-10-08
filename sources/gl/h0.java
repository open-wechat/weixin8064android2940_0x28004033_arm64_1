package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class h0 extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f249781h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f249782i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f249783m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249784n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249785o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249786p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249787q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f249788r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f249789s;
    public int field_recordId;
    public long field_updateTime;
    public String field_username;
    public int field_versionType;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249790d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249791e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249792f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249793g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandTaskRecentApp");
        f249781h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249782i = new String[0];
        f249783m = -799234740;
        f249784n = -265713450;
        f249785o = 689108018;
        f249786p = -295931082;
        f249787q = 108705909;
        f249788r = initAutoDBInfo(h0.class);
        f249789s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = "recordId";
        e0Var.f264828d.put("recordId", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "recordId";
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[2] = "versionType";
        e0Var.f264828d.put("versionType", "INTEGER");
        e0Var.f264827c[3] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " recordId INTEGER PRIMARY KEY ,  username TEXT,  versionType INTEGER,  updateTime LONG";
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
            if (f249783m == iHashCode) {
                try {
                    this.field_recordId = cursor.getInt(i16);
                    this.f249790d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandTaskRecentApp", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249784n == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandTaskRecentApp", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249785o == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandTaskRecentApp", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249786p == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandTaskRecentApp", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249787q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249790d) {
            contentValues.put("recordId", Integer.valueOf(this.field_recordId));
        }
        if (this.f249791e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f249792f) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f249793g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandTaskRecentApp", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandTaskRecentApp ( ");
        ht4.e0 e0Var = f249788r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249782i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandTaskRecentApp", "createTableSql %s", str2);
            i0Var.i("AppBrandTaskRecentApp", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandTaskRecentApp", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandTaskRecentApp", "updateTableSql %s", str3);
            i0Var.i("AppBrandTaskRecentApp", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandTaskRecentApp", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249788r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249789s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_recordId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249781h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249781h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("recordId")) {
            this.field_recordId = contentValues.getAsInteger("recordId").intValue();
            if (z16) {
                this.f249790d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249791e = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f249792f = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249793g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
