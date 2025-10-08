package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class l0 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final int I1;
    public static final int J1;
    public static final int K1;
    public static final int L1;
    public static final int M1;
    public static final int N1;
    public static final int O1;
    public static final int P1;
    public static final int Q1;
    public static final int R1;
    public static final int S1;
    public static final int T1;
    public static final int U1;
    public static final ht4.e0 V1;
    public static final kt4.e W1;

    /* renamed from: r1 */
    public static final lt4.i0 f250649r1;

    /* renamed from: s1 */
    public static final String[] f250650s1;

    /* renamed from: t1 */
    public static final int f250651t1;

    /* renamed from: u1 */
    public static final int f250652u1;

    /* renamed from: v1 */
    public static final int f250653v1;

    /* renamed from: w1 */
    public static final int f250654w1;

    /* renamed from: x1 */
    public static final int f250655x1;

    /* renamed from: y1 */
    public static final int f250656y1;

    /* renamed from: z1 */
    public static final int f250657z1;
    public String H;
    public String I;

    /* renamed from: J */
    public String f250658J;
    public int K;
    public int L;
    public String M;
    public String N;
    public String P;
    public String Q;
    public String R;
    public String S;
    public int T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public int Z;
    public String field_appDiscription;
    public String field_appDiscription_en;
    public String field_appDiscription_tw;
    public String field_appIconUrl;
    public String field_appId;
    public int field_appInfoFlag;
    public String field_appName;
    public String field_appName_en;
    public String field_appName_hk;
    public String field_appName_tw;
    public String field_appStoreUrl;
    public long field_appSupportContentType;
    public String field_appType;
    public int field_appVersion;
    public String field_appWatermarkUrl;
    public int field_authFlag;
    public byte[] field_lvbuff;
    public long field_modifyTime;
    public String field_openId;
    public String field_packageInfos;
    public String field_packageName;
    public int field_serviceAppInfoFlag;
    public int field_serviceAppType;
    public int field_serviceShowFlag;
    public String field_signature;
    public int field_status;
    public long field_svrAppSupportContentType;

    /* renamed from: l1 */
    public String f250665l1;

    /* renamed from: p0 */
    public String f250670p0;

    /* renamed from: p1 */
    public String f250671p1;

    /* renamed from: q1 */
    public int f250673q1;

    /* renamed from: x0 */
    public int f250681x0;

    /* renamed from: y0 */
    public String f250683y0;

    /* renamed from: d */
    public boolean f250659d = true;

    /* renamed from: e */
    public boolean f250660e = true;

    /* renamed from: f */
    public boolean f250661f = true;

    /* renamed from: g */
    public boolean f250662g = true;

    /* renamed from: h */
    public boolean f250663h = true;

    /* renamed from: i */
    public boolean f250664i = true;

    /* renamed from: m */
    public boolean f250666m = true;

    /* renamed from: n */
    public boolean f250667n = true;

    /* renamed from: o */
    public boolean f250668o = true;

    /* renamed from: p */
    public boolean f250669p = true;

    /* renamed from: q */
    public boolean f250672q = true;

    /* renamed from: r */
    public boolean f250674r = true;

    /* renamed from: s */
    public boolean f250675s = true;

    /* renamed from: t */
    public boolean f250676t = true;

    /* renamed from: u */
    public boolean f250677u = true;

    /* renamed from: v */
    public boolean f250678v = true;

    /* renamed from: w */
    public boolean f250679w = true;

    /* renamed from: x */
    public boolean f250680x = true;

    /* renamed from: y */
    public boolean f250682y = true;

    /* renamed from: z */
    public boolean f250684z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;

    static {
        lt4.i0 i0Var = new lt4.i0("AppInfo");
        f250649r1 = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250650s1 = new String[]{"CREATE INDEX IF NOT EXISTS appInfo_status_Index ON AppInfo(status)"};
        f250651t1 = 93028124;
        f250652u1 = -794136500;
        f250653v1 = 433686423;
        f250654w1 = -1523697451;
        f250655x1 = -1829910001;
        f250656y1 = 1484112759;
        f250657z1 = -484966612;
        A1 = 908759025;
        B1 = -892481550;
        C1 = 1073584312;
        D1 = 1211388583;
        E1 = -1440510596;
        F1 = -1440510122;
        G1 = -1440510506;
        H1 = 690695761;
        I1 = 690696235;
        J1 = -793934597;
        K1 = -1010580219;
        L1 = 1431846196;
        M1 = 925433467;
        N1 = -1091008291;
        O1 = 1462521990;
        P1 = -2098131834;
        Q1 = 891432414;
        R1 = -1639570427;
        S1 = 1514430678;
        T1 = -1897477921;
        U1 = 108705909;
        V1 = initAutoDBInfo(l0.class);
        W1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[27];
        String[] strArr = new String[28];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "appId";
        e0Var.f264827c[1] = "appName";
        e0Var.f264828d.put("appName", "TEXT");
        e0Var.f264827c[2] = "appDiscription";
        e0Var.f264828d.put("appDiscription", "TEXT");
        e0Var.f264827c[3] = "appIconUrl";
        e0Var.f264828d.put("appIconUrl", "TEXT");
        e0Var.f264827c[4] = "appStoreUrl";
        e0Var.f264828d.put("appStoreUrl", "TEXT");
        e0Var.f264827c[5] = "appVersion";
        e0Var.f264828d.put("appVersion", "INTEGER");
        e0Var.f264827c[6] = "appWatermarkUrl";
        e0Var.f264828d.put("appWatermarkUrl", "TEXT");
        e0Var.f264827c[7] = AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, "TEXT");
        e0Var.f264827c[8] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[9] = "signature";
        e0Var.f264828d.put("signature", "TEXT");
        e0Var.f264827c[10] = "modifyTime";
        e0Var.f264828d.put("modifyTime", "LONG");
        e0Var.f264827c[11] = "appName_en";
        e0Var.f264828d.put("appName_en", "TEXT");
        e0Var.f264827c[12] = "appName_tw";
        e0Var.f264828d.put("appName_tw", "TEXT");
        e0Var.f264827c[13] = "appName_hk";
        e0Var.f264828d.put("appName_hk", "TEXT");
        e0Var.f264827c[14] = "appDiscription_en";
        e0Var.f264828d.put("appDiscription_en", "TEXT");
        e0Var.f264827c[15] = "appDiscription_tw";
        e0Var.f264828d.put("appDiscription_tw", "TEXT");
        e0Var.f264827c[16] = "appType";
        e0Var.f264828d.put("appType", "TEXT");
        e0Var.f264827c[17] = "openId";
        e0Var.f264828d.put("openId", "TEXT");
        e0Var.f264827c[18] = "authFlag";
        e0Var.f264828d.put("authFlag", "INTEGER");
        e0Var.f264827c[19] = "appInfoFlag";
        e0Var.f264828d.put("appInfoFlag", "INTEGER default '-1' ");
        e0Var.f264827c[20] = "lvbuff";
        e0Var.f264828d.put("lvbuff", "BLOB");
        e0Var.f264827c[21] = "serviceAppType";
        e0Var.f264828d.put("serviceAppType", "INTEGER default '0' ");
        e0Var.f264827c[22] = "serviceAppInfoFlag";
        e0Var.f264828d.put("serviceAppInfoFlag", "INTEGER default '0' ");
        e0Var.f264827c[23] = "serviceShowFlag";
        e0Var.f264828d.put("serviceShowFlag", "INTEGER default '0' ");
        e0Var.f264827c[24] = "appSupportContentType";
        e0Var.f264828d.put("appSupportContentType", "LONG default '0' ");
        e0Var.f264827c[25] = "svrAppSupportContentType";
        e0Var.f264828d.put("svrAppSupportContentType", "LONG default '0' ");
        e0Var.f264827c[26] = "packageInfos";
        e0Var.f264828d.put("packageInfos", "TEXT");
        e0Var.f264827c[27] = "rowid";
        e0Var.f264829e = " appId TEXT default ''  PRIMARY KEY ,  appName TEXT,  appDiscription TEXT,  appIconUrl TEXT,  appStoreUrl TEXT,  appVersion INTEGER,  appWatermarkUrl TEXT,  packageName TEXT,  status INTEGER,  signature TEXT,  modifyTime LONG,  appName_en TEXT,  appName_tw TEXT,  appName_hk TEXT,  appDiscription_en TEXT,  appDiscription_tw TEXT,  appType TEXT,  openId TEXT,  authFlag INTEGER,  appInfoFlag INTEGER default '-1' ,  lvbuff BLOB,  serviceAppType INTEGER default '0' ,  serviceAppInfoFlag INTEGER default '0' ,  serviceShowFlag INTEGER default '0' ,  appSupportContentType LONG default '0' ,  svrAppSupportContentType LONG default '0' ,  packageInfos TEXT";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public String D0() {
        return this.f250658J;
    }

    public String E0() {
        return this.Q;
    }

    public void F0(int i16) {
        this.T = i16;
        this.A = true;
    }

    public void G0(String str) {
        this.P = str;
        this.A = true;
    }

    public void I0(String str) {
        this.f250658J = str;
        this.A = true;
    }

    public void J0(String str) {
        this.Q = str;
        this.A = true;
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
            if (f250651t1 == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                    this.f250659d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250652u1 == iHashCode) {
                try {
                    this.field_appName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250653v1 == iHashCode) {
                try {
                    this.field_appDiscription = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250654w1 == iHashCode) {
                try {
                    this.field_appIconUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250655x1 == iHashCode) {
                try {
                    this.field_appStoreUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250656y1 == iHashCode) {
                try {
                    this.field_appVersion = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250657z1 == iHashCode) {
                try {
                    this.field_appWatermarkUrl = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_packageName = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_modifyTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_appName_en = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_appName_tw = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_appName_hk = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_appDiscription_en = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_appDiscription_tw = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_appType = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_openId = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_authFlag = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_appInfoFlag = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_lvbuff = cursor.getBlob(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_serviceAppType = cursor.getInt(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_serviceAppInfoFlag = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_serviceShowFlag = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_appSupportContentType = cursor.getLong(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_svrAppSupportContentType = cursor.getLong(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_packageInfos = cursor.getString(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
        try {
            byte[] bArr = this.field_lvbuff;
            if (bArr != null && bArr.length != 0) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                int i17 = e2Var.i(bArr);
                if (i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppInfo", "parse LVBuffer error:" + i17, null);
                    return;
                }
                this.H = e2Var.g();
                this.I = e2Var.g();
                this.f250658J = e2Var.g();
                this.K = e2Var.e();
                this.L = e2Var.e();
                this.M = e2Var.g();
                this.N = e2Var.g();
                this.P = e2Var.g();
                this.Q = e2Var.g();
                if (!e2Var.c()) {
                    this.R = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.S = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.T = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.U = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.V = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.W = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.X = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.Y = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.Z = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f250670p0 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f250681x0 = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f250683y0 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f250665l1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f250671p1 = e2Var.g();
                }
                if (e2Var.c()) {
                    return;
                }
                this.f250673q1 = e2Var.e();
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppInfo", "get value failed", null);
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        try {
            if (this.A) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                e2Var.h();
                e2Var.m(this.H);
                e2Var.m(this.I);
                e2Var.m(this.f250658J);
                e2Var.k(this.K);
                e2Var.k(this.L);
                e2Var.m(this.M);
                e2Var.m(this.N);
                e2Var.m(this.P);
                e2Var.m(this.Q);
                e2Var.m(this.R);
                e2Var.m(this.S);
                e2Var.k(this.T);
                e2Var.m(this.U);
                e2Var.m(this.V);
                e2Var.m(this.W);
                e2Var.m(this.X);
                e2Var.m(this.Y);
                e2Var.k(this.Z);
                e2Var.m(this.f250670p0);
                e2Var.k(this.f250681x0);
                e2Var.m(this.f250683y0);
                e2Var.m(this.f250665l1);
                e2Var.m(this.f250671p1);
                e2Var.k(this.f250673q1);
                this.field_lvbuff = e2Var.a();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppInfo", "get value failed, %s", e16.getMessage());
        }
        ContentValues contentValues = new ContentValues();
        if (this.field_appId == null) {
            this.field_appId = "";
        }
        if (this.f250659d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f250660e) {
            contentValues.put("appName", this.field_appName);
        }
        if (this.f250661f) {
            contentValues.put("appDiscription", this.field_appDiscription);
        }
        if (this.f250662g) {
            contentValues.put("appIconUrl", this.field_appIconUrl);
        }
        if (this.f250663h) {
            contentValues.put("appStoreUrl", this.field_appStoreUrl);
        }
        if (this.f250664i) {
            contentValues.put("appVersion", Integer.valueOf(this.field_appVersion));
        }
        if (this.f250666m) {
            contentValues.put("appWatermarkUrl", this.field_appWatermarkUrl);
        }
        if (this.f250667n) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, this.field_packageName);
        }
        if (this.f250668o) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250669p) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.f250672q) {
            contentValues.put("modifyTime", Long.valueOf(this.field_modifyTime));
        }
        if (this.f250674r) {
            contentValues.put("appName_en", this.field_appName_en);
        }
        if (this.f250675s) {
            contentValues.put("appName_tw", this.field_appName_tw);
        }
        if (this.f250676t) {
            contentValues.put("appName_hk", this.field_appName_hk);
        }
        if (this.f250677u) {
            contentValues.put("appDiscription_en", this.field_appDiscription_en);
        }
        if (this.f250678v) {
            contentValues.put("appDiscription_tw", this.field_appDiscription_tw);
        }
        if (this.f250679w) {
            contentValues.put("appType", this.field_appType);
        }
        if (this.f250680x) {
            contentValues.put("openId", this.field_openId);
        }
        if (this.f250682y) {
            contentValues.put("authFlag", Integer.valueOf(this.field_authFlag));
        }
        if (this.f250684z) {
            contentValues.put("appInfoFlag", Integer.valueOf(this.field_appInfoFlag));
        }
        if (this.A) {
            contentValues.put("lvbuff", this.field_lvbuff);
        }
        if (this.B) {
            contentValues.put("serviceAppType", Integer.valueOf(this.field_serviceAppType));
        }
        if (this.C) {
            contentValues.put("serviceAppInfoFlag", Integer.valueOf(this.field_serviceAppInfoFlag));
        }
        if (this.D) {
            contentValues.put("serviceShowFlag", Integer.valueOf(this.field_serviceShowFlag));
        }
        if (this.E) {
            contentValues.put("appSupportContentType", Long.valueOf(this.field_appSupportContentType));
        }
        if (this.F) {
            contentValues.put("svrAppSupportContentType", Long.valueOf(this.field_svrAppSupportContentType));
        }
        if (this.G) {
            contentValues.put("packageInfos", this.field_packageInfos);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS AppInfo ( ");
        ht4.e0 e0Var = V1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250650s1) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppInfo", "createTableSql %s", str2);
            i0Var.i("AppInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "AppInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppInfo", "updateTableSql %s", str3);
            i0Var.i("AppInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return V1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return W1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_appId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250649r1;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250649r1.f300486a;
    }

    public String y0() {
        return this.P;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250659d = true;
            }
        }
        if (contentValues.containsKey("appName")) {
            this.field_appName = contentValues.getAsString("appName");
            if (z16) {
                this.f250660e = true;
            }
        }
        if (contentValues.containsKey("appDiscription")) {
            this.field_appDiscription = contentValues.getAsString("appDiscription");
            if (z16) {
                this.f250661f = true;
            }
        }
        if (contentValues.containsKey("appIconUrl")) {
            this.field_appIconUrl = contentValues.getAsString("appIconUrl");
            if (z16) {
                this.f250662g = true;
            }
        }
        if (contentValues.containsKey("appStoreUrl")) {
            this.field_appStoreUrl = contentValues.getAsString("appStoreUrl");
            if (z16) {
                this.f250663h = true;
            }
        }
        if (contentValues.containsKey("appVersion")) {
            this.field_appVersion = contentValues.getAsInteger("appVersion").intValue();
            if (z16) {
                this.f250664i = true;
            }
        }
        if (contentValues.containsKey("appWatermarkUrl")) {
            this.field_appWatermarkUrl = contentValues.getAsString("appWatermarkUrl");
            if (z16) {
                this.f250666m = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME)) {
            this.field_packageName = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            if (z16) {
                this.f250667n = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250668o = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f250669p = true;
            }
        }
        if (contentValues.containsKey("modifyTime")) {
            this.field_modifyTime = contentValues.getAsLong("modifyTime").longValue();
            if (z16) {
                this.f250672q = true;
            }
        }
        if (contentValues.containsKey("appName_en")) {
            this.field_appName_en = contentValues.getAsString("appName_en");
            if (z16) {
                this.f250674r = true;
            }
        }
        if (contentValues.containsKey("appName_tw")) {
            this.field_appName_tw = contentValues.getAsString("appName_tw");
            if (z16) {
                this.f250675s = true;
            }
        }
        if (contentValues.containsKey("appName_hk")) {
            this.field_appName_hk = contentValues.getAsString("appName_hk");
            if (z16) {
                this.f250676t = true;
            }
        }
        if (contentValues.containsKey("appDiscription_en")) {
            this.field_appDiscription_en = contentValues.getAsString("appDiscription_en");
            if (z16) {
                this.f250677u = true;
            }
        }
        if (contentValues.containsKey("appDiscription_tw")) {
            this.field_appDiscription_tw = contentValues.getAsString("appDiscription_tw");
            if (z16) {
                this.f250678v = true;
            }
        }
        if (contentValues.containsKey("appType")) {
            this.field_appType = contentValues.getAsString("appType");
            if (z16) {
                this.f250679w = true;
            }
        }
        if (contentValues.containsKey("openId")) {
            this.field_openId = contentValues.getAsString("openId");
            if (z16) {
                this.f250680x = true;
            }
        }
        if (contentValues.containsKey("authFlag")) {
            this.field_authFlag = contentValues.getAsInteger("authFlag").intValue();
            if (z16) {
                this.f250682y = true;
            }
        }
        if (contentValues.containsKey("appInfoFlag")) {
            this.field_appInfoFlag = contentValues.getAsInteger("appInfoFlag").intValue();
            if (z16) {
                this.f250684z = true;
            }
        }
        if (contentValues.containsKey("lvbuff")) {
            this.field_lvbuff = contentValues.getAsByteArray("lvbuff");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("serviceAppType")) {
            this.field_serviceAppType = contentValues.getAsInteger("serviceAppType").intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("serviceAppInfoFlag")) {
            this.field_serviceAppInfoFlag = contentValues.getAsInteger("serviceAppInfoFlag").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("serviceShowFlag")) {
            this.field_serviceShowFlag = contentValues.getAsInteger("serviceShowFlag").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("appSupportContentType")) {
            this.field_appSupportContentType = contentValues.getAsLong("appSupportContentType").longValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("svrAppSupportContentType")) {
            this.field_svrAppSupportContentType = contentValues.getAsLong("svrAppSupportContentType").longValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("packageInfos")) {
            this.field_packageInfos = contentValues.getAsString("packageInfos");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
