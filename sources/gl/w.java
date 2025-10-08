package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w extends ht4.f0 {

    /* renamed from: i */
    public static final lt4.i0 f253223i;

    /* renamed from: m */
    public static final String[] f253224m;

    /* renamed from: n */
    public static final int f253225n;

    /* renamed from: o */
    public static final int f253226o;

    /* renamed from: p */
    public static final int f253227p;

    /* renamed from: q */
    public static final int f253228q;

    /* renamed from: r */
    public static final int f253229r;

    /* renamed from: s */
    public static final int f253230s;

    /* renamed from: t */
    public static final ht4.e0 f253231t;

    /* renamed from: u */
    public static final kt4.e f253232u;
    public String field_appId;
    public int field_appVersion;
    public boolean field_isDarkMode;
    public String field_screenshotFilePath;
    public int field_versionType;

    /* renamed from: d */
    public boolean f253233d = true;

    /* renamed from: e */
    public boolean f253234e = true;

    /* renamed from: f */
    public boolean f253235f = true;

    /* renamed from: g */
    public boolean f253236g = true;

    /* renamed from: h */
    public boolean f253237h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandFakeNativeSplashScreenshot");
        f253223i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253224m = new String[]{"CREATE INDEX IF NOT EXISTS AppBrandFakeNativeSplashScreenshotAPPIDINDEX ON AppBrandFakeNativeSplashScreenshot(appId)"};
        f253225n = 93028124;
        f253226o = 689108018;
        f253227p = 1484112759;
        f253228q = 947558787;
        f253229r = -484584633;
        f253230s = 108705909;
        f253231t = initAutoDBInfo(w.class);
        f253232u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "versionType";
        e0Var.f264828d.put("versionType", "INTEGER default '0' ");
        e0Var.f264827c[2] = "appVersion";
        e0Var.f264828d.put("appVersion", "INTEGER default '0' ");
        e0Var.f264827c[3] = "isDarkMode";
        e0Var.f264828d.put("isDarkMode", "INTEGER default 'false' ");
        e0Var.f264827c[4] = "screenshotFilePath";
        e0Var.f264828d.put("screenshotFilePath", "TEXT");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " appId TEXT,  versionType INTEGER default '0' ,  appVersion INTEGER default '0' ,  isDarkMode INTEGER default 'false' ,  screenshotFilePath TEXT";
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
            if (f253225n == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253226o == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253227p == iHashCode) {
                try {
                    this.field_appVersion = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253228q == iHashCode) {
                try {
                    this.field_isDarkMode = cursor.getInt(i16) != 0;
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253229r == iHashCode) {
                try {
                    this.field_screenshotFilePath = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253230s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253233d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f253234e) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f253235f) {
            contentValues.put("appVersion", Integer.valueOf(this.field_appVersion));
        }
        if (this.f253236g) {
            if (this.field_isDarkMode) {
                contentValues.put("isDarkMode", (Integer) 1);
            } else {
                contentValues.put("isDarkMode", (Integer) 0);
            }
        }
        if (this.f253237h) {
            contentValues.put("screenshotFilePath", this.field_screenshotFilePath);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandFakeNativeSplashScreenshot ( ");
        ht4.e0 e0Var = f253231t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253224m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", "createTableSql %s", str2);
            i0Var.i("AppBrandFakeNativeSplashScreenshot", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandFakeNativeSplashScreenshot", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", "updateTableSql %s", str3);
            i0Var.i("AppBrandFakeNativeSplashScreenshot", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandFakeNativeSplashScreenshot", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253231t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f253232u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253223i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253223i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f253233d = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f253234e = true;
            }
        }
        if (contentValues.containsKey("appVersion")) {
            this.field_appVersion = contentValues.getAsInteger("appVersion").intValue();
            if (z16) {
                this.f253235f = true;
            }
        }
        if (contentValues.containsKey("isDarkMode")) {
            this.field_isDarkMode = contentValues.getAsInteger("isDarkMode").intValue() != 0;
            if (z16) {
                this.f253236g = true;
            }
        }
        if (contentValues.containsKey("screenshotFilePath")) {
            this.field_screenshotFilePath = contentValues.getAsString("screenshotFilePath");
            if (z16) {
                this.f253237h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
