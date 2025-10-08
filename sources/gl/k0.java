package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class k0 extends ht4.f0 {

    /* renamed from: n, reason: collision with root package name */
    public static final lt4.i0 f250455n;

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f250456o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f250457p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f250458q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f250459r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f250460s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f250461t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250462u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250463v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250464w;

    /* renamed from: x, reason: collision with root package name */
    public static final ht4.e0 f250465x;

    /* renamed from: y, reason: collision with root package name */
    public static final kt4.e f250466y;
    public String field_appId;
    public int field_hitCount;
    public String field_packageKey;
    public int field_packageType;
    public int field_reportId;
    public int field_source;
    public int field_version;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250467d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250468e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250469f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250470g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250471h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250472i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250473m = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandWxaPkgPreDownloadStatistics2");
        f250455n = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250456o = new String[0];
        f250457p = 93028124;
        f250458q = 351608024;
        f250459r = 908960928;
        f250460s = 29312057;
        f250461t = -896505829;
        f250462u = -1346432708;
        f250463v = -427040401;
        f250464w = 108705909;
        f250465x = initAutoDBInfo(k0.class);
        f250466y = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[7];
        String[] strArr = new String[8];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER");
        e0Var.f264827c[2] = "packageType";
        e0Var.f264828d.put("packageType", "INTEGER");
        e0Var.f264827c[3] = "packageKey";
        e0Var.f264828d.put("packageKey", "TEXT");
        e0Var.f264827c[4] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "INTEGER default '0' ");
        e0Var.f264827c[5] = "hitCount";
        e0Var.f264828d.put("hitCount", "INTEGER default '0' ");
        e0Var.f264827c[6] = "reportId";
        e0Var.f264828d.put("reportId", "INTEGER default '0' ");
        e0Var.f264827c[7] = "rowid";
        e0Var.f264829e = " appId TEXT,  version INTEGER,  packageType INTEGER,  packageKey TEXT,  source INTEGER default '0' ,  hitCount INTEGER default '0' ,  reportId INTEGER default '0' ";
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
            if (f250457p == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250458q == iHashCode) {
                try {
                    this.field_version = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250459r == iHashCode) {
                try {
                    this.field_packageType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250460s == iHashCode) {
                try {
                    this.field_packageKey = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250461t == iHashCode) {
                try {
                    this.field_source = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250462u == iHashCode) {
                try {
                    this.field_hitCount = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250463v == iHashCode) {
                try {
                    this.field_reportId = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250464w == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250467d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f250468e) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.f250469f) {
            contentValues.put("packageType", Integer.valueOf(this.field_packageType));
        }
        if (this.f250470g) {
            contentValues.put("packageKey", this.field_packageKey);
        }
        if (this.f250471h) {
            contentValues.put(oa.b.SOURCE, Integer.valueOf(this.field_source));
        }
        if (this.f250472i) {
            contentValues.put("hitCount", Integer.valueOf(this.field_hitCount));
        }
        if (this.f250473m) {
            contentValues.put("reportId", Integer.valueOf(this.field_reportId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandWxaPkgPreDownloadStatistics2 ( ");
        ht4.e0 e0Var = f250465x;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250456o) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", "createTableSql %s", str2);
            i0Var.i("AppBrandWxaPkgPreDownloadStatistics2", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandWxaPkgPreDownloadStatistics2", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", "updateTableSql %s", str3);
            i0Var.i("AppBrandWxaPkgPreDownloadStatistics2", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandWxaPkgPreDownloadStatistics2", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250465x;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250466y;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250455n;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250455n.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250467d = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.f250468e = true;
            }
        }
        if (contentValues.containsKey("packageType")) {
            this.field_packageType = contentValues.getAsInteger("packageType").intValue();
            if (z16) {
                this.f250469f = true;
            }
        }
        if (contentValues.containsKey("packageKey")) {
            this.field_packageKey = contentValues.getAsString("packageKey");
            if (z16) {
                this.f250470g = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsInteger(oa.b.SOURCE).intValue();
            if (z16) {
                this.f250471h = true;
            }
        }
        if (contentValues.containsKey("hitCount")) {
            this.field_hitCount = contentValues.getAsInteger("hitCount").intValue();
            if (z16) {
                this.f250472i = true;
            }
        }
        if (contentValues.containsKey("reportId")) {
            this.field_reportId = contentValues.getAsInteger("reportId").intValue();
            if (z16) {
                this.f250473m = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
