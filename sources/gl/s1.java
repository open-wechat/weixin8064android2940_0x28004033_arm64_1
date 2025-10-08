package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class s1 extends ht4.f0 {
    public static final int A;
    public static final ht4.e0 B;
    public static final kt4.e C;

    /* renamed from: p, reason: collision with root package name */
    public static final lt4.i0 f252355p;

    /* renamed from: q, reason: collision with root package name */
    public static final String[] f252356q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f252357r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f252358s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f252359t;

    /* renamed from: u, reason: collision with root package name */
    public static final int f252360u;

    /* renamed from: v, reason: collision with root package name */
    public static final int f252361v;

    /* renamed from: w, reason: collision with root package name */
    public static final int f252362w;

    /* renamed from: x, reason: collision with root package name */
    public static final int f252363x;

    /* renamed from: y, reason: collision with root package name */
    public static final int f252364y;

    /* renamed from: z, reason: collision with root package name */
    public static final int f252365z;
    public Boolean field_allowMobileNetDownload;
    public String field_downloadUrl;
    public int field_downloadUrlHashCode;
    public String field_filePath;
    public Boolean field_game_package_download;
    public String field_httpsUrl;
    public String field_mediaId;
    public String field_verifyHeaders;
    public Boolean field_wifiAutoDownload;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252366d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252367e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252368f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252369g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252370h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252371i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252372m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f252373n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f252374o = true;

    static {
        lt4.i0 i0Var = new lt4.i0("CdnDownloadInfo");
        f252355p = i0Var;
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
        f252356q = new String[0];
        f252357r = 940773407;
        f252358s = 140685570;
        f252359t = -1211148345;
        f252360u = -132179836;
        f252361v = -735662143;
        f252362w = 952415437;
        f252363x = 927624462;
        f252364y = -1737220358;
        f252365z = -596510964;
        A = 108705909;
        B = initAutoDBInfo(s1.class);
        C = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[9];
        String[] strArr = new String[10];
        e0Var.f264827c = strArr;
        strArr[0] = "mediaId";
        e0Var.f264828d.put("mediaId", "TEXT");
        e0Var.f264827c[1] = "downloadUrlHashCode";
        e0Var.f264828d.put("downloadUrlHashCode", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "downloadUrlHashCode";
        e0Var.f264827c[2] = "downloadUrl";
        e0Var.f264828d.put("downloadUrl", "TEXT");
        e0Var.f264827c[3] = "httpsUrl";
        e0Var.f264828d.put("httpsUrl", "TEXT");
        e0Var.f264827c[4] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT");
        e0Var.f264827c[5] = "verifyHeaders";
        e0Var.f264828d.put("verifyHeaders", "TEXT");
        e0Var.f264827c[6] = "game_package_download";
        e0Var.f264828d.put("game_package_download", "INTEGER");
        e0Var.f264827c[7] = "allowMobileNetDownload";
        e0Var.f264828d.put("allowMobileNetDownload", "INTEGER");
        e0Var.f264827c[8] = "wifiAutoDownload";
        e0Var.f264828d.put("wifiAutoDownload", "INTEGER");
        e0Var.f264827c[9] = "rowid";
        e0Var.f264829e = " mediaId TEXT,  downloadUrlHashCode INTEGER PRIMARY KEY ,  downloadUrl TEXT,  httpsUrl TEXT,  filePath TEXT,  verifyHeaders TEXT,  game_package_download INTEGER,  allowMobileNetDownload INTEGER,  wifiAutoDownload INTEGER";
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
            if (f252357r == iHashCode) {
                try {
                    this.field_mediaId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else {
                boolean z16 = true;
                if (f252358s == iHashCode) {
                    try {
                        this.field_downloadUrlHashCode = cursor.getInt(i16);
                        this.f252367e = true;
                    } catch (Throwable th7) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th7, "convertFrom %s", columnNames[i16]);
                        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f252359t == iHashCode) {
                    try {
                        this.field_downloadUrl = cursor.getString(i16);
                    } catch (Throwable th8) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th8, "convertFrom %s", columnNames[i16]);
                        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f252360u == iHashCode) {
                    try {
                        this.field_httpsUrl = cursor.getString(i16);
                    } catch (Throwable th9) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th9, "convertFrom %s", columnNames[i16]);
                        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f252361v == iHashCode) {
                    try {
                        this.field_filePath = cursor.getString(i16);
                    } catch (Throwable th10) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th10, "convertFrom %s", columnNames[i16]);
                        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f252362w == iHashCode) {
                    try {
                        this.field_verifyHeaders = cursor.getString(i16);
                    } catch (Throwable th11) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th11, "convertFrom %s", columnNames[i16]);
                        String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f252363x == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_game_package_download = Boolean.valueOf(z16);
                    } catch (Throwable th12) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th12, "convertFrom %s", columnNames[i16]);
                        String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f252364y == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_allowMobileNetDownload = Boolean.valueOf(z16);
                    } catch (Throwable th13) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th13, "convertFrom %s", columnNames[i16]);
                        String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (f252365z == iHashCode) {
                    try {
                        if (cursor.getInt(i16) == 0) {
                            z16 = false;
                        }
                        this.field_wifiAutoDownload = Boolean.valueOf(z16);
                    } catch (Throwable th14) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseCdnDownloadInfo", th14, "convertFrom %s", columnNames[i16]);
                        String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    }
                } else if (A == iHashCode) {
                    this.systemRowid = cursor.getLong(i16);
                }
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252366d) {
            contentValues.put("mediaId", this.field_mediaId);
        }
        if (this.f252367e) {
            contentValues.put("downloadUrlHashCode", Integer.valueOf(this.field_downloadUrlHashCode));
        }
        if (this.f252368f) {
            contentValues.put("downloadUrl", this.field_downloadUrl);
        }
        if (this.f252369g) {
            contentValues.put("httpsUrl", this.field_httpsUrl);
        }
        if (this.f252370h) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        }
        if (this.f252371i) {
            contentValues.put("verifyHeaders", this.field_verifyHeaders);
        }
        if (this.f252372m) {
            if (this.field_game_package_download.booleanValue()) {
                contentValues.put("game_package_download", (Integer) 1);
            } else {
                contentValues.put("game_package_download", (Integer) 0);
            }
        }
        if (this.f252373n) {
            if (this.field_allowMobileNetDownload.booleanValue()) {
                contentValues.put("allowMobileNetDownload", (Integer) 1);
            } else {
                contentValues.put("allowMobileNetDownload", (Integer) 0);
            }
        }
        if (this.f252374o) {
            if (this.field_wifiAutoDownload.booleanValue()) {
                contentValues.put("wifiAutoDownload", (Integer) 1);
            } else {
                contentValues.put("wifiAutoDownload", (Integer) 0);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseCdnDownloadInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS CdnDownloadInfo ( ");
        ht4.e0 e0Var = B;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252356q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCdnDownloadInfo", "createTableSql %s", str2);
            i0Var.i("CdnDownloadInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "CdnDownloadInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCdnDownloadInfo", "updateTableSql %s", str3);
            i0Var.i("CdnDownloadInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseCdnDownloadInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return C;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_downloadUrlHashCode);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252355p;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252355p.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("mediaId")) {
            this.field_mediaId = contentValues.getAsString("mediaId");
            if (z16) {
                this.f252366d = true;
            }
        }
        if (contentValues.containsKey("downloadUrlHashCode")) {
            this.field_downloadUrlHashCode = contentValues.getAsInteger("downloadUrlHashCode").intValue();
            if (z16) {
                this.f252367e = true;
            }
        }
        if (contentValues.containsKey("downloadUrl")) {
            this.field_downloadUrl = contentValues.getAsString("downloadUrl");
            if (z16) {
                this.f252368f = true;
            }
        }
        if (contentValues.containsKey("httpsUrl")) {
            this.field_httpsUrl = contentValues.getAsString("httpsUrl");
            if (z16) {
                this.f252369g = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f252370h = true;
            }
        }
        if (contentValues.containsKey("verifyHeaders")) {
            this.field_verifyHeaders = contentValues.getAsString("verifyHeaders");
            if (z16) {
                this.f252371i = true;
            }
        }
        if (contentValues.containsKey("game_package_download")) {
            this.field_game_package_download = Boolean.valueOf(contentValues.getAsInteger("game_package_download").intValue() != 0);
            if (z16) {
                this.f252372m = true;
            }
        }
        if (contentValues.containsKey("allowMobileNetDownload")) {
            this.field_allowMobileNetDownload = Boolean.valueOf(contentValues.getAsInteger("allowMobileNetDownload").intValue() != 0);
            if (z16) {
                this.f252373n = true;
            }
        }
        if (contentValues.containsKey("wifiAutoDownload")) {
            this.field_wifiAutoDownload = Boolean.valueOf(contentValues.getAsInteger("wifiAutoDownload").intValue() != 0);
            if (z16) {
                this.f252374o = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
