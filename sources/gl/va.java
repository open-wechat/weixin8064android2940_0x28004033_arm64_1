package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class va extends ht4.f0 {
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
    public static final int f253193J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final ht4.e0 U;
    public static final kt4.e V;

    /* renamed from: y */
    public static final lt4.i0 f253194y;

    /* renamed from: z */
    public static final String[] f253195z;
    public long field_duration;
    public String field_favoriteMd5;
    public long field_interactTime;
    public String field_md5;
    public String field_newThumbUrl;
    public String field_newVideoUrl;
    public long field_preLoadResource;
    public String field_preloadMediaId;
    public long field_preloadStoryId;
    public long field_readId;
    public long field_readTime;
    public int field_storyObjOneDay;
    public int field_storyPostTime;
    public long field_syncId;
    public long field_updateTime;
    public byte[] field_userInfo;
    public String field_userName;
    public int field_userStoryFlag;

    /* renamed from: d */
    public boolean f253196d = true;

    /* renamed from: e */
    public boolean f253197e = true;

    /* renamed from: f */
    public boolean f253198f = true;

    /* renamed from: g */
    public boolean f253199g = true;

    /* renamed from: h */
    public boolean f253200h = true;

    /* renamed from: i */
    public boolean f253201i = true;

    /* renamed from: m */
    public boolean f253202m = true;

    /* renamed from: n */
    public boolean f253203n = true;

    /* renamed from: o */
    public boolean f253204o = true;

    /* renamed from: p */
    public boolean f253205p = true;

    /* renamed from: q */
    public boolean f253206q = true;

    /* renamed from: r */
    public boolean f253207r = true;

    /* renamed from: s */
    public boolean f253208s = true;

    /* renamed from: t */
    public boolean f253209t = true;

    /* renamed from: u */
    public boolean f253210u = true;

    /* renamed from: v */
    public boolean f253211v = true;

    /* renamed from: w */
    public boolean f253212w = true;

    /* renamed from: x */
    public boolean f253213x = true;

    static {
        lt4.i0 i0Var = new lt4.i0("StoryExtItem");
        f253194y = i0Var;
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
        f253195z = new String[0];
        A = -266666762;
        B = 107902;
        C = -620940682;
        D = -1471303303;
        E = -1886842700;
        F = -295931082;
        G = -887494378;
        H = -934980271;
        I = 1049274274;
        f253193J = -1639503432;
        K = -867539581;
        L = -2120771929;
        M = 704253398;
        N = 1081069911;
        P = -1992012396;
        Q = -266803431;
        R = -1922716094;
        S = 1332040227;
        T = 108705909;
        U = initAutoDBInfo(va.class);
        V = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = "userName";
        e0Var.f264828d.put("userName", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "userName";
        e0Var.f264827c[1] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[2] = "userStoryFlag";
        e0Var.f264828d.put("userStoryFlag", "INTEGER");
        e0Var.f264827c[3] = "newThumbUrl";
        e0Var.f264828d.put("newThumbUrl", "TEXT");
        e0Var.f264827c[4] = "newVideoUrl";
        e0Var.f264828d.put("newVideoUrl", "TEXT");
        e0Var.f264827c[5] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[6] = "syncId";
        e0Var.f264828d.put("syncId", "LONG");
        e0Var.f264827c[7] = "readId";
        e0Var.f264828d.put("readId", "LONG");
        e0Var.f264827c[8] = "storyPostTime";
        e0Var.f264828d.put("storyPostTime", "INTEGER");
        e0Var.f264827c[9] = "storyObjOneDay";
        e0Var.f264828d.put("storyObjOneDay", "INTEGER");
        e0Var.f264827c[10] = "readTime";
        e0Var.f264828d.put("readTime", "LONG");
        e0Var.f264827c[11] = "preloadStoryId";
        e0Var.f264828d.put("preloadStoryId", "LONG");
        e0Var.f264827c[12] = "preloadMediaId";
        e0Var.f264828d.put("preloadMediaId", "TEXT");
        e0Var.f264827c[13] = "preLoadResource";
        e0Var.f264828d.put("preLoadResource", "LONG");
        e0Var.f264827c[14] = "duration";
        e0Var.f264828d.put("duration", "LONG");
        e0Var.f264827c[15] = "userInfo";
        e0Var.f264828d.put("userInfo", "BLOB");
        e0Var.f264827c[16] = "favoriteMd5";
        e0Var.f264828d.put("favoriteMd5", "TEXT");
        e0Var.f264827c[17] = "interactTime";
        e0Var.f264828d.put("interactTime", "LONG");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " userName TEXT default ''  PRIMARY KEY ,  md5 TEXT,  userStoryFlag INTEGER,  newThumbUrl TEXT,  newVideoUrl TEXT,  updateTime LONG,  syncId LONG,  readId LONG,  storyPostTime INTEGER,  storyObjOneDay INTEGER,  readTime LONG,  preloadStoryId LONG,  preloadMediaId TEXT,  preLoadResource LONG,  duration LONG,  userInfo BLOB,  favoriteMd5 TEXT,  interactTime LONG";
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
            if (A == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                    this.f253196d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_userStoryFlag = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_newThumbUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_newVideoUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_syncId = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_readId = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_storyPostTime = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253193J == iHashCode) {
                try {
                    this.field_storyObjOneDay = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_readTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_preloadStoryId = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_preloadMediaId = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_preLoadResource = cursor.getLong(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_duration = cursor.getLong(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_userInfo = cursor.getBlob(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_favoriteMd5 = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_interactTime = cursor.getLong(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStoryExtItem", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_userName == null) {
            this.field_userName = "";
        }
        if (this.f253196d) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f253197e) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f253198f) {
            contentValues.put("userStoryFlag", Integer.valueOf(this.field_userStoryFlag));
        }
        if (this.f253199g) {
            contentValues.put("newThumbUrl", this.field_newThumbUrl);
        }
        if (this.f253200h) {
            contentValues.put("newVideoUrl", this.field_newVideoUrl);
        }
        if (this.f253201i) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f253202m) {
            contentValues.put("syncId", Long.valueOf(this.field_syncId));
        }
        if (this.f253203n) {
            contentValues.put("readId", Long.valueOf(this.field_readId));
        }
        if (this.f253204o) {
            contentValues.put("storyPostTime", Integer.valueOf(this.field_storyPostTime));
        }
        if (this.f253205p) {
            contentValues.put("storyObjOneDay", Integer.valueOf(this.field_storyObjOneDay));
        }
        if (this.f253206q) {
            contentValues.put("readTime", Long.valueOf(this.field_readTime));
        }
        if (this.f253207r) {
            contentValues.put("preloadStoryId", Long.valueOf(this.field_preloadStoryId));
        }
        if (this.f253208s) {
            contentValues.put("preloadMediaId", this.field_preloadMediaId);
        }
        if (this.f253209t) {
            contentValues.put("preLoadResource", Long.valueOf(this.field_preLoadResource));
        }
        if (this.f253210u) {
            contentValues.put("duration", Long.valueOf(this.field_duration));
        }
        if (this.f253211v) {
            contentValues.put("userInfo", this.field_userInfo);
        }
        if (this.f253212w) {
            contentValues.put("favoriteMd5", this.field_favoriteMd5);
        }
        if (this.f253213x) {
            contentValues.put("interactTime", Long.valueOf(this.field_interactTime));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseStoryExtItem", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS StoryExtItem ( ");
        ht4.e0 e0Var = U;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f253195z) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryExtItem", "createTableSql %s", str2);
            i0Var.i("StoryExtItem", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "StoryExtItem", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryExtItem", "updateTableSql %s", str3);
            i0Var.i("StoryExtItem", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStoryExtItem", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return U;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return V;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_userName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253194y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253194y.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f253196d = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f253197e = true;
            }
        }
        if (contentValues.containsKey("userStoryFlag")) {
            this.field_userStoryFlag = contentValues.getAsInteger("userStoryFlag").intValue();
            if (z16) {
                this.f253198f = true;
            }
        }
        if (contentValues.containsKey("newThumbUrl")) {
            this.field_newThumbUrl = contentValues.getAsString("newThumbUrl");
            if (z16) {
                this.f253199g = true;
            }
        }
        if (contentValues.containsKey("newVideoUrl")) {
            this.field_newVideoUrl = contentValues.getAsString("newVideoUrl");
            if (z16) {
                this.f253200h = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f253201i = true;
            }
        }
        if (contentValues.containsKey("syncId")) {
            this.field_syncId = contentValues.getAsLong("syncId").longValue();
            if (z16) {
                this.f253202m = true;
            }
        }
        if (contentValues.containsKey("readId")) {
            this.field_readId = contentValues.getAsLong("readId").longValue();
            if (z16) {
                this.f253203n = true;
            }
        }
        if (contentValues.containsKey("storyPostTime")) {
            this.field_storyPostTime = contentValues.getAsInteger("storyPostTime").intValue();
            if (z16) {
                this.f253204o = true;
            }
        }
        if (contentValues.containsKey("storyObjOneDay")) {
            this.field_storyObjOneDay = contentValues.getAsInteger("storyObjOneDay").intValue();
            if (z16) {
                this.f253205p = true;
            }
        }
        if (contentValues.containsKey("readTime")) {
            this.field_readTime = contentValues.getAsLong("readTime").longValue();
            if (z16) {
                this.f253206q = true;
            }
        }
        if (contentValues.containsKey("preloadStoryId")) {
            this.field_preloadStoryId = contentValues.getAsLong("preloadStoryId").longValue();
            if (z16) {
                this.f253207r = true;
            }
        }
        if (contentValues.containsKey("preloadMediaId")) {
            this.field_preloadMediaId = contentValues.getAsString("preloadMediaId");
            if (z16) {
                this.f253208s = true;
            }
        }
        if (contentValues.containsKey("preLoadResource")) {
            this.field_preLoadResource = contentValues.getAsLong("preLoadResource").longValue();
            if (z16) {
                this.f253209t = true;
            }
        }
        if (contentValues.containsKey("duration")) {
            this.field_duration = contentValues.getAsLong("duration").longValue();
            if (z16) {
                this.f253210u = true;
            }
        }
        if (contentValues.containsKey("userInfo")) {
            this.field_userInfo = contentValues.getAsByteArray("userInfo");
            if (z16) {
                this.f253211v = true;
            }
        }
        if (contentValues.containsKey("favoriteMd5")) {
            this.field_favoriteMd5 = contentValues.getAsString("favoriteMd5");
            if (z16) {
                this.f253212w = true;
            }
        }
        if (contentValues.containsKey("interactTime")) {
            this.field_interactTime = contentValues.getAsLong("interactTime").longValue();
            if (z16) {
                this.f253213x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
