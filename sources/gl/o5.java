package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class o5 extends ht4.f0 {
    public static final int A;
    public static final int B;
    public static final int C;
    public static final ht4.e0 D;
    public static final kt4.e E;

    /* renamed from: q, reason: collision with root package name */
    public static final lt4.i0 f251468q;

    /* renamed from: r, reason: collision with root package name */
    public static final String[] f251469r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f251470s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f251471t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f251472u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f251473v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f251474w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f251475x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f251476y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f251477z;
    public String field_appId;
    public long field_checkCgiTime;
    public long field_createTime;
    public byte[] field_downloadItemList;
    public int field_expiredSeconds;
    public long field_finishDownloadTime;
    public int field_intervalSeconds;
    public String field_packageName;
    public int field_scene;
    public long field_taskExpiredSeconds;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251478d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251479e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251480f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251481g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251482h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251483i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251484m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251485n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251486o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f251487p = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameResourceDownload");
        f251468q = i0Var;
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
        f251469r = new String[0];
        f251470s = 908759025;
        f251471t = 93028124;
        f251472u = -972749318;
        f251473v = 230741914;
        f251474w = 1369213417;
        f251475x = 656275146;
        f251476y = -684021848;
        f251477z = 540279545;
        A = 1471892607;
        B = 109254796;
        C = 108705909;
        D = initAutoDBInfo(o5.class);
        E = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[10];
        String[] strArr = new String[11];
        e0Var.f264827c = strArr;
        strArr[0] = AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, "TEXT PRIMARY KEY ");
        e0Var.f264826b = AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME;
        e0Var.f264827c[1] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[2] = "intervalSeconds";
        e0Var.f264828d.put("intervalSeconds", "INTEGER");
        e0Var.f264827c[3] = "expiredSeconds";
        e0Var.f264828d.put("expiredSeconds", "INTEGER");
        e0Var.f264827c[4] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[5] = "checkCgiTime";
        e0Var.f264828d.put("checkCgiTime", "LONG");
        e0Var.f264827c[6] = "finishDownloadTime";
        e0Var.f264828d.put("finishDownloadTime", "LONG");
        e0Var.f264827c[7] = "downloadItemList";
        e0Var.f264828d.put("downloadItemList", "BLOB");
        e0Var.f264827c[8] = "taskExpiredSeconds";
        e0Var.f264828d.put("taskExpiredSeconds", "LONG");
        e0Var.f264827c[9] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER");
        e0Var.f264827c[10] = "rowid";
        e0Var.f264829e = " packageName TEXT PRIMARY KEY ,  appId TEXT,  intervalSeconds INTEGER,  expiredSeconds INTEGER,  createTime LONG,  checkCgiTime LONG,  finishDownloadTime LONG,  downloadItemList BLOB,  taskExpiredSeconds LONG,  scene INTEGER";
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
            if (f251470s == iHashCode) {
                try {
                    this.field_packageName = cursor.getString(i16);
                    this.f251478d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251471t == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251472u == iHashCode) {
                try {
                    this.field_intervalSeconds = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251473v == iHashCode) {
                try {
                    this.field_expiredSeconds = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251474w == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251475x == iHashCode) {
                try {
                    this.field_checkCgiTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251476y == iHashCode) {
                try {
                    this.field_finishDownloadTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251477z == iHashCode) {
                try {
                    this.field_downloadItemList = cursor.getBlob(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_taskExpiredSeconds = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameResourceDownload", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251478d) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, this.field_packageName);
        }
        if (this.f251479e) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251480f) {
            contentValues.put("intervalSeconds", Integer.valueOf(this.field_intervalSeconds));
        }
        if (this.f251481g) {
            contentValues.put("expiredSeconds", Integer.valueOf(this.field_expiredSeconds));
        }
        if (this.f251482h) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f251483i) {
            contentValues.put("checkCgiTime", Long.valueOf(this.field_checkCgiTime));
        }
        if (this.f251484m) {
            contentValues.put("finishDownloadTime", Long.valueOf(this.field_finishDownloadTime));
        }
        if (this.f251485n) {
            contentValues.put("downloadItemList", this.field_downloadItemList);
        }
        if (this.f251486o) {
            contentValues.put("taskExpiredSeconds", Long.valueOf(this.field_taskExpiredSeconds));
        }
        if (this.f251487p) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameResourceDownload", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameResourceDownload ( ");
        ht4.e0 e0Var = D;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251469r) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameResourceDownload", "createTableSql %s", str2);
            i0Var.i("GameResourceDownload", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameResourceDownload", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameResourceDownload", "updateTableSql %s", str3);
            i0Var.i("GameResourceDownload", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameResourceDownload", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return D;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return E;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_packageName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251468q;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251468q.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME)) {
            this.field_packageName = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            if (z16) {
                this.f251478d = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251479e = true;
            }
        }
        if (contentValues.containsKey("intervalSeconds")) {
            this.field_intervalSeconds = contentValues.getAsInteger("intervalSeconds").intValue();
            if (z16) {
                this.f251480f = true;
            }
        }
        if (contentValues.containsKey("expiredSeconds")) {
            this.field_expiredSeconds = contentValues.getAsInteger("expiredSeconds").intValue();
            if (z16) {
                this.f251481g = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f251482h = true;
            }
        }
        if (contentValues.containsKey("checkCgiTime")) {
            this.field_checkCgiTime = contentValues.getAsLong("checkCgiTime").longValue();
            if (z16) {
                this.f251483i = true;
            }
        }
        if (contentValues.containsKey("finishDownloadTime")) {
            this.field_finishDownloadTime = contentValues.getAsLong("finishDownloadTime").longValue();
            if (z16) {
                this.f251484m = true;
            }
        }
        if (contentValues.containsKey("downloadItemList")) {
            this.field_downloadItemList = contentValues.getAsByteArray("downloadItemList");
            if (z16) {
                this.f251485n = true;
            }
        }
        if (contentValues.containsKey("taskExpiredSeconds")) {
            this.field_taskExpiredSeconds = contentValues.getAsLong("taskExpiredSeconds").longValue();
            if (z16) {
                this.f251486o = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f251487p = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
