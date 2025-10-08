package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ha extends ht4.f0 {
    public static final lt4.i0 C;
    public static final String[] D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f249924J;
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

    /* renamed from: l1, reason: collision with root package name */
    public static final kt4.e f249925l1;

    /* renamed from: p0, reason: collision with root package name */
    public static final int f249926p0;

    /* renamed from: x0, reason: collision with root package name */
    public static final int f249927x0;

    /* renamed from: y0, reason: collision with root package name */
    public static final ht4.e0 f249928y0;
    public byte[] field_adsession;
    public String field_albumMd5;
    public String field_bgId;
    public String field_bgUrl;
    public byte[] field_faultS;
    public int field_iFlag;
    public int field_icount;
    public String field_imBGaeskey;
    public String field_imBGauthkey;
    public String field_imBGfileid;
    public String field_imBGmd5sum;
    public int field_istyle;
    public int field_lastFirstPageRequestErrCode;
    public int field_lastFirstPageRequestErrType;
    public int field_local_flag;
    public String field_md5;
    public String field_newerIds;
    public String field_older_bgId;
    public long field_snsBgId;
    public byte[] field_snsYearMonthInfo;
    public byte[] field_snsuser;
    public String field_userName;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249929d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249930e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249931f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249932g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249933h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249934i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249935m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249936n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249937o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f249938p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f249939q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f249940r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f249941s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f249942t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f249943u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f249944v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f249945w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f249946x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f249947y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f249948z = true;
    public boolean A = true;
    public boolean B = true;

    static {
        lt4.i0 i0Var = new lt4.i0("SnsExt");
        C = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        D = new String[0];
        E = -266666762;
        F = 107902;
        G = 1382781227;
        H = 3020864;
        I = 93658858;
        f249924J = -1284304757;
        K = 1303299008;
        L = -1179126040;
        M = 99161973;
        N = -1194055098;
        P = -1281619343;
        Q = -2053780008;
        R = -2052248253;
        S = 942938387;
        T = -167842004;
        U = -167325575;
        V = -1184670471;
        W = 1532060815;
        X = 1920329945;
        Y = -140408018;
        Z = -2033849930;
        f249926p0 = 2066955584;
        f249927x0 = 108705909;
        f249928y0 = initAutoDBInfo(ha.class);
        f249925l1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[22];
        String[] strArr = new String[23];
        e0Var.f264827c = strArr;
        strArr[0] = "userName";
        e0Var.f264828d.put("userName", "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = "userName";
        e0Var.f264827c[1] = "md5";
        e0Var.f264828d.put("md5", "TEXT");
        e0Var.f264827c[2] = "newerIds";
        e0Var.f264828d.put("newerIds", "TEXT");
        e0Var.f264827c[3] = "bgId";
        e0Var.f264828d.put("bgId", "TEXT");
        e0Var.f264827c[4] = "bgUrl";
        e0Var.f264828d.put("bgUrl", "TEXT");
        e0Var.f264827c[5] = "older_bgId";
        e0Var.f264828d.put("older_bgId", "TEXT");
        e0Var.f264827c[6] = "local_flag";
        e0Var.f264828d.put("local_flag", "INTEGER");
        e0Var.f264827c[7] = "istyle";
        e0Var.f264828d.put("istyle", "INTEGER");
        e0Var.f264827c[8] = "iFlag";
        e0Var.f264828d.put("iFlag", "INTEGER");
        e0Var.f264827c[9] = "icount";
        e0Var.f264828d.put("icount", "INTEGER");
        e0Var.f264827c[10] = "faultS";
        e0Var.f264828d.put("faultS", "BLOB");
        e0Var.f264827c[11] = "snsBgId";
        e0Var.f264828d.put("snsBgId", "LONG");
        e0Var.f264827c[12] = "snsuser";
        e0Var.f264828d.put("snsuser", "BLOB");
        e0Var.f264827c[13] = "adsession";
        e0Var.f264828d.put("adsession", "BLOB");
        e0Var.f264827c[14] = "lastFirstPageRequestErrCode";
        e0Var.f264828d.put("lastFirstPageRequestErrCode", "INTEGER");
        e0Var.f264827c[15] = "lastFirstPageRequestErrType";
        e0Var.f264828d.put("lastFirstPageRequestErrType", "INTEGER");
        e0Var.f264827c[16] = "snsYearMonthInfo";
        e0Var.f264828d.put("snsYearMonthInfo", "BLOB");
        e0Var.f264827c[17] = "albumMd5";
        e0Var.f264828d.put("albumMd5", "TEXT");
        e0Var.f264827c[18] = "imBGaeskey";
        e0Var.f264828d.put("imBGaeskey", "TEXT");
        e0Var.f264827c[19] = "imBGauthkey";
        e0Var.f264828d.put("imBGauthkey", "TEXT");
        e0Var.f264827c[20] = "imBGmd5sum";
        e0Var.f264828d.put("imBGmd5sum", "TEXT");
        e0Var.f264827c[21] = "imBGfileid";
        e0Var.f264828d.put("imBGfileid", "TEXT");
        e0Var.f264827c[22] = "rowid";
        e0Var.f264829e = " userName TEXT default ''  PRIMARY KEY ,  md5 TEXT,  newerIds TEXT,  bgId TEXT,  bgUrl TEXT,  older_bgId TEXT,  local_flag INTEGER,  istyle INTEGER,  iFlag INTEGER,  icount INTEGER,  faultS BLOB,  snsBgId LONG,  snsuser BLOB,  adsession BLOB,  lastFirstPageRequestErrCode INTEGER,  lastFirstPageRequestErrType INTEGER,  snsYearMonthInfo BLOB,  albumMd5 TEXT,  imBGaeskey TEXT,  imBGauthkey TEXT,  imBGmd5sum TEXT,  imBGfileid TEXT";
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
            if (E == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                    this.f249929d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_newerIds = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_bgId = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_bgUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249924J == iHashCode) {
                try {
                    this.field_older_bgId = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_local_flag = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_istyle = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_iFlag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_icount = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_faultS = cursor.getBlob(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_snsBgId = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_snsuser = cursor.getBlob(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_adsession = cursor.getBlob(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_lastFirstPageRequestErrCode = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_lastFirstPageRequestErrType = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_snsYearMonthInfo = cursor.getBlob(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_albumMd5 = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_imBGaeskey = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_imBGauthkey = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_imBGmd5sum = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249926p0 == iHashCode) {
                try {
                    this.field_imBGfileid = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseSnsExt", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249927x0 == iHashCode) {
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
        if (this.f249929d) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f249930e) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f249931f) {
            contentValues.put("newerIds", this.field_newerIds);
        }
        if (this.f249932g) {
            contentValues.put("bgId", this.field_bgId);
        }
        if (this.f249933h) {
            contentValues.put("bgUrl", this.field_bgUrl);
        }
        if (this.f249934i) {
            contentValues.put("older_bgId", this.field_older_bgId);
        }
        if (this.f249935m) {
            contentValues.put("local_flag", Integer.valueOf(this.field_local_flag));
        }
        if (this.f249936n) {
            contentValues.put("istyle", Integer.valueOf(this.field_istyle));
        }
        if (this.f249937o) {
            contentValues.put("iFlag", Integer.valueOf(this.field_iFlag));
        }
        if (this.f249938p) {
            contentValues.put("icount", Integer.valueOf(this.field_icount));
        }
        if (this.f249939q) {
            contentValues.put("faultS", this.field_faultS);
        }
        if (this.f249940r) {
            contentValues.put("snsBgId", Long.valueOf(this.field_snsBgId));
        }
        if (this.f249941s) {
            contentValues.put("snsuser", this.field_snsuser);
        }
        if (this.f249942t) {
            contentValues.put("adsession", this.field_adsession);
        }
        if (this.f249943u) {
            contentValues.put("lastFirstPageRequestErrCode", Integer.valueOf(this.field_lastFirstPageRequestErrCode));
        }
        if (this.f249944v) {
            contentValues.put("lastFirstPageRequestErrType", Integer.valueOf(this.field_lastFirstPageRequestErrType));
        }
        if (this.f249945w) {
            contentValues.put("snsYearMonthInfo", this.field_snsYearMonthInfo);
        }
        if (this.f249946x) {
            contentValues.put("albumMd5", this.field_albumMd5);
        }
        if (this.f249947y) {
            contentValues.put("imBGaeskey", this.field_imBGaeskey);
        }
        if (this.f249948z) {
            contentValues.put("imBGauthkey", this.field_imBGauthkey);
        }
        if (this.A) {
            contentValues.put("imBGmd5sum", this.field_imBGmd5sum);
        }
        if (this.B) {
            contentValues.put("imBGfileid", this.field_imBGfileid);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseSnsExt", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsExt ( ");
        ht4.e0 e0Var = f249928y0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsExt", "createTableSql %s", str2);
            i0Var.i("SnsExt", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "SnsExt", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsExt", "updateTableSql %s", str3);
            i0Var.i("SnsExt", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseSnsExt", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f249928y0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f249925l1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_userName;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return C;
    }

    @Override // ht4.f0
    public String getTableName() {
        return C.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f249929d = true;
            }
        }
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f249930e = true;
            }
        }
        if (contentValues.containsKey("newerIds")) {
            this.field_newerIds = contentValues.getAsString("newerIds");
            if (z16) {
                this.f249931f = true;
            }
        }
        if (contentValues.containsKey("bgId")) {
            this.field_bgId = contentValues.getAsString("bgId");
            if (z16) {
                this.f249932g = true;
            }
        }
        if (contentValues.containsKey("bgUrl")) {
            this.field_bgUrl = contentValues.getAsString("bgUrl");
            if (z16) {
                this.f249933h = true;
            }
        }
        if (contentValues.containsKey("older_bgId")) {
            this.field_older_bgId = contentValues.getAsString("older_bgId");
            if (z16) {
                this.f249934i = true;
            }
        }
        if (contentValues.containsKey("local_flag")) {
            this.field_local_flag = contentValues.getAsInteger("local_flag").intValue();
            if (z16) {
                this.f249935m = true;
            }
        }
        if (contentValues.containsKey("istyle")) {
            this.field_istyle = contentValues.getAsInteger("istyle").intValue();
            if (z16) {
                this.f249936n = true;
            }
        }
        if (contentValues.containsKey("iFlag")) {
            this.field_iFlag = contentValues.getAsInteger("iFlag").intValue();
            if (z16) {
                this.f249937o = true;
            }
        }
        if (contentValues.containsKey("icount")) {
            this.field_icount = contentValues.getAsInteger("icount").intValue();
            if (z16) {
                this.f249938p = true;
            }
        }
        if (contentValues.containsKey("faultS")) {
            this.field_faultS = contentValues.getAsByteArray("faultS");
            if (z16) {
                this.f249939q = true;
            }
        }
        if (contentValues.containsKey("snsBgId")) {
            this.field_snsBgId = contentValues.getAsLong("snsBgId").longValue();
            if (z16) {
                this.f249940r = true;
            }
        }
        if (contentValues.containsKey("snsuser")) {
            this.field_snsuser = contentValues.getAsByteArray("snsuser");
            if (z16) {
                this.f249941s = true;
            }
        }
        if (contentValues.containsKey("adsession")) {
            this.field_adsession = contentValues.getAsByteArray("adsession");
            if (z16) {
                this.f249942t = true;
            }
        }
        if (contentValues.containsKey("lastFirstPageRequestErrCode")) {
            this.field_lastFirstPageRequestErrCode = contentValues.getAsInteger("lastFirstPageRequestErrCode").intValue();
            if (z16) {
                this.f249943u = true;
            }
        }
        if (contentValues.containsKey("lastFirstPageRequestErrType")) {
            this.field_lastFirstPageRequestErrType = contentValues.getAsInteger("lastFirstPageRequestErrType").intValue();
            if (z16) {
                this.f249944v = true;
            }
        }
        if (contentValues.containsKey("snsYearMonthInfo")) {
            this.field_snsYearMonthInfo = contentValues.getAsByteArray("snsYearMonthInfo");
            if (z16) {
                this.f249945w = true;
            }
        }
        if (contentValues.containsKey("albumMd5")) {
            this.field_albumMd5 = contentValues.getAsString("albumMd5");
            if (z16) {
                this.f249946x = true;
            }
        }
        if (contentValues.containsKey("imBGaeskey")) {
            this.field_imBGaeskey = contentValues.getAsString("imBGaeskey");
            if (z16) {
                this.f249947y = true;
            }
        }
        if (contentValues.containsKey("imBGauthkey")) {
            this.field_imBGauthkey = contentValues.getAsString("imBGauthkey");
            if (z16) {
                this.f249948z = true;
            }
        }
        if (contentValues.containsKey("imBGmd5sum")) {
            this.field_imBGmd5sum = contentValues.getAsString("imBGmd5sum");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("imBGfileid")) {
            this.field_imBGfileid = contentValues.getAsString("imBGfileid");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
