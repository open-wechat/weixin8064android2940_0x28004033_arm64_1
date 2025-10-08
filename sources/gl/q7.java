package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class q7 extends ht4.f0 {
    public static final String[] A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f252022J;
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
    public static final ht4.e0 W;
    public static final kt4.e X;

    /* renamed from: z */
    public static final lt4.i0 f252023z;
    public int field_audioBitrate;
    public long field_cacheSize;
    public int field_codecFormat;
    public String field_decodeKey;
    public int field_duration;
    public int field_dynamicRangeType;
    public int field_frameRate;
    public boolean field_hasPlayed;
    public String field_mediaId;
    public boolean field_moovReady;
    public String field_netProfile;
    public String field_originMediaId;
    public String field_specFormat;
    public int field_state;
    public long field_totalSize;
    public long field_updateTime;
    public String field_url;
    public String field_urlToken;
    public int field_videoBitrate;

    /* renamed from: d */
    public boolean f252024d = true;

    /* renamed from: e */
    public boolean f252025e = true;

    /* renamed from: f */
    public boolean f252026f = true;

    /* renamed from: g */
    public boolean f252027g = true;

    /* renamed from: h */
    public boolean f252028h = true;

    /* renamed from: i */
    public boolean f252029i = true;

    /* renamed from: m */
    public boolean f252030m = true;

    /* renamed from: n */
    public boolean f252031n = true;

    /* renamed from: o */
    public boolean f252032o = true;

    /* renamed from: p */
    public boolean f252033p = true;

    /* renamed from: q */
    public boolean f252034q = true;

    /* renamed from: r */
    public boolean f252035r = true;

    /* renamed from: s */
    public boolean f252036s = true;

    /* renamed from: t */
    public boolean f252037t = true;

    /* renamed from: u */
    public boolean f252038u = true;

    /* renamed from: v */
    public boolean f252039v = true;

    /* renamed from: w */
    public boolean f252040w = true;

    /* renamed from: x */
    public boolean f252041x = true;

    /* renamed from: y */
    public boolean f252042y = true;

    static {
        lt4.i0 i0Var = new lt4.i0("MMPlayerMediaInfoDbCache");
        f252023z = i0Var;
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
        A = new String[]{"CREATE INDEX IF NOT EXISTS MMPlayer_MediaIndo_id ON MMPlayerMediaInfoDbCache(mediaId)", "CREATE INDEX IF NOT EXISTS MMPlayer_MediaIndo_state ON MMPlayerMediaInfoDbCache(state)", "CREATE INDEX IF NOT EXISTS MMPlayer_MediaIndo_origin_media_id ON MMPlayerMediaInfoDbCache(originMediaId)", "CREATE INDEX IF NOT EXISTS MMPlayer_MediaIndo_specFormat ON MMPlayerMediaInfoDbCache(specFormat)", "CREATE INDEX IF NOT EXISTS MMPlayer_MediaIndo_updateTime ON MMPlayerMediaInfoDbCache(updateTime)"};
        B = 940773407;
        C = 116079;
        D = -577311387;
        E = -553618781;
        F = 109757585;
        G = -366002675;
        H = 1504250797;
        I = 1097056793;
        f252022J = -1986862190;
        K = -295931082;
        L = -374854630;
        M = -249426318;
        N = -1688626505;
        P = 545057773;
        Q = -1992012396;
        R = -980479542;
        S = 515188113;
        T = -648159924;
        U = 505343128;
        V = 108705909;
        W = initAutoDBInfo(q7.class);
        X = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[19];
        String[] strArr = new String[20];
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
        e0Var.f264827c[6] = "codecFormat";
        e0Var.f264828d.put("codecFormat", "INTEGER default '-1' ");
        e0Var.f264827c[7] = "originMediaId";
        e0Var.f264828d.put("originMediaId", "TEXT");
        e0Var.f264827c[8] = "specFormat";
        e0Var.f264828d.put("specFormat", "TEXT");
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
        e0Var.f264827c[17] = "netProfile";
        e0Var.f264828d.put("netProfile", "TEXT default '' ");
        e0Var.f264827c[18] = "dynamicRangeType";
        e0Var.f264828d.put("dynamicRangeType", "INTEGER default '0' ");
        e0Var.f264827c[19] = "rowid";
        e0Var.f264829e = " mediaId TEXT PRIMARY KEY ,  url TEXT,  totalSize LONG,  cacheSize LONG,  state INTEGER,  hasPlayed INTEGER,  codecFormat INTEGER default '-1' ,  originMediaId TEXT,  specFormat TEXT,  updateTime LONG,  moovReady INTEGER default 'false' ,  videoBitrate INTEGER default '0' ,  audioBitrate INTEGER default '0' ,  frameRate INTEGER default '0' ,  duration INTEGER default '0' ,  urlToken TEXT default '' ,  decodeKey TEXT default '' ,  netProfile TEXT default '' ,  dynamicRangeType INTEGER default '0' ";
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
            if (B == iHashCode) {
                try {
                    this.field_mediaId = cursor.getString(i16);
                    this.f252024d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_url = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_totalSize = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_cacheSize = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hasPlayed = z16;
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_codecFormat = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_originMediaId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252022J == iHashCode) {
                try {
                    this.field_specFormat = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_moovReady = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_videoBitrate = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_audioBitrate = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_frameRate = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_duration = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_urlToken = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_decodeKey = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_netProfile = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_dynamicRangeType = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252024d) {
            contentValues.put("mediaId", this.field_mediaId);
        }
        if (this.f252025e) {
            contentValues.put("url", this.field_url);
        }
        if (this.f252026f) {
            contentValues.put("totalSize", Long.valueOf(this.field_totalSize));
        }
        if (this.f252027g) {
            contentValues.put("cacheSize", Long.valueOf(this.field_cacheSize));
        }
        if (this.f252028h) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f252029i) {
            if (this.field_hasPlayed) {
                contentValues.put("hasPlayed", (Integer) 1);
            } else {
                contentValues.put("hasPlayed", (Integer) 0);
            }
        }
        if (this.f252030m) {
            contentValues.put("codecFormat", Integer.valueOf(this.field_codecFormat));
        }
        if (this.f252031n) {
            contentValues.put("originMediaId", this.field_originMediaId);
        }
        if (this.f252032o) {
            contentValues.put("specFormat", this.field_specFormat);
        }
        if (this.f252033p) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f252034q) {
            if (this.field_moovReady) {
                contentValues.put("moovReady", (Integer) 1);
            } else {
                contentValues.put("moovReady", (Integer) 0);
            }
        }
        if (this.f252035r) {
            contentValues.put("videoBitrate", Integer.valueOf(this.field_videoBitrate));
        }
        if (this.f252036s) {
            contentValues.put("audioBitrate", Integer.valueOf(this.field_audioBitrate));
        }
        if (this.f252037t) {
            contentValues.put("frameRate", Integer.valueOf(this.field_frameRate));
        }
        if (this.f252038u) {
            contentValues.put("duration", Integer.valueOf(this.field_duration));
        }
        if (this.field_urlToken == null) {
            this.field_urlToken = "";
        }
        if (this.f252039v) {
            contentValues.put("urlToken", this.field_urlToken);
        }
        if (this.field_decodeKey == null) {
            this.field_decodeKey = "";
        }
        if (this.f252040w) {
            contentValues.put("decodeKey", this.field_decodeKey);
        }
        if (this.field_netProfile == null) {
            this.field_netProfile = "";
        }
        if (this.f252041x) {
            contentValues.put("netProfile", this.field_netProfile);
        }
        if (this.f252042y) {
            contentValues.put("dynamicRangeType", Integer.valueOf(this.field_dynamicRangeType));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS MMPlayerMediaInfoDbCache ( ");
        ht4.e0 e0Var = W;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : A) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", "createTableSql %s", str2);
            i0Var.i("MMPlayerMediaInfoDbCache", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "MMPlayerMediaInfoDbCache", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", "updateTableSql %s", str3);
            i0Var.i("MMPlayerMediaInfoDbCache", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseMMPlayerMediaInfoDbCache", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return W;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return X;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_mediaId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252023z;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252023z.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("mediaId")) {
            this.field_mediaId = contentValues.getAsString("mediaId");
            if (z16) {
                this.f252024d = true;
            }
        }
        if (contentValues.containsKey("url")) {
            this.field_url = contentValues.getAsString("url");
            if (z16) {
                this.f252025e = true;
            }
        }
        if (contentValues.containsKey("totalSize")) {
            this.field_totalSize = contentValues.getAsLong("totalSize").longValue();
            if (z16) {
                this.f252026f = true;
            }
        }
        if (contentValues.containsKey("cacheSize")) {
            this.field_cacheSize = contentValues.getAsLong("cacheSize").longValue();
            if (z16) {
                this.f252027g = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f252028h = true;
            }
        }
        if (contentValues.containsKey("hasPlayed")) {
            this.field_hasPlayed = contentValues.getAsInteger("hasPlayed").intValue() != 0;
            if (z16) {
                this.f252029i = true;
            }
        }
        if (contentValues.containsKey("codecFormat")) {
            this.field_codecFormat = contentValues.getAsInteger("codecFormat").intValue();
            if (z16) {
                this.f252030m = true;
            }
        }
        if (contentValues.containsKey("originMediaId")) {
            this.field_originMediaId = contentValues.getAsString("originMediaId");
            if (z16) {
                this.f252031n = true;
            }
        }
        if (contentValues.containsKey("specFormat")) {
            this.field_specFormat = contentValues.getAsString("specFormat");
            if (z16) {
                this.f252032o = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f252033p = true;
            }
        }
        if (contentValues.containsKey("moovReady")) {
            this.field_moovReady = contentValues.getAsInteger("moovReady").intValue() != 0;
            if (z16) {
                this.f252034q = true;
            }
        }
        if (contentValues.containsKey("videoBitrate")) {
            this.field_videoBitrate = contentValues.getAsInteger("videoBitrate").intValue();
            if (z16) {
                this.f252035r = true;
            }
        }
        if (contentValues.containsKey("audioBitrate")) {
            this.field_audioBitrate = contentValues.getAsInteger("audioBitrate").intValue();
            if (z16) {
                this.f252036s = true;
            }
        }
        if (contentValues.containsKey("frameRate")) {
            this.field_frameRate = contentValues.getAsInteger("frameRate").intValue();
            if (z16) {
                this.f252037t = true;
            }
        }
        if (contentValues.containsKey("duration")) {
            this.field_duration = contentValues.getAsInteger("duration").intValue();
            if (z16) {
                this.f252038u = true;
            }
        }
        if (contentValues.containsKey("urlToken")) {
            this.field_urlToken = contentValues.getAsString("urlToken");
            if (z16) {
                this.f252039v = true;
            }
        }
        if (contentValues.containsKey("decodeKey")) {
            this.field_decodeKey = contentValues.getAsString("decodeKey");
            if (z16) {
                this.f252040w = true;
            }
        }
        if (contentValues.containsKey("netProfile")) {
            this.field_netProfile = contentValues.getAsString("netProfile");
            if (z16) {
                this.f252041x = true;
            }
        }
        if (contentValues.containsKey("dynamicRangeType")) {
            this.field_dynamicRangeType = contentValues.getAsInteger("dynamicRangeType").intValue();
            if (z16) {
                this.f252042y = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
