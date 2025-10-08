package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mapsdk.internal.rv;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class dc extends ht4.f0 {
    public static final lt4.i0 F;
    public static final String[] G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f249015J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final int f249016l1;

    /* renamed from: p0 */
    public static final int f249017p0;

    /* renamed from: p1 */
    public static final int f249018p1;

    /* renamed from: q1 */
    public static final int f249019q1;

    /* renamed from: r1 */
    public static final int f249020r1;

    /* renamed from: s1 */
    public static final int f249021s1;

    /* renamed from: t1 */
    public static final ht4.e0 f249022t1;

    /* renamed from: u1 */
    public static final kt4.e f249023u1;

    /* renamed from: x0 */
    public static final int f249024x0;

    /* renamed from: y0 */
    public static final int f249025y0;
    public long field_accessTime;
    public String field_appId;
    public int field_autoDownloadCount;
    public boolean field_bigPackageReady;
    public String field_charset;
    public long field_checkIntervalTime;
    public long field_clearPkgTime;
    public long field_createTime;
    public boolean field_disable;
    public boolean field_disableWvCache;
    public String field_domain;
    public int field_downloadNetType;
    public int field_downloadTriggerType;
    public String field_downloadUrl;
    public String field_md5;
    public long field_nextCheckTime;
    public int field_packMethod;
    public int field_packageDownloadCount;
    public String field_pkgId;
    public String field_pkgPath;
    public int field_pkgSize;
    public boolean field_preloadFilesAtomic;
    public boolean field_preloadFilesReady;
    public int field_totalDownloadCount;
    public String field_version;

    /* renamed from: d */
    public boolean f249026d = true;

    /* renamed from: e */
    public boolean f249027e = true;

    /* renamed from: f */
    public boolean f249028f = true;

    /* renamed from: g */
    public boolean f249029g = true;

    /* renamed from: h */
    public boolean f249030h = true;

    /* renamed from: i */
    public boolean f249031i = true;

    /* renamed from: m */
    public boolean f249032m = true;

    /* renamed from: n */
    public boolean f249033n = true;

    /* renamed from: o */
    public boolean f249034o = true;

    /* renamed from: p */
    public boolean f249035p = true;

    /* renamed from: q */
    public boolean f249036q = true;

    /* renamed from: r */
    public boolean f249037r = true;

    /* renamed from: s */
    public boolean f249038s = true;

    /* renamed from: t */
    public boolean f249039t = true;

    /* renamed from: u */
    public boolean f249040u = true;

    /* renamed from: v */
    public boolean f249041v = true;

    /* renamed from: w */
    public boolean f249042w = true;

    /* renamed from: x */
    public boolean f249043x = true;

    /* renamed from: y */
    public boolean f249044y = true;

    /* renamed from: z */
    public boolean f249045z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WepkgVersion");
        F = i0Var;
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
        G = new String[0];
        H = 106723335;
        I = 93028124;
        f249015J = 351608024;
        K = -517880815;
        L = -1038089253;
        M = -541568084;
        N = -28987814;
        P = -544642982;
        Q = -1326197564;
        R = 107902;
        S = -1211148345;
        T = -517783571;
        U = -2057421617;
        V = -1861083582;
        W = 1369213417;
        X = -1142019503;
        Y = 739074380;
        Z = -1713716707;
        f249017p0 = 264778837;
        f249024x0 = -854208071;
        f249025y0 = 2123822072;
        f249016l1 = 1671308008;
        f249018p1 = -947425149;
        f249019q1 = -338867519;
        f249020r1 = 1896576874;
        f249021s1 = 108705909;
        f249022t1 = initAutoDBInfo(dc.class);
        f249023u1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[25];
        String[] strArr = new String[26];
        e0Var.f264827c = strArr;
        strArr[0] = "pkgId";
        e0Var.f264828d.put("pkgId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "pkgId";
        e0Var.f264827c[1] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[2] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "TEXT");
        e0Var.f264827c[3] = "pkgPath";
        e0Var.f264828d.put("pkgPath", "TEXT");
        e0Var.f264827c[4] = "disableWvCache";
        e0Var.f264828d.put("disableWvCache", "INTEGER default 'true' ");
        e0Var.f264827c[5] = "clearPkgTime";
        e0Var.f264828d.put("clearPkgTime", "LONG");
        e0Var.f264827c[6] = "checkIntervalTime";
        e0Var.f264828d.put("checkIntervalTime", "LONG");
        e0Var.f264827c[7] = "packMethod";
        e0Var.f264828d.put("packMethod", "INTEGER");
        e0Var.f264827c[8] = "domain";
        e0Var.f264828d.put("domain", "TEXT");
        e0Var.f264827c[9] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[10] = "downloadUrl";
        e0Var.f264828d.put("downloadUrl", "TEXT");
        e0Var.f264827c[11] = "pkgSize";
        e0Var.f264828d.put("pkgSize", "INTEGER");
        e0Var.f264827c[12] = "downloadNetType";
        e0Var.f264828d.put("downloadNetType", "INTEGER");
        e0Var.f264827c[13] = "nextCheckTime";
        e0Var.f264828d.put("nextCheckTime", "LONG");
        e0Var.f264827c[14] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[15] = "accessTime";
        e0Var.f264828d.put("accessTime", "LONG default '0' ");
        e0Var.f264827c[16] = "charset";
        e0Var.f264828d.put("charset", "TEXT default 'UTF-8' ");
        e0Var.f264827c[17] = "bigPackageReady";
        e0Var.f264828d.put("bigPackageReady", "INTEGER default 'false' ");
        e0Var.f264827c[18] = "preloadFilesReady";
        e0Var.f264828d.put("preloadFilesReady", "INTEGER default 'false' ");
        e0Var.f264827c[19] = "preloadFilesAtomic";
        e0Var.f264828d.put("preloadFilesAtomic", "INTEGER default 'false' ");
        e0Var.f264827c[20] = "autoDownloadCount";
        e0Var.f264828d.put("autoDownloadCount", "INTEGER default '0' ");
        e0Var.f264827c[21] = "disable";
        e0Var.f264828d.put("disable", "INTEGER default 'false' ");
        e0Var.f264827c[22] = "totalDownloadCount";
        e0Var.f264828d.put("totalDownloadCount", "INTEGER default '0' ");
        e0Var.f264827c[23] = "packageDownloadCount";
        e0Var.f264828d.put("packageDownloadCount", "INTEGER default '0' ");
        e0Var.f264827c[24] = "downloadTriggerType";
        e0Var.f264828d.put("downloadTriggerType", "INTEGER default '-1' ");
        e0Var.f264827c[25] = "rowid";
        e0Var.f264829e = " pkgId TEXT PRIMARY KEY ,  appId TEXT,  version TEXT,  pkgPath TEXT,  disableWvCache INTEGER default 'true' ,  clearPkgTime LONG,  checkIntervalTime LONG,  packMethod INTEGER,  domain TEXT,  md5 TEXT,  downloadUrl TEXT,  pkgSize INTEGER,  downloadNetType INTEGER,  nextCheckTime LONG,  createTime LONG,  accessTime LONG default '0' ,  charset TEXT default 'UTF-8' ,  bigPackageReady INTEGER default 'false' ,  preloadFilesReady INTEGER default 'false' ,  preloadFilesAtomic INTEGER default 'false' ,  autoDownloadCount INTEGER default '0' ,  disable INTEGER default 'false' ,  totalDownloadCount INTEGER default '0' ,  packageDownloadCount INTEGER default '0' ,  downloadTriggerType INTEGER default '-1' ";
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
            if (H == iHashCode) {
                try {
                    this.field_pkgId = cursor.getString(i16);
                    this.f249026d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249015J == iHashCode) {
                try {
                    this.field_version = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_pkgPath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_disableWvCache = z16;
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_clearPkgTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_checkIntervalTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_packMethod = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_domain = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_downloadUrl = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_pkgSize = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_downloadNetType = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_nextCheckTime = cursor.getLong(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_accessTime = cursor.getLong(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_charset = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_bigPackageReady = z16;
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249017p0 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_preloadFilesReady = z16;
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249024x0 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_preloadFilesAtomic = z16;
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249025y0 == iHashCode) {
                try {
                    this.field_autoDownloadCount = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249016l1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_disable = z16;
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249018p1 == iHashCode) {
                try {
                    this.field_totalDownloadCount = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249019q1 == iHashCode) {
                try {
                    this.field_packageDownloadCount = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249020r1 == iHashCode) {
                try {
                    this.field_downloadTriggerType = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgVersion", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249021s1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249026d) {
            contentValues.put("pkgId", this.field_pkgId);
        }
        if (this.f249027e) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f249028f) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.field_version);
        }
        if (this.f249029g) {
            contentValues.put("pkgPath", this.field_pkgPath);
        }
        if (this.f249030h) {
            if (this.field_disableWvCache) {
                contentValues.put("disableWvCache", (Integer) 1);
            } else {
                contentValues.put("disableWvCache", (Integer) 0);
            }
        }
        if (this.f249031i) {
            contentValues.put("clearPkgTime", Long.valueOf(this.field_clearPkgTime));
        }
        if (this.f249032m) {
            contentValues.put("checkIntervalTime", Long.valueOf(this.field_checkIntervalTime));
        }
        if (this.f249033n) {
            contentValues.put("packMethod", Integer.valueOf(this.field_packMethod));
        }
        if (this.f249034o) {
            contentValues.put("domain", this.field_domain);
        }
        if (this.f249035p) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f249036q) {
            contentValues.put("downloadUrl", this.field_downloadUrl);
        }
        if (this.f249037r) {
            contentValues.put("pkgSize", Integer.valueOf(this.field_pkgSize));
        }
        if (this.f249038s) {
            contentValues.put("downloadNetType", Integer.valueOf(this.field_downloadNetType));
        }
        if (this.f249039t) {
            contentValues.put("nextCheckTime", Long.valueOf(this.field_nextCheckTime));
        }
        if (this.f249040u) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f249041v) {
            contentValues.put("accessTime", Long.valueOf(this.field_accessTime));
        }
        if (this.field_charset == null) {
            this.field_charset = rv.f32703b;
        }
        if (this.f249042w) {
            contentValues.put("charset", this.field_charset);
        }
        if (this.f249043x) {
            if (this.field_bigPackageReady) {
                contentValues.put("bigPackageReady", (Integer) 1);
            } else {
                contentValues.put("bigPackageReady", (Integer) 0);
            }
        }
        if (this.f249044y) {
            if (this.field_preloadFilesReady) {
                contentValues.put("preloadFilesReady", (Integer) 1);
            } else {
                contentValues.put("preloadFilesReady", (Integer) 0);
            }
        }
        if (this.f249045z) {
            if (this.field_preloadFilesAtomic) {
                contentValues.put("preloadFilesAtomic", (Integer) 1);
            } else {
                contentValues.put("preloadFilesAtomic", (Integer) 0);
            }
        }
        if (this.A) {
            contentValues.put("autoDownloadCount", Integer.valueOf(this.field_autoDownloadCount));
        }
        if (this.B) {
            if (this.field_disable) {
                contentValues.put("disable", (Integer) 1);
            } else {
                contentValues.put("disable", (Integer) 0);
            }
        }
        if (this.C) {
            contentValues.put("totalDownloadCount", Integer.valueOf(this.field_totalDownloadCount));
        }
        if (this.D) {
            contentValues.put("packageDownloadCount", Integer.valueOf(this.field_packageDownloadCount));
        }
        if (this.E) {
            contentValues.put("downloadTriggerType", Integer.valueOf(this.field_downloadTriggerType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWepkgVersion", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WepkgVersion ( ");
        ht4.e0 e0Var = f249022t1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : G) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWepkgVersion", "createTableSql %s", str2);
            i0Var.i("WepkgVersion", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WepkgVersion", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWepkgVersion", "updateTableSql %s", str3);
            i0Var.i("WepkgVersion", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWepkgVersion", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249022t1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249023u1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_pkgId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return F;
    }

    @Override // ht4.f0
    public String getTableName() {
        return F.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("pkgId")) {
            this.field_pkgId = contentValues.getAsString("pkgId");
            if (z16) {
                this.f249026d = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249027e = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            if (z16) {
                this.f249028f = true;
            }
        }
        if (contentValues.containsKey("pkgPath")) {
            this.field_pkgPath = contentValues.getAsString("pkgPath");
            if (z16) {
                this.f249029g = true;
            }
        }
        if (contentValues.containsKey("disableWvCache")) {
            this.field_disableWvCache = contentValues.getAsInteger("disableWvCache").intValue() != 0;
            if (z16) {
                this.f249030h = true;
            }
        }
        if (contentValues.containsKey("clearPkgTime")) {
            this.field_clearPkgTime = contentValues.getAsLong("clearPkgTime").longValue();
            if (z16) {
                this.f249031i = true;
            }
        }
        if (contentValues.containsKey("checkIntervalTime")) {
            this.field_checkIntervalTime = contentValues.getAsLong("checkIntervalTime").longValue();
            if (z16) {
                this.f249032m = true;
            }
        }
        if (contentValues.containsKey("packMethod")) {
            this.field_packMethod = contentValues.getAsInteger("packMethod").intValue();
            if (z16) {
                this.f249033n = true;
            }
        }
        if (contentValues.containsKey("domain")) {
            this.field_domain = contentValues.getAsString("domain");
            if (z16) {
                this.f249034o = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f249035p = true;
            }
        }
        if (contentValues.containsKey("downloadUrl")) {
            this.field_downloadUrl = contentValues.getAsString("downloadUrl");
            if (z16) {
                this.f249036q = true;
            }
        }
        if (contentValues.containsKey("pkgSize")) {
            this.field_pkgSize = contentValues.getAsInteger("pkgSize").intValue();
            if (z16) {
                this.f249037r = true;
            }
        }
        if (contentValues.containsKey("downloadNetType")) {
            this.field_downloadNetType = contentValues.getAsInteger("downloadNetType").intValue();
            if (z16) {
                this.f249038s = true;
            }
        }
        if (contentValues.containsKey("nextCheckTime")) {
            this.field_nextCheckTime = contentValues.getAsLong("nextCheckTime").longValue();
            if (z16) {
                this.f249039t = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f249040u = true;
            }
        }
        if (contentValues.containsKey("accessTime")) {
            this.field_accessTime = contentValues.getAsLong("accessTime").longValue();
            if (z16) {
                this.f249041v = true;
            }
        }
        if (contentValues.containsKey("charset")) {
            this.field_charset = contentValues.getAsString("charset");
            if (z16) {
                this.f249042w = true;
            }
        }
        if (contentValues.containsKey("bigPackageReady")) {
            this.field_bigPackageReady = contentValues.getAsInteger("bigPackageReady").intValue() != 0;
            if (z16) {
                this.f249043x = true;
            }
        }
        if (contentValues.containsKey("preloadFilesReady")) {
            this.field_preloadFilesReady = contentValues.getAsInteger("preloadFilesReady").intValue() != 0;
            if (z16) {
                this.f249044y = true;
            }
        }
        if (contentValues.containsKey("preloadFilesAtomic")) {
            this.field_preloadFilesAtomic = contentValues.getAsInteger("preloadFilesAtomic").intValue() != 0;
            if (z16) {
                this.f249045z = true;
            }
        }
        if (contentValues.containsKey("autoDownloadCount")) {
            this.field_autoDownloadCount = contentValues.getAsInteger("autoDownloadCount").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("disable")) {
            this.field_disable = contentValues.getAsInteger("disable").intValue() != 0;
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("totalDownloadCount")) {
            this.field_totalDownloadCount = contentValues.getAsInteger("totalDownloadCount").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("packageDownloadCount")) {
            this.field_packageDownloadCount = contentValues.getAsInteger("packageDownloadCount").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("downloadTriggerType")) {
            this.field_downloadTriggerType = contentValues.getAsInteger("downloadTriggerType").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
