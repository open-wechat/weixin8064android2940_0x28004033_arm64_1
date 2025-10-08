package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class p5 extends ht4.f0 {
    public static final lt4.i0 A;
    public static final String[] B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f251778J;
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
    public static final ht4.e0 Y;
    public static final kt4.e Z;
    public String field_SecondaryUrl;
    public String field_appId;
    public boolean field_continueDelay;
    public boolean field_downloadInWidget;
    public int field_downloadScene;
    public String field_downloadUrl;
    public long field_expireTime;
    public int field_forceUpdateFlag;
    public boolean field_isFirst;
    public boolean field_isRunning;
    public boolean field_lowBattery;
    public String field_md5;
    public long field_nextCheckTime;
    public boolean field_noEnoughSpace;
    public boolean field_noSdcard;
    public boolean field_noWifi;
    public String field_packageName;
    public long field_randomTime;
    public byte[] field_sectionMd5Byte;
    public long field_size;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251779d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251780e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251781f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251782g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251783h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251784i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251785m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251786n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251787o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f251788p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f251789q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f251790r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f251791s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f251792t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f251793u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f251794v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f251795w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f251796x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f251797y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f251798z = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameSilentDownload");
        A = i0Var;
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
        B = new String[0];
        C = 93028124;
        D = -1211148345;
        E = 3530753;
        F = 107902;
        G = 908759025;
        H = -834724724;
        I = 115642928;
        f251778J = 2058846118;
        K = -1861083582;
        L = 971005237;
        M = -1040553866;
        N = 635887106;
        P = -1376008971;
        Q = -238158823;
        R = -1903071972;
        S = -140817541;
        T = -893564815;
        U = -1222440703;
        V = 268770592;
        W = 20280548;
        X = 108705909;
        Y = initAutoDBInfo(p5.class);
        Z = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[20];
        String[] strArr = new String[21];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "downloadUrl";
        e0Var.f264828d.put("downloadUrl", "TEXT");
        e0Var.f264827c[2] = "size";
        e0Var.f264828d.put("size", "LONG default '0' ");
        e0Var.f264827c[3] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[4] = AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, "TEXT");
        e0Var.f264827c[5] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG default '0' ");
        e0Var.f264827c[6] = "randomTime";
        e0Var.f264828d.put("randomTime", "LONG default '0' ");
        e0Var.f264827c[7] = "isFirst";
        e0Var.f264828d.put("isFirst", "INTEGER default 'true' ");
        e0Var.f264827c[8] = "nextCheckTime";
        e0Var.f264828d.put("nextCheckTime", "LONG default '0' ");
        e0Var.f264827c[9] = "isRunning";
        e0Var.f264828d.put("isRunning", "INTEGER default 'false' ");
        e0Var.f264827c[10] = "noWifi";
        e0Var.f264828d.put("noWifi", "INTEGER default 'true' ");
        e0Var.f264827c[11] = "noSdcard";
        e0Var.f264828d.put("noSdcard", "INTEGER default 'true' ");
        e0Var.f264827c[12] = "noEnoughSpace";
        e0Var.f264828d.put("noEnoughSpace", "INTEGER default 'true' ");
        e0Var.f264827c[13] = "lowBattery";
        e0Var.f264828d.put("lowBattery", "INTEGER default 'true' ");
        e0Var.f264827c[14] = "continueDelay";
        e0Var.f264828d.put("continueDelay", "INTEGER default 'true' ");
        e0Var.f264827c[15] = "SecondaryUrl";
        e0Var.f264828d.put("SecondaryUrl", "TEXT");
        e0Var.f264827c[16] = "downloadInWidget";
        e0Var.f264828d.put("downloadInWidget", "INTEGER");
        e0Var.f264827c[17] = "sectionMd5Byte";
        e0Var.f264828d.put("sectionMd5Byte", "BLOB");
        e0Var.f264827c[18] = "forceUpdateFlag";
        e0Var.f264828d.put("forceUpdateFlag", "INTEGER default '0' ");
        e0Var.f264827c[19] = "downloadScene";
        e0Var.f264828d.put("downloadScene", "INTEGER default '0' ");
        e0Var.f264827c[20] = "rowid";
        e0Var.f264829e = " appId TEXT PRIMARY KEY ,  downloadUrl TEXT,  size LONG default '0' ,  md5 TEXT,  packageName TEXT,  expireTime LONG default '0' ,  randomTime LONG default '0' ,  isFirst INTEGER default 'true' ,  nextCheckTime LONG default '0' ,  isRunning INTEGER default 'false' ,  noWifi INTEGER default 'true' ,  noSdcard INTEGER default 'true' ,  noEnoughSpace INTEGER default 'true' ,  lowBattery INTEGER default 'true' ,  continueDelay INTEGER default 'true' ,  SecondaryUrl TEXT,  downloadInWidget INTEGER,  sectionMd5Byte BLOB,  forceUpdateFlag INTEGER default '0' ,  downloadScene INTEGER default '0' ";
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
            if (C == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f251779d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_downloadUrl = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_packageName = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_randomTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251778J == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isFirst = z16;
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_nextCheckTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isRunning = z16;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_noWifi = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_noSdcard = z16;
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_noEnoughSpace = z16;
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_lowBattery = z16;
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_continueDelay = z16;
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_SecondaryUrl = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_downloadInWidget = z16;
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_sectionMd5Byte = cursor.getBlob(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_forceUpdateFlag = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_downloadScene = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameSilentDownload", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251779d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251780e) {
            contentValues.put("downloadUrl", this.field_downloadUrl);
        }
        if (this.f251781f) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.f251782g) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f251783h) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, this.field_packageName);
        }
        if (this.f251784i) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f251785m) {
            contentValues.put("randomTime", Long.valueOf(this.field_randomTime));
        }
        if (this.f251786n) {
            if (this.field_isFirst) {
                contentValues.put("isFirst", (Integer) 1);
            } else {
                contentValues.put("isFirst", (Integer) 0);
            }
        }
        if (this.f251787o) {
            contentValues.put("nextCheckTime", Long.valueOf(this.field_nextCheckTime));
        }
        if (this.f251788p) {
            if (this.field_isRunning) {
                contentValues.put("isRunning", (Integer) 1);
            } else {
                contentValues.put("isRunning", (Integer) 0);
            }
        }
        if (this.f251789q) {
            if (this.field_noWifi) {
                contentValues.put("noWifi", (Integer) 1);
            } else {
                contentValues.put("noWifi", (Integer) 0);
            }
        }
        if (this.f251790r) {
            if (this.field_noSdcard) {
                contentValues.put("noSdcard", (Integer) 1);
            } else {
                contentValues.put("noSdcard", (Integer) 0);
            }
        }
        if (this.f251791s) {
            if (this.field_noEnoughSpace) {
                contentValues.put("noEnoughSpace", (Integer) 1);
            } else {
                contentValues.put("noEnoughSpace", (Integer) 0);
            }
        }
        if (this.f251792t) {
            if (this.field_lowBattery) {
                contentValues.put("lowBattery", (Integer) 1);
            } else {
                contentValues.put("lowBattery", (Integer) 0);
            }
        }
        if (this.f251793u) {
            if (this.field_continueDelay) {
                contentValues.put("continueDelay", (Integer) 1);
            } else {
                contentValues.put("continueDelay", (Integer) 0);
            }
        }
        if (this.f251794v) {
            contentValues.put("SecondaryUrl", this.field_SecondaryUrl);
        }
        if (this.f251795w) {
            if (this.field_downloadInWidget) {
                contentValues.put("downloadInWidget", (Integer) 1);
            } else {
                contentValues.put("downloadInWidget", (Integer) 0);
            }
        }
        if (this.f251796x) {
            contentValues.put("sectionMd5Byte", this.field_sectionMd5Byte);
        }
        if (this.f251797y) {
            contentValues.put("forceUpdateFlag", Integer.valueOf(this.field_forceUpdateFlag));
        }
        if (this.f251798z) {
            contentValues.put("downloadScene", Integer.valueOf(this.field_downloadScene));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameSilentDownload", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameSilentDownload ( ");
        ht4.e0 e0Var = Y;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : B) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameSilentDownload", "createTableSql %s", str2);
            i0Var.i("GameSilentDownload", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameSilentDownload", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameSilentDownload", "updateTableSql %s", str3);
            i0Var.i("GameSilentDownload", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameSilentDownload", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Y;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return Z;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return A;
    }

    @Override // ht4.f0
    public String getTableName() {
        return A.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251779d = true;
            }
        }
        if (contentValues.containsKey("downloadUrl")) {
            this.field_downloadUrl = contentValues.getAsString("downloadUrl");
            if (z16) {
                this.f251780e = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f251781f = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f251782g = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME)) {
            this.field_packageName = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            if (z16) {
                this.f251783h = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f251784i = true;
            }
        }
        if (contentValues.containsKey("randomTime")) {
            this.field_randomTime = contentValues.getAsLong("randomTime").longValue();
            if (z16) {
                this.f251785m = true;
            }
        }
        if (contentValues.containsKey("isFirst")) {
            this.field_isFirst = contentValues.getAsInteger("isFirst").intValue() != 0;
            if (z16) {
                this.f251786n = true;
            }
        }
        if (contentValues.containsKey("nextCheckTime")) {
            this.field_nextCheckTime = contentValues.getAsLong("nextCheckTime").longValue();
            if (z16) {
                this.f251787o = true;
            }
        }
        if (contentValues.containsKey("isRunning")) {
            this.field_isRunning = contentValues.getAsInteger("isRunning").intValue() != 0;
            if (z16) {
                this.f251788p = true;
            }
        }
        if (contentValues.containsKey("noWifi")) {
            this.field_noWifi = contentValues.getAsInteger("noWifi").intValue() != 0;
            if (z16) {
                this.f251789q = true;
            }
        }
        if (contentValues.containsKey("noSdcard")) {
            this.field_noSdcard = contentValues.getAsInteger("noSdcard").intValue() != 0;
            if (z16) {
                this.f251790r = true;
            }
        }
        if (contentValues.containsKey("noEnoughSpace")) {
            this.field_noEnoughSpace = contentValues.getAsInteger("noEnoughSpace").intValue() != 0;
            if (z16) {
                this.f251791s = true;
            }
        }
        if (contentValues.containsKey("lowBattery")) {
            this.field_lowBattery = contentValues.getAsInteger("lowBattery").intValue() != 0;
            if (z16) {
                this.f251792t = true;
            }
        }
        if (contentValues.containsKey("continueDelay")) {
            this.field_continueDelay = contentValues.getAsInteger("continueDelay").intValue() != 0;
            if (z16) {
                this.f251793u = true;
            }
        }
        if (contentValues.containsKey("SecondaryUrl")) {
            this.field_SecondaryUrl = contentValues.getAsString("SecondaryUrl");
            if (z16) {
                this.f251794v = true;
            }
        }
        if (contentValues.containsKey("downloadInWidget")) {
            this.field_downloadInWidget = contentValues.getAsInteger("downloadInWidget").intValue() != 0;
            if (z16) {
                this.f251795w = true;
            }
        }
        if (contentValues.containsKey("sectionMd5Byte")) {
            this.field_sectionMd5Byte = contentValues.getAsByteArray("sectionMd5Byte");
            if (z16) {
                this.f251796x = true;
            }
        }
        if (contentValues.containsKey("forceUpdateFlag")) {
            this.field_forceUpdateFlag = contentValues.getAsInteger("forceUpdateFlag").intValue();
            if (z16) {
                this.f251797y = true;
            }
        }
        if (contentValues.containsKey("downloadScene")) {
            this.field_downloadScene = contentValues.getAsInteger("downloadScene").intValue();
            if (z16) {
                this.f251798z = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
