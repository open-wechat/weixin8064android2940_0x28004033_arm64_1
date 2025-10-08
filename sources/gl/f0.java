package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f0 extends ht4.f0 {

    /* renamed from: g */
    public static final lt4.i0 f249285g;

    /* renamed from: h */
    public static final String[] f249286h;

    /* renamed from: i */
    public static final int f249287i;

    /* renamed from: m */
    public static final int f249288m;

    /* renamed from: n */
    public static final int f249289n;

    /* renamed from: o */
    public static final int f249290o;

    /* renamed from: p */
    public static final ht4.e0 f249291p;

    /* renamed from: q */
    public static final kt4.e f249292q;

    /* renamed from: d */
    public boolean f249293d = true;

    /* renamed from: e */
    public boolean f249294e = true;

    /* renamed from: f */
    public boolean f249295f = true;
    public String field_appId;
    public int field_appVersion;
    public int field_isSeparatedPluginsUsed;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandSeparatedPluginsCompatMarkTable");
        f249285g = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249286h = new String[0];
        f249287i = 93028124;
        f249288m = 1484112759;
        f249289n = 806500198;
        f249290o = 108705909;
        f249291p = initAutoDBInfo(f0.class);
        f249292q = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[3];
        String[] strArr = new String[4];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "appVersion";
        e0Var.f264828d.put("appVersion", "INTEGER");
        e0Var.f264827c[2] = "isSeparatedPluginsUsed";
        e0Var.f264828d.put("isSeparatedPluginsUsed", "INTEGER");
        e0Var.f264827c[3] = "rowid";
        e0Var.f264829e = " appId TEXT,  appVersion INTEGER,  isSeparatedPluginsUsed INTEGER";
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
            if (f249287i == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandSeparatedPluginsCompatMarkTable", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249288m == iHashCode) {
                try {
                    this.field_appVersion = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandSeparatedPluginsCompatMarkTable", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249289n == iHashCode) {
                try {
                    this.field_isSeparatedPluginsUsed = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandSeparatedPluginsCompatMarkTable", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249290o == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249293d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249294e) {
            contentValues.put("appVersion", Integer.valueOf(this.field_appVersion));
        }
        if (this.f249295f) {
            contentValues.put("isSeparatedPluginsUsed", Integer.valueOf(this.field_isSeparatedPluginsUsed));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandSeparatedPluginsCompatMarkTable", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandSeparatedPluginsCompatMarkTable ( ");
        ht4.e0 e0Var = f249291p;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249286h) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandSeparatedPluginsCompatMarkTable", "createTableSql %s", str2);
            i0Var.i("AppBrandSeparatedPluginsCompatMarkTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandSeparatedPluginsCompatMarkTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandSeparatedPluginsCompatMarkTable", "updateTableSql %s", str3);
            i0Var.i("AppBrandSeparatedPluginsCompatMarkTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandSeparatedPluginsCompatMarkTable", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249291p;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249292q;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249285g;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249285g.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249293d = true;
            }
        }
        if (contentValues.containsKey("appVersion")) {
            this.field_appVersion = contentValues.getAsInteger("appVersion").intValue();
            if (z16) {
                this.f249294e = true;
            }
        }
        if (contentValues.containsKey("isSeparatedPluginsUsed")) {
            this.field_isSeparatedPluginsUsed = contentValues.getAsInteger("isSeparatedPluginsUsed").intValue();
            if (z16) {
                this.f249295f = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
