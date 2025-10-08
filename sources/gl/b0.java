package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b0 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f248334i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f248335m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f248336n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f248337o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f248338p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f248339q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f248340r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f248341s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f248342t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f248343u;
    public String field_appId;
    public int field_appServiceType;
    public long field_lastLaunchTime;
    public int field_maxFileStorageSize;
    public int field_wechatPluginApp;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248344d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248345e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248346f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248347g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248348h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandMessInfoRecord");
        f248334i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f248335m = new String[0];
        f248336n = 93028124;
        f248337o = 1704796520;
        f248338p = 1015916206;
        f248339q = 558083068;
        f248340r = 755532886;
        f248341s = 108705909;
        f248342t = initAutoDBInfo(b0.class);
        f248343u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "wechatPluginApp";
        e0Var.f264828d.put("wechatPluginApp", "INTEGER default '-1' ");
        e0Var.f264827c[2] = "appServiceType";
        e0Var.f264828d.put("appServiceType", "INTEGER default '-1' ");
        e0Var.f264827c[3] = "maxFileStorageSize";
        e0Var.f264828d.put("maxFileStorageSize", "INTEGER default '-1' ");
        e0Var.f264827c[4] = "lastLaunchTime";
        e0Var.f264828d.put("lastLaunchTime", "LONG");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  wechatPluginApp INTEGER default '-1' ,  appServiceType INTEGER default '-1' ,  maxFileStorageSize INTEGER default '-1' ,  lastLaunchTime LONG";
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
            if (f248336n == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f248344d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandMessInfoRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248337o == iHashCode) {
                try {
                    this.field_wechatPluginApp = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandMessInfoRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248338p == iHashCode) {
                try {
                    this.field_appServiceType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandMessInfoRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248339q == iHashCode) {
                try {
                    this.field_maxFileStorageSize = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandMessInfoRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248340r == iHashCode) {
                try {
                    this.field_lastLaunchTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandMessInfoRecord", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248341s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248344d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f248345e) {
            contentValues.put("wechatPluginApp", Integer.valueOf(this.field_wechatPluginApp));
        }
        if (this.f248346f) {
            contentValues.put("appServiceType", Integer.valueOf(this.field_appServiceType));
        }
        if (this.f248347g) {
            contentValues.put("maxFileStorageSize", Integer.valueOf(this.field_maxFileStorageSize));
        }
        if (this.f248348h) {
            contentValues.put("lastLaunchTime", Long.valueOf(this.field_lastLaunchTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandMessInfoRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandMessInfoRecord ( ");
        ht4.e0 e0Var = f248342t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248335m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandMessInfoRecord", "createTableSql %s", str2);
            i0Var.i("AppBrandMessInfoRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandMessInfoRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandMessInfoRecord", "updateTableSql %s", str3);
            i0Var.i("AppBrandMessInfoRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandMessInfoRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248342t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248343u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248334i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248334i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f248344d = true;
            }
        }
        if (contentValues.containsKey("wechatPluginApp")) {
            this.field_wechatPluginApp = contentValues.getAsInteger("wechatPluginApp").intValue();
            if (z16) {
                this.f248345e = true;
            }
        }
        if (contentValues.containsKey("appServiceType")) {
            this.field_appServiceType = contentValues.getAsInteger("appServiceType").intValue();
            if (z16) {
                this.f248346f = true;
            }
        }
        if (contentValues.containsKey("maxFileStorageSize")) {
            this.field_maxFileStorageSize = contentValues.getAsInteger("maxFileStorageSize").intValue();
            if (z16) {
                this.f248347g = true;
            }
        }
        if (contentValues.containsKey("lastLaunchTime")) {
            this.field_lastLaunchTime = contentValues.getAsLong("lastLaunchTime").longValue();
            if (z16) {
                this.f248348h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
