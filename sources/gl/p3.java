package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class p3 extends ht4.f0 {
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
    public static final int V1;
    public static final int W1;
    public static final int X1;
    public static final lt4.i0 Y;
    public static final int Y1;
    public static final String[] Z;
    public static final int Z1;

    /* renamed from: a2 */
    public static final int f251717a2;

    /* renamed from: b2 */
    public static final int f251718b2;

    /* renamed from: c2 */
    public static final int f251719c2;

    /* renamed from: d2 */
    public static final ht4.e0 f251720d2;

    /* renamed from: e2 */
    public static final kt4.e f251721e2;

    /* renamed from: l1 */
    public static final int f251722l1;

    /* renamed from: p0 */
    public static final int f251723p0;

    /* renamed from: p1 */
    public static final int f251724p1;

    /* renamed from: q1 */
    public static final int f251725q1;

    /* renamed from: r1 */
    public static final int f251726r1;

    /* renamed from: s1 */
    public static final int f251727s1;

    /* renamed from: t1 */
    public static final int f251728t1;

    /* renamed from: u1 */
    public static final int f251729u1;

    /* renamed from: v1 */
    public static final int f251730v1;

    /* renamed from: w1 */
    public static final int f251731w1;

    /* renamed from: x0 */
    public static final int f251732x0;

    /* renamed from: x1 */
    public static final int f251733x1;

    /* renamed from: y0 */
    public static final int f251734y0;

    /* renamed from: y1 */
    public static final int f251735y1;

    /* renamed from: z1 */
    public static final int f251736z1;
    public String field_appId;
    public boolean field_autoDownload;
    public boolean field_autoInstall;
    public String field_channelId;
    public long field_downloadId;
    public boolean field_downloadInWifi;
    public int field_downloadType;
    public String field_downloadUrl;
    public int field_downloadUrlHashCode;
    public long field_downloadedSize;
    public int field_downloaderType;
    public boolean field_enableBrotli;
    public int field_errCode;
    public String field_extInfo;
    public String field_fileName;
    public String field_filePath;
    public long field_fileSize;
    public int field_fileType;
    public long field_finishTime;
    public boolean field_fromDownloadApp;
    public boolean field_fromWeApp;
    public boolean field_isSecondDownload;
    public String field_md5;
    public int field_noticeId;
    public String field_notificationTitle;
    public String field_packageName;
    public String field_rawAppId;
    public boolean field_reserveInWifi;
    public int field_scene;
    public String field_secondaryUrl;
    public byte[] field_sectionMd5Byte;
    public boolean field_showNotification;
    public int field_ssid;
    public int field_startScene;
    public long field_startSize;
    public int field_startState;
    public long field_startTime;
    public int field_status;
    public long field_sysDownloadId;
    public long field_totalSize;
    public int field_uiarea;
    public long field_updateTime;
    public String field_userSessionId;

    /* renamed from: d */
    public boolean f251738d = true;

    /* renamed from: e */
    public boolean f251739e = true;

    /* renamed from: f */
    public boolean f251740f = true;

    /* renamed from: g */
    public boolean f251741g = true;

    /* renamed from: h */
    public boolean f251742h = true;

    /* renamed from: i */
    public boolean f251743i = true;

    /* renamed from: m */
    public boolean f251744m = true;

    /* renamed from: n */
    public boolean f251745n = true;

    /* renamed from: o */
    public boolean f251746o = true;

    /* renamed from: p */
    public boolean f251747p = true;

    /* renamed from: q */
    public boolean f251748q = true;

    /* renamed from: r */
    public boolean f251749r = true;

    /* renamed from: s */
    public boolean f251750s = true;

    /* renamed from: t */
    public boolean f251751t = true;

    /* renamed from: u */
    public boolean f251752u = true;

    /* renamed from: v */
    public boolean f251753v = true;

    /* renamed from: w */
    public boolean f251754w = true;

    /* renamed from: x */
    public boolean f251755x = true;

    /* renamed from: y */
    public boolean f251756y = true;

    /* renamed from: z */
    public boolean f251757z = true;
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
    public boolean f251737J = true;
    public boolean K = true;
    public boolean L = true;
    public boolean M = true;
    public boolean N = true;
    public boolean P = true;
    public boolean Q = true;
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public boolean X = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FileDownloadInfo");
        Y = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        Z = new String[0];
        f251723p0 = 2039140291;
        f251732x0 = -1211148345;
        f251734y0 = -305137829;
        f251722l1 = -735564899;
        f251724p1 = -735721945;
        f251725q1 = -735662143;
        f251726r1 = -735520042;
        f251727s1 = -892481550;
        f251728t1 = 107902;
        f251729u1 = 566488300;
        f251730v1 = -788388728;
        f251731w1 = -1695805840;
        f251733x1 = 1157379087;
        f251735y1 = 93028124;
        f251736z1 = 140685570;
        A1 = 908759025;
        B1 = 1144404936;
        C1 = -577311387;
        D1 = 1253960535;
        E1 = 1461735806;
        F1 = 109254796;
        G1 = -1480298254;
        H1 = -2129294769;
        I1 = -2129324157;
        J1 = -1584235185;
        K1 = 72813289;
        L1 = 352142466;
        M1 = -1306498449;
        N1 = 1151521280;
        O1 = -82164506;
        P1 = 786173551;
        Q1 = -295931082;
        R1 = -855141962;
        S1 = 3539835;
        T1 = -845384415;
        U1 = 1585269267;
        V1 = 1109084130;
        W1 = -1584737974;
        X1 = -1222440703;
        Y1 = 475770836;
        Z1 = -1582398419;
        f251717a2 = -1723169082;
        f251718b2 = 2119187925;
        f251719c2 = 108705909;
        f251720d2 = initAutoDBInfo(p3.class);
        f251721e2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[43];
        String[] strArr = new String[44];
        e0Var.f264827c = strArr;
        strArr[0] = "downloadId";
        e0Var.f264828d.put("downloadId", "LONG default '-1'  PRIMARY KEY ");
        e0Var.f264826b = "downloadId";
        e0Var.f264827c[1] = "downloadUrl";
        e0Var.f264828d.put("downloadUrl", "TEXT default '' ");
        e0Var.f264827c[2] = DownloadInfo.SECONDARYURL;
        e0Var.f264828d.put(DownloadInfo.SECONDARYURL, "TEXT default '' ");
        e0Var.f264827c[3] = "fileSize";
        e0Var.f264828d.put("fileSize", "LONG default '0' ");
        e0Var.f264827c[4] = DownloadInfo.FILENAME;
        e0Var.f264828d.put(DownloadInfo.FILENAME, "TEXT default '' ");
        e0Var.f264827c[5] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT default '' ");
        e0Var.f264827c[6] = "fileType";
        e0Var.f264828d.put("fileType", "INTEGER default '0' ");
        e0Var.f264827c[7] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[8] = "md5";
        e0Var.f264828d.put("md5", "TEXT default '' ");
        e0Var.f264827c[9] = "autoInstall";
        e0Var.f264828d.put("autoInstall", "INTEGER default 'false' ");
        e0Var.f264827c[10] = "showNotification";
        e0Var.f264828d.put("showNotification", "INTEGER default 'false' ");
        e0Var.f264827c[11] = "sysDownloadId";
        e0Var.f264828d.put("sysDownloadId", "LONG default '-1' ");
        e0Var.f264827c[12] = "downloaderType";
        e0Var.f264828d.put("downloaderType", "INTEGER default '0' ");
        e0Var.f264827c[13] = "appId";
        e0Var.f264828d.put("appId", "TEXT default '' ");
        e0Var.f264827c[14] = "downloadUrlHashCode";
        e0Var.f264828d.put("downloadUrlHashCode", "INTEGER default '0' ");
        e0Var.f264827c[15] = AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, "TEXT default '' ");
        e0Var.f264827c[16] = "downloadedSize";
        e0Var.f264828d.put("downloadedSize", "LONG default '0' ");
        e0Var.f264827c[17] = "totalSize";
        e0Var.f264828d.put("totalSize", "LONG default '0' ");
        e0Var.f264827c[18] = "autoDownload";
        e0Var.f264828d.put("autoDownload", "INTEGER default 'false' ");
        e0Var.f264827c[19] = AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, "TEXT default '' ");
        e0Var.f264827c[20] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER default '0' ");
        e0Var.f264827c[21] = "errCode";
        e0Var.f264828d.put("errCode", "INTEGER default '0' ");
        e0Var.f264827c[22] = "startTime";
        e0Var.f264828d.put("startTime", "LONG default '0' ");
        e0Var.f264827c[23] = "startSize";
        e0Var.f264828d.put("startSize", "LONG default '0' ");
        e0Var.f264827c[24] = "startState";
        e0Var.f264828d.put("startState", "INTEGER default '0' ");
        e0Var.f264827c[25] = "fromWeApp";
        e0Var.f264828d.put("fromWeApp", "INTEGER default 'false' ");
        e0Var.f264827c[26] = "downloadInWifi";
        e0Var.f264828d.put("downloadInWifi", "INTEGER default 'false' ");
        e0Var.f264827c[27] = "extInfo";
        e0Var.f264828d.put("extInfo", "TEXT default '' ");
        e0Var.f264827c[28] = "finishTime";
        e0Var.f264828d.put("finishTime", "LONG default '0' ");
        e0Var.f264827c[29] = "isSecondDownload";
        e0Var.f264828d.put("isSecondDownload", "INTEGER default 'false' ");
        e0Var.f264827c[30] = "fromDownloadApp";
        e0Var.f264828d.put("fromDownloadApp", "INTEGER default 'false' ");
        e0Var.f264827c[31] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG default '0' ");
        e0Var.f264827c[32] = "reserveInWifi";
        e0Var.f264828d.put("reserveInWifi", "INTEGER default 'false' ");
        e0Var.f264827c[33] = TPDownloadProxyEnum.USER_SSID;
        e0Var.f264828d.put(TPDownloadProxyEnum.USER_SSID, "INTEGER default '0' ");
        e0Var.f264827c[34] = "uiarea";
        e0Var.f264828d.put("uiarea", "INTEGER default '0' ");
        e0Var.f264827c[35] = "noticeId";
        e0Var.f264828d.put("noticeId", "INTEGER default '0' ");
        e0Var.f264827c[36] = "downloadType";
        e0Var.f264828d.put("downloadType", "INTEGER default '0' ");
        e0Var.f264827c[37] = "startScene";
        e0Var.f264828d.put("startScene", "INTEGER default '0' ");
        e0Var.f264827c[38] = "sectionMd5Byte";
        e0Var.f264828d.put("sectionMd5Byte", "BLOB");
        e0Var.f264827c[39] = "rawAppId";
        e0Var.f264828d.put("rawAppId", "TEXT default '' ");
        e0Var.f264827c[40] = "notificationTitle";
        e0Var.f264828d.put("notificationTitle", "TEXT default '' ");
        e0Var.f264827c[41] = "userSessionId";
        e0Var.f264828d.put("userSessionId", "TEXT default '' ");
        e0Var.f264827c[42] = "enableBrotli";
        e0Var.f264828d.put("enableBrotli", "INTEGER default 'false' ");
        e0Var.f264827c[43] = "rowid";
        e0Var.f264829e = " downloadId LONG default '-1'  PRIMARY KEY ,  downloadUrl TEXT default '' ,  secondaryUrl TEXT default '' ,  fileSize LONG default '0' ,  fileName TEXT default '' ,  filePath TEXT default '' ,  fileType INTEGER default '0' ,  status INTEGER default '0' ,  md5 TEXT default '' ,  autoInstall INTEGER default 'false' ,  showNotification INTEGER default 'false' ,  sysDownloadId LONG default '-1' ,  downloaderType INTEGER default '0' ,  appId TEXT default '' ,  downloadUrlHashCode INTEGER default '0' ,  packageName TEXT default '' ,  downloadedSize LONG default '0' ,  totalSize LONG default '0' ,  autoDownload INTEGER default 'false' ,  channelId TEXT default '' ,  scene INTEGER default '0' ,  errCode INTEGER default '0' ,  startTime LONG default '0' ,  startSize LONG default '0' ,  startState INTEGER default '0' ,  fromWeApp INTEGER default 'false' ,  downloadInWifi INTEGER default 'false' ,  extInfo TEXT default '' ,  finishTime LONG default '0' ,  isSecondDownload INTEGER default 'false' ,  fromDownloadApp INTEGER default 'false' ,  updateTime LONG default '0' ,  reserveInWifi INTEGER default 'false' ,  ssid INTEGER default '0' ,  uiarea INTEGER default '0' ,  noticeId INTEGER default '0' ,  downloadType INTEGER default '0' ,  startScene INTEGER default '0' ,  sectionMd5Byte BLOB,  rawAppId TEXT default '' ,  notificationTitle TEXT default '' ,  userSessionId TEXT default '' ,  enableBrotli INTEGER default 'false' ";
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
            if (f251723p0 == iHashCode) {
                try {
                    this.field_downloadId = cursor.getLong(i16);
                    this.f251738d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251732x0 == iHashCode) {
                try {
                    this.field_downloadUrl = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251734y0 == iHashCode) {
                try {
                    this.field_secondaryUrl = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251722l1 == iHashCode) {
                try {
                    this.field_fileSize = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251724p1 == iHashCode) {
                try {
                    this.field_fileName = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251725q1 == iHashCode) {
                try {
                    this.field_filePath = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251726r1 == iHashCode) {
                try {
                    this.field_fileType = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251727s1 == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251728t1 == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251729u1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_autoInstall = z16;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251730v1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_showNotification = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251731w1 == iHashCode) {
                try {
                    this.field_sysDownloadId = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251733x1 == iHashCode) {
                try {
                    this.field_downloaderType = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251735y1 == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251736z1 == iHashCode) {
                try {
                    this.field_downloadUrlHashCode = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_packageName = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_downloadedSize = cursor.getLong(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_totalSize = cursor.getLong(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_autoDownload = z16;
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_channelId = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_errCode = cursor.getInt(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_startTime = cursor.getLong(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_startSize = cursor.getLong(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_startState = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_fromWeApp = z16;
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_downloadInWifi = z16;
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_extInfo = cursor.getString(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_finishTime = cursor.getLong(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isSecondDownload = z16;
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_fromDownloadApp = z16;
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_reserveInWifi = z16;
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_ssid = cursor.getInt(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_uiarea = cursor.getInt(i16);
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_noticeId = cursor.getInt(i16);
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_downloadType = cursor.getInt(i16);
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_startScene = cursor.getInt(i16);
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_sectionMd5Byte = cursor.getBlob(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_rawAppId = cursor.getString(i16);
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    this.field_notificationTitle = cursor.getString(i16);
                } catch (Throwable th46) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251717a2 == iHashCode) {
                try {
                    this.field_userSessionId = cursor.getString(i16);
                } catch (Throwable th47) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251718b2 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_enableBrotli = z16;
                } catch (Throwable th48) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFileDownloadInfo", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251719c2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251738d) {
            contentValues.put("downloadId", Long.valueOf(this.field_downloadId));
        }
        if (this.field_downloadUrl == null) {
            this.field_downloadUrl = "";
        }
        if (this.f251739e) {
            contentValues.put("downloadUrl", this.field_downloadUrl);
        }
        if (this.field_secondaryUrl == null) {
            this.field_secondaryUrl = "";
        }
        if (this.f251740f) {
            contentValues.put(DownloadInfo.SECONDARYURL, this.field_secondaryUrl);
        }
        if (this.f251741g) {
            contentValues.put("fileSize", Long.valueOf(this.field_fileSize));
        }
        if (this.field_fileName == null) {
            this.field_fileName = "";
        }
        if (this.f251742h) {
            contentValues.put(DownloadInfo.FILENAME, this.field_fileName);
        }
        if (this.field_filePath == null) {
            this.field_filePath = "";
        }
        if (this.f251743i) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        }
        if (this.f251744m) {
            contentValues.put("fileType", Integer.valueOf(this.field_fileType));
        }
        if (this.f251745n) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.field_md5 == null) {
            this.field_md5 = "";
        }
        if (this.f251746o) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f251747p) {
            if (this.field_autoInstall) {
                contentValues.put("autoInstall", (Integer) 1);
            } else {
                contentValues.put("autoInstall", (Integer) 0);
            }
        }
        if (this.f251748q) {
            if (this.field_showNotification) {
                contentValues.put("showNotification", (Integer) 1);
            } else {
                contentValues.put("showNotification", (Integer) 0);
            }
        }
        if (this.f251749r) {
            contentValues.put("sysDownloadId", Long.valueOf(this.field_sysDownloadId));
        }
        if (this.f251750s) {
            contentValues.put("downloaderType", Integer.valueOf(this.field_downloaderType));
        }
        if (this.field_appId == null) {
            this.field_appId = "";
        }
        if (this.f251751t) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251752u) {
            contentValues.put("downloadUrlHashCode", Integer.valueOf(this.field_downloadUrlHashCode));
        }
        if (this.field_packageName == null) {
            this.field_packageName = "";
        }
        if (this.f251753v) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, this.field_packageName);
        }
        if (this.f251754w) {
            contentValues.put("downloadedSize", Long.valueOf(this.field_downloadedSize));
        }
        if (this.f251755x) {
            contentValues.put("totalSize", Long.valueOf(this.field_totalSize));
        }
        if (this.f251756y) {
            if (this.field_autoDownload) {
                contentValues.put("autoDownload", (Integer) 1);
            } else {
                contentValues.put("autoDownload", (Integer) 0);
            }
        }
        if (this.field_channelId == null) {
            this.field_channelId = "";
        }
        if (this.f251757z) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, this.field_channelId);
        }
        if (this.A) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
        }
        if (this.B) {
            contentValues.put("errCode", Integer.valueOf(this.field_errCode));
        }
        if (this.C) {
            contentValues.put("startTime", Long.valueOf(this.field_startTime));
        }
        if (this.D) {
            contentValues.put("startSize", Long.valueOf(this.field_startSize));
        }
        if (this.E) {
            contentValues.put("startState", Integer.valueOf(this.field_startState));
        }
        if (this.F) {
            if (this.field_fromWeApp) {
                contentValues.put("fromWeApp", (Integer) 1);
            } else {
                contentValues.put("fromWeApp", (Integer) 0);
            }
        }
        if (this.G) {
            if (this.field_downloadInWifi) {
                contentValues.put("downloadInWifi", (Integer) 1);
            } else {
                contentValues.put("downloadInWifi", (Integer) 0);
            }
        }
        if (this.field_extInfo == null) {
            this.field_extInfo = "";
        }
        if (this.H) {
            contentValues.put("extInfo", this.field_extInfo);
        }
        if (this.I) {
            contentValues.put("finishTime", Long.valueOf(this.field_finishTime));
        }
        if (this.f251737J) {
            if (this.field_isSecondDownload) {
                contentValues.put("isSecondDownload", (Integer) 1);
            } else {
                contentValues.put("isSecondDownload", (Integer) 0);
            }
        }
        if (this.K) {
            if (this.field_fromDownloadApp) {
                contentValues.put("fromDownloadApp", (Integer) 1);
            } else {
                contentValues.put("fromDownloadApp", (Integer) 0);
            }
        }
        if (this.L) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.M) {
            if (this.field_reserveInWifi) {
                contentValues.put("reserveInWifi", (Integer) 1);
            } else {
                contentValues.put("reserveInWifi", (Integer) 0);
            }
        }
        if (this.N) {
            contentValues.put(TPDownloadProxyEnum.USER_SSID, Integer.valueOf(this.field_ssid));
        }
        if (this.P) {
            contentValues.put("uiarea", Integer.valueOf(this.field_uiarea));
        }
        if (this.Q) {
            contentValues.put("noticeId", Integer.valueOf(this.field_noticeId));
        }
        if (this.R) {
            contentValues.put("downloadType", Integer.valueOf(this.field_downloadType));
        }
        if (this.S) {
            contentValues.put("startScene", Integer.valueOf(this.field_startScene));
        }
        if (this.T) {
            contentValues.put("sectionMd5Byte", this.field_sectionMd5Byte);
        }
        if (this.field_rawAppId == null) {
            this.field_rawAppId = "";
        }
        if (this.U) {
            contentValues.put("rawAppId", this.field_rawAppId);
        }
        if (this.field_notificationTitle == null) {
            this.field_notificationTitle = "";
        }
        if (this.V) {
            contentValues.put("notificationTitle", this.field_notificationTitle);
        }
        if (this.field_userSessionId == null) {
            this.field_userSessionId = "";
        }
        if (this.W) {
            contentValues.put("userSessionId", this.field_userSessionId);
        }
        if (this.X) {
            if (this.field_enableBrotli) {
                contentValues.put("enableBrotli", (Integer) 1);
            } else {
                contentValues.put("enableBrotli", (Integer) 0);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFileDownloadInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FileDownloadInfo ( ");
        ht4.e0 e0Var = f251720d2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : Z) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFileDownloadInfo", "createTableSql %s", str2);
            i0Var.i("FileDownloadInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FileDownloadInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFileDownloadInfo", "updateTableSql %s", str3);
            i0Var.i("FileDownloadInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFileDownloadInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251720d2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251721e2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_downloadId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return Y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return Y.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("downloadId")) {
            this.field_downloadId = contentValues.getAsLong("downloadId").longValue();
            if (z16) {
                this.f251738d = true;
            }
        }
        if (contentValues.containsKey("downloadUrl")) {
            this.field_downloadUrl = contentValues.getAsString("downloadUrl");
            if (z16) {
                this.f251739e = true;
            }
        }
        if (contentValues.containsKey(DownloadInfo.SECONDARYURL)) {
            this.field_secondaryUrl = contentValues.getAsString(DownloadInfo.SECONDARYURL);
            if (z16) {
                this.f251740f = true;
            }
        }
        if (contentValues.containsKey("fileSize")) {
            this.field_fileSize = contentValues.getAsLong("fileSize").longValue();
            if (z16) {
                this.f251741g = true;
            }
        }
        if (contentValues.containsKey(DownloadInfo.FILENAME)) {
            this.field_fileName = contentValues.getAsString(DownloadInfo.FILENAME);
            if (z16) {
                this.f251742h = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f251743i = true;
            }
        }
        if (contentValues.containsKey("fileType")) {
            this.field_fileType = contentValues.getAsInteger("fileType").intValue();
            if (z16) {
                this.f251744m = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f251745n = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f251746o = true;
            }
        }
        if (contentValues.containsKey("autoInstall")) {
            this.field_autoInstall = contentValues.getAsInteger("autoInstall").intValue() != 0;
            if (z16) {
                this.f251747p = true;
            }
        }
        if (contentValues.containsKey("showNotification")) {
            this.field_showNotification = contentValues.getAsInteger("showNotification").intValue() != 0;
            if (z16) {
                this.f251748q = true;
            }
        }
        if (contentValues.containsKey("sysDownloadId")) {
            this.field_sysDownloadId = contentValues.getAsLong("sysDownloadId").longValue();
            if (z16) {
                this.f251749r = true;
            }
        }
        if (contentValues.containsKey("downloaderType")) {
            this.field_downloaderType = contentValues.getAsInteger("downloaderType").intValue();
            if (z16) {
                this.f251750s = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251751t = true;
            }
        }
        if (contentValues.containsKey("downloadUrlHashCode")) {
            this.field_downloadUrlHashCode = contentValues.getAsInteger("downloadUrlHashCode").intValue();
            if (z16) {
                this.f251752u = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME)) {
            this.field_packageName = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            if (z16) {
                this.f251753v = true;
            }
        }
        if (contentValues.containsKey("downloadedSize")) {
            this.field_downloadedSize = contentValues.getAsLong("downloadedSize").longValue();
            if (z16) {
                this.f251754w = true;
            }
        }
        if (contentValues.containsKey("totalSize")) {
            this.field_totalSize = contentValues.getAsLong("totalSize").longValue();
            if (z16) {
                this.f251755x = true;
            }
        }
        if (contentValues.containsKey("autoDownload")) {
            this.field_autoDownload = contentValues.getAsInteger("autoDownload").intValue() != 0;
            if (z16) {
                this.f251756y = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID)) {
            this.field_channelId = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID);
            if (z16) {
                this.f251757z = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("errCode")) {
            this.field_errCode = contentValues.getAsInteger("errCode").intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsLong("startTime").longValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("startSize")) {
            this.field_startSize = contentValues.getAsLong("startSize").longValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("startState")) {
            this.field_startState = contentValues.getAsInteger("startState").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("fromWeApp")) {
            this.field_fromWeApp = contentValues.getAsInteger("fromWeApp").intValue() != 0;
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("downloadInWifi")) {
            this.field_downloadInWifi = contentValues.getAsInteger("downloadInWifi").intValue() != 0;
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            this.field_extInfo = contentValues.getAsString("extInfo");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("finishTime")) {
            this.field_finishTime = contentValues.getAsLong("finishTime").longValue();
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("isSecondDownload")) {
            this.field_isSecondDownload = contentValues.getAsInteger("isSecondDownload").intValue() != 0;
            if (z16) {
                this.f251737J = true;
            }
        }
        if (contentValues.containsKey("fromDownloadApp")) {
            this.field_fromDownloadApp = contentValues.getAsInteger("fromDownloadApp").intValue() != 0;
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("reserveInWifi")) {
            this.field_reserveInWifi = contentValues.getAsInteger("reserveInWifi").intValue() != 0;
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey(TPDownloadProxyEnum.USER_SSID)) {
            this.field_ssid = contentValues.getAsInteger(TPDownloadProxyEnum.USER_SSID).intValue();
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("uiarea")) {
            this.field_uiarea = contentValues.getAsInteger("uiarea").intValue();
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("noticeId")) {
            this.field_noticeId = contentValues.getAsInteger("noticeId").intValue();
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("downloadType")) {
            this.field_downloadType = contentValues.getAsInteger("downloadType").intValue();
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("startScene")) {
            this.field_startScene = contentValues.getAsInteger("startScene").intValue();
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("sectionMd5Byte")) {
            this.field_sectionMd5Byte = contentValues.getAsByteArray("sectionMd5Byte");
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("rawAppId")) {
            this.field_rawAppId = contentValues.getAsString("rawAppId");
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("notificationTitle")) {
            this.field_notificationTitle = contentValues.getAsString("notificationTitle");
            if (z16) {
                this.V = true;
            }
        }
        if (contentValues.containsKey("userSessionId")) {
            this.field_userSessionId = contentValues.getAsString("userSessionId");
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("enableBrotli")) {
            this.field_enableBrotli = contentValues.getAsInteger("enableBrotli").intValue() != 0;
            if (z16) {
                this.X = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
