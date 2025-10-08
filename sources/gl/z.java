package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class z extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o */
    public static final lt4.i0 f253882o;

    /* renamed from: p */
    public static final String[] f253883p;

    /* renamed from: q */
    public static final int f253884q;

    /* renamed from: r */
    public static final int f253885r;

    /* renamed from: s */
    public static final int f253886s;

    /* renamed from: t */
    public static final int f253887t;

    /* renamed from: u */
    public static final int f253888u;

    /* renamed from: v */
    public static final int f253889v;

    /* renamed from: w */
    public static final int f253890w;

    /* renamed from: x */
    public static final int f253891x;

    /* renamed from: y */
    public static final int f253892y;

    /* renamed from: z */
    public static final ht4.e0 f253893z;
    public String field_appPath;
    public String field_brandId;
    public int field_recordId;
    public int field_scene;
    public String field_thirdPartyAppUsingDesc;
    public long field_updateTime;
    public boolean field_usedInThirdPartyAppRecently;
    public int field_versionType;

    /* renamed from: d */
    public boolean f253894d = true;

    /* renamed from: e */
    public boolean f253895e = true;

    /* renamed from: f */
    public boolean f253896f = true;

    /* renamed from: g */
    public boolean f253897g = true;

    /* renamed from: h */
    public boolean f253898h = true;

    /* renamed from: i */
    public boolean f253899i = true;

    /* renamed from: m */
    public boolean f253900m = true;

    /* renamed from: n */
    public boolean f253901n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandLauncherLayoutItem");
        f253882o = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253883p = new String[]{"CREATE INDEX IF NOT EXISTS AppBrandLauncherLayoutItemUpdateTimeIndex ON AppBrandLauncherLayoutItem(updateTime)", "CREATE INDEX IF NOT EXISTS AppBrandLauncherLayoutItemSceneIndex ON AppBrandLauncherLayoutItem(scene)"};
        f253884q = -799234740;
        f253885r = 137727746;
        f253886s = 689108018;
        f253887t = -295931082;
        f253888u = 109254796;
        f253889v = 1790162568;
        f253890w = -1987034253;
        f253891x = -794076698;
        f253892y = 108705909;
        f253893z = initAutoDBInfo(z.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "recordId";
        e0Var.f264828d.put("recordId", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "recordId";
        e0Var.f264827c[1] = "brandId";
        e0Var.f264828d.put("brandId", "TEXT");
        e0Var.f264827c[2] = "versionType";
        e0Var.f264828d.put("versionType", "INTEGER");
        e0Var.f264827c[3] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[4] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[5] = "usedInThirdPartyAppRecently";
        e0Var.f264828d.put("usedInThirdPartyAppRecently", "INTEGER default 'false' ");
        e0Var.f264827c[6] = "thirdPartyAppUsingDesc";
        e0Var.f264828d.put("thirdPartyAppUsingDesc", "TEXT");
        e0Var.f264827c[7] = "appPath";
        e0Var.f264828d.put("appPath", "TEXT");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " recordId INTEGER PRIMARY KEY ,  brandId TEXT,  versionType INTEGER,  updateTime LONG,  scene INTEGER,  usedInThirdPartyAppRecently INTEGER default 'false' ,  thirdPartyAppUsingDesc TEXT,  appPath TEXT";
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
            boolean z16 = true;
            if (f253884q == iHashCode) {
                try {
                    this.field_recordId = cursor.getInt(i16);
                    this.f253894d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253885r == iHashCode) {
                try {
                    this.field_brandId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253886s == iHashCode) {
                try {
                    this.field_versionType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253887t == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253888u == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253889v == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_usedInThirdPartyAppRecently = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253890w == iHashCode) {
                try {
                    this.field_thirdPartyAppUsingDesc = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253891x == iHashCode) {
                try {
                    this.field_appPath = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253892y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253894d) {
            contentValues.put("recordId", Integer.valueOf(this.field_recordId));
        }
        if (this.f253895e) {
            contentValues.put("brandId", this.field_brandId);
        }
        if (this.f253896f) {
            contentValues.put("versionType", Integer.valueOf(this.field_versionType));
        }
        if (this.f253897g) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f253898h) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.f253899i) {
            if (this.field_usedInThirdPartyAppRecently) {
                contentValues.put("usedInThirdPartyAppRecently", (Integer) 1);
            } else {
                contentValues.put("usedInThirdPartyAppRecently", (Integer) 0);
            }
        }
        if (this.f253900m) {
            contentValues.put("thirdPartyAppUsingDesc", this.field_thirdPartyAppUsingDesc);
        }
        if (this.f253901n) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandLauncherLayoutItem ( ");
        ht4.e0 e0Var = f253893z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253883p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", "createTableSql %s", str2);
            i0Var.i("AppBrandLauncherLayoutItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandLauncherLayoutItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", "updateTableSql %s", str3);
            i0Var.i("AppBrandLauncherLayoutItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandLauncherLayoutItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253893z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_recordId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253882o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253882o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("recordId")) {
            this.field_recordId = contentValues.getAsInteger("recordId").intValue();
            if (z16) {
                this.f253894d = true;
            }
        }
        if (contentValues.containsKey("brandId")) {
            this.field_brandId = contentValues.getAsString("brandId");
            if (z16) {
                this.f253895e = true;
            }
        }
        if (contentValues.containsKey("versionType")) {
            this.field_versionType = contentValues.getAsInteger("versionType").intValue();
            if (z16) {
                this.f253896f = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f253897g = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f253898h = true;
            }
        }
        if (contentValues.containsKey("usedInThirdPartyAppRecently")) {
            this.field_usedInThirdPartyAppRecently = contentValues.getAsInteger("usedInThirdPartyAppRecently").intValue() != 0;
            if (z16) {
                this.f253899i = true;
            }
        }
        if (contentValues.containsKey("thirdPartyAppUsingDesc")) {
            this.field_thirdPartyAppUsingDesc = contentValues.getAsString("thirdPartyAppUsingDesc");
            if (z16) {
                this.f253900m = true;
            }
        }
        if (contentValues.containsKey("appPath")) {
            this.field_appPath = contentValues.getAsString("appPath");
            if (z16) {
                this.f253901n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
