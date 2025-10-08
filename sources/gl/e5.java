package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class e5 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final ht4.e0 f249124J;
    public static final kt4.e K;

    /* renamed from: t, reason: collision with root package name */
    public static final lt4.i0 f249125t;

    /* renamed from: u, reason: collision with root package name */
    public static final String[] f249126u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f249127v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f249128w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f249129x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f249130y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f249131z;
    public String field_BusinessData;
    public String field_bgMixTaskId;
    public boolean field_compressImg;
    public long field_createTime;
    public String field_localIdList;
    public String field_mediaList;
    public int field_mediaType;
    public int field_mixState;
    public int field_publishSource;
    public int field_publishState;
    public int field_sourceSceneId;
    public String field_taskId;
    public int field_uploadState;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249132d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249133e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249134f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249135g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249136h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249137i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249138m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249139n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249140o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f249141p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f249142q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f249143r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f249144s = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameHaowanPublishEdition");
        f249125t = i0Var;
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
        f249126u = new String[0];
        f249127v = -880873088;
        f249128w = 1369213417;
        f249129x = 2009180682;
        f249130y = 2140463422;
        f249131z = 1114930084;
        A = 2140209826;
        B = -508913750;
        C = 1053908752;
        D = -1874720574;
        E = 1431953665;
        F = -1092892779;
        G = -572956617;
        H = 2009209388;
        I = 108705909;
        f249124J = initAutoDBInfo(e5.class);
        K = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[13];
        String[] strArr = new String[14];
        e0Var.f264827c = strArr;
        strArr[0] = "taskId";
        e0Var.f264828d.put("taskId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "taskId";
        e0Var.f264827c[1] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[2] = "publishSource";
        e0Var.f264828d.put("publishSource", "INTEGER");
        e0Var.f264827c[3] = "mediaType";
        e0Var.f264828d.put("mediaType", "INTEGER");
        e0Var.f264827c[4] = "localIdList";
        e0Var.f264828d.put("localIdList", "TEXT");
        e0Var.f264827c[5] = "mediaList";
        e0Var.f264828d.put("mediaList", "TEXT");
        e0Var.f264827c[6] = "BusinessData";
        e0Var.f264828d.put("BusinessData", "TEXT");
        e0Var.f264827c[7] = "uploadState";
        e0Var.f264828d.put("uploadState", "INTEGER default '0' ");
        e0Var.f264827c[8] = "publishState";
        e0Var.f264828d.put("publishState", "INTEGER default '0' ");
        e0Var.f264827c[9] = "compressImg";
        e0Var.f264828d.put("compressImg", "INTEGER default 'true' ");
        e0Var.f264827c[10] = "mixState";
        e0Var.f264828d.put("mixState", "INTEGER default '0' ");
        e0Var.f264827c[11] = "bgMixTaskId";
        e0Var.f264828d.put("bgMixTaskId", "TEXT");
        e0Var.f264827c[12] = "sourceSceneId";
        e0Var.f264828d.put("sourceSceneId", "INTEGER default '0' ");
        e0Var.f264827c[13] = "rowid";
        e0Var.f264829e = " taskId TEXT PRIMARY KEY ,  createTime LONG,  publishSource INTEGER,  mediaType INTEGER,  localIdList TEXT,  mediaList TEXT,  BusinessData TEXT,  uploadState INTEGER default '0' ,  publishState INTEGER default '0' ,  compressImg INTEGER default 'true' ,  mixState INTEGER default '0' ,  bgMixTaskId TEXT,  sourceSceneId INTEGER default '0' ";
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
            if (f249127v == iHashCode) {
                try {
                    this.field_taskId = cursor.getString(i16);
                    this.f249132d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249128w == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249129x == iHashCode) {
                try {
                    this.field_publishSource = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249130y == iHashCode) {
                try {
                    this.field_mediaType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249131z == iHashCode) {
                try {
                    this.field_localIdList = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_mediaList = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_BusinessData = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_uploadState = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_publishState = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_compressImg = z16;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_mixState = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_bgMixTaskId = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_sourceSceneId = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanPublishEdition", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249132d) {
            contentValues.put("taskId", this.field_taskId);
        }
        if (this.f249133e) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f249134f) {
            contentValues.put("publishSource", Integer.valueOf(this.field_publishSource));
        }
        if (this.f249135g) {
            contentValues.put("mediaType", Integer.valueOf(this.field_mediaType));
        }
        if (this.f249136h) {
            contentValues.put("localIdList", this.field_localIdList);
        }
        if (this.f249137i) {
            contentValues.put("mediaList", this.field_mediaList);
        }
        if (this.f249138m) {
            contentValues.put("BusinessData", this.field_BusinessData);
        }
        if (this.f249139n) {
            contentValues.put("uploadState", Integer.valueOf(this.field_uploadState));
        }
        if (this.f249140o) {
            contentValues.put("publishState", Integer.valueOf(this.field_publishState));
        }
        if (this.f249141p) {
            if (this.field_compressImg) {
                contentValues.put("compressImg", (Integer) 1);
            } else {
                contentValues.put("compressImg", (Integer) 0);
            }
        }
        if (this.f249142q) {
            contentValues.put("mixState", Integer.valueOf(this.field_mixState));
        }
        if (this.f249143r) {
            contentValues.put("bgMixTaskId", this.field_bgMixTaskId);
        }
        if (this.f249144s) {
            contentValues.put("sourceSceneId", Integer.valueOf(this.field_sourceSceneId));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameHaowanPublishEdition", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameHaowanPublishEdition ( ");
        ht4.e0 e0Var = f249124J;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f249126u) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameHaowanPublishEdition", "createTableSql %s", str2);
            i0Var.i("GameHaowanPublishEdition", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameHaowanPublishEdition", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameHaowanPublishEdition", "updateTableSql %s", str3);
            i0Var.i("GameHaowanPublishEdition", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameHaowanPublishEdition", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249124J;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_taskId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f249125t;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f249125t.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("taskId")) {
            this.field_taskId = contentValues.getAsString("taskId");
            if (z16) {
                this.f249132d = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f249133e = true;
            }
        }
        if (contentValues.containsKey("publishSource")) {
            this.field_publishSource = contentValues.getAsInteger("publishSource").intValue();
            if (z16) {
                this.f249134f = true;
            }
        }
        if (contentValues.containsKey("mediaType")) {
            this.field_mediaType = contentValues.getAsInteger("mediaType").intValue();
            if (z16) {
                this.f249135g = true;
            }
        }
        if (contentValues.containsKey("localIdList")) {
            this.field_localIdList = contentValues.getAsString("localIdList");
            if (z16) {
                this.f249136h = true;
            }
        }
        if (contentValues.containsKey("mediaList")) {
            this.field_mediaList = contentValues.getAsString("mediaList");
            if (z16) {
                this.f249137i = true;
            }
        }
        if (contentValues.containsKey("BusinessData")) {
            this.field_BusinessData = contentValues.getAsString("BusinessData");
            if (z16) {
                this.f249138m = true;
            }
        }
        if (contentValues.containsKey("uploadState")) {
            this.field_uploadState = contentValues.getAsInteger("uploadState").intValue();
            if (z16) {
                this.f249139n = true;
            }
        }
        if (contentValues.containsKey("publishState")) {
            this.field_publishState = contentValues.getAsInteger("publishState").intValue();
            if (z16) {
                this.f249140o = true;
            }
        }
        if (contentValues.containsKey("compressImg")) {
            this.field_compressImg = contentValues.getAsInteger("compressImg").intValue() != 0;
            if (z16) {
                this.f249141p = true;
            }
        }
        if (contentValues.containsKey("mixState")) {
            this.field_mixState = contentValues.getAsInteger("mixState").intValue();
            if (z16) {
                this.f249142q = true;
            }
        }
        if (contentValues.containsKey("bgMixTaskId")) {
            this.field_bgMixTaskId = contentValues.getAsString("bgMixTaskId");
            if (z16) {
                this.f249143r = true;
            }
        }
        if (contentValues.containsKey("sourceSceneId")) {
            this.field_sourceSceneId = contentValues.getAsInteger("sourceSceneId").intValue();
            if (z16) {
                this.f249144s = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
