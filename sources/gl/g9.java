package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g9 extends ht4.f0 {

    /* renamed from: i, reason: collision with root package name */
    public static final lt4.i0 f249703i;

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f249704m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f249705n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f249706o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f249707p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f249708q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f249709r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f249710s;

    /* renamed from: t, reason: collision with root package name */
    public static final ht4.e0 f249711t;

    /* renamed from: u, reason: collision with root package name */
    public static final kt4.e f249712u;
    public String field_appId;
    public String field_pkgMd5;
    public String field_pkgPath;
    public int field_type;
    public int field_version;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249713d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249714e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249715f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249716g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249717h = true;

    static {
        lt4.i0 i0Var = new lt4.i0("PredownloadEncryptPkgInfo");
        f249703i = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f249704m = new String[0];
        f249705n = 93028124;
        f249706o = 351608024;
        f249707p = 3575610;
        f249708q = -986540014;
        f249709r = -517880815;
        f249710s = 108705909;
        f249711t = initAutoDBInfo(g9.class);
        f249712u = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[5];
        String[] strArr = new String[6];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "INTEGER");
        e0Var.f264827c[2] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[3] = "pkgMd5";
        e0Var.f264828d.put("pkgMd5", "TEXT");
        e0Var.f264827c[4] = "pkgPath";
        e0Var.f264828d.put("pkgPath", "TEXT");
        e0Var.f264827c[5] = "rowid";
        e0Var.f264829e = " appId TEXT,  version INTEGER,  type INTEGER,  pkgMd5 TEXT,  pkgPath TEXT";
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
            if (f249705n == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249706o == iHashCode) {
                try {
                    this.field_version = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249707p == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249708q == iHashCode) {
                try {
                    this.field_pkgMd5 = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249709r == iHashCode) {
                try {
                    this.field_pkgPath = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249710s == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249713d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249714e) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Integer.valueOf(this.field_version));
        }
        if (this.f249715f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f249716g) {
            contentValues.put("pkgMd5", this.field_pkgMd5);
        }
        if (this.f249717h) {
            contentValues.put("pkgPath", this.field_pkgPath);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS PredownloadEncryptPkgInfo ( ");
        ht4.e0 e0Var = f249711t;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249704m) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", "createTableSql %s", str2);
            i0Var.i("PredownloadEncryptPkgInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "PredownloadEncryptPkgInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", "updateTableSql %s", str3);
            i0Var.i("PredownloadEncryptPkgInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BasePredownloadEncryptPkgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249711t;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249712u;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249703i;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249703i.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249713d = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsInteger(ProviderConstants.API_COLNAME_FEATURE_VERSION).intValue();
            if (z16) {
                this.f249714e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f249715f = true;
            }
        }
        if (contentValues.containsKey("pkgMd5")) {
            this.field_pkgMd5 = contentValues.getAsString("pkgMd5");
            if (z16) {
                this.f249716g = true;
            }
        }
        if (contentValues.containsKey("pkgPath")) {
            this.field_pkgPath = contentValues.getAsString("pkgPath");
            if (z16) {
                this.f249717h = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
