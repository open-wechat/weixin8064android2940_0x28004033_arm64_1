package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class b8 extends ht4.f0 {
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
    public static final lt4.i0 V;
    public static final int V1;
    public static final String[] W;
    public static final int W1;
    public static final int X;
    public static final ht4.e0 X1;
    public static final int Y;
    public static final kt4.e Y1;
    public static final int Z;

    /* renamed from: l1, reason: collision with root package name */
    public static final int f248506l1;

    /* renamed from: p0, reason: collision with root package name */
    public static final int f248507p0;

    /* renamed from: p1, reason: collision with root package name */
    public static final int f248508p1;

    /* renamed from: q1, reason: collision with root package name */
    public static final int f248509q1;

    /* renamed from: r1, reason: collision with root package name */
    public static final int f248510r1;

    /* renamed from: s1, reason: collision with root package name */
    public static final int f248511s1;

    /* renamed from: t1, reason: collision with root package name */
    public static final int f248512t1;

    /* renamed from: u1, reason: collision with root package name */
    public static final int f248513u1;

    /* renamed from: v1, reason: collision with root package name */
    public static final int f248514v1;

    /* renamed from: w1, reason: collision with root package name */
    public static final int f248515w1;

    /* renamed from: x0, reason: collision with root package name */
    public static final int f248516x0;

    /* renamed from: x1, reason: collision with root package name */
    public static final int f248517x1;

    /* renamed from: y0, reason: collision with root package name */
    public static final int f248518y0;

    /* renamed from: y1, reason: collision with root package name */
    public static final int f248519y1;

    /* renamed from: z1, reason: collision with root package name */
    public static final int f248520z1;
    public String field_appId;
    public boolean field_barBackToWebView;
    public long field_downloadedLength;
    public int field_endFlag;
    public boolean field_hideBanner;
    public int field_isBlock;
    public String field_jsWebUrlDomain;
    public String field_mid;
    public String field_mimetype;
    public String field_musicId;
    public int field_musicType;
    public String field_musicbar_url;
    public String field_originMusicId;
    public double field_playbackRate;
    public String field_protocol;
    public String field_songAlbum;
    public String field_songAlbumLocalPath;
    public int field_songAlbumType;
    public String field_songAlbumUrl;
    public int field_songBgColor;
    public long field_songFileLength;
    public String field_songHAlbumUrl;
    public int field_songId;
    public String field_songLyric;
    public int field_songLyricColor;
    public String field_songMId;
    public String field_songMediaId;
    public String field_songName;
    public String field_songSinger;
    public String field_songSnsAlbumUser;
    public String field_songSnsShareUser;
    public String field_songWapLinkUrl;
    public String field_songWebUrl;
    public long field_songWifiFileLength;
    public String field_songWifiUrl;
    public String field_srcUsername;
    public int field_startTime;
    public long field_updateTime;
    public long field_wifiDownloadedLength;
    public int field_wifiEndFlag;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248522d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248523e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248524f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248525g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248526h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248527i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248528m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f248529n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f248530o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f248531p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f248532q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f248533r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f248534s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f248535t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f248536u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f248537v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f248538w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f248539x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f248540y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f248541z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;

    /* renamed from: J, reason: collision with root package name */
    public boolean f248521J = true;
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

    static {
        lt4.i0 i0Var = new lt4.i0("Music");
        V = i0Var;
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
        W = new String[0];
        X = 1412694560;
        Y = 1568977946;
        Z = 390158079;
        f248507p0 = 57065709;
        f248516x0 = 1075046946;
        f248518y0 = -1607657753;
        f248506l1 = 443797010;
        f248508p1 = -295931082;
        f248509q1 = -896725744;
        f248510r1 = 1535136064;
        f248511s1 = -2052423439;
        f248512t1 = 332889690;
        f248513u1 = 1157940404;
        f248514v1 = 37353653;
        f248515w1 = -786492557;
        f248517x1 = -2061356810;
        f248519y1 = 47086405;
        f248520z1 = 720895044;
        A1 = -1941975312;
        B1 = 93028124;
        C1 = -354369206;
        D1 = 182086135;
        E1 = -1649409177;
        F1 = 343450698;
        G1 = -1500002487;
        H1 = 1400420665;
        I1 = -315078025;
        J1 = -381338388;
        K1 = -153301234;
        L1 = -757004792;
        M1 = 2055238019;
        N1 = -2129294769;
        O1 = -1391167122;
        P1 = -989163880;
        Q1 = 1865736868;
        R1 = -127337090;
        S1 = -169113894;
        T1 = 1355420059;
        U1 = -2028691181;
        V1 = 108104;
        W1 = 108705909;
        X1 = initAutoDBInfo(b8.class);
        Y1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[40];
        String[] strArr = new String[41];
        e0Var.f264827c = strArr;
        strArr[0] = "musicId";
        e0Var.f264828d.put("musicId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "musicId";
        e0Var.f264827c[1] = "originMusicId";
        e0Var.f264828d.put("originMusicId", "TEXT");
        e0Var.f264827c[2] = "musicType";
        e0Var.f264828d.put("musicType", "INTEGER");
        e0Var.f264827c[3] = "downloadedLength";
        e0Var.f264828d.put("downloadedLength", "LONG");
        e0Var.f264827c[4] = "wifiDownloadedLength";
        e0Var.f264828d.put("wifiDownloadedLength", "LONG");
        e0Var.f264827c[5] = "endFlag";
        e0Var.f264828d.put("endFlag", "INTEGER");
        e0Var.f264827c[6] = "wifiEndFlag";
        e0Var.f264828d.put("wifiEndFlag", "INTEGER");
        e0Var.f264827c[7] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[8] = "songId";
        e0Var.f264828d.put("songId", "INTEGER");
        e0Var.f264827c[9] = "songName";
        e0Var.f264828d.put("songName", "TEXT");
        e0Var.f264827c[10] = "songSinger";
        e0Var.f264828d.put("songSinger", "TEXT");
        e0Var.f264827c[11] = "songAlbum";
        e0Var.f264828d.put("songAlbum", "TEXT");
        e0Var.f264827c[12] = "songAlbumType";
        e0Var.f264828d.put("songAlbumType", "INTEGER");
        e0Var.f264827c[13] = "songAlbumUrl";
        e0Var.f264828d.put("songAlbumUrl", "TEXT");
        e0Var.f264827c[14] = "songHAlbumUrl";
        e0Var.f264828d.put("songHAlbumUrl", "TEXT");
        e0Var.f264827c[15] = "songAlbumLocalPath";
        e0Var.f264828d.put("songAlbumLocalPath", "TEXT");
        e0Var.f264827c[16] = "songWifiUrl";
        e0Var.f264828d.put("songWifiUrl", "TEXT");
        e0Var.f264827c[17] = "songWapLinkUrl";
        e0Var.f264828d.put("songWapLinkUrl", "TEXT");
        e0Var.f264827c[18] = "songWebUrl";
        e0Var.f264828d.put("songWebUrl", "TEXT");
        e0Var.f264827c[19] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[20] = "songMediaId";
        e0Var.f264828d.put("songMediaId", "TEXT");
        e0Var.f264827c[21] = "songSnsAlbumUser";
        e0Var.f264828d.put("songSnsAlbumUser", "TEXT");
        e0Var.f264827c[22] = "songSnsShareUser";
        e0Var.f264828d.put("songSnsShareUser", "TEXT");
        e0Var.f264827c[23] = "songLyric";
        e0Var.f264828d.put("songLyric", "TEXT");
        e0Var.f264827c[24] = "songBgColor";
        e0Var.f264828d.put("songBgColor", "INTEGER");
        e0Var.f264827c[25] = "songLyricColor";
        e0Var.f264828d.put("songLyricColor", "INTEGER");
        e0Var.f264827c[26] = "songFileLength";
        e0Var.f264828d.put("songFileLength", "LONG");
        e0Var.f264827c[27] = "songWifiFileLength";
        e0Var.f264828d.put("songWifiFileLength", "LONG");
        e0Var.f264827c[28] = "hideBanner";
        e0Var.f264828d.put("hideBanner", "INTEGER");
        e0Var.f264827c[29] = "jsWebUrlDomain";
        e0Var.f264828d.put("jsWebUrlDomain", "TEXT");
        e0Var.f264827c[30] = "isBlock";
        e0Var.f264828d.put("isBlock", "INTEGER");
        e0Var.f264827c[31] = "startTime";
        e0Var.f264828d.put("startTime", "INTEGER");
        e0Var.f264827c[32] = "mimetype";
        e0Var.f264828d.put("mimetype", "TEXT");
        e0Var.f264827c[33] = "protocol";
        e0Var.f264828d.put("protocol", "TEXT");
        e0Var.f264827c[34] = "barBackToWebView";
        e0Var.f264828d.put("barBackToWebView", "INTEGER");
        e0Var.f264827c[35] = "musicbar_url";
        e0Var.f264828d.put("musicbar_url", "TEXT");
        e0Var.f264827c[36] = "srcUsername";
        e0Var.f264828d.put("srcUsername", "TEXT");
        e0Var.f264827c[37] = "playbackRate";
        e0Var.f264828d.put("playbackRate", "DOUBLE");
        e0Var.f264827c[38] = "songMId";
        e0Var.f264828d.put("songMId", "TEXT");
        e0Var.f264827c[39] = "mid";
        e0Var.f264828d.put("mid", "TEXT");
        e0Var.f264827c[40] = "rowid";
        e0Var.f264829e = " musicId TEXT PRIMARY KEY ,  originMusicId TEXT,  musicType INTEGER,  downloadedLength LONG,  wifiDownloadedLength LONG,  endFlag INTEGER,  wifiEndFlag INTEGER,  updateTime LONG,  songId INTEGER,  songName TEXT,  songSinger TEXT,  songAlbum TEXT,  songAlbumType INTEGER,  songAlbumUrl TEXT,  songHAlbumUrl TEXT,  songAlbumLocalPath TEXT,  songWifiUrl TEXT,  songWapLinkUrl TEXT,  songWebUrl TEXT,  appId TEXT,  songMediaId TEXT,  songSnsAlbumUser TEXT,  songSnsShareUser TEXT,  songLyric TEXT,  songBgColor INTEGER,  songLyricColor INTEGER,  songFileLength LONG,  songWifiFileLength LONG,  hideBanner INTEGER,  jsWebUrlDomain TEXT,  isBlock INTEGER,  startTime INTEGER,  mimetype TEXT,  protocol TEXT,  barBackToWebView INTEGER,  musicbar_url TEXT,  srcUsername TEXT,  playbackRate DOUBLE,  songMId TEXT,  mid TEXT";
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
            if (X == iHashCode) {
                try {
                    this.field_musicId = cursor.getString(i16);
                    this.f248522d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_originMusicId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_musicType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248507p0 == iHashCode) {
                try {
                    this.field_downloadedLength = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248516x0 == iHashCode) {
                try {
                    this.field_wifiDownloadedLength = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248518y0 == iHashCode) {
                try {
                    this.field_endFlag = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248506l1 == iHashCode) {
                try {
                    this.field_wifiEndFlag = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248508p1 == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248509q1 == iHashCode) {
                try {
                    this.field_songId = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248510r1 == iHashCode) {
                try {
                    this.field_songName = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248511s1 == iHashCode) {
                try {
                    this.field_songSinger = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248512t1 == iHashCode) {
                try {
                    this.field_songAlbum = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248513u1 == iHashCode) {
                try {
                    this.field_songAlbumType = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248514v1 == iHashCode) {
                try {
                    this.field_songAlbumUrl = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248515w1 == iHashCode) {
                try {
                    this.field_songHAlbumUrl = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248517x1 == iHashCode) {
                try {
                    this.field_songAlbumLocalPath = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248519y1 == iHashCode) {
                try {
                    this.field_songWifiUrl = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248520z1 == iHashCode) {
                try {
                    this.field_songWapLinkUrl = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_songWebUrl = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_songMediaId = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_songSnsAlbumUser = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_songSnsShareUser = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_songLyric = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_songBgColor = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_songLyricColor = cursor.getInt(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_songFileLength = cursor.getLong(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_songWifiFileLength = cursor.getLong(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hideBanner = z16;
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_jsWebUrlDomain = cursor.getString(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_isBlock = cursor.getInt(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_startTime = cursor.getInt(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_mimetype = cursor.getString(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_protocol = cursor.getString(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_barBackToWebView = z16;
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_musicbar_url = cursor.getString(i16);
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_srcUsername = cursor.getString(i16);
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_playbackRate = cursor.getDouble(i16);
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_songMId = cursor.getString(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_mid = cursor.getString(i16);
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMusic", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248522d) {
            contentValues.put("musicId", this.field_musicId);
        }
        if (this.f248523e) {
            contentValues.put("originMusicId", this.field_originMusicId);
        }
        if (this.f248524f) {
            contentValues.put("musicType", Integer.valueOf(this.field_musicType));
        }
        if (this.f248525g) {
            contentValues.put("downloadedLength", Long.valueOf(this.field_downloadedLength));
        }
        if (this.f248526h) {
            contentValues.put("wifiDownloadedLength", Long.valueOf(this.field_wifiDownloadedLength));
        }
        if (this.f248527i) {
            contentValues.put("endFlag", Integer.valueOf(this.field_endFlag));
        }
        if (this.f248528m) {
            contentValues.put("wifiEndFlag", Integer.valueOf(this.field_wifiEndFlag));
        }
        if (this.f248529n) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f248530o) {
            contentValues.put("songId", Integer.valueOf(this.field_songId));
        }
        if (this.f248531p) {
            contentValues.put("songName", this.field_songName);
        }
        if (this.f248532q) {
            contentValues.put("songSinger", this.field_songSinger);
        }
        if (this.f248533r) {
            contentValues.put("songAlbum", this.field_songAlbum);
        }
        if (this.f248534s) {
            contentValues.put("songAlbumType", Integer.valueOf(this.field_songAlbumType));
        }
        if (this.f248535t) {
            contentValues.put("songAlbumUrl", this.field_songAlbumUrl);
        }
        if (this.f248536u) {
            contentValues.put("songHAlbumUrl", this.field_songHAlbumUrl);
        }
        if (this.f248537v) {
            contentValues.put("songAlbumLocalPath", this.field_songAlbumLocalPath);
        }
        if (this.f248538w) {
            contentValues.put("songWifiUrl", this.field_songWifiUrl);
        }
        if (this.f248539x) {
            contentValues.put("songWapLinkUrl", this.field_songWapLinkUrl);
        }
        if (this.f248540y) {
            contentValues.put("songWebUrl", this.field_songWebUrl);
        }
        if (this.f248541z) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.A) {
            contentValues.put("songMediaId", this.field_songMediaId);
        }
        if (this.B) {
            contentValues.put("songSnsAlbumUser", this.field_songSnsAlbumUser);
        }
        if (this.C) {
            contentValues.put("songSnsShareUser", this.field_songSnsShareUser);
        }
        if (this.D) {
            contentValues.put("songLyric", this.field_songLyric);
        }
        if (this.E) {
            contentValues.put("songBgColor", Integer.valueOf(this.field_songBgColor));
        }
        if (this.F) {
            contentValues.put("songLyricColor", Integer.valueOf(this.field_songLyricColor));
        }
        if (this.G) {
            contentValues.put("songFileLength", Long.valueOf(this.field_songFileLength));
        }
        if (this.H) {
            contentValues.put("songWifiFileLength", Long.valueOf(this.field_songWifiFileLength));
        }
        if (this.I) {
            if (this.field_hideBanner) {
                contentValues.put("hideBanner", (Integer) 1);
            } else {
                contentValues.put("hideBanner", (Integer) 0);
            }
        }
        if (this.f248521J) {
            contentValues.put("jsWebUrlDomain", this.field_jsWebUrlDomain);
        }
        if (this.K) {
            contentValues.put("isBlock", Integer.valueOf(this.field_isBlock));
        }
        if (this.L) {
            contentValues.put("startTime", Integer.valueOf(this.field_startTime));
        }
        if (this.M) {
            contentValues.put("mimetype", this.field_mimetype);
        }
        if (this.N) {
            contentValues.put("protocol", this.field_protocol);
        }
        if (this.P) {
            if (this.field_barBackToWebView) {
                contentValues.put("barBackToWebView", (Integer) 1);
            } else {
                contentValues.put("barBackToWebView", (Integer) 0);
            }
        }
        if (this.Q) {
            contentValues.put("musicbar_url", this.field_musicbar_url);
        }
        if (this.R) {
            contentValues.put("srcUsername", this.field_srcUsername);
        }
        if (this.S) {
            contentValues.put("playbackRate", Double.valueOf(this.field_playbackRate));
        }
        if (this.T) {
            contentValues.put("songMId", this.field_songMId);
        }
        if (this.U) {
            contentValues.put("mid", this.field_mid);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMusic", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS Music ( ");
        ht4.e0 e0Var = X1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : W) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMusic", "createTableSql %s", str2);
            i0Var.i("Music", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "Music", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMusic", "updateTableSql %s", str3);
            i0Var.i("Music", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMusic", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return X1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return Y1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_musicId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return V;
    }

    @Override // ht4.f0
    public String getTableName() {
        return V.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("musicId")) {
            this.field_musicId = contentValues.getAsString("musicId");
            if (z16) {
                this.f248522d = true;
            }
        }
        if (contentValues.containsKey("originMusicId")) {
            this.field_originMusicId = contentValues.getAsString("originMusicId");
            if (z16) {
                this.f248523e = true;
            }
        }
        if (contentValues.containsKey("musicType")) {
            this.field_musicType = contentValues.getAsInteger("musicType").intValue();
            if (z16) {
                this.f248524f = true;
            }
        }
        if (contentValues.containsKey("downloadedLength")) {
            this.field_downloadedLength = contentValues.getAsLong("downloadedLength").longValue();
            if (z16) {
                this.f248525g = true;
            }
        }
        if (contentValues.containsKey("wifiDownloadedLength")) {
            this.field_wifiDownloadedLength = contentValues.getAsLong("wifiDownloadedLength").longValue();
            if (z16) {
                this.f248526h = true;
            }
        }
        if (contentValues.containsKey("endFlag")) {
            this.field_endFlag = contentValues.getAsInteger("endFlag").intValue();
            if (z16) {
                this.f248527i = true;
            }
        }
        if (contentValues.containsKey("wifiEndFlag")) {
            this.field_wifiEndFlag = contentValues.getAsInteger("wifiEndFlag").intValue();
            if (z16) {
                this.f248528m = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f248529n = true;
            }
        }
        if (contentValues.containsKey("songId")) {
            this.field_songId = contentValues.getAsInteger("songId").intValue();
            if (z16) {
                this.f248530o = true;
            }
        }
        if (contentValues.containsKey("songName")) {
            this.field_songName = contentValues.getAsString("songName");
            if (z16) {
                this.f248531p = true;
            }
        }
        if (contentValues.containsKey("songSinger")) {
            this.field_songSinger = contentValues.getAsString("songSinger");
            if (z16) {
                this.f248532q = true;
            }
        }
        if (contentValues.containsKey("songAlbum")) {
            this.field_songAlbum = contentValues.getAsString("songAlbum");
            if (z16) {
                this.f248533r = true;
            }
        }
        if (contentValues.containsKey("songAlbumType")) {
            this.field_songAlbumType = contentValues.getAsInteger("songAlbumType").intValue();
            if (z16) {
                this.f248534s = true;
            }
        }
        if (contentValues.containsKey("songAlbumUrl")) {
            this.field_songAlbumUrl = contentValues.getAsString("songAlbumUrl");
            if (z16) {
                this.f248535t = true;
            }
        }
        if (contentValues.containsKey("songHAlbumUrl")) {
            this.field_songHAlbumUrl = contentValues.getAsString("songHAlbumUrl");
            if (z16) {
                this.f248536u = true;
            }
        }
        if (contentValues.containsKey("songAlbumLocalPath")) {
            this.field_songAlbumLocalPath = contentValues.getAsString("songAlbumLocalPath");
            if (z16) {
                this.f248537v = true;
            }
        }
        if (contentValues.containsKey("songWifiUrl")) {
            this.field_songWifiUrl = contentValues.getAsString("songWifiUrl");
            if (z16) {
                this.f248538w = true;
            }
        }
        if (contentValues.containsKey("songWapLinkUrl")) {
            this.field_songWapLinkUrl = contentValues.getAsString("songWapLinkUrl");
            if (z16) {
                this.f248539x = true;
            }
        }
        if (contentValues.containsKey("songWebUrl")) {
            this.field_songWebUrl = contentValues.getAsString("songWebUrl");
            if (z16) {
                this.f248540y = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f248541z = true;
            }
        }
        if (contentValues.containsKey("songMediaId")) {
            this.field_songMediaId = contentValues.getAsString("songMediaId");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("songSnsAlbumUser")) {
            this.field_songSnsAlbumUser = contentValues.getAsString("songSnsAlbumUser");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("songSnsShareUser")) {
            this.field_songSnsShareUser = contentValues.getAsString("songSnsShareUser");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("songLyric")) {
            this.field_songLyric = contentValues.getAsString("songLyric");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("songBgColor")) {
            this.field_songBgColor = contentValues.getAsInteger("songBgColor").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("songLyricColor")) {
            this.field_songLyricColor = contentValues.getAsInteger("songLyricColor").intValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("songFileLength")) {
            this.field_songFileLength = contentValues.getAsLong("songFileLength").longValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("songWifiFileLength")) {
            this.field_songWifiFileLength = contentValues.getAsLong("songWifiFileLength").longValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("hideBanner")) {
            this.field_hideBanner = contentValues.getAsInteger("hideBanner").intValue() != 0;
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("jsWebUrlDomain")) {
            this.field_jsWebUrlDomain = contentValues.getAsString("jsWebUrlDomain");
            if (z16) {
                this.f248521J = true;
            }
        }
        if (contentValues.containsKey("isBlock")) {
            this.field_isBlock = contentValues.getAsInteger("isBlock").intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("startTime")) {
            this.field_startTime = contentValues.getAsInteger("startTime").intValue();
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("mimetype")) {
            this.field_mimetype = contentValues.getAsString("mimetype");
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("protocol")) {
            this.field_protocol = contentValues.getAsString("protocol");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("barBackToWebView")) {
            this.field_barBackToWebView = contentValues.getAsInteger("barBackToWebView").intValue() != 0;
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("musicbar_url")) {
            this.field_musicbar_url = contentValues.getAsString("musicbar_url");
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("srcUsername")) {
            this.field_srcUsername = contentValues.getAsString("srcUsername");
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("playbackRate")) {
            this.field_playbackRate = contentValues.getAsDouble("playbackRate").doubleValue();
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("songMId")) {
            this.field_songMId = contentValues.getAsString("songMId");
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("mid")) {
            this.field_mid = contentValues.getAsString("mid");
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
