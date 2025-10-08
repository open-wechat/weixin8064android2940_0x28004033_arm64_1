package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class xb extends ht4.f0 {
    public static final kt4.e A;

    /* renamed from: o, reason: collision with root package name */
    public static final lt4.i0 f253657o;

    /* renamed from: p, reason: collision with root package name */
    public static final String[] f253658p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f253659q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f253660r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f253661s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f253662t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f253663u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f253664v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f253665w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f253666x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f253667y;

    /* renamed from: z, reason: collision with root package name */
    public static final ht4.e0 f253668z;
    public int field_downloadNetType;
    public String field_downloadUrl;
    public String field_md5;
    public String field_oldPath;
    public String field_oldVersion;
    public String field_pkgId;
    public int field_pkgSize;
    public String field_version;

    /* renamed from: d, reason: collision with root package name */
    public boolean f253669d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f253670e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f253671f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f253672g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f253673h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f253674i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f253675m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f253676n = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WePkgDiffPackage");
        f253657o = i0Var;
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
        f253658p = new String[0];
        f253659q = 106723335;
        f253660r = 351608024;
        f253661s = -2066080591;
        f253662t = -1379525908;
        f253663u = 107902;
        f253664v = -1211148345;
        f253665w = -517783571;
        f253666x = -2057421617;
        f253667y = 108705909;
        f253668z = initAutoDBInfo(xb.class);
        A = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[8];
        String[] strArr = new String[9];
        e0Var.f264827c = strArr;
        strArr[0] = "pkgId";
        e0Var.f264828d.put("pkgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "pkgId";
        e0Var.f264827c[1] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "TEXT");
        e0Var.f264827c[2] = "oldVersion";
        e0Var.f264828d.put("oldVersion", "TEXT");
        e0Var.f264827c[3] = "oldPath";
        e0Var.f264828d.put("oldPath", "TEXT");
        e0Var.f264827c[4] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[5] = "downloadUrl";
        e0Var.f264828d.put("downloadUrl", "TEXT");
        e0Var.f264827c[6] = "pkgSize";
        e0Var.f264828d.put("pkgSize", "INTEGER");
        e0Var.f264827c[7] = "downloadNetType";
        e0Var.f264828d.put("downloadNetType", "INTEGER");
        e0Var.f264827c[8] = "rowid";
        e0Var.f264829e = " pkgId TEXT PRIMARY KEY ,  version TEXT,  oldVersion TEXT,  oldPath TEXT,  md5 TEXT,  downloadUrl TEXT,  pkgSize INTEGER,  downloadNetType INTEGER";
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
            if (f253659q == iHashCode) {
                try {
                    this.field_pkgId = cursor.getString(i16);
                    this.f253669d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253660r == iHashCode) {
                try {
                    this.field_version = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253661s == iHashCode) {
                try {
                    this.field_oldVersion = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253662t == iHashCode) {
                try {
                    this.field_oldPath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253663u == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253664v == iHashCode) {
                try {
                    this.field_downloadUrl = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253665w == iHashCode) {
                try {
                    this.field_pkgSize = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253666x == iHashCode) {
                try {
                    this.field_downloadNetType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWePkgDiffPackage", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253667y == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253669d) {
            contentValues.put("pkgId", this.field_pkgId);
        }
        if (this.f253670e) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.field_version);
        }
        if (this.f253671f) {
            contentValues.put("oldVersion", this.field_oldVersion);
        }
        if (this.f253672g) {
            contentValues.put("oldPath", this.field_oldPath);
        }
        if (this.f253673h) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f253674i) {
            contentValues.put("downloadUrl", this.field_downloadUrl);
        }
        if (this.f253675m) {
            contentValues.put("pkgSize", Integer.valueOf(this.field_pkgSize));
        }
        if (this.f253676n) {
            contentValues.put("downloadNetType", Integer.valueOf(this.field_downloadNetType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWePkgDiffPackage", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WePkgDiffPackage ( ");
        ht4.e0 e0Var = f253668z;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253658p) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWePkgDiffPackage", "createTableSql %s", str2);
            i0Var.i("WePkgDiffPackage", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WePkgDiffPackage", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWePkgDiffPackage", "updateTableSql %s", str3);
            i0Var.i("WePkgDiffPackage", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWePkgDiffPackage", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f253668z;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_pkgId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253657o;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253657o.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("pkgId")) {
            this.field_pkgId = contentValues.getAsString("pkgId");
            if (z16) {
                this.f253669d = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            if (z16) {
                this.f253670e = true;
            }
        }
        if (contentValues.containsKey("oldVersion")) {
            this.field_oldVersion = contentValues.getAsString("oldVersion");
            if (z16) {
                this.f253671f = true;
            }
        }
        if (contentValues.containsKey("oldPath")) {
            this.field_oldPath = contentValues.getAsString("oldPath");
            if (z16) {
                this.f253672g = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f253673h = true;
            }
        }
        if (contentValues.containsKey("downloadUrl")) {
            this.field_downloadUrl = contentValues.getAsString("downloadUrl");
            if (z16) {
                this.f253674i = true;
            }
        }
        if (contentValues.containsKey("pkgSize")) {
            this.field_pkgSize = contentValues.getAsInteger("pkgSize").intValue();
            if (z16) {
                this.f253675m = true;
            }
        }
        if (contentValues.containsKey("downloadNetType")) {
            this.field_downloadNetType = contentValues.getAsInteger("downloadNetType").intValue();
            if (z16) {
                this.f253676n = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
