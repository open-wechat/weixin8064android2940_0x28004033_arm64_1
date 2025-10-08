package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public class cc extends ht4.f0 {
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
    public static final int f248790J;
    public static final int K;
    public static final ht4.e0 L;
    public static final kt4.e M;

    /* renamed from: u */
    public static final lt4.i0 f248791u;

    /* renamed from: v */
    public static final String[] f248792v;

    /* renamed from: w */
    public static final int f248793w;

    /* renamed from: x */
    public static final int f248794x;

    /* renamed from: y */
    public static final int f248795y;

    /* renamed from: z */
    public static final int f248796z;
    public int field_autoDownloadCount;
    public boolean field_completeDownload;
    public long field_createTime;
    public int field_downloadNetType;
    public String field_downloadUrl;
    public int field_fileDownloadCount;
    public String field_filePath;
    public String field_key;
    public String field_md5;
    public String field_mimeType;
    public String field_pkgId;
    public String field_rid;
    public int field_size;
    public String field_version;

    /* renamed from: d */
    public boolean f248797d = true;

    /* renamed from: e */
    public boolean f248798e = true;

    /* renamed from: f */
    public boolean f248799f = true;

    /* renamed from: g */
    public boolean f248800g = true;

    /* renamed from: h */
    public boolean f248801h = true;

    /* renamed from: i */
    public boolean f248802i = true;

    /* renamed from: m */
    public boolean f248803m = true;

    /* renamed from: n */
    public boolean f248804n = true;

    /* renamed from: o */
    public boolean f248805o = true;

    /* renamed from: p */
    public boolean f248806p = true;

    /* renamed from: q */
    public boolean f248807q = true;

    /* renamed from: r */
    public boolean f248808r = true;

    /* renamed from: s */
    public boolean f248809s = true;

    /* renamed from: t */
    public boolean f248810t = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WepkgPreloadFiles");
        f248791u = i0Var;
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
        f248792v = new String[0];
        f248793w = 106079;
        f248794x = 106723335;
        f248795y = 351608024;
        f248796z = -735662143;
        A = 112909;
        B = -1392120434;
        C = 107902;
        D = -1211148345;
        E = 3530753;
        F = -2057421617;
        G = 1018565857;
        H = 1369213417;
        I = 2123822072;
        f248790J = -577982133;
        K = 108705909;
        L = initAutoDBInfo(cc.class);
        M = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[14];
        String[] strArr = new String[15];
        e0Var.f264827c = strArr;
        strArr[0] = "key";
        e0Var.f264828d.put("key", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "key";
        e0Var.f264827c[1] = "pkgId";
        e0Var.f264828d.put("pkgId", "TEXT");
        e0Var.f264827c[2] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "TEXT");
        e0Var.f264827c[3] = AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH;
        e0Var.f264828d.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "TEXT");
        e0Var.f264827c[4] = "rid";
        e0Var.f264828d.put("rid", "TEXT");
        e0Var.f264827c[5] = "mimeType";
        e0Var.f264828d.put("mimeType", "TEXT");
        e0Var.f264827c[6] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[7] = "downloadUrl";
        e0Var.f264828d.put("downloadUrl", "TEXT");
        e0Var.f264827c[8] = "size";
        e0Var.f264828d.put("size", "INTEGER");
        e0Var.f264827c[9] = "downloadNetType";
        e0Var.f264828d.put("downloadNetType", "INTEGER");
        e0Var.f264827c[10] = "completeDownload";
        e0Var.f264828d.put("completeDownload", "INTEGER default 'false' ");
        e0Var.f264827c[11] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[12] = "autoDownloadCount";
        e0Var.f264828d.put("autoDownloadCount", "INTEGER default '0' ");
        e0Var.f264827c[13] = "fileDownloadCount";
        e0Var.f264828d.put("fileDownloadCount", "INTEGER default '0' ");
        e0Var.f264827c[14] = "rowid";
        e0Var.f264829e = " key TEXT PRIMARY KEY ,  pkgId TEXT,  version TEXT,  filePath TEXT,  rid TEXT,  mimeType TEXT,  md5 TEXT,  downloadUrl TEXT,  size INTEGER,  downloadNetType INTEGER,  completeDownload INTEGER default 'false' ,  createTime LONG,  autoDownloadCount INTEGER default '0' ,  fileDownloadCount INTEGER default '0' ";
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
            if (f248793w == iHashCode) {
                try {
                    this.field_key = cursor.getString(i16);
                    this.f248797d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248794x == iHashCode) {
                try {
                    this.field_pkgId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248795y == iHashCode) {
                try {
                    this.field_version = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248796z == iHashCode) {
                try {
                    this.field_filePath = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A == iHashCode) {
                try {
                    this.field_rid = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B == iHashCode) {
                try {
                    this.field_mimeType = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_downloadUrl = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_size = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_downloadNetType = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_completeDownload = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_autoDownloadCount = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248790J == iHashCode) {
                try {
                    this.field_fileDownloadCount = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWepkgPreloadFiles", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248797d) {
            contentValues.put("key", this.field_key);
        }
        if (this.f248798e) {
            contentValues.put("pkgId", this.field_pkgId);
        }
        if (this.f248799f) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, this.field_version);
        }
        if (this.f248800g) {
            contentValues.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, this.field_filePath);
        }
        if (this.f248801h) {
            contentValues.put("rid", this.field_rid);
        }
        if (this.f248802i) {
            contentValues.put("mimeType", this.field_mimeType);
        }
        if (this.f248803m) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f248804n) {
            contentValues.put("downloadUrl", this.field_downloadUrl);
        }
        if (this.f248805o) {
            contentValues.put("size", Integer.valueOf(this.field_size));
        }
        if (this.f248806p) {
            contentValues.put("downloadNetType", Integer.valueOf(this.field_downloadNetType));
        }
        if (this.f248807q) {
            if (this.field_completeDownload) {
                contentValues.put("completeDownload", (Integer) 1);
            } else {
                contentValues.put("completeDownload", (Integer) 0);
            }
        }
        if (this.f248808r) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f248809s) {
            contentValues.put("autoDownloadCount", Integer.valueOf(this.field_autoDownloadCount));
        }
        if (this.f248810t) {
            contentValues.put("fileDownloadCount", Integer.valueOf(this.field_fileDownloadCount));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWepkgPreloadFiles", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WepkgPreloadFiles ( ");
        ht4.e0 e0Var = L;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248792v) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWepkgPreloadFiles", "createTableSql %s", str2);
            i0Var.i("WepkgPreloadFiles", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WepkgPreloadFiles", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWepkgPreloadFiles", "updateTableSql %s", str3);
            i0Var.i("WepkgPreloadFiles", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWepkgPreloadFiles", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return L;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return M;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_key;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248791u;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248791u.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("key")) {
            this.field_key = contentValues.getAsString("key");
            if (z16) {
                this.f248797d = true;
            }
        }
        if (contentValues.containsKey("pkgId")) {
            this.field_pkgId = contentValues.getAsString("pkgId");
            if (z16) {
                this.f248798e = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            if (z16) {
                this.f248799f = true;
            }
        }
        if (contentValues.containsKey(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
            this.field_filePath = contentValues.getAsString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
            if (z16) {
                this.f248800g = true;
            }
        }
        if (contentValues.containsKey("rid")) {
            this.field_rid = contentValues.getAsString("rid");
            if (z16) {
                this.f248801h = true;
            }
        }
        if (contentValues.containsKey("mimeType")) {
            this.field_mimeType = contentValues.getAsString("mimeType");
            if (z16) {
                this.f248802i = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f248803m = true;
            }
        }
        if (contentValues.containsKey("downloadUrl")) {
            this.field_downloadUrl = contentValues.getAsString("downloadUrl");
            if (z16) {
                this.f248804n = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsInteger("size").intValue();
            if (z16) {
                this.f248805o = true;
            }
        }
        if (contentValues.containsKey("downloadNetType")) {
            this.field_downloadNetType = contentValues.getAsInteger("downloadNetType").intValue();
            if (z16) {
                this.f248806p = true;
            }
        }
        if (contentValues.containsKey("completeDownload")) {
            this.field_completeDownload = contentValues.getAsInteger("completeDownload").intValue() != 0;
            if (z16) {
                this.f248807q = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f248808r = true;
            }
        }
        if (contentValues.containsKey("autoDownloadCount")) {
            this.field_autoDownloadCount = contentValues.getAsInteger("autoDownloadCount").intValue();
            if (z16) {
                this.f248809s = true;
            }
        }
        if (contentValues.containsKey("fileDownloadCount")) {
            this.field_fileDownloadCount = contentValues.getAsInteger("fileDownloadCount").intValue();
            if (z16) {
                this.f248810t = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
