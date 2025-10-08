package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class j5 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final ht4.e0 H;
    public static final kt4.e I;

    /* renamed from: s, reason: collision with root package name */
    public static final lt4.i0 f250318s;

    /* renamed from: t, reason: collision with root package name */
    public static final String[] f250319t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f250320u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f250321v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f250322w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f250323x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f250324y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f250325z;
    public String field_appId;
    public String field_appName;
    public String field_coverPath;
    public long field_createTime;
    public String field_desc;
    public long field_durationSec;
    public String field_extJsonData;
    public String field_fileId;
    public String field_filePath;
    public String field_orgFilePath;
    public String field_title;
    public String field_userId;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250326d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250327e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250328f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250329g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250330h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250331i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250332m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250333n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250334o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250335p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f250336q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f250337r = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameLocalVideoInfo");
        f250318s = i0Var;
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
        f250319t = new String[]{"CREATE INDEX IF NOT EXISTS GameLocalVideoInfo_UserId ON GameLocalVideoInfo(userId)", "CREATE INDEX IF NOT EXISTS GameLocalVideoInfo_AppId ON GameLocalVideoInfo(appId)"};
        f250320u = -1274507337;
        f250321v = -836030906;
        f250322w = 93028124;
        f250323x = -794136500;
        f250324y = -735662143;
        f250325z = -681075003;
        A = 1979611260;
        B = -37365261;
        C = 1369213417;
        D = -478077411;
        E = 110371416;
        F = 3079825;
        G = 108705909;
        H = initAutoDBInfo(j5.class);
        I = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[12];
        String[] strArr = new String[13];
        e0Var.f264827c = strArr;
        strArr[0] = "fileId";
        e0Var.f264828d.put("fileId", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "fileId";
        e0Var.f264827c[1] = "userId";
        e0Var.f264828d.put("userId", "TEXT default '' ");
        e0Var.f264827c[2] = "appId";
        e0Var.f264828d.put("appId", "TEXT default '' ");
        e0Var.f264827c[3] = "appName";
        e0Var.f264828d.put("appName", "TEXT default '' ");
        e0Var.f264827c[4] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT default '' ");
        e0Var.f264827c[5] = "orgFilePath";
        e0Var.f264828d.put("orgFilePath", "TEXT default '' ");
        e0Var.f264827c[6] = "coverPath";
        e0Var.f264828d.put("coverPath", "TEXT default '' ");
        e0Var.f264827c[7] = "extJsonData";
        e0Var.f264828d.put("extJsonData", "TEXT default '' ");
        e0Var.f264827c[8] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[9] = "durationSec";
        e0Var.f264828d.put("durationSec", "LONG");
        e0Var.f264827c[10] = FFmpegMetadataRetriever.METADATA_KEY_TITLE;
        e0Var.f264828d.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "TEXT default '' ");
        e0Var.f264827c[11] = "desc";
        e0Var.f264828d.put("desc", "TEXT default '' ");
        e0Var.f264827c[12] = "rowid";
        e0Var.f264829e = " fileId TEXT default ''  PRIMARY KEY ,  userId TEXT default '' ,  appId TEXT default '' ,  appName TEXT default '' ,  filePath TEXT default '' ,  orgFilePath TEXT default '' ,  coverPath TEXT default '' ,  extJsonData TEXT default '' ,  createTime LONG,  durationSec LONG,  title TEXT default '' ,  desc TEXT default '' ";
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
            if (f250320u == iHashCode) {
                try {
                    this.field_fileId = cursor.getString(i16);
                    this.f250326d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250321v == iHashCode) {
                try {
                    this.field_userId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250322w == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250323x == iHashCode) {
                try {
                    this.field_appName = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250324y == iHashCode) {
                try {
                    this.field_filePath = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250325z == iHashCode) {
                try {
                    this.field_orgFilePath = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_coverPath = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_extJsonData = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_durationSec = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_title = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameLocalVideoInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_fileId == null) {
            this.field_fileId = "";
        }
        if (this.f250326d) {
            contentValues.put("fileId", this.field_fileId);
        }
        if (this.field_userId == null) {
            this.field_userId = "";
        }
        if (this.f250327e) {
            contentValues.put("userId", this.field_userId);
        }
        if (this.field_appId == null) {
            this.field_appId = "";
        }
        if (this.f250328f) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.field_appName == null) {
            this.field_appName = "";
        }
        if (this.f250329g) {
            contentValues.put("appName", this.field_appName);
        }
        if (this.field_filePath == null) {
            this.field_filePath = "";
        }
        if (this.f250330h) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        }
        if (this.field_orgFilePath == null) {
            this.field_orgFilePath = "";
        }
        if (this.f250331i) {
            contentValues.put("orgFilePath", this.field_orgFilePath);
        }
        if (this.field_coverPath == null) {
            this.field_coverPath = "";
        }
        if (this.f250332m) {
            contentValues.put("coverPath", this.field_coverPath);
        }
        if (this.field_extJsonData == null) {
            this.field_extJsonData = "";
        }
        if (this.f250333n) {
            contentValues.put("extJsonData", this.field_extJsonData);
        }
        if (this.f250334o) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f250335p) {
            contentValues.put("durationSec", Long.valueOf(this.field_durationSec));
        }
        if (this.field_title == null) {
            this.field_title = "";
        }
        if (this.f250336q) {
            contentValues.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, this.field_title);
        }
        if (this.field_desc == null) {
            this.field_desc = "";
        }
        if (this.f250337r) {
            contentValues.put("desc", this.field_desc);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameLocalVideoInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameLocalVideoInfo ( ");
        ht4.e0 e0Var = H;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f250319t) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLocalVideoInfo", "createTableSql %s", str2);
            i0Var.i("GameLocalVideoInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameLocalVideoInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLocalVideoInfo", "updateTableSql %s", str3);
            i0Var.i("GameLocalVideoInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameLocalVideoInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return H;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return I;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_fileId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250318s;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250318s.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("fileId")) {
            this.field_fileId = contentValues.getAsString("fileId");
            if (z16) {
                this.f250326d = true;
            }
        }
        if (contentValues.containsKey("userId")) {
            this.field_userId = contentValues.getAsString("userId");
            if (z16) {
                this.f250327e = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f250328f = true;
            }
        }
        if (contentValues.containsKey("appName")) {
            this.field_appName = contentValues.getAsString("appName");
            if (z16) {
                this.f250329g = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f250330h = true;
            }
        }
        if (contentValues.containsKey("orgFilePath")) {
            this.field_orgFilePath = contentValues.getAsString("orgFilePath");
            if (z16) {
                this.f250331i = true;
            }
        }
        if (contentValues.containsKey("coverPath")) {
            this.field_coverPath = contentValues.getAsString("coverPath");
            if (z16) {
                this.f250332m = true;
            }
        }
        if (contentValues.containsKey("extJsonData")) {
            this.field_extJsonData = contentValues.getAsString("extJsonData");
            if (z16) {
                this.f250333n = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f250334o = true;
            }
        }
        if (contentValues.containsKey("durationSec")) {
            this.field_durationSec = contentValues.getAsLong("durationSec").longValue();
            if (z16) {
                this.f250335p = true;
            }
        }
        if (contentValues.containsKey(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
            this.field_title = contentValues.getAsString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            if (z16) {
                this.f250336q = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f250337r = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
