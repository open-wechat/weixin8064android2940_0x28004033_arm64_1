package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class j0 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final ht4.e0 G;
    public static final kt4.e H;

    /* renamed from: r */
    public static final lt4.i0 f250212r;

    /* renamed from: s */
    public static final lt4.a f250213s;

    /* renamed from: t */
    public static final String[] f250214t;

    /* renamed from: u */
    public static final int f250215u;

    /* renamed from: v */
    public static final int f250216v;

    /* renamed from: w */
    public static final int f250217w;

    /* renamed from: x */
    public static final int f250218x;

    /* renamed from: y */
    public static final int f250219y;

    /* renamed from: z */
    public static final int f250220z;
    public String field_NewMd5;
    public String field_appId;
    public long field_checksum;
    public long field_createTime;
    public int field_debugType;
    public String field_downloadURL;
    public long field_endTime;
    public String field_pkgPath;
    public long field_startTime;
    public int field_version;
    public String field_versionMd5;

    /* renamed from: d */
    public boolean f250221d = true;

    /* renamed from: e */
    public boolean f250222e = true;

    /* renamed from: f */
    public boolean f250223f = true;

    /* renamed from: g */
    public boolean f250224g = true;

    /* renamed from: h */
    public boolean f250225h = true;

    /* renamed from: i */
    public boolean f250226i = true;

    /* renamed from: m */
    public boolean f250227m = true;

    /* renamed from: n */
    public boolean f250228n = true;

    /* renamed from: o */
    public boolean f250229o = true;

    /* renamed from: p */
    public boolean f250230p = true;

    /* renamed from: q */
    public boolean f250231q = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppBrandWxaPkgManifestRecord");
        f250212r = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250213s = new lt4.a("appId", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250214t = new String[]{"CREATE INDEX IF NOT EXISTS AppBrandWxaPkgManifestRecordPkgPathIndex ON AppBrandWxaPkgManifestRecord(pkgPath)"};
        f250215u = 93028124;
        f250216v = 351608024;
        f250217w = -670514810;
        f250218x = -1964995618;
        f250219y = 1536908355;
        f250220z = -517880815;
        A = 1369213417;
        B = -198232019;
        C = -1211149369;
        D = -2129294769;
        E = -1607243192;
        F = 108705909;
        G = initAutoDBInfo(j0.class);
        H = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[11];
        String[] strArr = new String[12];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER");
        e0Var.f264827c[2] = "versionMd5";
        e0Var.f264828d.put("versionMd5", "TEXT");
        e0Var.f264827c[3] = "NewMd5";
        e0Var.f264828d.put("NewMd5", "TEXT");
        e0Var.f264827c[4] = "checksum";
        e0Var.f264828d.put("checksum", "LONG");
        e0Var.f264827c[5] = "pkgPath";
        e0Var.f264828d.put("pkgPath", "TEXT");
        e0Var.f264827c[6] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[7] = "debugType";
        e0Var.f264828d.put("debugType", "INTEGER default '0' ");
        e0Var.f264827c[8] = "downloadURL";
        e0Var.f264828d.put("downloadURL", "TEXT");
        e0Var.f264827c[9] = "startTime";
        e0Var.f264828d.put("startTime", "LONG");
        e0Var.f264827c[10] = "endTime";
        e0Var.f264828d.put("endTime", "LONG");
        e0Var.f264827c[11] = "rowid";
        e0Var.f264829e = " appId TEXT,  version INTEGER,  versionMd5 TEXT,  NewMd5 TEXT,  checksum LONG,  pkgPath TEXT,  createTime LONG,  debugType INTEGER default '0' ,  downloadURL TEXT,  startTime LONG,  endTime LONG";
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
            if (f250215u == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250216v == iHashCode) {
                try {
                    this.field_version = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250217w == iHashCode) {
                try {
                    this.field_versionMd5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250218x == iHashCode) {
                try {
                    this.field_NewMd5 = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250219y == iHashCode) {
                try {
                    this.field_checksum = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250220z == iHashCode) {
                try {
                    this.field_pkgPath = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_debugType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_downloadURL = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_endTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250221d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f250222e) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.f250223f) {
            contentValues.put("versionMd5", this.field_versionMd5);
        }
        if (this.f250224g) {
            contentValues.put("NewMd5", this.field_NewMd5);
        }
        if (this.f250225h) {
            contentValues.put("checksum", Long.valueOf(this.field_checksum));
        }
        if (this.f250226i) {
            contentValues.put("pkgPath", this.field_pkgPath);
        }
        if (this.f250227m) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f250228n) {
            contentValues.put("debugType", Integer.valueOf(this.field_debugType));
        }
        if (this.f250229o) {
            contentValues.put("downloadURL", this.field_downloadURL);
        }
        if (this.f250230p) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.f250231q) {
            contentValues.put("endTime", Long.valueOf(this.field_endTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppBrandWxaPkgManifestRecord ( ");
        ht4.e0 e0Var = G;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250214t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", "createTableSql %s", str2);
            i0Var.i("AppBrandWxaPkgManifestRecord", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppBrandWxaPkgManifestRecord", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", "updateTableSql %s", str3);
            i0Var.i("AppBrandWxaPkgManifestRecord", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppBrandWxaPkgManifestRecord", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return G;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return H;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250212r;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250212r.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250221d = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.f250222e = true;
            }
        }
        if (contentValues.containsKey("versionMd5")) {
            this.field_versionMd5 = contentValues.getAsString("versionMd5");
            if (z16) {
                this.f250223f = true;
            }
        }
        if (contentValues.containsKey("NewMd5")) {
            this.field_NewMd5 = contentValues.getAsString("NewMd5");
            if (z16) {
                this.f250224g = true;
            }
        }
        if (contentValues.containsKey("checksum")) {
            this.field_checksum = contentValues.getAsLong("checksum").longValue();
            if (z16) {
                this.f250225h = true;
            }
        }
        if (contentValues.containsKey("pkgPath")) {
            this.field_pkgPath = contentValues.getAsString("pkgPath");
            if (z16) {
                this.f250226i = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f250227m = true;
            }
        }
        if (contentValues.containsKey("debugType")) {
            this.field_debugType = contentValues.getAsInteger("debugType").intValue();
            if (z16) {
                this.f250228n = true;
            }
        }
        if (contentValues.containsKey("downloadURL")) {
            this.field_downloadURL = contentValues.getAsString("downloadURL");
            if (z16) {
                this.f250229o = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.f250230p = true;
            }
        }
        if (contentValues.containsKey("endTime")) {
            this.field_endTime = contentValues.getAsLong("endTime").longValue();
            if (z16) {
                this.f250231q = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
