package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class q extends ht4.f0 {
    public static final lt4.i0 B;
    public static final String[] C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f251886J;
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

    /* renamed from: p0, reason: collision with root package name */
    public static final ht4.e0 f251887p0;

    /* renamed from: x0, reason: collision with root package name */
    public static final kt4.e f251888x0;
    public String field_appId;
    public String field_clientAppDataId;
    public long field_createTime;
    public String field_fakeAeskey;
    public String field_fakeSignature;
    public String field_fileFullPath;
    public String field_fullXml;
    public boolean field_isUpload;
    public int field_isUseCdn;
    public long field_lastModifyTime;
    public String field_mediaId;
    public String field_mediaSvrId;
    public long field_msgInfoId;
    public String field_msgInfoTalker;
    public long field_netTimes;
    public long field_offset;
    public long field_sdkVer;
    public String field_signature;
    public long field_status;
    public long field_totalLen;
    public long field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f251889d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f251890e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f251891f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f251892g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f251893h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f251894i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f251895m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f251896n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f251897o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f251898p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f251899q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f251900r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f251901s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f251902t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f251903u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f251904v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f251905w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f251906x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f251907y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f251908z = true;
    public boolean A = true;

    static {
        lt4.i0 i0Var = new lt4.i0("appattach");
        B = i0Var;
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
        C = new String[0];
        D = 93028124;
        E = -906989303;
        F = 1928844902;
        G = 940773407;
        H = 1207926875;
        I = 3575610;
        f251886J = -849913807;
        K = -1019779949;
        L = -892481550;
        M = -164560949;
        N = 1369213417;
        P = 1420492253;
        Q = 62863600;
        R = -511248632;
        S = -1766053558;
        T = 1280960425;
        U = -162041104;
        V = 1073584312;
        W = 1104441061;
        X = 1183076579;
        Y = 828388104;
        Z = 108705909;
        f251887p0 = initAutoDBInfo(q.class);
        f251888x0 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[21];
        String[] strArr = new String[22];
        e0Var.f264827c = strArr;
        strArr[0] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[1] = "sdkVer";
        e0Var.f264828d.put("sdkVer", "LONG");
        e0Var.f264827c[2] = "mediaSvrId";
        e0Var.f264828d.put("mediaSvrId", "TEXT");
        e0Var.f264827c[3] = "mediaId";
        e0Var.f264828d.put("mediaId", "TEXT");
        e0Var.f264827c[4] = "clientAppDataId";
        e0Var.f264828d.put("clientAppDataId", "TEXT");
        e0Var.f264827c[5] = "type";
        e0Var.f264828d.put("type", "LONG");
        e0Var.f264827c[6] = "totalLen";
        e0Var.f264828d.put("totalLen", "LONG");
        e0Var.f264827c[7] = "offset";
        e0Var.f264828d.put("offset", "LONG");
        e0Var.f264827c[8] = "status";
        e0Var.f264828d.put("status", "LONG");
        e0Var.f264827c[9] = "isUpload";
        e0Var.f264828d.put("isUpload", "INTEGER");
        e0Var.f264827c[10] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[11] = "lastModifyTime";
        e0Var.f264828d.put("lastModifyTime", "LONG");
        e0Var.f264827c[12] = "fileFullPath";
        e0Var.f264828d.put("fileFullPath", "TEXT");
        e0Var.f264827c[13] = "fullXml";
        e0Var.f264828d.put("fullXml", "TEXT");
        e0Var.f264827c[14] = "msgInfoId";
        e0Var.f264828d.put("msgInfoId", "LONG");
        e0Var.f264827c[15] = "netTimes";
        e0Var.f264828d.put("netTimes", "LONG");
        e0Var.f264827c[16] = "isUseCdn";
        e0Var.f264828d.put("isUseCdn", "INTEGER");
        e0Var.f264827c[17] = "signature";
        e0Var.f264828d.put("signature", "TEXT");
        e0Var.f264827c[18] = "fakeAeskey";
        e0Var.f264828d.put("fakeAeskey", "TEXT");
        e0Var.f264827c[19] = "fakeSignature";
        e0Var.f264828d.put("fakeSignature", "TEXT");
        e0Var.f264827c[20] = "msgInfoTalker";
        e0Var.f264828d.put("msgInfoTalker", "TEXT");
        e0Var.f264827c[21] = "rowid";
        e0Var.f264829e = " appId TEXT,  sdkVer LONG,  mediaSvrId TEXT,  mediaId TEXT,  clientAppDataId TEXT,  type LONG,  totalLen LONG,  offset LONG,  status LONG,  isUpload INTEGER,  createTime LONG,  lastModifyTime LONG,  fileFullPath TEXT,  fullXml TEXT,  msgInfoId LONG,  netTimes LONG,  isUseCdn INTEGER,  signature TEXT,  fakeAeskey TEXT,  fakeSignature TEXT,  msgInfoTalker TEXT";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public boolean compareContent(ht4.f0 f0Var) {
        if (f0Var == null || !(f0Var instanceof q)) {
            return false;
        }
        q qVar = (q) f0Var;
        return oy0.f.a(this.field_appId, qVar.field_appId) && oy0.f.a(Long.valueOf(this.field_sdkVer), Long.valueOf(qVar.field_sdkVer)) && oy0.f.a(this.field_mediaSvrId, qVar.field_mediaSvrId) && oy0.f.a(this.field_mediaId, qVar.field_mediaId) && oy0.f.a(this.field_clientAppDataId, qVar.field_clientAppDataId) && oy0.f.a(Long.valueOf(this.field_type), Long.valueOf(qVar.field_type)) && oy0.f.a(Long.valueOf(this.field_totalLen), Long.valueOf(qVar.field_totalLen)) && oy0.f.a(Long.valueOf(this.field_offset), Long.valueOf(qVar.field_offset)) && oy0.f.a(Long.valueOf(this.field_status), Long.valueOf(qVar.field_status)) && oy0.f.a(Boolean.valueOf(this.field_isUpload), Boolean.valueOf(qVar.field_isUpload)) && oy0.f.a(Long.valueOf(this.field_createTime), Long.valueOf(qVar.field_createTime)) && oy0.f.a(Long.valueOf(this.field_lastModifyTime), Long.valueOf(qVar.field_lastModifyTime)) && oy0.f.a(this.field_fileFullPath, qVar.field_fileFullPath) && oy0.f.a(this.field_fullXml, qVar.field_fullXml) && oy0.f.a(Long.valueOf(this.field_msgInfoId), Long.valueOf(qVar.field_msgInfoId)) && oy0.f.a(Long.valueOf(this.field_netTimes), Long.valueOf(qVar.field_netTimes)) && oy0.f.a(Integer.valueOf(this.field_isUseCdn), Integer.valueOf(qVar.field_isUseCdn)) && oy0.f.a(this.field_signature, qVar.field_signature) && oy0.f.a(this.field_fakeAeskey, qVar.field_fakeAeskey) && oy0.f.a(this.field_fakeSignature, qVar.field_fakeSignature) && oy0.f.a(this.field_msgInfoTalker, qVar.field_msgInfoTalker);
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
            if (D == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_sdkVer = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_mediaSvrId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_mediaId = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_clientAppDataId = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_type = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251886J == iHashCode) {
                try {
                    this.field_totalLen = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_offset = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_status = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_isUpload = cursor.getInt(i16) != 0;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_lastModifyTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_fileFullPath = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_fullXml = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_msgInfoId = cursor.getLong(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_netTimes = cursor.getLong(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_isUseCdn = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_fakeAeskey = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_fakeSignature = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_msgInfoTalker = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseAppAttachInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251889d) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251890e) {
            contentValues.put("sdkVer", Long.valueOf(this.field_sdkVer));
        }
        if (this.f251891f) {
            contentValues.put("mediaSvrId", this.field_mediaSvrId);
        }
        if (this.f251892g) {
            contentValues.put("mediaId", this.field_mediaId);
        }
        if (this.f251893h) {
            contentValues.put("clientAppDataId", this.field_clientAppDataId);
        }
        if (this.f251894i) {
            contentValues.put("type", Long.valueOf(this.field_type));
        }
        if (this.f251895m) {
            contentValues.put("totalLen", Long.valueOf(this.field_totalLen));
        }
        if (this.f251896n) {
            contentValues.put("offset", Long.valueOf(this.field_offset));
        }
        if (this.f251897o) {
            contentValues.put("status", Long.valueOf(this.field_status));
        }
        if (this.f251898p) {
            if (this.field_isUpload) {
                contentValues.put("isUpload", (Integer) 1);
            } else {
                contentValues.put("isUpload", (Integer) 0);
            }
        }
        if (this.f251899q) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f251900r) {
            contentValues.put("lastModifyTime", Long.valueOf(this.field_lastModifyTime));
        }
        if (this.f251901s) {
            contentValues.put("fileFullPath", this.field_fileFullPath);
        }
        if (this.f251902t) {
            contentValues.put("fullXml", this.field_fullXml);
        }
        if (this.f251903u) {
            contentValues.put("msgInfoId", Long.valueOf(this.field_msgInfoId));
        }
        if (this.f251904v) {
            contentValues.put("netTimes", Long.valueOf(this.field_netTimes));
        }
        if (this.f251905w) {
            contentValues.put("isUseCdn", Integer.valueOf(this.field_isUseCdn));
        }
        if (this.f251906x) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.f251907y) {
            contentValues.put("fakeAeskey", this.field_fakeAeskey);
        }
        if (this.f251908z) {
            contentValues.put("fakeSignature", this.field_fakeSignature);
        }
        if (this.A) {
            contentValues.put("msgInfoTalker", this.field_msgInfoTalker);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseAppAttachInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS appattach ( ");
        ht4.e0 e0Var = f251887p0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : C) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppAttachInfo", "createTableSql %s", str2);
            i0Var.i("appattach", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "appattach", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppAttachInfo", "updateTableSql %s", str3);
            i0Var.i("appattach", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseAppAttachInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251887p0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251888x0;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return B;
    }

    @Override // ht4.f0
    public String getTableName() {
        return B.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251889d = true;
            }
        }
        if (contentValues.containsKey("sdkVer")) {
            this.field_sdkVer = contentValues.getAsLong("sdkVer").longValue();
            if (z16) {
                this.f251890e = true;
            }
        }
        if (contentValues.containsKey("mediaSvrId")) {
            this.field_mediaSvrId = contentValues.getAsString("mediaSvrId");
            if (z16) {
                this.f251891f = true;
            }
        }
        if (contentValues.containsKey("mediaId")) {
            this.field_mediaId = contentValues.getAsString("mediaId");
            if (z16) {
                this.f251892g = true;
            }
        }
        if (contentValues.containsKey("clientAppDataId")) {
            this.field_clientAppDataId = contentValues.getAsString("clientAppDataId");
            if (z16) {
                this.f251893h = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsLong("type").longValue();
            if (z16) {
                this.f251894i = true;
            }
        }
        if (contentValues.containsKey("totalLen")) {
            this.field_totalLen = contentValues.getAsLong("totalLen").longValue();
            if (z16) {
                this.f251895m = true;
            }
        }
        if (contentValues.containsKey("offset")) {
            this.field_offset = contentValues.getAsLong("offset").longValue();
            if (z16) {
                this.f251896n = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsLong("status").longValue();
            if (z16) {
                this.f251897o = true;
            }
        }
        if (contentValues.containsKey("isUpload")) {
            this.field_isUpload = contentValues.getAsInteger("isUpload").intValue() != 0;
            if (z16) {
                this.f251898p = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f251899q = true;
            }
        }
        if (contentValues.containsKey("lastModifyTime")) {
            this.field_lastModifyTime = contentValues.getAsLong("lastModifyTime").longValue();
            if (z16) {
                this.f251900r = true;
            }
        }
        if (contentValues.containsKey("fileFullPath")) {
            this.field_fileFullPath = contentValues.getAsString("fileFullPath");
            if (z16) {
                this.f251901s = true;
            }
        }
        if (contentValues.containsKey("fullXml")) {
            this.field_fullXml = contentValues.getAsString("fullXml");
            if (z16) {
                this.f251902t = true;
            }
        }
        if (contentValues.containsKey("msgInfoId")) {
            this.field_msgInfoId = contentValues.getAsLong("msgInfoId").longValue();
            if (z16) {
                this.f251903u = true;
            }
        }
        if (contentValues.containsKey("netTimes")) {
            this.field_netTimes = contentValues.getAsLong("netTimes").longValue();
            if (z16) {
                this.f251904v = true;
            }
        }
        if (contentValues.containsKey("isUseCdn")) {
            this.field_isUseCdn = contentValues.getAsInteger("isUseCdn").intValue();
            if (z16) {
                this.f251905w = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f251906x = true;
            }
        }
        if (contentValues.containsKey("fakeAeskey")) {
            this.field_fakeAeskey = contentValues.getAsString("fakeAeskey");
            if (z16) {
                this.f251907y = true;
            }
        }
        if (contentValues.containsKey("fakeSignature")) {
            this.field_fakeSignature = contentValues.getAsString("fakeSignature");
            if (z16) {
                this.f251908z = true;
            }
        }
        if (contentValues.containsKey("msgInfoTalker")) {
            this.field_msgInfoTalker = contentValues.getAsString("msgInfoTalker");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
