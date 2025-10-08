package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class nc extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f251361J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final ht4.e0 N;
    public static final kt4.e P;

    /* renamed from: v, reason: collision with root package name */
    public static final lt4.i0 f251362v;

    /* renamed from: w, reason: collision with root package name */
    public static final String[] f251363w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f251364x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f251365y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f251366z;
    public int field_arch;
    public int field_consumingSnapshotCount;
    public boolean field_isNodeSnapshot;
    public int field_producingSnapshotCount;
    public int field_recoverCount;
    public String field_snapshotBaseConfig;
    public String field_snapshotCategory;
    public long field_snapshotLastModified;
    public long field_snapshotLength;
    public String field_snapshotMetaInfo;
    public String field_snapshotNodeConfig;
    public String field_snapshotPath;
    public String field_wxaPkgMd5;
    public String field_wxaPkgPath;
    public int field_wxaPkgVersion;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251367d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251368e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251369f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251370g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251371h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251372i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251373m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251374n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251375o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f251376p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f251377q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f251378r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f251379s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f251380t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f251381u = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaPkgV8SnapshotInfoV3");
        f251362v = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f251363w = new String[0];
        f251364x = 3002454;
        f251365y = -1360790959;
        f251366z = 925931986;
        A = 2016003884;
        B = -224922910;
        C = -931648503;
        D = -1992054941;
        E = -2072012342;
        F = 315335255;
        G = -726230473;
        H = -1331513296;
        I = -1949736760;
        f251361J = -1148597490;
        K = 217120882;
        L = 1953886731;
        M = 108705909;
        N = initAutoDBInfo(nc.class);
        P = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[15];
        String[] strArr = new String[16];
        e0Var.f264827c = strArr;
        strArr[0] = "arch";
        e0Var.f264828d.put("arch", "INTEGER");
        e0Var.f264827c[1] = "wxaPkgPath";
        e0Var.f264828d.put("wxaPkgPath", "TEXT");
        e0Var.f264827c[2] = "wxaPkgMd5";
        e0Var.f264828d.put("wxaPkgMd5", "TEXT");
        e0Var.f264827c[3] = "wxaPkgVersion";
        e0Var.f264828d.put("wxaPkgVersion", "INTEGER");
        e0Var.f264827c[4] = "snapshotCategory";
        e0Var.f264828d.put("snapshotCategory", "TEXT");
        e0Var.f264827c[5] = "snapshotPath";
        e0Var.f264828d.put("snapshotPath", "TEXT");
        e0Var.f264827c[6] = "snapshotLastModified";
        e0Var.f264828d.put("snapshotLastModified", "LONG");
        e0Var.f264827c[7] = "snapshotLength";
        e0Var.f264828d.put("snapshotLength", "LONG");
        e0Var.f264827c[8] = "snapshotBaseConfig";
        e0Var.f264828d.put("snapshotBaseConfig", "TEXT");
        e0Var.f264827c[9] = "snapshotMetaInfo";
        e0Var.f264828d.put("snapshotMetaInfo", "TEXT");
        e0Var.f264827c[10] = "isNodeSnapshot";
        e0Var.f264828d.put("isNodeSnapshot", "INTEGER default 'false' ");
        e0Var.f264827c[11] = "snapshotNodeConfig";
        e0Var.f264828d.put("snapshotNodeConfig", "TEXT");
        e0Var.f264827c[12] = "producingSnapshotCount";
        e0Var.f264828d.put("producingSnapshotCount", "INTEGER default '0' ");
        e0Var.f264827c[13] = "consumingSnapshotCount";
        e0Var.f264828d.put("consumingSnapshotCount", "INTEGER default '0' ");
        e0Var.f264827c[14] = "recoverCount";
        e0Var.f264828d.put("recoverCount", "INTEGER default '0' ");
        e0Var.f264827c[15] = "rowid";
        e0Var.f264829e = " arch INTEGER,  wxaPkgPath TEXT,  wxaPkgMd5 TEXT,  wxaPkgVersion INTEGER,  snapshotCategory TEXT,  snapshotPath TEXT,  snapshotLastModified LONG,  snapshotLength LONG,  snapshotBaseConfig TEXT,  snapshotMetaInfo TEXT,  isNodeSnapshot INTEGER default 'false' ,  snapshotNodeConfig TEXT,  producingSnapshotCount INTEGER default '0' ,  consumingSnapshotCount INTEGER default '0' ,  recoverCount INTEGER default '0' ";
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
            if (f251364x == iHashCode) {
                try {
                    this.field_arch = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251365y == iHashCode) {
                try {
                    this.field_wxaPkgPath = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251366z == iHashCode) {
                try {
                    this.field_wxaPkgMd5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_wxaPkgVersion = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_snapshotCategory = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_snapshotPath = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_snapshotLastModified = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_snapshotLength = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_snapshotBaseConfig = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_snapshotMetaInfo = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_isNodeSnapshot = cursor.getInt(i16) != 0;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_snapshotNodeConfig = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251361J == iHashCode) {
                try {
                    this.field_producingSnapshotCount = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_consumingSnapshotCount = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_recoverCount = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251367d) {
            contentValues.put("arch", Integer.valueOf(this.field_arch));
        }
        if (this.f251368e) {
            contentValues.put("wxaPkgPath", this.field_wxaPkgPath);
        }
        if (this.f251369f) {
            contentValues.put("wxaPkgMd5", this.field_wxaPkgMd5);
        }
        if (this.f251370g) {
            contentValues.put("wxaPkgVersion", Integer.valueOf(this.field_wxaPkgVersion));
        }
        if (this.f251371h) {
            contentValues.put("snapshotCategory", this.field_snapshotCategory);
        }
        if (this.f251372i) {
            contentValues.put("snapshotPath", this.field_snapshotPath);
        }
        if (this.f251373m) {
            contentValues.put("snapshotLastModified", Long.valueOf(this.field_snapshotLastModified));
        }
        if (this.f251374n) {
            contentValues.put("snapshotLength", Long.valueOf(this.field_snapshotLength));
        }
        if (this.f251375o) {
            contentValues.put("snapshotBaseConfig", this.field_snapshotBaseConfig);
        }
        if (this.f251376p) {
            contentValues.put("snapshotMetaInfo", this.field_snapshotMetaInfo);
        }
        if (this.f251377q) {
            if (this.field_isNodeSnapshot) {
                contentValues.put("isNodeSnapshot", (Integer) 1);
            } else {
                contentValues.put("isNodeSnapshot", (Integer) 0);
            }
        }
        if (this.f251378r) {
            contentValues.put("snapshotNodeConfig", this.field_snapshotNodeConfig);
        }
        if (this.f251379s) {
            contentValues.put("producingSnapshotCount", Integer.valueOf(this.field_producingSnapshotCount));
        }
        if (this.f251380t) {
            contentValues.put("consumingSnapshotCount", Integer.valueOf(this.field_consumingSnapshotCount));
        }
        if (this.f251381u) {
            contentValues.put("recoverCount", Integer.valueOf(this.field_recoverCount));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaPkgV8SnapshotInfoV3 ( ");
        ht4.e0 e0Var = N;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251363w) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", "createTableSql %s", str2);
            i0Var.i("WxaPkgV8SnapshotInfoV3", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaPkgV8SnapshotInfoV3", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", "updateTableSql %s", str3);
            i0Var.i("WxaPkgV8SnapshotInfoV3", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV3", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return N;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return P;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251362v;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251362v.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("arch")) {
            this.field_arch = contentValues.getAsInteger("arch").intValue();
            if (z16) {
                this.f251367d = true;
            }
        }
        if (contentValues.containsKey("wxaPkgPath")) {
            this.field_wxaPkgPath = contentValues.getAsString("wxaPkgPath");
            if (z16) {
                this.f251368e = true;
            }
        }
        if (contentValues.containsKey("wxaPkgMd5")) {
            this.field_wxaPkgMd5 = contentValues.getAsString("wxaPkgMd5");
            if (z16) {
                this.f251369f = true;
            }
        }
        if (contentValues.containsKey("wxaPkgVersion")) {
            this.field_wxaPkgVersion = contentValues.getAsInteger("wxaPkgVersion").intValue();
            if (z16) {
                this.f251370g = true;
            }
        }
        if (contentValues.containsKey("snapshotCategory")) {
            this.field_snapshotCategory = contentValues.getAsString("snapshotCategory");
            if (z16) {
                this.f251371h = true;
            }
        }
        if (contentValues.containsKey("snapshotPath")) {
            this.field_snapshotPath = contentValues.getAsString("snapshotPath");
            if (z16) {
                this.f251372i = true;
            }
        }
        if (contentValues.containsKey("snapshotLastModified")) {
            this.field_snapshotLastModified = contentValues.getAsLong("snapshotLastModified").longValue();
            if (z16) {
                this.f251373m = true;
            }
        }
        if (contentValues.containsKey("snapshotLength")) {
            this.field_snapshotLength = contentValues.getAsLong("snapshotLength").longValue();
            if (z16) {
                this.f251374n = true;
            }
        }
        if (contentValues.containsKey("snapshotBaseConfig")) {
            this.field_snapshotBaseConfig = contentValues.getAsString("snapshotBaseConfig");
            if (z16) {
                this.f251375o = true;
            }
        }
        if (contentValues.containsKey("snapshotMetaInfo")) {
            this.field_snapshotMetaInfo = contentValues.getAsString("snapshotMetaInfo");
            if (z16) {
                this.f251376p = true;
            }
        }
        if (contentValues.containsKey("isNodeSnapshot")) {
            this.field_isNodeSnapshot = contentValues.getAsInteger("isNodeSnapshot").intValue() != 0;
            if (z16) {
                this.f251377q = true;
            }
        }
        if (contentValues.containsKey("snapshotNodeConfig")) {
            this.field_snapshotNodeConfig = contentValues.getAsString("snapshotNodeConfig");
            if (z16) {
                this.f251378r = true;
            }
        }
        if (contentValues.containsKey("producingSnapshotCount")) {
            this.field_producingSnapshotCount = contentValues.getAsInteger("producingSnapshotCount").intValue();
            if (z16) {
                this.f251379s = true;
            }
        }
        if (contentValues.containsKey("consumingSnapshotCount")) {
            this.field_consumingSnapshotCount = contentValues.getAsInteger("consumingSnapshotCount").intValue();
            if (z16) {
                this.f251380t = true;
            }
        }
        if (contentValues.containsKey("recoverCount")) {
            this.field_recoverCount = contentValues.getAsInteger("recoverCount").intValue();
            if (z16) {
                this.f251381u = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
