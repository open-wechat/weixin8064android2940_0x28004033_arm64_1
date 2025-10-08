package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gc extends ht4.f0 {

    /* renamed from: n */
    public static final lt4.i0 f249742n;

    /* renamed from: o */
    public static final String[] f249743o;

    /* renamed from: p */
    public static final int f249744p;

    /* renamed from: q */
    public static final int f249745q;

    /* renamed from: r */
    public static final int f249746r;

    /* renamed from: s */
    public static final int f249747s;

    /* renamed from: t */
    public static final int f249748t;

    /* renamed from: u */
    public static final int f249749u;

    /* renamed from: v */
    public static final int f249750v;

    /* renamed from: w */
    public static final int f249751w;

    /* renamed from: x */
    public static final ht4.e0 f249752x;

    /* renamed from: y */
    public static final kt4.e f249753y;
    public long field_accessTime;
    public String field_appId;
    public String field_appVersionId;
    public String field_cacheFilePath;
    public String field_commLibVersionId;
    public String field_pageURL;
    public long field_updateTime;

    /* renamed from: d */
    public boolean f249754d = true;

    /* renamed from: e */
    public boolean f249755e = true;

    /* renamed from: f */
    public boolean f249756f = true;

    /* renamed from: g */
    public boolean f249757g = true;

    /* renamed from: h */
    public boolean f249758h = true;

    /* renamed from: i */
    public boolean f249759i = true;

    /* renamed from: m */
    public boolean f249760m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaAppWebRenderingCacheAccessStatsTable");
        f249742n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249743o = new String[0];
        f249744p = 93028124;
        f249745q = -318790598;
        f249746r = 303221490;
        f249747s = -803559328;
        f249748t = -295931082;
        f249749u = -1142019503;
        f249750v = 1346576739;
        f249751w = 108705909;
        f249752x = initAutoDBInfo(gc.class);
        f249753y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "commLibVersionId";
        e0Var.f264828d.put("commLibVersionId", "TEXT");
        e0Var.f264827c[2] = "appVersionId";
        e0Var.f264828d.put("appVersionId", "TEXT");
        e0Var.f264827c[3] = "pageURL";
        e0Var.f264828d.put("pageURL", "TEXT");
        e0Var.f264827c[4] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[5] = "accessTime";
        e0Var.f264828d.put("accessTime", "LONG");
        e0Var.f264827c[6] = "cacheFilePath";
        e0Var.f264828d.put("cacheFilePath", "TEXT");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " appId TEXT,  commLibVersionId TEXT,  appVersionId TEXT,  pageURL TEXT,  updateTime LONG,  accessTime LONG,  cacheFilePath TEXT";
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
            if (f249744p == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249745q == iHashCode) {
                try {
                    this.field_commLibVersionId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249746r == iHashCode) {
                try {
                    this.field_appVersionId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249747s == iHashCode) {
                try {
                    this.field_pageURL = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249748t == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249749u == iHashCode) {
                try {
                    this.field_accessTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249750v == iHashCode) {
                try {
                    this.field_cacheFilePath = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249751w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249754d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249755e) {
            contentValues.put("commLibVersionId", this.field_commLibVersionId);
        }
        if (this.f249756f) {
            contentValues.put("appVersionId", this.field_appVersionId);
        }
        if (this.f249757g) {
            contentValues.put("pageURL", this.field_pageURL);
        }
        if (this.f249758h) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f249759i) {
            contentValues.put("accessTime", Long.valueOf(this.field_accessTime));
        }
        if (this.f249760m) {
            contentValues.put("cacheFilePath", this.field_cacheFilePath);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaAppWebRenderingCacheAccessStatsTable ( ");
        ht4.e0 e0Var = f249752x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249743o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", "createTableSql %s", str2);
            i0Var.i("WxaAppWebRenderingCacheAccessStatsTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaAppWebRenderingCacheAccessStatsTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", "updateTableSql %s", str3);
            i0Var.i("WxaAppWebRenderingCacheAccessStatsTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaAppWebRenderingCacheAccessStatsTable", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249752x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249753y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249742n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249742n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249754d = true;
            }
        }
        if (contentValues.containsKey("commLibVersionId")) {
            this.field_commLibVersionId = contentValues.getAsString("commLibVersionId");
            if (z16) {
                this.f249755e = true;
            }
        }
        if (contentValues.containsKey("appVersionId")) {
            this.field_appVersionId = contentValues.getAsString("appVersionId");
            if (z16) {
                this.f249756f = true;
            }
        }
        if (contentValues.containsKey("pageURL")) {
            this.field_pageURL = contentValues.getAsString("pageURL");
            if (z16) {
                this.f249757g = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249758h = true;
            }
        }
        if (contentValues.containsKey("accessTime")) {
            this.field_accessTime = contentValues.getAsLong("accessTime").longValue();
            if (z16) {
                this.f249759i = true;
            }
        }
        if (contentValues.containsKey("cacheFilePath")) {
            this.field_cacheFilePath = contentValues.getAsString("cacheFilePath");
            if (z16) {
                this.f249760m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
