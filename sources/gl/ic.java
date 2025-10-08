package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ic extends ht4.f0 {

    /* renamed from: h, reason: collision with root package name */
    public static final lt4.i0 f250199h;

    /* renamed from: i, reason: collision with root package name */
    public static final String[] f250200i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f250201m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f250202n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f250203o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250204p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f250205q;

    /* renamed from: r, reason: collision with root package name */
    public static final ht4.e0 f250206r;

    /* renamed from: s, reason: collision with root package name */
    public static final kt4.e f250207s;
    public int field_appVersion;
    public int field_launchFallbackDirectlyMinVersion;
    public int field_reportId;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250208d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250209e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250210f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250211g = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaAttrVersionServerNotifyRecord");
        f250199h = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250200i = new String[]{"CREATE INDEX IF NOT EXISTS WxaAttrVersionServerNotifyRecordAppVersionIndex ON WxaAttrVersionServerNotifyRecord(appVersion)"};
        f250201m = -265713450;
        f250202n = 1484112759;
        f250203o = -427040401;
        f250204p = -2129938799;
        f250205q = 108705909;
        f250206r = initAutoDBInfo(ic.class);
        f250207s = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[4];
        String[] strArr = new String[5];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "appVersion";
        e0Var.f264828d.put("appVersion", "INTEGER");
        e0Var.f264827c[2] = "reportId";
        e0Var.f264828d.put("reportId", "INTEGER");
        e0Var.f264827c[3] = "launchFallbackDirectlyMinVersion";
        e0Var.f264828d.put("launchFallbackDirectlyMinVersion", "INTEGER default '-1' ");
        e0Var.f264827c[4] = "rowid";
        e0Var.f264829e = " username TEXT PRIMARY KEY ,  appVersion INTEGER,  reportId INTEGER,  launchFallbackDirectlyMinVersion INTEGER default '-1' ";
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
            if (f250201m == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f250208d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250202n == iHashCode) {
                try {
                    this.field_appVersion = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250203o == iHashCode) {
                try {
                    this.field_reportId = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250204p == iHashCode) {
                try {
                    this.field_launchFallbackDirectlyMinVersion = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250205q == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250208d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f250209e) {
            contentValues.put("appVersion", Integer.valueOf(this.field_appVersion));
        }
        if (this.f250210f) {
            contentValues.put("reportId", Integer.valueOf(this.field_reportId));
        }
        if (this.f250211g) {
            contentValues.put("launchFallbackDirectlyMinVersion", Integer.valueOf(this.field_launchFallbackDirectlyMinVersion));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaAttrVersionServerNotifyRecord ( ");
        ht4.e0 e0Var = f250206r;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250200i) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", "createTableSql %s", str2);
            i0Var.i("WxaAttrVersionServerNotifyRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaAttrVersionServerNotifyRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", "updateTableSql %s", str3);
            i0Var.i("WxaAttrVersionServerNotifyRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAttrVersionServerNotifyRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250206r;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250207s;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250199h;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250199h.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f250208d = true;
            }
        }
        if (contentValues.containsKey("appVersion")) {
            this.field_appVersion = contentValues.getAsInteger("appVersion").intValue();
            if (z16) {
                this.f250209e = true;
            }
        }
        if (contentValues.containsKey("reportId")) {
            this.field_reportId = contentValues.getAsInteger("reportId").intValue();
            if (z16) {
                this.f250210f = true;
            }
        }
        if (contentValues.containsKey("launchFallbackDirectlyMinVersion")) {
            this.field_launchFallbackDirectlyMinVersion = contentValues.getAsInteger("launchFallbackDirectlyMinVersion").intValue();
            if (z16) {
                this.f250211g = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
