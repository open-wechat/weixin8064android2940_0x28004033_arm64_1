package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k1 extends ht4.f0 {
    public static final lt4.i0 D;
    public static final String[] E;
    public static final int F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J, reason: collision with root package name */
    public static final int f250474J;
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
    public static final int f250475l1;

    /* renamed from: p0, reason: collision with root package name */
    public static final int f250476p0;

    /* renamed from: p1, reason: collision with root package name */
    public static final ht4.e0 f250477p1;

    /* renamed from: q1, reason: collision with root package name */
    public static final kt4.e f250478q1;

    /* renamed from: x0, reason: collision with root package name */
    public static final int f250479x0;

    /* renamed from: y0, reason: collision with root package name */
    public static final int f250480y0;
    public long field_bizChatId;
    public String field_bizChatUserId;
    public String field_bizClientMsgId;
    public String field_content;
    public long field_createTime;
    public byte[] field_extInfo;
    public int field_flag;
    public String field_fromUsername;
    public String field_imgPath;
    public int field_isSend;
    public int field_isShowTimer;
    public byte[] field_lvbuffer;
    public long field_msgId;
    public long field_msgSeq;
    public long field_msgSvrId;
    public String field_reserved;
    public int field_status;
    public String field_talker;
    public int field_talkerId;
    public String field_toUsername;
    public String field_transBrandWording;
    public String field_transContent;
    public int field_type;

    /* renamed from: d, reason: collision with root package name */
    public boolean f250481d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f250482e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f250483f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f250484g = true;

    /* renamed from: h, reason: collision with root package name */
    public boolean f250485h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f250486i = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f250487m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f250488n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f250489o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f250490p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f250491q = true;

    /* renamed from: r, reason: collision with root package name */
    public boolean f250492r = true;

    /* renamed from: s, reason: collision with root package name */
    public boolean f250493s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f250494t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f250495u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f250496v = true;

    /* renamed from: w, reason: collision with root package name */
    public boolean f250497w = true;

    /* renamed from: x, reason: collision with root package name */
    public boolean f250498x = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f250499y = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f250500z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BypMsgInfo");
        D = i0Var;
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
        kotlin.jvm.internal.o.g(tableName, "tableName");
        E = new String[0];
        F = 104191100;
        G = -1294411543;
        H = 3575610;
        I = -892481550;
        f250474J = -1180128302;
        K = -735390658;
        L = 1369213417;
        M = -881080743;
        N = 951530617;
        P = 1916786312;
        Q = -350385368;
        R = -486944182;
        S = -610034348;
        T = 1437142193;
        U = 522984921;
        V = 1298065502;
        W = 193082758;
        X = -2109920975;
        Y = -1065033442;
        Z = 3145580;
        f250476p0 = 1604237984;
        f250479x0 = -285781903;
        f250480y0 = -1306498449;
        f250475l1 = 108705909;
        f250477p1 = initAutoDBInfo(k1.class);
        f250478q1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[23];
        String[] strArr = new String[24];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "msgSvrId";
        e0Var.f264828d.put("msgSvrId", "LONG");
        e0Var.f264827c[2] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[3] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[4] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER");
        e0Var.f264827c[5] = "isShowTimer";
        e0Var.f264828d.put("isShowTimer", "INTEGER");
        e0Var.f264827c[6] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[7] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[8] = "content";
        e0Var.f264828d.put("content", "TEXT default '' ");
        e0Var.f264827c[9] = "imgPath";
        e0Var.f264828d.put("imgPath", "TEXT");
        e0Var.f264827c[10] = "reserved";
        e0Var.f264828d.put("reserved", "TEXT");
        e0Var.f264827c[11] = "lvbuffer";
        e0Var.f264828d.put("lvbuffer", "BLOB");
        e0Var.f264827c[12] = "talkerId";
        e0Var.f264828d.put("talkerId", "INTEGER");
        e0Var.f264827c[13] = "transContent";
        e0Var.f264828d.put("transContent", "TEXT default '' ");
        e0Var.f264827c[14] = "transBrandWording";
        e0Var.f264828d.put("transBrandWording", "TEXT default '' ");
        e0Var.f264827c[15] = "bizClientMsgId";
        e0Var.f264828d.put("bizClientMsgId", "TEXT default '' ");
        e0Var.f264827c[16] = "bizChatId";
        e0Var.f264828d.put("bizChatId", "LONG default '-1' ");
        e0Var.f264827c[17] = "bizChatUserId";
        e0Var.f264828d.put("bizChatUserId", "TEXT default '' ");
        e0Var.f264827c[18] = "msgSeq";
        e0Var.f264828d.put("msgSeq", "LONG");
        e0Var.f264827c[19] = "flag";
        e0Var.f264828d.put("flag", "INTEGER default '0' ");
        e0Var.f264827c[20] = "fromUsername";
        e0Var.f264828d.put("fromUsername", "TEXT");
        e0Var.f264827c[21] = "toUsername";
        e0Var.f264828d.put("toUsername", "TEXT");
        e0Var.f264827c[22] = "extInfo";
        e0Var.f264828d.put("extInfo", "BLOB");
        e0Var.f264827c[23] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  msgSvrId LONG,  type INTEGER,  status INTEGER,  isSend INTEGER,  isShowTimer INTEGER,  createTime LONG,  talker TEXT,  content TEXT default '' ,  imgPath TEXT,  reserved TEXT,  lvbuffer BLOB,  talkerId INTEGER,  transContent TEXT default '' ,  transBrandWording TEXT default '' ,  bizClientMsgId TEXT default '' ,  bizChatId LONG default '-1' ,  bizChatUserId TEXT default '' ,  msgSeq LONG,  flag INTEGER default '0' ,  fromUsername TEXT,  toUsername TEXT,  extInfo BLOB";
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
            if (F == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f250481d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250474J == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_isShowTimer = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_imgPath = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_reserved = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_lvbuffer = cursor.getBlob(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_talkerId = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_transContent = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_transBrandWording = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_bizClientMsgId = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_bizChatId = cursor.getLong(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_bizChatUserId = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_msgSeq = cursor.getLong(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250476p0 == iHashCode) {
                try {
                    this.field_fromUsername = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250479x0 == iHashCode) {
                try {
                    this.field_toUsername = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250480y0 == iHashCode) {
                try {
                    this.field_extInfo = cursor.getBlob(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBypMsgInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250475l1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250481d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f250482e) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f250483f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250484g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250485h) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
        }
        if (this.f250486i) {
            contentValues.put("isShowTimer", Integer.valueOf(this.field_isShowTimer));
        }
        if (this.f250487m) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f250488n) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_content == null) {
            this.field_content = "";
        }
        if (this.f250489o) {
            contentValues.put("content", this.field_content);
        }
        if (this.f250490p) {
            contentValues.put("imgPath", this.field_imgPath);
        }
        if (this.f250491q) {
            contentValues.put("reserved", this.field_reserved);
        }
        if (this.f250492r) {
            contentValues.put("lvbuffer", this.field_lvbuffer);
        }
        if (this.f250493s) {
            contentValues.put("talkerId", Integer.valueOf(this.field_talkerId));
        }
        if (this.field_transContent == null) {
            this.field_transContent = "";
        }
        if (this.f250494t) {
            contentValues.put("transContent", this.field_transContent);
        }
        if (this.field_transBrandWording == null) {
            this.field_transBrandWording = "";
        }
        if (this.f250495u) {
            contentValues.put("transBrandWording", this.field_transBrandWording);
        }
        if (this.field_bizClientMsgId == null) {
            this.field_bizClientMsgId = "";
        }
        if (this.f250496v) {
            contentValues.put("bizClientMsgId", this.field_bizClientMsgId);
        }
        if (this.f250497w) {
            contentValues.put("bizChatId", Long.valueOf(this.field_bizChatId));
        }
        if (this.field_bizChatUserId == null) {
            this.field_bizChatUserId = "";
        }
        if (this.f250498x) {
            contentValues.put("bizChatUserId", this.field_bizChatUserId);
        }
        if (this.f250499y) {
            contentValues.put("msgSeq", Long.valueOf(this.field_msgSeq));
        }
        if (this.f250500z) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
        }
        if (this.A) {
            contentValues.put("fromUsername", this.field_fromUsername);
        }
        if (this.B) {
            contentValues.put("toUsername", this.field_toUsername);
        }
        if (this.C) {
            contentValues.put("extInfo", this.field_extInfo);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBypMsgInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BypMsgInfo ( ");
        ht4.e0 e0Var = f250477p1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : E) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBypMsgInfo", "createTableSql %s", str2);
            i0Var.i("BypMsgInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BypMsgInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBypMsgInfo", "updateTableSql %s", str3);
            i0Var.i("BypMsgInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBypMsgInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250477p1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250478q1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return D;
    }

    @Override // ht4.f0
    public String getTableName() {
        return D.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f250481d = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f250482e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250483f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250484g = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f250485h = true;
            }
        }
        if (contentValues.containsKey("isShowTimer")) {
            this.field_isShowTimer = contentValues.getAsInteger("isShowTimer").intValue();
            if (z16) {
                this.f250486i = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f250487m = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f250488n = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f250489o = true;
            }
        }
        if (contentValues.containsKey("imgPath")) {
            this.field_imgPath = contentValues.getAsString("imgPath");
            if (z16) {
                this.f250490p = true;
            }
        }
        if (contentValues.containsKey("reserved")) {
            this.field_reserved = contentValues.getAsString("reserved");
            if (z16) {
                this.f250491q = true;
            }
        }
        if (contentValues.containsKey("lvbuffer")) {
            this.field_lvbuffer = contentValues.getAsByteArray("lvbuffer");
            if (z16) {
                this.f250492r = true;
            }
        }
        if (contentValues.containsKey("talkerId")) {
            this.field_talkerId = contentValues.getAsInteger("talkerId").intValue();
            if (z16) {
                this.f250493s = true;
            }
        }
        if (contentValues.containsKey("transContent")) {
            this.field_transContent = contentValues.getAsString("transContent");
            if (z16) {
                this.f250494t = true;
            }
        }
        if (contentValues.containsKey("transBrandWording")) {
            this.field_transBrandWording = contentValues.getAsString("transBrandWording");
            if (z16) {
                this.f250495u = true;
            }
        }
        if (contentValues.containsKey("bizClientMsgId")) {
            this.field_bizClientMsgId = contentValues.getAsString("bizClientMsgId");
            if (z16) {
                this.f250496v = true;
            }
        }
        if (contentValues.containsKey("bizChatId")) {
            this.field_bizChatId = contentValues.getAsLong("bizChatId").longValue();
            if (z16) {
                this.f250497w = true;
            }
        }
        if (contentValues.containsKey("bizChatUserId")) {
            this.field_bizChatUserId = contentValues.getAsString("bizChatUserId");
            if (z16) {
                this.f250498x = true;
            }
        }
        if (contentValues.containsKey("msgSeq")) {
            this.field_msgSeq = contentValues.getAsLong("msgSeq").longValue();
            if (z16) {
                this.f250499y = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f250500z = true;
            }
        }
        if (contentValues.containsKey("fromUsername")) {
            this.field_fromUsername = contentValues.getAsString("fromUsername");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("toUsername")) {
            this.field_toUsername = contentValues.getAsString("toUsername");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            this.field_extInfo = contentValues.getAsByteArray("extInfo");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
