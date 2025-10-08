package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n8 extends ht4.f0 {
    public static final lt4.i0 C;
    public static final String[] D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f251238J;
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

    /* renamed from: l1 */
    public static final kt4.e f251239l1;

    /* renamed from: p0 */
    public static final int f251240p0;

    /* renamed from: x0 */
    public static final int f251241x0;

    /* renamed from: y0 */
    public static final ht4.e0 f251242y0;
    public String field_bigHeadImg;
    public int field_checkTime;
    public String field_customInfoDetail;
    public int field_customInfoDetailVisible;
    public int field_enterprise_auth_status;
    public String field_finderUsername;
    public boolean field_hasSetReport;
    public String field_kefuToolsInfo;
    public int field_kefuType;
    public String field_kfUrl;
    public String field_locationType;
    public boolean field_needReport;
    public String field_nickname;
    public String field_nicknamePyInit;
    public String field_nicknamePyQuanPin;
    public String field_openImAppId;
    public String field_openImDescWordingId;
    public String field_smallHeadImg;
    public int field_source;
    public String field_ticket;
    public long field_type;
    public String field_username;

    /* renamed from: d */
    public boolean f251243d = true;

    /* renamed from: e */
    public boolean f251244e = true;

    /* renamed from: f */
    public boolean f251245f = true;

    /* renamed from: g */
    public boolean f251246g = true;

    /* renamed from: h */
    public boolean f251247h = true;

    /* renamed from: i */
    public boolean f251248i = true;

    /* renamed from: m */
    public boolean f251249m = true;

    /* renamed from: n */
    public boolean f251250n = true;

    /* renamed from: o */
    public boolean f251251o = true;

    /* renamed from: p */
    public boolean f251252p = true;

    /* renamed from: q */
    public boolean f251253q = true;

    /* renamed from: r */
    public boolean f251254r = true;

    /* renamed from: s */
    public boolean f251255s = true;

    /* renamed from: t */
    public boolean f251256t = true;

    /* renamed from: u */
    public boolean f251257u = true;

    /* renamed from: v */
    public boolean f251258v = true;

    /* renamed from: w */
    public boolean f251259w = true;

    /* renamed from: x */
    public boolean f251260x = true;

    /* renamed from: y */
    public boolean f251261y = true;

    /* renamed from: z */
    public boolean f251262z = true;
    public boolean A = true;
    public boolean B = true;

    static {
        lt4.i0 i0Var = new lt4.i0("OpenIMKefuContact");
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
        D = new String[]{"CREATE INDEX IF NOT EXISTS OpenIMKefuContact_username_index ON OpenIMKefuContact(username)"};
        E = -265713450;
        F = 70690926;
        G = -1301839709;
        H = 1551803068;
        I = -455752505;
        f251238J = 2066725741;
        K = 1685832366;
        L = 594986452;
        M = -896505829;
        N = 398583797;
        P = -528622238;
        Q = -1110754064;
        R = -873960692;
        S = 3575610;
        T = -1522671844;
        U = 101940756;
        V = -539261252;
        W = -1375370902;
        X = -58277745;
        Y = -23448957;
        Z = 305610624;
        f251240p0 = 24595083;
        f251241x0 = 108705909;
        f251242y0 = initAutoDBInfo(n8.class);
        f251239l1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[22];
        String[] strArr = new String[23];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT default '' ");
        e0Var.f264827c[2] = "bigHeadImg";
        e0Var.f264828d.put("bigHeadImg", "TEXT default '' ");
        e0Var.f264827c[3] = "smallHeadImg";
        e0Var.f264828d.put("smallHeadImg", "TEXT default '' ");
        e0Var.f264827c[4] = "nicknamePyInit";
        e0Var.f264828d.put("nicknamePyInit", "TEXT default '' ");
        e0Var.f264827c[5] = "nicknamePyQuanPin";
        e0Var.f264828d.put("nicknamePyQuanPin", "TEXT default '' ");
        e0Var.f264827c[6] = "openImAppId";
        e0Var.f264828d.put("openImAppId", "TEXT default '' ");
        e0Var.f264827c[7] = "openImDescWordingId";
        e0Var.f264828d.put("openImDescWordingId", "TEXT default '' ");
        e0Var.f264827c[8] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "INTEGER default '' ");
        e0Var.f264827c[9] = "checkTime";
        e0Var.f264828d.put("checkTime", "INTEGER default '0' ");
        e0Var.f264827c[10] = "customInfoDetailVisible";
        e0Var.f264828d.put("customInfoDetailVisible", "INTEGER");
        e0Var.f264827c[11] = "customInfoDetail";
        e0Var.f264828d.put("customInfoDetail", "TEXT");
        e0Var.f264827c[12] = "ticket";
        e0Var.f264828d.put("ticket", "TEXT");
        e0Var.f264827c[13] = "type";
        e0Var.f264828d.put("type", "LONG default '0' ");
        e0Var.f264827c[14] = "finderUsername";
        e0Var.f264828d.put("finderUsername", "TEXT default '' ");
        e0Var.f264827c[15] = "kfUrl";
        e0Var.f264828d.put("kfUrl", "TEXT default '' ");
        e0Var.f264827c[16] = "hasSetReport";
        e0Var.f264828d.put("hasSetReport", "INTEGER default 'false' ");
        e0Var.f264827c[17] = "needReport";
        e0Var.f264828d.put("needReport", "INTEGER default 'false' ");
        e0Var.f264827c[18] = "locationType";
        e0Var.f264828d.put("locationType", "TEXT default 'Wsg84' ");
        e0Var.f264827c[19] = "kefuType";
        e0Var.f264828d.put("kefuType", "INTEGER default '0' ");
        e0Var.f264827c[20] = "kefuToolsInfo";
        e0Var.f264828d.put("kefuToolsInfo", "TEXT default '' ");
        e0Var.f264827c[21] = "enterprise_auth_status";
        e0Var.f264828d.put("enterprise_auth_status", "INTEGER default '0' ");
        e0Var.f264827c[22] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  nickname TEXT default '' ,  bigHeadImg TEXT default '' ,  smallHeadImg TEXT default '' ,  nicknamePyInit TEXT default '' ,  nicknamePyQuanPin TEXT default '' ,  openImAppId TEXT default '' ,  openImDescWordingId TEXT default '' ,  source INTEGER default '' ,  checkTime INTEGER default '0' ,  customInfoDetailVisible INTEGER,  customInfoDetail TEXT,  ticket TEXT,  type LONG default '0' ,  finderUsername TEXT default '' ,  kfUrl TEXT default '' ,  hasSetReport INTEGER default 'false' ,  needReport INTEGER default 'false' ,  locationType TEXT default 'Wsg84' ,  kefuType INTEGER default '0' ,  kefuToolsInfo TEXT default '' ,  enterprise_auth_status INTEGER default '0' ";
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
            if (E == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f251243d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_bigHeadImg = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_smallHeadImg = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_nicknamePyInit = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251238J == iHashCode) {
                try {
                    this.field_nicknamePyQuanPin = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_openImAppId = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_openImDescWordingId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_source = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_checkTime = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_customInfoDetailVisible = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_customInfoDetail = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_ticket = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_type = cursor.getLong(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_finderUsername = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_kfUrl = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_hasSetReport = z16;
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_needReport = z16;
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_locationType = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_kefuType = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_kefuToolsInfo = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251240p0 == iHashCode) {
                try {
                    this.field_enterprise_auth_status = cursor.getInt(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseOpenIMKefuContact", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251241x0 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.field_username == null) {
            this.field_username = "";
        }
        if (this.f251243d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.field_nickname == null) {
            this.field_nickname = "";
        }
        if (this.f251244e) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.field_bigHeadImg == null) {
            this.field_bigHeadImg = "";
        }
        if (this.f251245f) {
            contentValues.put("bigHeadImg", this.field_bigHeadImg);
        }
        if (this.field_smallHeadImg == null) {
            this.field_smallHeadImg = "";
        }
        if (this.f251246g) {
            contentValues.put("smallHeadImg", this.field_smallHeadImg);
        }
        if (this.field_nicknamePyInit == null) {
            this.field_nicknamePyInit = "";
        }
        if (this.f251247h) {
            contentValues.put("nicknamePyInit", this.field_nicknamePyInit);
        }
        if (this.field_nicknamePyQuanPin == null) {
            this.field_nicknamePyQuanPin = "";
        }
        if (this.f251248i) {
            contentValues.put("nicknamePyQuanPin", this.field_nicknamePyQuanPin);
        }
        if (this.field_openImAppId == null) {
            this.field_openImAppId = "";
        }
        if (this.f251249m) {
            contentValues.put("openImAppId", this.field_openImAppId);
        }
        if (this.field_openImDescWordingId == null) {
            this.field_openImDescWordingId = "";
        }
        if (this.f251250n) {
            contentValues.put("openImDescWordingId", this.field_openImDescWordingId);
        }
        if (this.f251251o) {
            contentValues.put(oa.b.SOURCE, Integer.valueOf(this.field_source));
        }
        if (this.f251252p) {
            contentValues.put("checkTime", Integer.valueOf(this.field_checkTime));
        }
        if (this.f251253q) {
            contentValues.put("customInfoDetailVisible", Integer.valueOf(this.field_customInfoDetailVisible));
        }
        if (this.f251254r) {
            contentValues.put("customInfoDetail", this.field_customInfoDetail);
        }
        if (this.f251255s) {
            contentValues.put("ticket", this.field_ticket);
        }
        if (this.f251256t) {
            contentValues.put("type", Long.valueOf(this.field_type));
        }
        if (this.field_finderUsername == null) {
            this.field_finderUsername = "";
        }
        if (this.f251257u) {
            contentValues.put("finderUsername", this.field_finderUsername);
        }
        if (this.field_kfUrl == null) {
            this.field_kfUrl = "";
        }
        if (this.f251258v) {
            contentValues.put("kfUrl", this.field_kfUrl);
        }
        if (this.f251259w) {
            if (this.field_hasSetReport) {
                contentValues.put("hasSetReport", (Integer) 1);
            } else {
                contentValues.put("hasSetReport", (Integer) 0);
            }
        }
        if (this.f251260x) {
            if (this.field_needReport) {
                contentValues.put("needReport", (Integer) 1);
            } else {
                contentValues.put("needReport", (Integer) 0);
            }
        }
        if (this.field_locationType == null) {
            this.field_locationType = "Wsg84";
        }
        if (this.f251261y) {
            contentValues.put("locationType", this.field_locationType);
        }
        if (this.f251262z) {
            contentValues.put("kefuType", Integer.valueOf(this.field_kefuType));
        }
        if (this.field_kefuToolsInfo == null) {
            this.field_kefuToolsInfo = "";
        }
        if (this.A) {
            contentValues.put("kefuToolsInfo", this.field_kefuToolsInfo);
        }
        if (this.B) {
            contentValues.put("enterprise_auth_status", Integer.valueOf(this.field_enterprise_auth_status));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseOpenIMKefuContact", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS OpenIMKefuContact ( ");
        ht4.e0 e0Var = f251242y0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMKefuContact", "createTableSql %s", str2);
            i0Var.i("OpenIMKefuContact", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "OpenIMKefuContact", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMKefuContact", "updateTableSql %s", str3);
            i0Var.i("OpenIMKefuContact", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseOpenIMKefuContact", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251242y0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f251239l1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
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
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_USERNAME, this.field_username);
            oy0.f.b(jSONObject, "nickname", this.field_nickname);
            oy0.f.b(jSONObject, "bigHeadImg", this.field_bigHeadImg);
            oy0.f.b(jSONObject, "smallHeadImg", this.field_smallHeadImg);
            oy0.f.b(jSONObject, "nicknamePyInit", this.field_nicknamePyInit);
            oy0.f.b(jSONObject, "nicknamePyQuanPin", this.field_nicknamePyQuanPin);
            oy0.f.b(jSONObject, "openImAppId", this.field_openImAppId);
            oy0.f.b(jSONObject, "openImDescWordingId", this.field_openImDescWordingId);
            oy0.f.b(jSONObject, oa.b.SOURCE, Integer.valueOf(this.field_source));
            oy0.f.b(jSONObject, "checkTime", Integer.valueOf(this.field_checkTime));
            oy0.f.b(jSONObject, "customInfoDetailVisible", Integer.valueOf(this.field_customInfoDetailVisible));
            oy0.f.b(jSONObject, "customInfoDetail", this.field_customInfoDetail);
            oy0.f.b(jSONObject, "ticket", this.field_ticket);
            oy0.f.b(jSONObject, "type", Long.valueOf(this.field_type));
            oy0.f.b(jSONObject, "finderUsername", this.field_finderUsername);
            oy0.f.b(jSONObject, "kfUrl", this.field_kfUrl);
            oy0.f.b(jSONObject, "hasSetReport", Boolean.valueOf(this.field_hasSetReport));
            oy0.f.b(jSONObject, "needReport", Boolean.valueOf(this.field_needReport));
            oy0.f.b(jSONObject, "locationType", this.field_locationType);
            oy0.f.b(jSONObject, "kefuType", Integer.valueOf(this.field_kefuType));
            oy0.f.b(jSONObject, "kefuToolsInfo", this.field_kefuToolsInfo);
            oy0.f.b(jSONObject, "enterprise_auth_status", Integer.valueOf(this.field_enterprise_auth_status));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f251243d = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f251244e = true;
            }
        }
        if (contentValues.containsKey("bigHeadImg")) {
            this.field_bigHeadImg = contentValues.getAsString("bigHeadImg");
            if (z16) {
                this.f251245f = true;
            }
        }
        if (contentValues.containsKey("smallHeadImg")) {
            this.field_smallHeadImg = contentValues.getAsString("smallHeadImg");
            if (z16) {
                this.f251246g = true;
            }
        }
        if (contentValues.containsKey("nicknamePyInit")) {
            this.field_nicknamePyInit = contentValues.getAsString("nicknamePyInit");
            if (z16) {
                this.f251247h = true;
            }
        }
        if (contentValues.containsKey("nicknamePyQuanPin")) {
            this.field_nicknamePyQuanPin = contentValues.getAsString("nicknamePyQuanPin");
            if (z16) {
                this.f251248i = true;
            }
        }
        if (contentValues.containsKey("openImAppId")) {
            this.field_openImAppId = contentValues.getAsString("openImAppId");
            if (z16) {
                this.f251249m = true;
            }
        }
        if (contentValues.containsKey("openImDescWordingId")) {
            this.field_openImDescWordingId = contentValues.getAsString("openImDescWordingId");
            if (z16) {
                this.f251250n = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsInteger(oa.b.SOURCE).intValue();
            if (z16) {
                this.f251251o = true;
            }
        }
        if (contentValues.containsKey("checkTime")) {
            this.field_checkTime = contentValues.getAsInteger("checkTime").intValue();
            if (z16) {
                this.f251252p = true;
            }
        }
        if (contentValues.containsKey("customInfoDetailVisible")) {
            this.field_customInfoDetailVisible = contentValues.getAsInteger("customInfoDetailVisible").intValue();
            if (z16) {
                this.f251253q = true;
            }
        }
        if (contentValues.containsKey("customInfoDetail")) {
            this.field_customInfoDetail = contentValues.getAsString("customInfoDetail");
            if (z16) {
                this.f251254r = true;
            }
        }
        if (contentValues.containsKey("ticket")) {
            this.field_ticket = contentValues.getAsString("ticket");
            if (z16) {
                this.f251255s = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsLong("type").longValue();
            if (z16) {
                this.f251256t = true;
            }
        }
        if (contentValues.containsKey("finderUsername")) {
            this.field_finderUsername = contentValues.getAsString("finderUsername");
            if (z16) {
                this.f251257u = true;
            }
        }
        if (contentValues.containsKey("kfUrl")) {
            this.field_kfUrl = contentValues.getAsString("kfUrl");
            if (z16) {
                this.f251258v = true;
            }
        }
        if (contentValues.containsKey("hasSetReport")) {
            this.field_hasSetReport = contentValues.getAsInteger("hasSetReport").intValue() != 0;
            if (z16) {
                this.f251259w = true;
            }
        }
        if (contentValues.containsKey("needReport")) {
            this.field_needReport = contentValues.getAsInteger("needReport").intValue() != 0;
            if (z16) {
                this.f251260x = true;
            }
        }
        if (contentValues.containsKey("locationType")) {
            this.field_locationType = contentValues.getAsString("locationType");
            if (z16) {
                this.f251261y = true;
            }
        }
        if (contentValues.containsKey("kefuType")) {
            this.field_kefuType = contentValues.getAsInteger("kefuType").intValue();
            if (z16) {
                this.f251262z = true;
            }
        }
        if (contentValues.containsKey("kefuToolsInfo")) {
            this.field_kefuToolsInfo = contentValues.getAsString("kefuToolsInfo");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("enterprise_auth_status")) {
            this.field_enterprise_auth_status = contentValues.getAsInteger("enterprise_auth_status").intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
