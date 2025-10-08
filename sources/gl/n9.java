package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class n9 extends ht4.f0 {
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
    public static final ht4.e0 L1;
    public static final kt4.e M1;
    public static final lt4.i0 P;
    public static final String[] Q;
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
    public static final int f251263l1;

    /* renamed from: p0 */
    public static final int f251264p0;

    /* renamed from: p1 */
    public static final int f251265p1;

    /* renamed from: q1 */
    public static final int f251266q1;

    /* renamed from: r1 */
    public static final int f251267r1;

    /* renamed from: s1 */
    public static final int f251268s1;

    /* renamed from: t1 */
    public static final int f251269t1;

    /* renamed from: u1 */
    public static final int f251270u1;

    /* renamed from: v1 */
    public static final int f251271v1;

    /* renamed from: w1 */
    public static final int f251272w1;

    /* renamed from: x0 */
    public static final int f251273x0;

    /* renamed from: x1 */
    public static final int f251274x1;

    /* renamed from: y0 */
    public static final int f251275y0;

    /* renamed from: y1 */
    public static final int f251276y1;

    /* renamed from: z1 */
    public static final int f251277z1;
    public int field_EID;
    public String field_appId;
    public long field_contentLength;
    public String field_contentType;
    public boolean field_deleted;
    public byte[] field_eccSignature;
    public String field_encryptKey;
    public long field_expireTime;
    public boolean field_fileCompress;
    public boolean field_fileEncrypt;
    public String field_filePath;
    public long field_fileSize;
    public boolean field_fileUpdated;
    public String field_fileVersion;
    public String field_groupId1;
    public String field_groupId2;
    public int field_keyVersion;
    public int field_maxRetryTimes;
    public String field_md5;
    public boolean field_needRetry;
    public int field_networkType;
    public String field_originalMd5;
    public String field_packageId;
    public int field_priority;
    public long field_reportId;
    public int field_resType;
    public int field_retryTimes;
    public String field_sampleId;
    public int field_status;
    public int field_subType;
    public String field_url;
    public String field_urlKey;
    public int field_urlKey_hashcode;
    public int field_wvCacheType;

    /* renamed from: d */
    public boolean f251279d = true;

    /* renamed from: e */
    public boolean f251280e = true;

    /* renamed from: f */
    public boolean f251281f = true;

    /* renamed from: g */
    public boolean f251282g = true;

    /* renamed from: h */
    public boolean f251283h = true;

    /* renamed from: i */
    public boolean f251284i = true;

    /* renamed from: m */
    public boolean f251285m = true;

    /* renamed from: n */
    public boolean f251286n = true;

    /* renamed from: o */
    public boolean f251287o = true;

    /* renamed from: p */
    public boolean f251288p = true;

    /* renamed from: q */
    public boolean f251289q = true;

    /* renamed from: r */
    public boolean f251290r = true;

    /* renamed from: s */
    public boolean f251291s = true;

    /* renamed from: t */
    public boolean f251292t = true;

    /* renamed from: u */
    public boolean f251293u = true;

    /* renamed from: v */
    public boolean f251294v = true;

    /* renamed from: w */
    public boolean f251295w = true;

    /* renamed from: x */
    public boolean f251296x = true;

    /* renamed from: y */
    public boolean f251297y = true;

    /* renamed from: z */
    public boolean f251298z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;

    /* renamed from: J */
    public boolean f251278J = true;
    public boolean K = true;
    public boolean L = true;
    public boolean M = true;
    public boolean N = true;

    static {
        lt4.i0 i0Var = new lt4.i0("ResDownloaderRecordTable");
        P = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        Q = new String[0];
        R = -913313558;
        S = -836782480;
        T = 116079;
        U = -2044601412;
        V = -1940613496;
        W = 1974301186;
        X = -1148297858;
        Y = -735662143;
        Z = -892481550;
        f251264p0 = -540713793;
        f251273x0 = -389131437;
        f251275y0 = -834724724;
        f251263l1 = 107902;
        f251265p1 = 506340215;
        f251266q1 = 506340216;
        f251267r1 = -1165461084;
        f251268s1 = 1664327583;
        f251269t1 = 1550463001;
        f251270u1 = 1096575994;
        f251271v1 = -1868521062;
        f251272w1 = -427040401;
        f251274x1 = 1975565413;
        f251276y1 = -849488205;
        f251277z1 = 1731528173;
        A1 = -1867314946;
        B1 = 291500361;
        C1 = -1512661574;
        D1 = 726531449;
        E1 = 68640;
        F1 = -735564899;
        G1 = 1064015794;
        H1 = 93028124;
        I1 = 647790013;
        J1 = 1802060801;
        K1 = 108705909;
        L1 = initAutoDBInfo(n9.class);
        M1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[34];
        String[] strArr = new String[35];
        e0Var.f264827c = strArr;
        strArr[0] = "urlKey_hashcode";
        e0Var.f264828d.put("urlKey_hashcode", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "urlKey_hashcode";
        e0Var.f264827c[1] = "urlKey";
        e0Var.f264828d.put("urlKey", "TEXT");
        e0Var.f264827c[2] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[3] = "fileVersion";
        e0Var.f264828d.put("fileVersion", "TEXT");
        e0Var.f264827c[4] = "networkType";
        e0Var.f264828d.put("networkType", "INTEGER default '2' ");
        e0Var.f264827c[5] = "maxRetryTimes";
        e0Var.f264828d.put("maxRetryTimes", "INTEGER default '3' ");
        e0Var.f264827c[6] = "retryTimes";
        e0Var.f264828d.put("retryTimes", "INTEGER default '3' ");
        e0Var.f264827c[7] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT");
        e0Var.f264827c[8] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[9] = "contentLength";
        e0Var.f264828d.put("contentLength", "LONG default '0' ");
        e0Var.f264827c[10] = DownloadInfo.CONTENTTYPE;
        e0Var.f264828d.put(DownloadInfo.CONTENTTYPE, "TEXT");
        e0Var.f264827c[11] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG default '0' ");
        e0Var.f264827c[12] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[13] = "groupId1";
        e0Var.f264828d.put("groupId1", "TEXT");
        e0Var.f264827c[14] = "groupId2";
        e0Var.f264828d.put("groupId2", "TEXT");
        e0Var.f264827c[15] = DownloadInfo.PRIORITY;
        e0Var.f264828d.put(DownloadInfo.PRIORITY, "INTEGER default '0' ");
        e0Var.f264827c[16] = "fileUpdated";
        e0Var.f264828d.put("fileUpdated", "INTEGER");
        e0Var.f264827c[17] = "deleted";
        e0Var.f264828d.put("deleted", "INTEGER default 'false' ");
        e0Var.f264827c[18] = "resType";
        e0Var.f264828d.put("resType", "INTEGER");
        e0Var.f264827c[19] = "subType";
        e0Var.f264828d.put("subType", "INTEGER");
        e0Var.f264827c[20] = "reportId";
        e0Var.f264828d.put("reportId", "LONG");
        e0Var.f264827c[21] = "sampleId";
        e0Var.f264828d.put("sampleId", "TEXT");
        e0Var.f264827c[22] = "eccSignature";
        e0Var.f264828d.put("eccSignature", "BLOB");
        e0Var.f264827c[23] = "originalMd5";
        e0Var.f264828d.put("originalMd5", "TEXT");
        e0Var.f264827c[24] = "fileCompress";
        e0Var.f264828d.put("fileCompress", "INTEGER default 'false' ");
        e0Var.f264827c[25] = "fileEncrypt";
        e0Var.f264828d.put("fileEncrypt", "INTEGER default 'false' ");
        e0Var.f264827c[26] = "encryptKey";
        e0Var.f264828d.put("encryptKey", "TEXT");
        e0Var.f264827c[27] = "keyVersion";
        e0Var.f264828d.put("keyVersion", "INTEGER default '0' ");
        e0Var.f264827c[28] = "EID";
        e0Var.f264828d.put("EID", "INTEGER");
        e0Var.f264827c[29] = "fileSize";
        e0Var.f264828d.put("fileSize", "LONG");
        e0Var.f264827c[30] = "needRetry";
        e0Var.f264828d.put("needRetry", "INTEGER default '1' ");
        e0Var.f264827c[31] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[32] = "wvCacheType";
        e0Var.f264828d.put("wvCacheType", "INTEGER");
        e0Var.f264827c[33] = "packageId";
        e0Var.f264828d.put("packageId", "TEXT");
        e0Var.f264827c[34] = "rowid";
        e0Var.f264829e = " urlKey_hashcode INTEGER PRIMARY KEY ,  urlKey TEXT,  url TEXT,  fileVersion TEXT,  networkType INTEGER default '2' ,  maxRetryTimes INTEGER default '3' ,  retryTimes INTEGER default '3' ,  filePath TEXT,  status INTEGER default '0' ,  contentLength LONG default '0' ,  contentType TEXT,  expireTime LONG default '0' ,  md5 TEXT,  groupId1 TEXT,  groupId2 TEXT,  priority INTEGER default '0' ,  fileUpdated INTEGER,  deleted INTEGER default 'false' ,  resType INTEGER,  subType INTEGER,  reportId LONG,  sampleId TEXT,  eccSignature BLOB,  originalMd5 TEXT,  fileCompress INTEGER default 'false' ,  fileEncrypt INTEGER default 'false' ,  encryptKey TEXT,  keyVersion INTEGER default '0' ,  EID INTEGER,  fileSize LONG,  needRetry INTEGER default '1' ,  appId TEXT,  wvCacheType INTEGER,  packageId TEXT";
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
            if (R == iHashCode) {
                try {
                    this.field_urlKey_hashcode = cursor.getInt(i16);
                    this.f251279d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_urlKey = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_fileVersion = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_networkType = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_maxRetryTimes = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_retryTimes = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_filePath = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251264p0 == iHashCode) {
                try {
                    this.field_contentLength = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251273x0 == iHashCode) {
                try {
                    this.field_contentType = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251275y0 == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251263l1 == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251265p1 == iHashCode) {
                try {
                    this.field_groupId1 = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251266q1 == iHashCode) {
                try {
                    this.field_groupId2 = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251267r1 == iHashCode) {
                try {
                    this.field_priority = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251268s1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_fileUpdated = z16;
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251269t1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_deleted = z16;
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251270u1 == iHashCode) {
                try {
                    this.field_resType = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251271v1 == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251272w1 == iHashCode) {
                try {
                    this.field_reportId = cursor.getLong(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251274x1 == iHashCode) {
                try {
                    this.field_sampleId = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251276y1 == iHashCode) {
                try {
                    this.field_eccSignature = cursor.getBlob(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251277z1 == iHashCode) {
                try {
                    this.field_originalMd5 = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_fileCompress = z16;
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_fileEncrypt = z16;
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_encryptKey = cursor.getString(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_keyVersion = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_EID = cursor.getInt(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_fileSize = cursor.getLong(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_needRetry = z16;
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_wvCacheType = cursor.getInt(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_packageId = cursor.getString(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseResDownloaderRecordTable", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251279d) {
            contentValues.put("urlKey_hashcode", Integer.valueOf(this.field_urlKey_hashcode));
        }
        if (this.f251280e) {
            contentValues.put("urlKey", this.field_urlKey);
        }
        if (this.f251281f) {
            contentValues.put("url", this.field_url);
        }
        if (this.f251282g) {
            contentValues.put("fileVersion", this.field_fileVersion);
        }
        if (this.f251283h) {
            contentValues.put("networkType", Integer.valueOf(this.field_networkType));
        }
        if (this.f251284i) {
            contentValues.put("maxRetryTimes", Integer.valueOf(this.field_maxRetryTimes));
        }
        if (this.f251285m) {
            contentValues.put("retryTimes", Integer.valueOf(this.field_retryTimes));
        }
        if (this.f251286n) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        }
        if (this.f251287o) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f251288p) {
            contentValues.put("contentLength", Long.valueOf(this.field_contentLength));
        }
        if (this.f251289q) {
            contentValues.put(DownloadInfo.CONTENTTYPE, this.field_contentType);
        }
        if (this.f251290r) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f251291s) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f251292t) {
            contentValues.put("groupId1", this.field_groupId1);
        }
        if (this.f251293u) {
            contentValues.put("groupId2", this.field_groupId2);
        }
        if (this.f251294v) {
            contentValues.put(DownloadInfo.PRIORITY, Integer.valueOf(this.field_priority));
        }
        if (this.f251295w) {
            if (this.field_fileUpdated) {
                contentValues.put("fileUpdated", (Integer) 1);
            } else {
                contentValues.put("fileUpdated", (Integer) 0);
            }
        }
        if (this.f251296x) {
            if (this.field_deleted) {
                contentValues.put("deleted", (Integer) 1);
            } else {
                contentValues.put("deleted", (Integer) 0);
            }
        }
        if (this.f251297y) {
            contentValues.put("resType", Integer.valueOf(this.field_resType));
        }
        if (this.f251298z) {
            contentValues.put("subType", Integer.valueOf(this.field_subType));
        }
        if (this.A) {
            contentValues.put("reportId", Long.valueOf(this.field_reportId));
        }
        if (this.B) {
            contentValues.put("sampleId", this.field_sampleId);
        }
        if (this.C) {
            contentValues.put("eccSignature", this.field_eccSignature);
        }
        if (this.D) {
            contentValues.put("originalMd5", this.field_originalMd5);
        }
        if (this.E) {
            if (this.field_fileCompress) {
                contentValues.put("fileCompress", (Integer) 1);
            } else {
                contentValues.put("fileCompress", (Integer) 0);
            }
        }
        if (this.F) {
            if (this.field_fileEncrypt) {
                contentValues.put("fileEncrypt", (Integer) 1);
            } else {
                contentValues.put("fileEncrypt", (Integer) 0);
            }
        }
        if (this.G) {
            contentValues.put("encryptKey", this.field_encryptKey);
        }
        if (this.H) {
            contentValues.put("keyVersion", Integer.valueOf(this.field_keyVersion));
        }
        if (this.I) {
            contentValues.put("EID", Integer.valueOf(this.field_EID));
        }
        if (this.f251278J) {
            contentValues.put("fileSize", Long.valueOf(this.field_fileSize));
        }
        if (this.K) {
            if (this.field_needRetry) {
                contentValues.put("needRetry", (Integer) 1);
            } else {
                contentValues.put("needRetry", (Integer) 0);
            }
        }
        if (this.L) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.M) {
            contentValues.put("wvCacheType", Integer.valueOf(this.field_wvCacheType));
        }
        if (this.N) {
            contentValues.put("packageId", this.field_packageId);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseResDownloaderRecordTable", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS ResDownloaderRecordTable ( ");
        ht4.e0 e0Var = L1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : Q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseResDownloaderRecordTable", "createTableSql %s", str2);
            i0Var.i("ResDownloaderRecordTable", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "ResDownloaderRecordTable", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseResDownloaderRecordTable", "updateTableSql %s", str3);
            i0Var.i("ResDownloaderRecordTable", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseResDownloaderRecordTable", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return L1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return M1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_urlKey_hashcode);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return P;
    }

    @Override // ht4.f0
    public String getTableName() {
        return P.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("urlKey_hashcode")) {
            this.field_urlKey_hashcode = contentValues.getAsInteger("urlKey_hashcode").intValue();
            if (z16) {
                this.f251279d = true;
            }
        }
        if (contentValues.containsKey("urlKey")) {
            this.field_urlKey = contentValues.getAsString("urlKey");
            if (z16) {
                this.f251280e = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f251281f = true;
            }
        }
        if (contentValues.containsKey("fileVersion")) {
            this.field_fileVersion = contentValues.getAsString("fileVersion");
            if (z16) {
                this.f251282g = true;
            }
        }
        if (contentValues.containsKey("networkType")) {
            this.field_networkType = contentValues.getAsInteger("networkType").intValue();
            if (z16) {
                this.f251283h = true;
            }
        }
        if (contentValues.containsKey("maxRetryTimes")) {
            this.field_maxRetryTimes = contentValues.getAsInteger("maxRetryTimes").intValue();
            if (z16) {
                this.f251284i = true;
            }
        }
        if (contentValues.containsKey("retryTimes")) {
            this.field_retryTimes = contentValues.getAsInteger("retryTimes").intValue();
            if (z16) {
                this.f251285m = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f251286n = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f251287o = true;
            }
        }
        if (contentValues.containsKey("contentLength")) {
            this.field_contentLength = contentValues.getAsLong("contentLength").longValue();
            if (z16) {
                this.f251288p = true;
            }
        }
        if (contentValues.containsKey(DownloadInfo.CONTENTTYPE)) {
            this.field_contentType = contentValues.getAsString(DownloadInfo.CONTENTTYPE);
            if (z16) {
                this.f251289q = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f251290r = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f251291s = true;
            }
        }
        if (contentValues.containsKey("groupId1")) {
            this.field_groupId1 = contentValues.getAsString("groupId1");
            if (z16) {
                this.f251292t = true;
            }
        }
        if (contentValues.containsKey("groupId2")) {
            this.field_groupId2 = contentValues.getAsString("groupId2");
            if (z16) {
                this.f251293u = true;
            }
        }
        if (contentValues.containsKey(DownloadInfo.PRIORITY)) {
            this.field_priority = contentValues.getAsInteger(DownloadInfo.PRIORITY).intValue();
            if (z16) {
                this.f251294v = true;
            }
        }
        if (contentValues.containsKey("fileUpdated")) {
            this.field_fileUpdated = contentValues.getAsInteger("fileUpdated").intValue() != 0;
            if (z16) {
                this.f251295w = true;
            }
        }
        if (contentValues.containsKey("deleted")) {
            this.field_deleted = contentValues.getAsInteger("deleted").intValue() != 0;
            if (z16) {
                this.f251296x = true;
            }
        }
        if (contentValues.containsKey("resType")) {
            this.field_resType = contentValues.getAsInteger("resType").intValue();
            if (z16) {
                this.f251297y = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsInteger("subType").intValue();
            if (z16) {
                this.f251298z = true;
            }
        }
        if (contentValues.containsKey("reportId")) {
            this.field_reportId = contentValues.getAsLong("reportId").longValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("sampleId")) {
            this.field_sampleId = contentValues.getAsString("sampleId");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("eccSignature")) {
            this.field_eccSignature = contentValues.getAsByteArray("eccSignature");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("originalMd5")) {
            this.field_originalMd5 = contentValues.getAsString("originalMd5");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("fileCompress")) {
            this.field_fileCompress = contentValues.getAsInteger("fileCompress").intValue() != 0;
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("fileEncrypt")) {
            this.field_fileEncrypt = contentValues.getAsInteger("fileEncrypt").intValue() != 0;
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("encryptKey")) {
            this.field_encryptKey = contentValues.getAsString("encryptKey");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("keyVersion")) {
            this.field_keyVersion = contentValues.getAsInteger("keyVersion").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("EID")) {
            this.field_EID = contentValues.getAsInteger("EID").intValue();
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("fileSize")) {
            this.field_fileSize = contentValues.getAsLong("fileSize").longValue();
            if (z16) {
                this.f251278J = true;
            }
        }
        if (contentValues.containsKey("needRetry")) {
            this.field_needRetry = contentValues.getAsInteger("needRetry").intValue() != 0;
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("wvCacheType")) {
            this.field_wvCacheType = contentValues.getAsInteger("wvCacheType").intValue();
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("packageId")) {
            this.field_packageId = contentValues.getAsString("packageId");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
