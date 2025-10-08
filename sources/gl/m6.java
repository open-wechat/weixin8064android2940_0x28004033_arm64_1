package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m6 extends ht4.f0 {
    public static final lt4.a A;
    public static final lt4.a B;
    public static final lt4.a C;
    public static final lt4.a D;
    public static final String[] E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f250922J;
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
    public static final ht4.e0 f250923p0;

    /* renamed from: x0, reason: collision with root package name */
    public static final kt4.e f250924x0;

    /* renamed from: z, reason: collision with root package name */
    public static final lt4.i0 f250925z;
    private byte[] field_attrBuf;
    private byte[] field_content;
    private int field_createTime;
    private int field_head;
    private int field_isStar;
    private int field_likeFlag;
    private int field_localFlag;
    private int field_localPrivate;
    private byte[] field_postBuf;
    private int field_pravited;
    private int field_serverExtFlag;
    private long field_snsId;
    private int field_sourceType;
    private String field_stringSeq;
    private int field_subType;
    private int field_type;
    private String field_userName;
    private String field_withTa;
    private int field_withTaHasOther;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250926d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250927e = false;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250928f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250929g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250930h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250931i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250932m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250933n = false;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250934o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250935p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f250936q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f250937r = false;

    /* renamed from: s, reason: collision with root package name */
    public boolean f250938s = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f250939t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f250940u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f250941v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f250942w = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f250943x = false;

    /* renamed from: y, reason: collision with root package name */
    public boolean f250944y = false;

    static {
        lt4.i0 i0Var = new lt4.i0(na.TABLE_NAME);
        f250925z = i0Var;
        String tableName = i0Var.f300486a;
        A = new lt4.a("rowid", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        B = new lt4.a("createTime", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        C = new lt4.a("sourceType", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        D = new lt4.a("stringSeq", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        E = new String[0];
        F = 109594803;
        G = -266666762;
        H = -1205623433;
        I = 1369213417;
        f250922J = 3198432;
        K = -1746354280;
        L = 3575610;
        M = -1111431691;
        N = 1102348195;
        P = -1388287679;
        Q = -189292914;
        R = -787570221;
        S = 748883849;
        T = 951530617;
        U = -674882878;
        V = -391239245;
        W = -1868521062;
        X = -331264918;
        Y = -1180114276;
        Z = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[19];
        String[] strArr = new String[20];
        e0Var.f264827c = strArr;
        strArr[0] = "snsId";
        e0Var.f264828d.put("snsId", "LONG");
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
        e0Var.f264827c[18] = "isStar";
        e0Var.f264828d.put("isStar", "INTEGER default '0' ");
        e0Var.f264827c[19] = "rowid";
        e0Var.f264829e = " snsId LONG,  userName TEXT,  localFlag INTEGER,  createTime INTEGER,  head INTEGER,  localPrivate INTEGER,  type INTEGER,  sourceType INTEGER,  likeFlag INTEGER,  pravited INTEGER,  stringSeq TEXT,  withTa TEXT,  withTaHasOther INTEGER,  content BLOB,  attrBuf BLOB,  postBuf BLOB,  subType INTEGER,  serverExtFlag INTEGER,  isStar INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f250923p0 = e0Var;
        f250924x0 = new kt4.e();
    }

    public byte[] D0() {
        return this.field_attrBuf;
    }

    public byte[] E0() {
        return this.field_content;
    }

    public int F0() {
        return this.field_serverExtFlag;
    }

    public long G0() {
        return this.field_snsId;
    }

    public void I0(byte[] bArr) {
        this.field_content = bArr;
        this.f250939t = true;
    }

    public void J0(int i16) {
        this.field_localPrivate = i16;
        this.f250931i = true;
    }

    public void K0(String str) {
        this.field_withTa = str;
        this.f250937r = true;
    }

    public void L0(int i16) {
        this.field_withTaHasOther = i16;
        this.f250938s = true;
    }

    public boolean compareContent(ht4.f0 f0Var) {
        if (f0Var == null || !(f0Var instanceof m6)) {
            return false;
        }
        m6 m6Var = (m6) f0Var;
        return oy0.f.a(Long.valueOf(this.field_snsId), Long.valueOf(m6Var.field_snsId)) && oy0.f.a(this.field_userName, m6Var.field_userName) && oy0.f.a(Integer.valueOf(this.field_localFlag), Integer.valueOf(m6Var.field_localFlag)) && oy0.f.a(Integer.valueOf(this.field_createTime), Integer.valueOf(m6Var.field_createTime)) && oy0.f.a(Integer.valueOf(this.field_head), Integer.valueOf(m6Var.field_head)) && oy0.f.a(Integer.valueOf(this.field_localPrivate), Integer.valueOf(m6Var.field_localPrivate)) && oy0.f.a(Integer.valueOf(this.field_type), Integer.valueOf(m6Var.field_type)) && oy0.f.a(Integer.valueOf(this.field_sourceType), Integer.valueOf(m6Var.field_sourceType)) && oy0.f.a(Integer.valueOf(this.field_likeFlag), Integer.valueOf(m6Var.field_likeFlag)) && oy0.f.a(Integer.valueOf(this.field_pravited), Integer.valueOf(m6Var.field_pravited)) && oy0.f.a(this.field_stringSeq, m6Var.field_stringSeq) && oy0.f.a(this.field_withTa, m6Var.field_withTa) && oy0.f.a(Integer.valueOf(this.field_withTaHasOther), Integer.valueOf(m6Var.field_withTaHasOther)) && oy0.f.a(this.field_content, m6Var.field_content) && oy0.f.a(this.field_attrBuf, m6Var.field_attrBuf) && oy0.f.a(this.field_postBuf, m6Var.field_postBuf) && oy0.f.a(Integer.valueOf(this.field_subType), Integer.valueOf(m6Var.field_subType)) && oy0.f.a(Integer.valueOf(this.field_serverExtFlag), Integer.valueOf(m6Var.field_serverExtFlag)) && oy0.f.a(Integer.valueOf(this.field_isStar), Integer.valueOf(m6Var.field_isStar));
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
            if (F == iHashCode) {
                try {
                    this.field_snsId = cursor.getLong(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_userName = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_localFlag = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250922J == iHashCode) {
                try {
                    this.field_head = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_localPrivate = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_sourceType = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_likeFlag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_pravited = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_stringSeq = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_withTa = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_withTaHasOther = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_content = cursor.getBlob(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_attrBuf = cursor.getBlob(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_postBuf = cursor.getBlob(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_subType = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_serverExtFlag = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_isStar = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseImproveSnsInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250926d) {
            contentValues.put("snsId", Long.valueOf(this.field_snsId));
        }
        if (this.f250927e) {
            contentValues.put("userName", this.field_userName);
        }
        if (this.f250928f) {
            contentValues.put("localFlag", Integer.valueOf(this.field_localFlag));
        }
        if (this.f250929g) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.f250930h) {
            contentValues.put("head", Integer.valueOf(this.field_head));
        }
        if (this.f250931i) {
            contentValues.put("localPrivate", Integer.valueOf(this.field_localPrivate));
        }
        if (this.f250932m) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250933n) {
            contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
        }
        if (this.f250934o) {
            contentValues.put("likeFlag", Integer.valueOf(this.field_likeFlag));
        }
        if (this.f250935p) {
            contentValues.put("pravited", Integer.valueOf(this.field_pravited));
        }
        if (this.f250936q) {
            contentValues.put("stringSeq", this.field_stringSeq);
        }
        if (this.f250937r) {
            contentValues.put(na.COL_WITHTA, this.field_withTa);
        }
        if (this.f250938s) {
            contentValues.put(na.COL_WITHTAHASOTHER, Integer.valueOf(this.field_withTaHasOther));
        }
        if (this.f250939t) {
            contentValues.put("content", this.field_content);
        }
        if (this.f250940u) {
            contentValues.put("attrBuf", this.field_attrBuf);
        }
        if (this.f250941v) {
            contentValues.put("postBuf", this.field_postBuf);
        }
        if (this.f250942w) {
            contentValues.put("subType", Integer.valueOf(this.field_subType));
        }
        if (this.f250943x) {
            contentValues.put(na.COL_SERVEREXTFLAG, Integer.valueOf(this.field_serverExtFlag));
        }
        if (this.f250944y) {
            contentValues.put("isStar", Integer.valueOf(this.field_isStar));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseImproveSnsInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS SnsInfo ( ");
        ht4.e0 e0Var = f250923p0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : E) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseImproveSnsInfo", "createTableSql %s", str2);
            i0Var.i(na.TABLE_NAME, str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, na.TABLE_NAME, i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseImproveSnsInfo", "updateTableSql %s", str3);
            i0Var.i(na.TABLE_NAME, str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseImproveSnsInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public int getCreateTime() {
        return this.field_createTime;
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250923p0;
    }

    public int getHead() {
        return this.field_head;
    }

    public int getLikeFlag() {
        return this.field_likeFlag;
    }

    public int getLocalFlag() {
        return this.field_localFlag;
    }

    public int getLocalPrivate() {
        return this.field_localPrivate;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250924x0;
    }

    public byte[] getPostBuf() {
        return this.field_postBuf;
    }

    public int getPravited() {
        return this.field_pravited;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    public int getSourceType() {
        return this.field_sourceType;
    }

    public String getStringSeq() {
        return this.field_stringSeq;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250925z;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250925z.f300486a;
    }

    public int getType() {
        return this.field_type;
    }

    public String getUserName() {
        return this.field_userName;
    }

    public void setCreateTime(int i16) {
        this.field_createTime = i16;
        this.f250929g = true;
    }

    public void setHead(int i16) {
        this.field_head = i16;
        this.f250930h = true;
    }

    public void setLikeFlag(int i16) {
        this.field_likeFlag = i16;
        this.f250934o = true;
    }

    public void setSnsId(long j16) {
        this.field_snsId = j16;
        this.f250926d = true;
    }

    public ContentValues y0() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("snsId", Long.valueOf(this.field_snsId));
        contentValues.put("userName", this.field_userName);
        contentValues.put("localFlag", Integer.valueOf(this.field_localFlag));
        contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        contentValues.put("head", Integer.valueOf(this.field_head));
        contentValues.put("localPrivate", Integer.valueOf(this.field_localPrivate));
        contentValues.put("type", Integer.valueOf(this.field_type));
        contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
        contentValues.put("likeFlag", Integer.valueOf(this.field_likeFlag));
        contentValues.put("pravited", Integer.valueOf(this.field_pravited));
        contentValues.put("stringSeq", this.field_stringSeq);
        contentValues.put(na.COL_WITHTA, this.field_withTa);
        contentValues.put(na.COL_WITHTAHASOTHER, Integer.valueOf(this.field_withTaHasOther));
        contentValues.put("content", this.field_content);
        contentValues.put("attrBuf", this.field_attrBuf);
        contentValues.put("postBuf", this.field_postBuf);
        contentValues.put("subType", Integer.valueOf(this.field_subType));
        contentValues.put(na.COL_SERVEREXTFLAG, Integer.valueOf(this.field_serverExtFlag));
        contentValues.put("isStar", Integer.valueOf(this.field_isStar));
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("snsId")) {
            this.field_snsId = contentValues.getAsLong("snsId").longValue();
            if (z16) {
                this.f250926d = true;
            }
        }
        if (contentValues.containsKey("userName")) {
            this.field_userName = contentValues.getAsString("userName");
            if (z16) {
                this.f250927e = true;
            }
        }
        if (contentValues.containsKey("localFlag")) {
            this.field_localFlag = contentValues.getAsInteger("localFlag").intValue();
            if (z16) {
                this.f250928f = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.f250929g = true;
            }
        }
        if (contentValues.containsKey("head")) {
            this.field_head = contentValues.getAsInteger("head").intValue();
            if (z16) {
                this.f250930h = true;
            }
        }
        if (contentValues.containsKey("localPrivate")) {
            this.field_localPrivate = contentValues.getAsInteger("localPrivate").intValue();
            if (z16) {
                this.f250931i = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250932m = true;
            }
        }
        if (contentValues.containsKey("sourceType")) {
            this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
            if (z16) {
                this.f250933n = true;
            }
        }
        if (contentValues.containsKey("likeFlag")) {
            this.field_likeFlag = contentValues.getAsInteger("likeFlag").intValue();
            if (z16) {
                this.f250934o = true;
            }
        }
        if (contentValues.containsKey("pravited")) {
            this.field_pravited = contentValues.getAsInteger("pravited").intValue();
            if (z16) {
                this.f250935p = true;
            }
        }
        if (contentValues.containsKey("stringSeq")) {
            this.field_stringSeq = contentValues.getAsString("stringSeq");
            if (z16) {
                this.f250936q = true;
            }
        }
        if (contentValues.containsKey(na.COL_WITHTA)) {
            this.field_withTa = contentValues.getAsString(na.COL_WITHTA);
            if (z16) {
                this.f250937r = true;
            }
        }
        if (contentValues.containsKey(na.COL_WITHTAHASOTHER)) {
            this.field_withTaHasOther = contentValues.getAsInteger(na.COL_WITHTAHASOTHER).intValue();
            if (z16) {
                this.f250938s = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsByteArray("content");
            if (z16) {
                this.f250939t = true;
            }
        }
        if (contentValues.containsKey("attrBuf")) {
            this.field_attrBuf = contentValues.getAsByteArray("attrBuf");
            if (z16) {
                this.f250940u = true;
            }
        }
        if (contentValues.containsKey("postBuf")) {
            this.field_postBuf = contentValues.getAsByteArray("postBuf");
            if (z16) {
                this.f250941v = true;
            }
        }
        if (contentValues.containsKey("subType")) {
            this.field_subType = contentValues.getAsInteger("subType").intValue();
            if (z16) {
                this.f250942w = true;
            }
        }
        if (contentValues.containsKey(na.COL_SERVEREXTFLAG)) {
            this.field_serverExtFlag = contentValues.getAsInteger(na.COL_SERVEREXTFLAG).intValue();
            if (z16) {
                this.f250943x = true;
            }
        }
        if (contentValues.containsKey("isStar")) {
            this.field_isStar = contentValues.getAsInteger("isStar").intValue();
            if (z16) {
                this.f250944y = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
