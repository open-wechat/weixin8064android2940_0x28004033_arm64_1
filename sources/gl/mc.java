package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class mc extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f251072J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final ht4.e0 N;
    public static final kt4.e P;

    /* renamed from: v */
    public static final lt4.i0 f251073v;

    /* renamed from: w */
    public static final String[] f251074w;

    /* renamed from: x */
    public static final int f251075x;

    /* renamed from: y */
    public static final int f251076y;

    /* renamed from: z */
    public static final int f251077z;
    public int field_arch;
    public int field_consumingSnapshotCount;
    public String field_produceSnapshotConfig;
    public String field_produceSnapshotFlag;
    public int field_producingSnapshotCount;
    public int field_recoverCount;
    public String field_snapshotCategory;
    public long field_snapshotLastModified;
    public long field_snapshotLength;
    public String field_snapshotMetaInfo;
    public String field_snapshotPath;
    public String field_v8Version;
    public String field_wxaPkgMd5;
    public String field_wxaPkgPath;
    public int field_wxaPkgVersion;

    /* renamed from: d */
    public boolean f251078d = true;

    /* renamed from: e */
    public boolean f251079e = true;

    /* renamed from: f */
    public boolean f251080f = true;

    /* renamed from: g */
    public boolean f251081g = true;

    /* renamed from: h */
    public boolean f251082h = true;

    /* renamed from: i */
    public boolean f251083i = true;

    /* renamed from: m */
    public boolean f251084m = true;

    /* renamed from: n */
    public boolean f251085n = true;

    /* renamed from: o */
    public boolean f251086o = true;

    /* renamed from: p */
    public boolean f251087p = true;

    /* renamed from: q */
    public boolean f251088q = true;

    /* renamed from: r */
    public boolean f251089r = true;

    /* renamed from: s */
    public boolean f251090s = true;

    /* renamed from: t */
    public boolean f251091t = true;

    /* renamed from: u */
    public boolean f251092u = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WxaPkgV8SnapshotInfoV2");
        f251073v = i0Var;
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
        f251074w = new String[0];
        f251075x = 3002454;
        f251076y = -1360790959;
        f251077z = 925931986;
        A = 2016003884;
        B = -1996836874;
        C = 1701671718;
        D = -266299312;
        E = -224922910;
        F = -931648503;
        G = -1992054941;
        H = -2072012342;
        I = -726230473;
        f251072J = -1148597490;
        K = 217120882;
        L = 1953886731;
        M = 108705909;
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
        e0Var.f264827c[4] = "v8Version";
        e0Var.f264828d.put("v8Version", "TEXT");
        e0Var.f264827c[5] = "produceSnapshotConfig";
        e0Var.f264828d.put("produceSnapshotConfig", "TEXT");
        e0Var.f264827c[6] = "produceSnapshotFlag";
        e0Var.f264828d.put("produceSnapshotFlag", "TEXT");
        e0Var.f264827c[7] = "snapshotCategory";
        e0Var.f264828d.put("snapshotCategory", "TEXT");
        e0Var.f264827c[8] = "snapshotPath";
        e0Var.f264828d.put("snapshotPath", "TEXT");
        e0Var.f264827c[9] = "snapshotLastModified";
        e0Var.f264828d.put("snapshotLastModified", "LONG");
        e0Var.f264827c[10] = "snapshotLength";
        e0Var.f264828d.put("snapshotLength", "LONG");
        e0Var.f264827c[11] = "snapshotMetaInfo";
        e0Var.f264828d.put("snapshotMetaInfo", "TEXT");
        e0Var.f264827c[12] = "producingSnapshotCount";
        e0Var.f264828d.put("producingSnapshotCount", "INTEGER default '0' ");
        e0Var.f264827c[13] = "consumingSnapshotCount";
        e0Var.f264828d.put("consumingSnapshotCount", "INTEGER default '0' ");
        e0Var.f264827c[14] = "recoverCount";
        e0Var.f264828d.put("recoverCount", "INTEGER default '0' ");
        e0Var.f264827c[15] = "rowid";
        e0Var.f264829e = " arch INTEGER,  wxaPkgPath TEXT,  wxaPkgMd5 TEXT,  wxaPkgVersion INTEGER,  v8Version TEXT,  produceSnapshotConfig TEXT,  produceSnapshotFlag TEXT,  snapshotCategory TEXT,  snapshotPath TEXT,  snapshotLastModified LONG,  snapshotLength LONG,  snapshotMetaInfo TEXT,  producingSnapshotCount INTEGER default '0' ,  consumingSnapshotCount INTEGER default '0' ,  recoverCount INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        N = e0Var;
        P = new kt4.e();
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
            if (f251075x == iHashCode) {
                try {
                    this.field_arch = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251076y == iHashCode) {
                try {
                    this.field_wxaPkgPath = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251077z == iHashCode) {
                try {
                    this.field_wxaPkgMd5 = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_wxaPkgVersion = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_v8Version = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_produceSnapshotConfig = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_produceSnapshotFlag = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_snapshotCategory = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_snapshotPath = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_snapshotLastModified = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_snapshotLength = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_snapshotMetaInfo = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251072J == iHashCode) {
                try {
                    this.field_producingSnapshotCount = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_consumingSnapshotCount = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_recoverCount = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", th20, "convertFrom %s", columnNames[i16]);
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
        if (this.f251078d) {
            contentValues.put("arch", Integer.valueOf(this.field_arch));
        }
        if (this.f251079e) {
            contentValues.put("wxaPkgPath", this.field_wxaPkgPath);
        }
        if (this.f251080f) {
            contentValues.put("wxaPkgMd5", this.field_wxaPkgMd5);
        }
        if (this.f251081g) {
            contentValues.put("wxaPkgVersion", Integer.valueOf(this.field_wxaPkgVersion));
        }
        if (this.f251082h) {
            contentValues.put("v8Version", this.field_v8Version);
        }
        if (this.f251083i) {
            contentValues.put("produceSnapshotConfig", this.field_produceSnapshotConfig);
        }
        if (this.f251084m) {
            contentValues.put("produceSnapshotFlag", this.field_produceSnapshotFlag);
        }
        if (this.f251085n) {
            contentValues.put("snapshotCategory", this.field_snapshotCategory);
        }
        if (this.f251086o) {
            contentValues.put("snapshotPath", this.field_snapshotPath);
        }
        if (this.f251087p) {
            contentValues.put("snapshotLastModified", Long.valueOf(this.field_snapshotLastModified));
        }
        if (this.f251088q) {
            contentValues.put("snapshotLength", Long.valueOf(this.field_snapshotLength));
        }
        if (this.f251089r) {
            contentValues.put("snapshotMetaInfo", this.field_snapshotMetaInfo);
        }
        if (this.f251090s) {
            contentValues.put("producingSnapshotCount", Integer.valueOf(this.field_producingSnapshotCount));
        }
        if (this.f251091t) {
            contentValues.put("consumingSnapshotCount", Integer.valueOf(this.field_consumingSnapshotCount));
        }
        if (this.f251092u) {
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WxaPkgV8SnapshotInfoV2 ( ");
        ht4.e0 e0Var = N;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251074w) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", "createTableSql %s", str2);
            i0Var.i("WxaPkgV8SnapshotInfoV2", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WxaPkgV8SnapshotInfoV2", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", "updateTableSql %s", str3);
            i0Var.i("WxaPkgV8SnapshotInfoV2", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWxaPkgV8SnapshotInfoV2", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return f251073v;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251073v.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("arch")) {
            this.field_arch = contentValues.getAsInteger("arch").intValue();
            if (z16) {
                this.f251078d = true;
            }
        }
        if (contentValues.containsKey("wxaPkgPath")) {
            this.field_wxaPkgPath = contentValues.getAsString("wxaPkgPath");
            if (z16) {
                this.f251079e = true;
            }
        }
        if (contentValues.containsKey("wxaPkgMd5")) {
            this.field_wxaPkgMd5 = contentValues.getAsString("wxaPkgMd5");
            if (z16) {
                this.f251080f = true;
            }
        }
        if (contentValues.containsKey("wxaPkgVersion")) {
            this.field_wxaPkgVersion = contentValues.getAsInteger("wxaPkgVersion").intValue();
            if (z16) {
                this.f251081g = true;
            }
        }
        if (contentValues.containsKey("v8Version")) {
            this.field_v8Version = contentValues.getAsString("v8Version");
            if (z16) {
                this.f251082h = true;
            }
        }
        if (contentValues.containsKey("produceSnapshotConfig")) {
            this.field_produceSnapshotConfig = contentValues.getAsString("produceSnapshotConfig");
            if (z16) {
                this.f251083i = true;
            }
        }
        if (contentValues.containsKey("produceSnapshotFlag")) {
            this.field_produceSnapshotFlag = contentValues.getAsString("produceSnapshotFlag");
            if (z16) {
                this.f251084m = true;
            }
        }
        if (contentValues.containsKey("snapshotCategory")) {
            this.field_snapshotCategory = contentValues.getAsString("snapshotCategory");
            if (z16) {
                this.f251085n = true;
            }
        }
        if (contentValues.containsKey("snapshotPath")) {
            this.field_snapshotPath = contentValues.getAsString("snapshotPath");
            if (z16) {
                this.f251086o = true;
            }
        }
        if (contentValues.containsKey("snapshotLastModified")) {
            this.field_snapshotLastModified = contentValues.getAsLong("snapshotLastModified").longValue();
            if (z16) {
                this.f251087p = true;
            }
        }
        if (contentValues.containsKey("snapshotLength")) {
            this.field_snapshotLength = contentValues.getAsLong("snapshotLength").longValue();
            if (z16) {
                this.f251088q = true;
            }
        }
        if (contentValues.containsKey("snapshotMetaInfo")) {
            this.field_snapshotMetaInfo = contentValues.getAsString("snapshotMetaInfo");
            if (z16) {
                this.f251089r = true;
            }
        }
        if (contentValues.containsKey("producingSnapshotCount")) {
            this.field_producingSnapshotCount = contentValues.getAsInteger("producingSnapshotCount").intValue();
            if (z16) {
                this.f251090s = true;
            }
        }
        if (contentValues.containsKey("consumingSnapshotCount")) {
            this.field_consumingSnapshotCount = contentValues.getAsInteger("consumingSnapshotCount").intValue();
            if (z16) {
                this.f251091t = true;
            }
        }
        if (contentValues.containsKey("recoverCount")) {
            this.field_recoverCount = contentValues.getAsInteger("recoverCount").intValue();
            if (z16) {
                this.f251092u = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
