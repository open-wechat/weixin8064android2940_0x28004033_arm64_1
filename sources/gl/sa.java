package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sa extends ht4.f0 {
    public static final lt4.a A;
    public static final lt4.a B;
    public static final lt4.a C;
    public static final String[] D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f252493J;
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
    public static final ht4.e0 Y;
    public static final kt4.e Z;

    /* renamed from: y, reason: collision with root package name */
    public static final lt4.i0 f252494y;

    /* renamed from: z, reason: collision with root package name */
    public static final lt4.a f252495z;
    public byte[] field_attrBuf;
    public byte[] field_content;
    public int field_createTime;
    public int field_head;
    public int field_likeFlag;
    public int field_localFlag;
    public int field_localPrivate;
    public byte[] field_postBuf;
    public int field_pravited;
    public int field_serverExtFlag;
    public long field_snsId;
    public int field_sourceType;
    public String field_stringSeq;
    public int field_subType;
    public int field_type;
    public String field_userName;
    public String field_withTa;
    public int field_withTaHasOther;

    /* renamed from: d, reason: collision with root package name */
    public boolean f252496d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f252497e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f252498f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f252499g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f252500h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f252501i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f252502m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f252503n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f252504o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f252505p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f252506q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f252507r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f252508s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f252509t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f252510u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f252511v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f252512w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f252513x = true;

    static {
        lt4.i0 i0Var = new lt4.i0("StarSnsInfo");
        f252494y = i0Var;
        String tableName = i0Var.f300486a;
        f252495z = new lt4.a("rowid", "long", tableName, "");
        A = new lt4.a("snsId", "long", tableName, "");
        B = new lt4.a("userName", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        C = new lt4.a("createTime", "int", tableName, "");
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
        E = 109594803;
        F = -266666762;
        G = -1205623433;
        H = 1369213417;
        I = 3198432;
        f252493J = -1746354280;
        K = 3575610;
        L = -1111431691;
        M = 1102348195;
        N = -1388287679;
        P = -189292914;
        Q = -787570221;
        R = 748883849;
        S = 951530617;
        T = -674882878;
        U = -391239245;
        V = -1868521062;
        W = -331264918;
        X = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = "snsId";
        e0Var.f264828d.put("snsId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "snsId";
        e0Var.f264827c[1] = "userName";
        e0Var.f264828d.put("userName", "TEXT");
        e0Var.f264827c[2] = "localFlag";
        e0Var.f264828d.put("localFlag", "INTEGER");
        e0Var.f264827c[3] = "createTime";
        e0Var.f264828d.put("createTime", "INTEGER");
        e0Var.f264827c[4] = "head";
        e0Var.f264828d.put("head", "INTEGER");
        e0Var.f264827c[5] = "localPrivate";
        e0Var.f264828d.put("localPrivate", "INTEGER");
        e0Var.f264827c[6] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[7] = "sourceType";
        e0Var.f264828d.put("sourceType", "INTEGER");
        e0Var.f264827c[8] = "likeFlag";
        e0Var.f264828d.put("likeFlag", "INTEGER");
        e0Var.f264827c[9] = "pravited";
        e0Var.f264828d.put("pravited", "INTEGER");
        e0Var.f264827c[10] = "stringSeq";
        e0Var.f264828d.put("stringSeq", "TEXT");
        e0Var.f264827c[11] = na.COL_WITHTA;
        e0Var.f264828d.put(na.COL_WITHTA, "TEXT");
        e0Var.f264827c[12] = na.COL_WITHTAHASOTHER;
        e0Var.f264828d.put(na.COL_WITHTAHASOTHER, "INTEGER");
        e0Var.f264827c[13] = "content";
        e0Var.f264828d.put("content", "BLOB");
        e0Var.f264827c[14] = "attrBuf";
        e0Var.f264828d.put("attrBuf", "BLOB");
        e0Var.f264827c[15] = "postBuf";
        e0Var.f264828d.put("postBuf", "BLOB");
        e0Var.f264827c[16] = "subType";
        e0Var.f264828d.put("subType", "INTEGER");
        e0Var.f264827c[17] = na.COL_SERVEREXTFLAG;
        e0Var.f264828d.put(na.COL_SERVEREXTFLAG, "INTEGER");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " snsId LONG PRIMARY KEY ,  userName TEXT,  localFlag INTEGER,  createTime INTEGER,  head INTEGER,  localPrivate INTEGER,  type INTEGER,  sourceType INTEGER,  likeFlag INTEGER,  pravited INTEGER,  stringSeq TEXT,  withTa TEXT,  withTaHasOther INTEGER,  content BLOB,  attrBuf BLOB,  postBuf BLOB,  subType INTEGER,  serverExtFlag INTEGER";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        Y = e0Var;
        Z = new kt4.e();
    }

    public static final it4.c y0(sa saVar, boolean z16) {
        if (!z16) {
            return new it4.c(saVar, true, null, null, "MicroMsg.SDK.BaseStarSnsInfo");
        }
        saVar.getClass();
        kt4.c cVar = new kt4.c(kt4.b.f294020c, String.valueOf(saVar.getPrimaryKeyValue()), "MicroMsg.SDK.BaseStarSnsInfo");
        cVar.f294028d = saVar;
        return new it4.c(saVar, true, cVar, Z, "MicroMsg.SDK.BaseStarSnsInfo");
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
                    this.field_snsId = cursor.getLong(i16);
                    this.f252496d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_localFlag = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_head = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252493J == iHashCode) {
                try {
                    this.field_localPrivate = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_sourceType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_likeFlag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_pravited = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_stringSeq = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_withTa = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_withTaHasOther = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_content = cursor.getBlob(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_attrBuf = cursor.getBlob(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_postBuf = cursor.getBlob(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_serverExtFlag = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseStarSnsInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252496d) {
            contentValues.put("snsId", Long.valueOf(this.field_snsId));
        }
        if (this.f252497e) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f252498f) {
            contentValues.put("localFlag", Integer.valueOf(this.field_localFlag));
        }
        if (this.f252499g) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.f252500h) {
            contentValues.put("head", Integer.valueOf(this.field_head));
        }
        if (this.f252501i) {
            contentValues.put("localPrivate", Integer.valueOf(this.field_localPrivate));
        }
        if (this.f252502m) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f252503n) {
            contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
        }
        if (this.f252504o) {
            contentValues.put("likeFlag", Integer.valueOf(this.field_likeFlag));
        }
        if (this.f252505p) {
            contentValues.put("pravited", Integer.valueOf(this.field_pravited));
        }
        if (this.f252506q) {
            contentValues.put("stringSeq", this.field_stringSeq);
        }
        if (this.f252507r) {
            contentValues.put(na.COL_WITHTA, this.field_withTa);
        }
        if (this.f252508s) {
            contentValues.put(na.COL_WITHTAHASOTHER, Integer.valueOf(this.field_withTaHasOther));
        }
        if (this.f252509t) {
            contentValues.put("content", this.field_content);
        }
        if (this.f252510u) {
            contentValues.put("attrBuf", this.field_attrBuf);
        }
        if (this.f252511v) {
            contentValues.put("postBuf", this.field_postBuf);
        }
        if (this.f252512w) {
            contentValues.put("subType", Integer.valueOf(this.field_subType));
        }
        if (this.f252513x) {
            contentValues.put(na.COL_SERVEREXTFLAG, Integer.valueOf(this.field_serverExtFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseStarSnsInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS StarSnsInfo ( ");
        ht4.e0 e0Var = Y;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStarSnsInfo", "createTableSql %s", str2);
            i0Var.i("StarSnsInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "StarSnsInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStarSnsInfo", "updateTableSql %s", str3);
            i0Var.i("StarSnsInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseStarSnsInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return Y;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return Z;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_snsId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252494y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252494y.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("snsId")) {
            this.field_snsId = contentValues.getAsLong("snsId").longValue();
            if (z16) {
                this.f252496d = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f252497e = true;
            }
        }
        if (contentValues.containsKey("localFlag")) {
            this.field_localFlag = contentValues.getAsInteger("localFlag").intValue();
            if (z16) {
                this.f252498f = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.f252499g = true;
            }
        }
        if (contentValues.containsKey("head")) {
            this.field_head = contentValues.getAsInteger("head").intValue();
            if (z16) {
                this.f252500h = true;
            }
        }
        if (contentValues.containsKey("localPrivate")) {
            this.field_localPrivate = contentValues.getAsInteger("localPrivate").intValue();
            if (z16) {
                this.f252501i = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f252502m = true;
            }
        }
        if (contentValues.containsKey("sourceType")) {
            this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
            if (z16) {
                this.f252503n = true;
            }
        }
        if (contentValues.containsKey("likeFlag")) {
            this.field_likeFlag = contentValues.getAsInteger("likeFlag").intValue();
            if (z16) {
                this.f252504o = true;
            }
        }
        if (contentValues.containsKey("pravited")) {
            this.field_pravited = contentValues.getAsInteger("pravited").intValue();
            if (z16) {
                this.f252505p = true;
            }
        }
        if (contentValues.containsKey("stringSeq")) {
            this.field_stringSeq = contentValues.getAsString("stringSeq");
            if (z16) {
                this.f252506q = true;
            }
        }
        if (contentValues.containsKey(na.COL_WITHTA)) {
            this.field_withTa = contentValues.getAsString(na.COL_WITHTA);
            if (z16) {
                this.f252507r = true;
            }
        }
        if (contentValues.containsKey(na.COL_WITHTAHASOTHER)) {
            this.field_withTaHasOther = contentValues.getAsInteger(na.COL_WITHTAHASOTHER).intValue();
            if (z16) {
                this.f252508s = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsByteArray("content");
            if (z16) {
                this.f252509t = true;
            }
        }
        if (contentValues.containsKey("attrBuf")) {
            this.field_attrBuf = contentValues.getAsByteArray("attrBuf");
            if (z16) {
                this.f252510u = true;
            }
        }
        if (contentValues.containsKey("postBuf")) {
            this.field_postBuf = contentValues.getAsByteArray("postBuf");
            if (z16) {
                this.f252511v = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsInteger("subType").intValue();
            if (z16) {
                this.f252512w = true;
            }
        }
        if (contentValues.containsKey(na.COL_SERVEREXTFLAG)) {
            this.field_serverExtFlag = contentValues.getAsInteger(na.COL_SERVEREXTFLAG).intValue();
            if (z16) {
                this.f252513x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
