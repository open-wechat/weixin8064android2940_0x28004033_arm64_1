package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class v extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f252994n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f252995o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f252996p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f252997q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252998r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252999s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253000t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253001u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253002v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253003w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f253004x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f253005y;
    public String field_appPath;
    public byte[] field_commonUseInfo;
    public int field_recordId;
    public int field_saveIndex;
    public long field_updateTime;
    public String field_username;
    public int field_versionType;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253006d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253007e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253008f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253009g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253010h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253011i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253012m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandCommonUseApp");
        f252994n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f252995o = new String[0];
        f252996p = -799234740;
        f252997q = -265713450;
        f252998r = 689108018;
        f252999s = -295931082;
        f253000t = 1109787242;
        f253001u = 163634517;
        f253002v = -794076698;
        f253003w = 108705909;
        f253004x = initAutoDBInfo(v.class);
        f253005y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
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
        e0Var.f264827c[4] = "commonUseInfo";
        e0Var.f264828d.put("commonUseInfo", "BLOB");
        e0Var.f264827c[5] = "saveIndex";
        e0Var.f264828d.put("saveIndex", "INTEGER");
        e0Var.f264827c[6] = "appPath";
        e0Var.f264828d.put("appPath", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " recordId INTEGER PRIMARY KEY ,  username TEXT,  versionType INTEGER,  updateTime LONG,  commonUseInfo BLOB,  saveIndex INTEGER,  appPath TEXT";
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
            if (f252996p == iHashCode) {
                try {
                    this.field_recordId = cursor.getInt(i16);
                    this.f253006d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonUseApp", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252997q == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonUseApp", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252998r == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonUseApp", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252999s == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonUseApp", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253000t == iHashCode) {
                try {
                    this.field_commonUseInfo = cursor.getBlob(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonUseApp", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253001u == iHashCode) {
                try {
                    this.field_saveIndex = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonUseApp", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253002v == iHashCode) {
                try {
                    this.field_appPath = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandCommonUseApp", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253003w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253006d) {
            contentValues.put("recordId", Integer.valueOf(this.field_recordId));
        }
        if (this.f253007e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f253008f) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f253009g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f253010h) {
            contentValues.put("commonUseInfo", this.field_commonUseInfo);
        }
        if (this.f253011i) {
            contentValues.put("saveIndex", Integer.valueOf(this.field_saveIndex));
        }
        if (this.f253012m) {
            contentValues.put("appPath", this.field_appPath);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandCommonUseApp", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandCommonUseApp ( ");
        ht4.e0 e0Var = f253004x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252995o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandCommonUseApp", "createTableSql %s", str2);
            i0Var.i("AppBrandCommonUseApp", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandCommonUseApp", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandCommonUseApp", "updateTableSql %s", str3);
            i0Var.i("AppBrandCommonUseApp", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandCommonUseApp", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253004x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253005y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_recordId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252994n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252994n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("recordId")) {
            this.field_recordId = contentValues.getAsInteger("recordId").intValue();
            if (z16) {
                this.f253006d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253007e = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f253008f = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f253009g = true;
            }
        }
        if (contentValues.containsKey("commonUseInfo")) {
            this.field_commonUseInfo = contentValues.getAsByteArray("commonUseInfo");
            if (z16) {
                this.f253010h = true;
            }
        }
        if (contentValues.containsKey("saveIndex")) {
            this.field_saveIndex = contentValues.getAsInteger("saveIndex").intValue();
            if (z16) {
                this.f253011i = true;
            }
        }
        if (contentValues.containsKey("appPath")) {
            this.field_appPath = contentValues.getAsString("appPath");
            if (z16) {
                this.f253012m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
