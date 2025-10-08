package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class f1 extends ht4.f0 {
    public static final lt4.i0 A;
    public static final String[] B;
    public static final int C;
    public static final int D;
    public static final int E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f249296J;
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
    public int field_acceptType;
    public String field_appId;
    public String field_attrSyncVersion;
    public int field_bitFlag;
    public int field_brandFlag;
    public String field_brandIconURL;
    public String field_brandInfo;
    public String field_brandList;
    public String field_brandListContent;
    public String field_brandListVersion;
    public String field_enterpriseFather;
    public String field_extInfo;
    public int field_hadAlert;
    public long field_incrementUpdateTime;
    public String field_kfWorkerId;
    public int field_specialType;
    public int field_status;
    public int field_type;
    public long field_updateTime;
    public String field_username;

    /* renamed from: d, reason: collision with root package name */
    public boolean f249297d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f249298e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f249299f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f249300g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f249301h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f249302i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f249303m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f249304n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f249305o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f249306p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f249307q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f249308r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f249309s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f249310t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f249311u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f249312v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f249313w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f249314x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f249315y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f249316z = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizInfo");
        A = i0Var;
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
        B = new String[0];
        C = -265713450;
        D = 93028124;
        E = -787524411;
        F = -79730605;
        G = 520191988;
        H = -787700845;
        I = -1306498449;
        f249296J = -787609387;
        K = -571464529;
        L = -295931082;
        M = -316545647;
        N = -1226967966;
        P = 3575610;
        Q = -892481550;
        R = 1022482461;
        S = 871127988;
        T = -872398957;
        U = -73178356;
        V = 1510775813;
        W = -103570919;
        X = 108705909;
        Y = initAutoDBInfo(f1.class);
        Z = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[20];
        String[] strArr = new String[21];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[2] = "brandList";
        e0Var.f264828d.put("brandList", "TEXT default '' ");
        e0Var.f264827c[3] = "brandListVersion";
        e0Var.f264828d.put("brandListVersion", "TEXT");
        e0Var.f264827c[4] = "brandListContent";
        e0Var.f264828d.put("brandListContent", "TEXT");
        e0Var.f264827c[5] = "brandFlag";
        e0Var.f264828d.put("brandFlag", "INTEGER");
        e0Var.f264827c[6] = "extInfo";
        e0Var.f264828d.put("extInfo", "TEXT");
        e0Var.f264827c[7] = "brandInfo";
        e0Var.f264828d.put("brandInfo", "TEXT");
        e0Var.f264827c[8] = "brandIconURL";
        e0Var.f264828d.put("brandIconURL", "TEXT");
        e0Var.f264827c[9] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[10] = "hadAlert";
        e0Var.f264828d.put("hadAlert", "INTEGER");
        e0Var.f264827c[11] = "acceptType";
        e0Var.f264828d.put("acceptType", "INTEGER default '0' ");
        e0Var.f264827c[12] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[13] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[14] = "enterpriseFather";
        e0Var.f264828d.put("enterpriseFather", "TEXT");
        e0Var.f264827c[15] = "kfWorkerId";
        e0Var.f264828d.put("kfWorkerId", "TEXT");
        e0Var.f264827c[16] = "specialType";
        e0Var.f264828d.put("specialType", "INTEGER");
        e0Var.f264827c[17] = "attrSyncVersion";
        e0Var.f264828d.put("attrSyncVersion", "TEXT");
        e0Var.f264827c[18] = "incrementUpdateTime";
        e0Var.f264828d.put("incrementUpdateTime", "LONG");
        e0Var.f264827c[19] = "bitFlag";
        e0Var.f264828d.put("bitFlag", "INTEGER default '0' ");
        e0Var.f264827c[20] = "rowid";
        e0Var.f264829e = " username TEXT PRIMARY KEY ,  appId TEXT,  brandList TEXT default '' ,  brandListVersion TEXT,  brandListContent TEXT,  brandFlag INTEGER,  extInfo TEXT,  brandInfo TEXT,  brandIconURL TEXT,  updateTime LONG,  hadAlert INTEGER,  acceptType INTEGER default '0' ,  type INTEGER default '0' ,  status INTEGER default '0' ,  enterpriseFather TEXT,  kfWorkerId TEXT,  specialType INTEGER,  attrSyncVersion TEXT,  incrementUpdateTime LONG,  bitFlag INTEGER default '0' ";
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
            if (C == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f249297d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E == iHashCode) {
                try {
                    this.field_brandList = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_brandListVersion = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_brandListContent = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_brandFlag = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_extInfo = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249296J == iHashCode) {
                try {
                    this.field_brandInfo = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_brandIconURL = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_hadAlert = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_acceptType = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_enterpriseFather = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_kfWorkerId = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_specialType = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_attrSyncVersion = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_incrementUpdateTime = cursor.getLong(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_bitFlag = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249297d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f249298e) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.field_brandList == null) {
            this.field_brandList = "";
        }
        if (this.f249299f) {
            contentValues.put("brandList", this.field_brandList);
        }
        if (this.f249300g) {
            contentValues.put("brandListVersion", this.field_brandListVersion);
        }
        if (this.f249301h) {
            contentValues.put("brandListContent", this.field_brandListContent);
        }
        if (this.f249302i) {
            contentValues.put("brandFlag", Integer.valueOf(this.field_brandFlag));
        }
        if (this.f249303m) {
            contentValues.put("extInfo", this.field_extInfo);
        }
        if (this.f249304n) {
            contentValues.put("brandInfo", this.field_brandInfo);
        }
        if (this.f249305o) {
            contentValues.put("brandIconURL", this.field_brandIconURL);
        }
        if (this.f249306p) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f249307q) {
            contentValues.put("hadAlert", Integer.valueOf(this.field_hadAlert));
        }
        if (this.f249308r) {
            contentValues.put("acceptType", Integer.valueOf(this.field_acceptType));
        }
        if (this.f249309s) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f249310t) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f249311u) {
            contentValues.put("enterpriseFather", this.field_enterpriseFather);
        }
        if (this.f249312v) {
            contentValues.put("kfWorkerId", this.field_kfWorkerId);
        }
        if (this.f249313w) {
            contentValues.put("specialType", Integer.valueOf(this.field_specialType));
        }
        if (this.f249314x) {
            contentValues.put("attrSyncVersion", this.field_attrSyncVersion);
        }
        if (this.f249315y) {
            contentValues.put("incrementUpdateTime", Long.valueOf(this.field_incrementUpdateTime));
        }
        if (this.f249316z) {
            contentValues.put("bitFlag", Integer.valueOf(this.field_bitFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizInfo ( ");
        ht4.e0 e0Var = Y;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : B) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizInfo", "createTableSql %s", str2);
            i0Var.i("BizInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizInfo", "updateTableSql %s", str3);
            i0Var.i("BizInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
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
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return A;
    }

    @Override // ht4.f0
    public String getTableName() {
        return A.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249297d = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f249298e = true;
            }
        }
        if (contentValues.containsKey("brandList")) {
            this.field_brandList = contentValues.getAsString("brandList");
            if (z16) {
                this.f249299f = true;
            }
        }
        if (contentValues.containsKey("brandListVersion")) {
            this.field_brandListVersion = contentValues.getAsString("brandListVersion");
            if (z16) {
                this.f249300g = true;
            }
        }
        if (contentValues.containsKey("brandListContent")) {
            this.field_brandListContent = contentValues.getAsString("brandListContent");
            if (z16) {
                this.f249301h = true;
            }
        }
        if (contentValues.containsKey("brandFlag")) {
            this.field_brandFlag = contentValues.getAsInteger("brandFlag").intValue();
            if (z16) {
                this.f249302i = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            this.field_extInfo = contentValues.getAsString("extInfo");
            if (z16) {
                this.f249303m = true;
            }
        }
        if (contentValues.containsKey("brandInfo")) {
            this.field_brandInfo = contentValues.getAsString("brandInfo");
            if (z16) {
                this.f249304n = true;
            }
        }
        if (contentValues.containsKey("brandIconURL")) {
            this.field_brandIconURL = contentValues.getAsString("brandIconURL");
            if (z16) {
                this.f249305o = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f249306p = true;
            }
        }
        if (contentValues.containsKey("hadAlert")) {
            this.field_hadAlert = contentValues.getAsInteger("hadAlert").intValue();
            if (z16) {
                this.f249307q = true;
            }
        }
        if (contentValues.containsKey("acceptType")) {
            this.field_acceptType = contentValues.getAsInteger("acceptType").intValue();
            if (z16) {
                this.f249308r = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f249309s = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f249310t = true;
            }
        }
        if (contentValues.containsKey("enterpriseFather")) {
            this.field_enterpriseFather = contentValues.getAsString("enterpriseFather");
            if (z16) {
                this.f249311u = true;
            }
        }
        if (contentValues.containsKey("kfWorkerId")) {
            this.field_kfWorkerId = contentValues.getAsString("kfWorkerId");
            if (z16) {
                this.f249312v = true;
            }
        }
        if (contentValues.containsKey("specialType")) {
            this.field_specialType = contentValues.getAsInteger("specialType").intValue();
            if (z16) {
                this.f249313w = true;
            }
        }
        if (contentValues.containsKey("attrSyncVersion")) {
            this.field_attrSyncVersion = contentValues.getAsString("attrSyncVersion");
            if (z16) {
                this.f249314x = true;
            }
        }
        if (contentValues.containsKey("incrementUpdateTime")) {
            this.field_incrementUpdateTime = contentValues.getAsLong("incrementUpdateTime").longValue();
            if (z16) {
                this.f249315y = true;
            }
        }
        if (contentValues.containsKey("bitFlag")) {
            this.field_bitFlag = contentValues.getAsInteger("bitFlag").intValue();
            if (z16) {
                this.f249316z = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
