package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class q4 extends ht4.f0 {
    public static final lt4.i0 G;
    public static final lt4.a H;
    public static final String[] I;

    /* renamed from: J */
    public static final int f251969J;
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
    public static final int f251970l1;

    /* renamed from: p0 */
    public static final int f251971p0;

    /* renamed from: p1 */
    public static final int f251972p1;

    /* renamed from: q1 */
    public static final int f251973q1;

    /* renamed from: r1 */
    public static final int f251974r1;

    /* renamed from: s1 */
    public static final int f251975s1;

    /* renamed from: t1 */
    public static final int f251976t1;

    /* renamed from: u1 */
    public static final int f251977u1;

    /* renamed from: v1 */
    public static final int f251978v1;

    /* renamed from: w1 */
    public static final ht4.e0 f251979w1;

    /* renamed from: x0 */
    public static final int f251980x0;

    /* renamed from: x1 */
    public static final kt4.e f251981x1;

    /* renamed from: y0 */
    public static final int f251982y0;
    public int field_audioBitrate;
    public long field_cacheSize;
    public String field_decodeKey;
    public int field_duration;
    public int field_dynamicRangeType;
    public long field_feedId;
    public String field_fileFormat;
    public long field_firstStagePreloadSize;
    public int field_frameRate;
    public boolean field_hasPlayed;
    public boolean field_isHlsSpec;
    public String field_mediaId;
    public boolean field_moovReady;
    public String field_netProfile;
    public String field_originMediaId;
    public int field_playCount;
    public float field_playProgress;
    public int field_reqFormat;
    public int field_state;
    public long field_totalSize;
    public int field_twoStagePreloadPercent;
    public long field_updateTime;
    public String field_url;
    public String field_urlToken;
    public int field_videoBitrate;
    public int field_videoCodecId;

    /* renamed from: d */
    public boolean f251983d = true;

    /* renamed from: e */
    public boolean f251984e = true;

    /* renamed from: f */
    public boolean f251985f = true;

    /* renamed from: g */
    public boolean f251986g = true;

    /* renamed from: h */
    public boolean f251987h = true;

    /* renamed from: i */
    public boolean f251988i = true;

    /* renamed from: m */
    public boolean f251989m = true;

    /* renamed from: n */
    public boolean f251990n = true;

    /* renamed from: o */
    public boolean f251991o = true;

    /* renamed from: p */
    public boolean f251992p = true;

    /* renamed from: q */
    public boolean f251993q = true;

    /* renamed from: r */
    public boolean f251994r = true;

    /* renamed from: s */
    public boolean f251995s = true;

    /* renamed from: t */
    public boolean f251996t = true;

    /* renamed from: u */
    public boolean f251997u = true;

    /* renamed from: v */
    public boolean f251998v = true;

    /* renamed from: w */
    public boolean f251999w = true;

    /* renamed from: x */
    public boolean f252000x = true;

    /* renamed from: y */
    public boolean f252001y = true;

    /* renamed from: z */
    public boolean f252002z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderMediaCacheInfoV4");
        G = i0Var;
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
        H = new lt4.a(d4.COL_UPDATETIME, "long", tableName, "");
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
        I = new String[]{"CREATE INDEX IF NOT EXISTS Finder_MediaCache_media_id ON FinderMediaCacheInfoV4(mediaId)", "CREATE INDEX IF NOT EXISTS Finder_MediaCache_state_v4 ON FinderMediaCacheInfoV4(state)", "CREATE INDEX IF NOT EXISTS Finder_MediaCache_origin_media_id_v4 ON FinderMediaCacheInfoV4(originMediaId)", "CREATE INDEX IF NOT EXISTS Finder_MediaCache_fileFormat_v4 ON FinderMediaCacheInfoV4(fileFormat)", "CREATE INDEX IF NOT EXISTS Finder_MediaCache_updateTime_v4 ON FinderMediaCacheInfoV4(updateTime)", "CREATE INDEX IF NOT EXISTS Finder_MediaCache_feedId_v4 ON FinderMediaCacheInfoV4(feedId)"};
        f251969J = 940773407;
        K = 116079;
        L = -577311387;
        M = -553618781;
        N = 109757585;
        P = -366002675;
        Q = -642437579;
        R = 1097056793;
        S = 1424870547;
        T = -295931082;
        U = -374854630;
        V = -249426318;
        W = -1688626505;
        X = 545057773;
        Y = -1992012396;
        Z = -980479542;
        f251971p0 = 515188113;
        f251980x0 = -1903512005;
        f251982y0 = -648159924;
        f251970l1 = 505343128;
        f251972p1 = 794689238;
        f251973q1 = 432060352;
        f251974r1 = 577701532;
        f251975s1 = 1384859310;
        f251976t1 = -1701888639;
        f251977u1 = -1278410919;
        f251978v1 = 108705909;
        f251979w1 = initAutoDBInfo(q4.class);
        f251981x1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[26];
        String[] strArr = new String[27];
        e0Var.f264827c = strArr;
        strArr[0] = "mediaId";
        e0Var.f264828d.put("mediaId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "mediaId";
        e0Var.f264827c[1] = "url";
        e0Var.f264828d.put("url", "TEXT");
        e0Var.f264827c[2] = "totalSize";
        e0Var.f264828d.put("totalSize", "LONG");
        e0Var.f264827c[3] = "cacheSize";
        e0Var.f264828d.put("cacheSize", "LONG");
        e0Var.f264827c[4] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[5] = "hasPlayed";
        e0Var.f264828d.put("hasPlayed", "INTEGER");
        e0Var.f264827c[6] = "reqFormat";
        e0Var.f264828d.put("reqFormat", "INTEGER default '-1' ");
        e0Var.f264827c[7] = "originMediaId";
        e0Var.f264828d.put("originMediaId", "TEXT");
        e0Var.f264827c[8] = "fileFormat";
        e0Var.f264828d.put("fileFormat", "TEXT");
        e0Var.f264827c[9] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[10] = "moovReady";
        e0Var.f264828d.put("moovReady", "INTEGER default 'false' ");
        e0Var.f264827c[11] = "videoBitrate";
        e0Var.f264828d.put("videoBitrate", "INTEGER default '0' ");
        e0Var.f264827c[12] = "audioBitrate";
        e0Var.f264828d.put("audioBitrate", "INTEGER default '0' ");
        e0Var.f264827c[13] = "frameRate";
        e0Var.f264828d.put("frameRate", "INTEGER default '0' ");
        e0Var.f264827c[14] = "duration";
        e0Var.f264828d.put("duration", "INTEGER default '0' ");
        e0Var.f264827c[15] = "urlToken";
        e0Var.f264828d.put("urlToken", "TEXT default '' ");
        e0Var.f264827c[16] = "decodeKey";
        e0Var.f264828d.put("decodeKey", "TEXT default '' ");
        e0Var.f264827c[17] = "playCount";
        e0Var.f264828d.put("playCount", "INTEGER default '0' ");
        e0Var.f264827c[18] = "netProfile";
        e0Var.f264828d.put("netProfile", "TEXT default '' ");
        e0Var.f264827c[19] = "dynamicRangeType";
        e0Var.f264828d.put("dynamicRangeType", "INTEGER default '0' ");
        e0Var.f264827c[20] = "videoCodecId";
        e0Var.f264828d.put("videoCodecId", "INTEGER default '0' ");
        e0Var.f264827c[21] = "isHlsSpec";
        e0Var.f264828d.put("isHlsSpec", "INTEGER default '0' ");
        e0Var.f264827c[22] = "firstStagePreloadSize";
        e0Var.f264828d.put("firstStagePreloadSize", "LONG");
        e0Var.f264827c[23] = "twoStagePreloadPercent";
        e0Var.f264828d.put("twoStagePreloadPercent", "INTEGER");
        e0Var.f264827c[24] = "playProgress";
        e0Var.f264828d.put("playProgress", "FLOAT default '0' ");
        e0Var.f264827c[25] = "feedId";
        e0Var.f264828d.put("feedId", "LONG");
        e0Var.f264827c[26] = "rowid";
        e0Var.f264829e = " mediaId TEXT PRIMARY KEY ,  url TEXT,  totalSize LONG,  cacheSize LONG,  state INTEGER,  hasPlayed INTEGER,  reqFormat INTEGER default '-1' ,  originMediaId TEXT,  fileFormat TEXT,  updateTime LONG,  moovReady INTEGER default 'false' ,  videoBitrate INTEGER default '0' ,  audioBitrate INTEGER default '0' ,  frameRate INTEGER default '0' ,  duration INTEGER default '0' ,  urlToken TEXT default '' ,  decodeKey TEXT default '' ,  playCount INTEGER default '0' ,  netProfile TEXT default '' ,  dynamicRangeType INTEGER default '0' ,  videoCodecId INTEGER default '0' ,  isHlsSpec INTEGER default '0' ,  firstStagePreloadSize LONG,  twoStagePreloadPercent INTEGER,  playProgress FLOAT default '0' ,  feedId LONG";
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
            if (f251969J == iHashCode) {
                try {
                    this.field_mediaId = cursor.getString(i16);
                    this.f251983d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_totalSize = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_cacheSize = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hasPlayed = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_reqFormat = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_originMediaId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_fileFormat = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_moovReady = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_videoBitrate = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_audioBitrate = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_frameRate = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_duration = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_urlToken = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251971p0 == iHashCode) {
                try {
                    this.field_decodeKey = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251980x0 == iHashCode) {
                try {
                    this.field_playCount = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251982y0 == iHashCode) {
                try {
                    this.field_netProfile = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251970l1 == iHashCode) {
                try {
                    this.field_dynamicRangeType = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251972p1 == iHashCode) {
                try {
                    this.field_videoCodecId = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251973q1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isHlsSpec = z16;
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251974r1 == iHashCode) {
                try {
                    this.field_firstStagePreloadSize = cursor.getLong(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251975s1 == iHashCode) {
                try {
                    this.field_twoStagePreloadPercent = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251976t1 == iHashCode) {
                try {
                    this.field_playProgress = cursor.getFloat(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251977u1 == iHashCode) {
                try {
                    this.field_feedId = cursor.getLong(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251978v1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251983d) {
            contentValues.put("mediaId", this.field_mediaId);
        }
        if (this.f251984e) {
            contentValues.put("url", this.field_url);
        }
        if (this.f251985f) {
            contentValues.put("totalSize", Long.valueOf(this.field_totalSize));
        }
        if (this.f251986g) {
            contentValues.put("cacheSize", Long.valueOf(this.field_cacheSize));
        }
        if (this.f251987h) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f251988i) {
            if (this.field_hasPlayed) {
                contentValues.put("hasPlayed", (Integer) 1);
            } else {
                contentValues.put("hasPlayed", (Integer) 0);
            }
        }
        if (this.f251989m) {
            contentValues.put("reqFormat", Integer.valueOf(this.field_reqFormat));
        }
        if (this.f251990n) {
            contentValues.put("originMediaId", this.field_originMediaId);
        }
        if (this.f251991o) {
            contentValues.put("fileFormat", this.field_fileFormat);
        }
        if (this.f251992p) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f251993q) {
            if (this.field_moovReady) {
                contentValues.put("moovReady", (Integer) 1);
            } else {
                contentValues.put("moovReady", (Integer) 0);
            }
        }
        if (this.f251994r) {
            contentValues.put("videoBitrate", Integer.valueOf(this.field_videoBitrate));
        }
        if (this.f251995s) {
            contentValues.put("audioBitrate", Integer.valueOf(this.field_audioBitrate));
        }
        if (this.f251996t) {
            contentValues.put("frameRate", Integer.valueOf(this.field_frameRate));
        }
        if (this.f251997u) {
            contentValues.put("duration", Integer.valueOf(this.field_duration));
        }
        if (this.field_urlToken == null) {
            this.field_urlToken = "";
        }
        if (this.f251998v) {
            contentValues.put("urlToken", this.field_urlToken);
        }
        if (this.field_decodeKey == null) {
            this.field_decodeKey = "";
        }
        if (this.f251999w) {
            contentValues.put("decodeKey", this.field_decodeKey);
        }
        if (this.f252000x) {
            contentValues.put("playCount", Integer.valueOf(this.field_playCount));
        }
        if (this.field_netProfile == null) {
            this.field_netProfile = "";
        }
        if (this.f252001y) {
            contentValues.put("netProfile", this.field_netProfile);
        }
        if (this.f252002z) {
            contentValues.put("dynamicRangeType", Integer.valueOf(this.field_dynamicRangeType));
        }
        if (this.A) {
            contentValues.put("videoCodecId", Integer.valueOf(this.field_videoCodecId));
        }
        if (this.B) {
            if (this.field_isHlsSpec) {
                contentValues.put("isHlsSpec", (Integer) 1);
            } else {
                contentValues.put("isHlsSpec", (Integer) 0);
            }
        }
        if (this.C) {
            contentValues.put("firstStagePreloadSize", Long.valueOf(this.field_firstStagePreloadSize));
        }
        if (this.D) {
            contentValues.put("twoStagePreloadPercent", Integer.valueOf(this.field_twoStagePreloadPercent));
        }
        if (this.E) {
            contentValues.put("playProgress", Float.valueOf(this.field_playProgress));
        }
        if (this.F) {
            contentValues.put("feedId", Long.valueOf(this.field_feedId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderMediaCacheInfoV4 ( ");
        ht4.e0 e0Var = f251979w1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : I) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", "createTableSql %s", str2);
            i0Var.i("FinderMediaCacheInfoV4", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderMediaCacheInfoV4", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", "updateTableSql %s", str3);
            i0Var.i("FinderMediaCacheInfoV4", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderMediaCacheInfoV4", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251979w1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251981x1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_mediaId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return G;
    }

    @Override // ht4.f0
    public String getTableName() {
        return G.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("mediaId")) {
            this.field_mediaId = contentValues.getAsString("mediaId");
            if (z16) {
                this.f251983d = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f251984e = true;
            }
        }
        if (contentValues.containsKey("totalSize")) {
            this.field_totalSize = contentValues.getAsLong("totalSize").longValue();
            if (z16) {
                this.f251985f = true;
            }
        }
        if (contentValues.containsKey("cacheSize")) {
            this.field_cacheSize = contentValues.getAsLong("cacheSize").longValue();
            if (z16) {
                this.f251986g = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f251987h = true;
            }
        }
        if (contentValues.containsKey("hasPlayed")) {
            this.field_hasPlayed = contentValues.getAsInteger("hasPlayed").intValue() != 0;
            if (z16) {
                this.f251988i = true;
            }
        }
        if (contentValues.containsKey("reqFormat")) {
            this.field_reqFormat = contentValues.getAsInteger("reqFormat").intValue();
            if (z16) {
                this.f251989m = true;
            }
        }
        if (contentValues.containsKey("originMediaId")) {
            this.field_originMediaId = contentValues.getAsString("originMediaId");
            if (z16) {
                this.f251990n = true;
            }
        }
        if (contentValues.containsKey("fileFormat")) {
            this.field_fileFormat = contentValues.getAsString("fileFormat");
            if (z16) {
                this.f251991o = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f251992p = true;
            }
        }
        if (contentValues.containsKey("moovReady")) {
            this.field_moovReady = contentValues.getAsInteger("moovReady").intValue() != 0;
            if (z16) {
                this.f251993q = true;
            }
        }
        if (contentValues.containsKey("videoBitrate")) {
            this.field_videoBitrate = contentValues.getAsInteger("videoBitrate").intValue();
            if (z16) {
                this.f251994r = true;
            }
        }
        if (contentValues.containsKey("audioBitrate")) {
            this.field_audioBitrate = contentValues.getAsInteger("audioBitrate").intValue();
            if (z16) {
                this.f251995s = true;
            }
        }
        if (contentValues.containsKey("frameRate")) {
            this.field_frameRate = contentValues.getAsInteger("frameRate").intValue();
            if (z16) {
                this.f251996t = true;
            }
        }
        if (contentValues.containsKey("duration")) {
            this.field_duration = contentValues.getAsInteger("duration").intValue();
            if (z16) {
                this.f251997u = true;
            }
        }
        if (contentValues.containsKey("urlToken")) {
            this.field_urlToken = contentValues.getAsString("urlToken");
            if (z16) {
                this.f251998v = true;
            }
        }
        if (contentValues.containsKey("decodeKey")) {
            this.field_decodeKey = contentValues.getAsString("decodeKey");
            if (z16) {
                this.f251999w = true;
            }
        }
        if (contentValues.containsKey("playCount")) {
            this.field_playCount = contentValues.getAsInteger("playCount").intValue();
            if (z16) {
                this.f252000x = true;
            }
        }
        if (contentValues.containsKey("netProfile")) {
            this.field_netProfile = contentValues.getAsString("netProfile");
            if (z16) {
                this.f252001y = true;
            }
        }
        if (contentValues.containsKey("dynamicRangeType")) {
            this.field_dynamicRangeType = contentValues.getAsInteger("dynamicRangeType").intValue();
            if (z16) {
                this.f252002z = true;
            }
        }
        if (contentValues.containsKey("videoCodecId")) {
            this.field_videoCodecId = contentValues.getAsInteger("videoCodecId").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("isHlsSpec")) {
            this.field_isHlsSpec = contentValues.getAsInteger("isHlsSpec").intValue() != 0;
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("firstStagePreloadSize")) {
            this.field_firstStagePreloadSize = contentValues.getAsLong("firstStagePreloadSize").longValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("twoStagePreloadPercent")) {
            this.field_twoStagePreloadPercent = contentValues.getAsInteger("twoStagePreloadPercent").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("playProgress")) {
            this.field_playProgress = contentValues.getAsFloat("playProgress").floatValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("feedId")) {
            this.field_feedId = contentValues.getAsLong("feedId").longValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
