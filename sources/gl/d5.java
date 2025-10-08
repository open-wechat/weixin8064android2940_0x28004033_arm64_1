package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class d5 extends ht4.f0 {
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
    public static final int f248897J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final ht4.e0 Q;
    public static final kt4.e R;

    /* renamed from: w, reason: collision with root package name */
    public static final lt4.i0 f248898w;

    /* renamed from: x, reason: collision with root package name */
    public static final String[] f248899x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f248900y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f248901z;
    public String field_compressPath;
    public int field_duration;
    public int field_editFlag;
    public String field_filePath;
    public int field_height;
    public String field_hostTaskId;
    public boolean field_isGif;
    public String field_localId;
    public String field_mediaId;
    public int field_mediaType;
    public String field_mediaUrl;
    public long field_size;
    public String field_thumbPath;
    public String field_thumbPicUrl;
    public int field_uploadState;
    public int field_width;

    /* renamed from: d, reason: collision with root package name */
    public boolean f248902d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f248903e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f248904f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f248905g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f248906h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f248907i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f248908m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f248909n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f248910o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f248911p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f248912q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f248913r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f248914s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f248915t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f248916u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f248917v = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameHaowanMedia");
        f248898w = i0Var;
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
        f248899x = new String[0];
        f248900y = 338409958;
        f248901z = 940773407;
        A = 2140463422;
        B = -735662143;
        C = 1441088167;
        D = 1329639195;
        E = 113126854;
        F = -1221029593;
        G = -1992012396;
        H = 3530753;
        I = 100467258;
        f248897J = -900783381;
        K = -2110120709;
        L = 1053908752;
        M = -1092618936;
        N = 1601621142;
        P = 108705909;
        Q = initAutoDBInfo(d5.class);
        R = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[16];
        String[] strArr = new String[17];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_LOCALID;
        e0Var.f264828d.put(d4.COL_LOCALID, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_LOCALID;
        e0Var.f264827c[1] = "mediaId";
        e0Var.f264828d.put("mediaId", "TEXT");
        e0Var.f264827c[2] = "mediaType";
        e0Var.f264828d.put("mediaType", "INTEGER");
        e0Var.f264827c[3] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT");
        e0Var.f264827c[4] = "compressPath";
        e0Var.f264828d.put("compressPath", "TEXT");
        e0Var.f264827c[5] = "thumbPath";
        e0Var.f264828d.put("thumbPath", "TEXT");
        e0Var.f264827c[6] = "width";
        e0Var.f264828d.put("width", "INTEGER");
        e0Var.f264827c[7] = "height";
        e0Var.f264828d.put("height", "INTEGER");
        e0Var.f264827c[8] = "duration";
        e0Var.f264828d.put("duration", "INTEGER");
        e0Var.f264827c[9] = "size";
        e0Var.f264828d.put("size", "LONG");
        e0Var.f264827c[10] = "isGif";
        e0Var.f264828d.put("isGif", "INTEGER");
        e0Var.f264827c[11] = "mediaUrl";
        e0Var.f264828d.put("mediaUrl", "TEXT");
        e0Var.f264827c[12] = "thumbPicUrl";
        e0Var.f264828d.put("thumbPicUrl", "TEXT");
        e0Var.f264827c[13] = "uploadState";
        e0Var.f264828d.put("uploadState", "INTEGER default 'false' ");
        e0Var.f264827c[14] = "hostTaskId";
        e0Var.f264828d.put("hostTaskId", "TEXT");
        e0Var.f264827c[15] = "editFlag";
        e0Var.f264828d.put("editFlag", "INTEGER default '0' ");
        e0Var.f264827c[16] = "rowid";
        e0Var.f264829e = " localId TEXT PRIMARY KEY ,  mediaId TEXT,  mediaType INTEGER,  filePath TEXT,  compressPath TEXT,  thumbPath TEXT,  width INTEGER,  height INTEGER,  duration INTEGER,  size LONG,  isGif INTEGER,  mediaUrl TEXT,  thumbPicUrl TEXT,  uploadState INTEGER default 'false' ,  hostTaskId TEXT,  editFlag INTEGER default '0' ";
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
            if (f248900y == iHashCode) {
                try {
                    this.field_localId = cursor.getString(i16);
                    this.f248902d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248901z == iHashCode) {
                try {
                    this.field_mediaId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_mediaType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_filePath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_compressPath = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_thumbPath = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_width = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_height = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_duration = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_size = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isGif = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248897J == iHashCode) {
                try {
                    this.field_mediaUrl = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_thumbPicUrl = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_uploadState = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_hostTaskId = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_editFlag = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameHaowanMedia", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248902d) {
            contentValues.put(d4.COL_LOCALID, this.field_localId);
        }
        if (this.f248903e) {
            contentValues.put("mediaId", this.field_mediaId);
        }
        if (this.f248904f) {
            contentValues.put("mediaType", Integer.valueOf(this.field_mediaType));
        }
        if (this.f248905g) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        }
        if (this.f248906h) {
            contentValues.put("compressPath", this.field_compressPath);
        }
        if (this.f248907i) {
            contentValues.put("thumbPath", this.field_thumbPath);
        }
        if (this.f248908m) {
            contentValues.put("width", Integer.valueOf(this.field_width));
        }
        if (this.f248909n) {
            contentValues.put("height", Integer.valueOf(this.field_height));
        }
        if (this.f248910o) {
            contentValues.put("duration", Integer.valueOf(this.field_duration));
        }
        if (this.f248911p) {
            contentValues.put("size", Long.valueOf(this.field_size));
        }
        if (this.f248912q) {
            if (this.field_isGif) {
                contentValues.put("isGif", (Integer) 1);
            } else {
                contentValues.put("isGif", (Integer) 0);
            }
        }
        if (this.f248913r) {
            contentValues.put("mediaUrl", this.field_mediaUrl);
        }
        if (this.f248914s) {
            contentValues.put("thumbPicUrl", this.field_thumbPicUrl);
        }
        if (this.f248915t) {
            contentValues.put("uploadState", Integer.valueOf(this.field_uploadState));
        }
        if (this.f248916u) {
            contentValues.put("hostTaskId", this.field_hostTaskId);
        }
        if (this.f248917v) {
            contentValues.put("editFlag", Integer.valueOf(this.field_editFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameHaowanMedia", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameHaowanMedia ( ");
        ht4.e0 e0Var = Q;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248899x) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameHaowanMedia", "createTableSql %s", str2);
            i0Var.i("GameHaowanMedia", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameHaowanMedia", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameHaowanMedia", "updateTableSql %s", str3);
            i0Var.i("GameHaowanMedia", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameHaowanMedia", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Q;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return R;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_localId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248898w;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248898w.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_LOCALID)) {
            this.field_localId = contentValues.getAsString(d4.COL_LOCALID);
            if (z16) {
                this.f248902d = true;
            }
        }
        if (contentValues.containsKey("mediaId")) {
            this.field_mediaId = contentValues.getAsString("mediaId");
            if (z16) {
                this.f248903e = true;
            }
        }
        if (contentValues.containsKey("mediaType")) {
            this.field_mediaType = contentValues.getAsInteger("mediaType").intValue();
            if (z16) {
                this.f248904f = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f248905g = true;
            }
        }
        if (contentValues.containsKey("compressPath")) {
            this.field_compressPath = contentValues.getAsString("compressPath");
            if (z16) {
                this.f248906h = true;
            }
        }
        if (contentValues.containsKey("thumbPath")) {
            this.field_thumbPath = contentValues.getAsString("thumbPath");
            if (z16) {
                this.f248907i = true;
            }
        }
        if (contentValues.containsKey("width")) {
            this.field_width = contentValues.getAsInteger("width").intValue();
            if (z16) {
                this.f248908m = true;
            }
        }
        if (contentValues.containsKey("height")) {
            this.field_height = contentValues.getAsInteger("height").intValue();
            if (z16) {
                this.f248909n = true;
            }
        }
        if (contentValues.containsKey("duration")) {
            this.field_duration = contentValues.getAsInteger("duration").intValue();
            if (z16) {
                this.f248910o = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsLong("size").longValue();
            if (z16) {
                this.f248911p = true;
            }
        }
        if (contentValues.containsKey("isGif")) {
            this.field_isGif = contentValues.getAsInteger("isGif").intValue() != 0;
            if (z16) {
                this.f248912q = true;
            }
        }
        if (contentValues.containsKey("mediaUrl")) {
            this.field_mediaUrl = contentValues.getAsString("mediaUrl");
            if (z16) {
                this.f248913r = true;
            }
        }
        if (contentValues.containsKey("thumbPicUrl")) {
            this.field_thumbPicUrl = contentValues.getAsString("thumbPicUrl");
            if (z16) {
                this.f248914s = true;
            }
        }
        if (contentValues.containsKey("uploadState")) {
            this.field_uploadState = contentValues.getAsInteger("uploadState").intValue();
            if (z16) {
                this.f248915t = true;
            }
        }
        if (contentValues.containsKey("hostTaskId")) {
            this.field_hostTaskId = contentValues.getAsString("hostTaskId");
            if (z16) {
                this.f248916u = true;
            }
        }
        if (contentValues.containsKey("editFlag")) {
            this.field_editFlag = contentValues.getAsInteger("editFlag").intValue();
            if (z16) {
                this.f248917v = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
