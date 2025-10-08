package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l1 extends ht4.f0 {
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
    public static final int f250685J;
    public static final int K;
    public static final int L;
    public static final int M;
    public static final int N;
    public static final int P;
    public static final int Q;
    public static final int R;
    public static final int S;
    public static final int T;
    public static final ht4.e0 U;
    public static final kt4.e V;

    /* renamed from: u, reason: collision with root package name */
    public static final lt4.i0 f250686u;

    /* renamed from: v, reason: collision with root package name */
    public static final lt4.a f250687v;

    /* renamed from: w, reason: collision with root package name */
    public static final lt4.a f250688w;

    /* renamed from: x, reason: collision with root package name */
    public static final lt4.a f250689x;

    /* renamed from: y, reason: collision with root package name */
    public static final lt4.a f250690y;

    /* renamed from: z, reason: collision with root package name */
    public static final lt4.a f250691z;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250692d = false;
    private String field_MsgItemId = "";

    /* renamed from: e, reason: collision with root package name */
    public boolean f250693e = false;
    private long field_MsgId = 0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250694f = false;
    private String field_FromUser = "";

    /* renamed from: g, reason: collision with root package name */
    public boolean f250695g = false;
    private int field_MsgType = 0;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250696h = false;
    private int field_Status = 0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250697i = false;
    private long field_TotalLen = 0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250698m = false;
    private long field_LastLen = 0;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250699n = false;
    private int field_ServerPriority = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250700o = false;
    private int field_ClientPriority = 0;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250701p = false;
    private int field_Priority = 0;

    /* renamed from: q, reason: collision with root package name */
    public boolean f250702q = false;
    private int field_DownloadNow = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f250703r = false;
    private long field_CreateTime = 0;

    /* renamed from: s, reason: collision with root package name */
    public boolean f250704s = false;
    private long field_ClickTime = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f250705t = false;
    private int field_IsGroupMsg = 0;

    static {
        lt4.i0 i0Var = new lt4.i0("C2CPreDownloadDBInfo");
        f250686u = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250687v = new lt4.a("MsgItemId", "string", tableName, "");
        f250688w = new lt4.a("MsgId", "long", tableName, "");
        f250689x = new lt4.a("FromUser", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250690y = new lt4.a("Status", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250691z = new lt4.a("LastLen", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        A = new lt4.a("Priority", "int", tableName, "");
        B = new lt4.a("DownloadNow", "int", tableName, "");
        C = new lt4.a("CreateTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        D = new String[]{"CREATE INDEX IF NOT EXISTS CreateTimeIndex ON C2CPreDownloadDBInfo(CreateTime)", "CREATE INDEX IF NOT EXISTS ClickTimeIndex ON C2CPreDownloadDBInfo(ClickTime)"};
        E = 243423823;
        F = 74638428;
        G = -1179978059;
        H = -1286563269;
        I = -1808614382;
        f250685J = -785269679;
        K = 1617567615;
        L = -1997150681;
        M = -2023906641;
        N = -1100816956;
        P = 456713486;
        Q = -932289015;
        R = 38905941;
        S = 1706538988;
        T = 108705909;
        U = initAutoDBInfo(l1.class);
        V = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[14];
        String[] strArr = new String[15];
        e0Var.f264827c = strArr;
        strArr[0] = "MsgItemId";
        e0Var.f264828d.put("MsgItemId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "MsgItemId";
        e0Var.f264827c[1] = "MsgId";
        e0Var.f264828d.put("MsgId", "LONG default '0' ");
        e0Var.f264827c[2] = "FromUser";
        e0Var.f264828d.put("FromUser", "TEXT default '' ");
        e0Var.f264827c[3] = "MsgType";
        e0Var.f264828d.put("MsgType", "INTEGER default '0' ");
        e0Var.f264827c[4] = "Status";
        e0Var.f264828d.put("Status", "INTEGER default '0' ");
        e0Var.f264827c[5] = "TotalLen";
        e0Var.f264828d.put("TotalLen", "LONG default '0' ");
        e0Var.f264827c[6] = "LastLen";
        e0Var.f264828d.put("LastLen", "LONG default '0' ");
        e0Var.f264827c[7] = "ServerPriority";
        e0Var.f264828d.put("ServerPriority", "INTEGER default '0' ");
        e0Var.f264827c[8] = "ClientPriority";
        e0Var.f264828d.put("ClientPriority", "INTEGER default '0' ");
        e0Var.f264827c[9] = "Priority";
        e0Var.f264828d.put("Priority", "INTEGER default '0' ");
        e0Var.f264827c[10] = "DownloadNow";
        e0Var.f264828d.put("DownloadNow", "INTEGER default '0' ");
        e0Var.f264827c[11] = "CreateTime";
        e0Var.f264828d.put("CreateTime", "LONG default '0' ");
        e0Var.f264827c[12] = "ClickTime";
        e0Var.f264828d.put("ClickTime", "LONG default '0' ");
        e0Var.f264827c[13] = "IsGroupMsg";
        e0Var.f264828d.put("IsGroupMsg", "INTEGER default '0' ");
        e0Var.f264827c[14] = "rowid";
        e0Var.f264829e = " MsgItemId TEXT PRIMARY KEY ,  MsgId LONG default '0' ,  FromUser TEXT default '' ,  MsgType INTEGER default '0' ,  Status INTEGER default '0' ,  TotalLen LONG default '0' ,  LastLen LONG default '0' ,  ServerPriority INTEGER default '0' ,  ClientPriority INTEGER default '0' ,  Priority INTEGER default '0' ,  DownloadNow INTEGER default '0' ,  CreateTime LONG default '0' ,  ClickTime LONG default '0' ,  IsGroupMsg INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public int D0() {
        return this.field_ClientPriority;
    }

    public int E0() {
        return this.field_DownloadNow;
    }

    public String F0() {
        return this.field_FromUser;
    }

    public int G0() {
        return this.field_IsGroupMsg;
    }

    public long I0() {
        return this.field_LastLen;
    }

    public String J0() {
        return this.field_MsgItemId;
    }

    public int K0() {
        return this.field_MsgType;
    }

    public int L0() {
        return this.field_Priority;
    }

    public int O0() {
        return this.field_ServerPriority;
    }

    public int P0() {
        return this.field_Status;
    }

    public long Q0() {
        return this.field_TotalLen;
    }

    public void R0(long j16) {
        this.field_ClickTime = j16;
        this.f250704s = true;
    }

    public void S0(int i16) {
        this.field_ClientPriority = i16;
        this.f250700o = true;
    }

    public void V0(long j16) {
        this.field_CreateTime = j16;
        this.f250703r = true;
    }

    public void W0(int i16) {
        this.field_DownloadNow = i16;
        this.f250702q = true;
    }

    public void Y0(String str) {
        this.field_FromUser = str;
        this.f250694f = true;
    }

    public void Z0(int i16) {
        this.field_IsGroupMsg = i16;
        this.f250705t = true;
    }

    public void c1(long j16) {
        this.field_LastLen = j16;
        this.f250698m = true;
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
                    this.field_MsgItemId = cursor.getString(i16);
                    this.f250692d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F == iHashCode) {
                try {
                    this.field_MsgId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_FromUser = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_MsgType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_Status = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250685J == iHashCode) {
                try {
                    this.field_TotalLen = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_LastLen = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_ServerPriority = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_ClientPriority = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_Priority = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_DownloadNow = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_CreateTime = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_ClickTime = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_IsGroupMsg = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250692d) {
            contentValues.put("MsgItemId", this.field_MsgItemId);
        }
        if (this.f250693e) {
            contentValues.put("MsgId", Long.valueOf(this.field_MsgId));
        }
        if (this.field_FromUser == null) {
            this.field_FromUser = "";
        }
        if (this.f250694f) {
            contentValues.put("FromUser", this.field_FromUser);
        }
        if (this.f250695g) {
            contentValues.put("MsgType", Integer.valueOf(this.field_MsgType));
        }
        if (this.f250696h) {
            contentValues.put("Status", Integer.valueOf(this.field_Status));
        }
        if (this.f250697i) {
            contentValues.put("TotalLen", Long.valueOf(this.field_TotalLen));
        }
        if (this.f250698m) {
            contentValues.put("LastLen", Long.valueOf(this.field_LastLen));
        }
        if (this.f250699n) {
            contentValues.put("ServerPriority", Integer.valueOf(this.field_ServerPriority));
        }
        if (this.f250700o) {
            contentValues.put("ClientPriority", Integer.valueOf(this.field_ClientPriority));
        }
        if (this.f250701p) {
            contentValues.put("Priority", Integer.valueOf(this.field_Priority));
        }
        if (this.f250702q) {
            contentValues.put("DownloadNow", Integer.valueOf(this.field_DownloadNow));
        }
        if (this.f250703r) {
            contentValues.put("CreateTime", Long.valueOf(this.field_CreateTime));
        }
        if (this.f250704s) {
            contentValues.put("ClickTime", Long.valueOf(this.field_ClickTime));
        }
        if (this.f250705t) {
            contentValues.put("IsGroupMsg", Integer.valueOf(this.field_IsGroupMsg));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS C2CPreDownloadDBInfo ( ");
        ht4.e0 e0Var = U;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : D) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", "createTableSql %s", str2);
            i0Var.i("C2CPreDownloadDBInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "C2CPreDownloadDBInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", "updateTableSql %s", str3);
            i0Var.i("C2CPreDownloadDBInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseC2CPreDownloadDBInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void d1(String str) {
        this.field_MsgItemId = str;
        this.f250692d = true;
    }

    public void e1(int i16) {
        this.field_MsgType = i16;
        this.f250695g = true;
    }

    public void f1(int i16) {
        this.field_Priority = i16;
        this.f250701p = true;
    }

    public void g1(int i16) {
        this.field_ServerPriority = i16;
        this.f250699n = true;
    }

    public long getCreateTime() {
        return this.field_CreateTime;
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return U;
    }

    public long getMsgId() {
        return this.field_MsgId;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return V;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_MsgItemId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250686u;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250686u.f300486a;
    }

    public void h1(int i16) {
        this.field_Status = i16;
        this.f250696h = true;
    }

    public void i1(long j16) {
        this.field_TotalLen = j16;
        this.f250697i = true;
    }

    public void setMsgId(long j16) {
        this.field_MsgId = j16;
        this.f250693e = true;
    }

    public long y0() {
        return this.field_ClickTime;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("MsgItemId")) {
            this.field_MsgItemId = contentValues.getAsString("MsgItemId");
            if (z16) {
                this.f250692d = true;
            }
        }
        if (contentValues.containsKey("MsgId")) {
            this.field_MsgId = contentValues.getAsLong("MsgId").longValue();
            if (z16) {
                this.f250693e = true;
            }
        }
        if (contentValues.containsKey("FromUser")) {
            this.field_FromUser = contentValues.getAsString("FromUser");
            if (z16) {
                this.f250694f = true;
            }
        }
        if (contentValues.containsKey("MsgType")) {
            this.field_MsgType = contentValues.getAsInteger("MsgType").intValue();
            if (z16) {
                this.f250695g = true;
            }
        }
        if (contentValues.containsKey("Status")) {
            this.field_Status = contentValues.getAsInteger("Status").intValue();
            if (z16) {
                this.f250696h = true;
            }
        }
        if (contentValues.containsKey("TotalLen")) {
            this.field_TotalLen = contentValues.getAsLong("TotalLen").longValue();
            if (z16) {
                this.f250697i = true;
            }
        }
        if (contentValues.containsKey("LastLen")) {
            this.field_LastLen = contentValues.getAsLong("LastLen").longValue();
            if (z16) {
                this.f250698m = true;
            }
        }
        if (contentValues.containsKey("ServerPriority")) {
            this.field_ServerPriority = contentValues.getAsInteger("ServerPriority").intValue();
            if (z16) {
                this.f250699n = true;
            }
        }
        if (contentValues.containsKey("ClientPriority")) {
            this.field_ClientPriority = contentValues.getAsInteger("ClientPriority").intValue();
            if (z16) {
                this.f250700o = true;
            }
        }
        if (contentValues.containsKey("Priority")) {
            this.field_Priority = contentValues.getAsInteger("Priority").intValue();
            if (z16) {
                this.f250701p = true;
            }
        }
        if (contentValues.containsKey("DownloadNow")) {
            this.field_DownloadNow = contentValues.getAsInteger("DownloadNow").intValue();
            if (z16) {
                this.f250702q = true;
            }
        }
        if (contentValues.containsKey("CreateTime")) {
            this.field_CreateTime = contentValues.getAsLong("CreateTime").longValue();
            if (z16) {
                this.f250703r = true;
            }
        }
        if (contentValues.containsKey("ClickTime")) {
            this.field_ClickTime = contentValues.getAsLong("ClickTime").longValue();
            if (z16) {
                this.f250704s = true;
            }
        }
        if (contentValues.containsKey("IsGroupMsg")) {
            this.field_IsGroupMsg = contentValues.getAsInteger("IsGroupMsg").intValue();
            if (z16) {
                this.f250705t = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
