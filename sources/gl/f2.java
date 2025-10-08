package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class f2 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final ht4.e0 I1;
    public static final kt4.e J1;
    public static final lt4.i0 K;
    public static final lt4.a L;
    public static final lt4.a M;
    public static final lt4.a N;
    public static final lt4.a P;
    public static final lt4.a Q;
    public static final lt4.a R;
    public static final int S;
    public static final int T;
    public static final int U;
    public static final int V;
    public static final int W;
    public static final int X;
    public static final int Y;
    public static final int Z;

    /* renamed from: l1 */
    public static final int f249317l1;

    /* renamed from: p0 */
    public static final int f249318p0;

    /* renamed from: p1 */
    public static final int f249319p1;

    /* renamed from: q1 */
    public static final int f249320q1;

    /* renamed from: r1 */
    public static final int f249321r1;

    /* renamed from: s1 */
    public static final int f249322s1;

    /* renamed from: t1 */
    public static final int f249323t1;

    /* renamed from: u1 */
    public static final int f249324u1;

    /* renamed from: v1 */
    public static final int f249325v1;

    /* renamed from: w1 */
    public static final int f249326w1;

    /* renamed from: x0 */
    public static final int f249327x0;

    /* renamed from: x1 */
    public static final int f249328x1;

    /* renamed from: y0 */
    public static final int f249329y0;

    /* renamed from: y1 */
    public static final int f249330y1;

    /* renamed from: z1 */
    public static final int f249331z1;
    private int field_UnDeliverCount;
    private int field_UnReadInvite;
    private int field_atCount;
    private int field_attrflag;
    private int field_chatmode;
    private String field_content;
    private long field_conversationTime;
    private String field_customNotify;
    private String field_digest;
    private String field_digestUser;
    private String field_editingMsg;
    private long field_editingQuoteMsgId;
    private long field_firstUnDeliverSeq;
    private long field_flag;
    private int field_hasSpecialFollow;
    private int field_hasTodo;
    private int field_hasTrunc;
    private int field_hbMarkRed;
    private int field_isSend;
    private long field_lastSeq;
    private int field_msgCount;
    private String field_msgType;
    private String field_parentRef;
    private int field_remitMarkRed;
    private int field_showTips;
    private long field_sightTime;
    private int field_status;
    private int field_unReadCount;
    private int field_unReadMuteCount;
    private String field_username;

    /* renamed from: d */
    public boolean f249333d = false;

    /* renamed from: e */
    public boolean f249334e = false;

    /* renamed from: f */
    public boolean f249335f = false;

    /* renamed from: g */
    public boolean f249336g = false;

    /* renamed from: h */
    public boolean f249337h = false;

    /* renamed from: i */
    public boolean f249338i = false;

    /* renamed from: m */
    public boolean f249339m = false;

    /* renamed from: n */
    public boolean f249340n = false;

    /* renamed from: o */
    public boolean f249341o = false;

    /* renamed from: p */
    public boolean f249342p = false;

    /* renamed from: q */
    public boolean f249343q = false;

    /* renamed from: r */
    public boolean f249344r = false;

    /* renamed from: s */
    public boolean f249345s = false;

    /* renamed from: t */
    public boolean f249346t = false;

    /* renamed from: u */
    public boolean f249347u = false;

    /* renamed from: v */
    public boolean f249348v = false;

    /* renamed from: w */
    public boolean f249349w = false;

    /* renamed from: x */
    public boolean f249350x = false;

    /* renamed from: y */
    public boolean f249351y = false;

    /* renamed from: z */
    public boolean f249352z = false;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public boolean H = false;
    public boolean I = false;

    /* renamed from: J */
    public boolean f249332J = false;

    static {
        lt4.i0 i0Var = new lt4.i0("rconversation");
        K = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        L = new lt4.a(d4.COL_USERNAME, "string", tableName, "");
        M = new lt4.a("unReadCount", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        N = new lt4.a("conversationTime", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        P = new lt4.a("flag", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        Q = new lt4.a("parentRef", "string", tableName, "");
        R = new lt4.a("attrflag", "int", tableName, "");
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
        S = -1309392370;
        T = -265713450;
        U = 932971136;
        V = 1438146811;
        W = -892481550;
        X = -1180128302;
        Y = -114447888;
        Z = 951530617;
        f249318p0 = 1343750747;
        f249327x0 = 240055834;
        f249329y0 = -338830379;
        f249317l1 = 3145580;
        f249319p1 = -1331913276;
        f249320q1 = -1309115473;
        f249321r1 = 130632498;
        f249322s1 = 2070314889;
        f249323t1 = 554531037;
        f249324u1 = -1731317047;
        f249325v1 = -720175972;
        f249326w1 = 918391306;
        f249328x1 = 537528167;
        f249330y1 = -47078935;
        f249331z1 = -1435150269;
        A1 = -807469096;
        B1 = 1971866435;
        C1 = -270989544;
        D1 = 696947200;
        E1 = -1791064022;
        F1 = -1510771841;
        G1 = 170025296;
        H1 = 108705909;
        I1 = initAutoDBInfo(f2.class);
        J1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[30];
        String[] strArr = new String[31];
        e0Var.f264827c = strArr;
        strArr[0] = "msgCount";
        e0Var.f264828d.put("msgCount", "INTEGER default '0' ");
        e0Var.f264827c[1] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[2] = "unReadCount";
        e0Var.f264828d.put("unReadCount", "INTEGER default '0' ");
        e0Var.f264827c[3] = "chatmode";
        e0Var.f264828d.put("chatmode", "INTEGER default '0' ");
        e0Var.f264827c[4] = "status";
        e0Var.f264828d.put("status", "INTEGER default '0' ");
        e0Var.f264827c[5] = "isSend";
        e0Var.f264828d.put("isSend", "INTEGER default '0' ");
        e0Var.f264827c[6] = "conversationTime";
        e0Var.f264828d.put("conversationTime", "LONG default '0' ");
        e0Var.f264827c[7] = "content";
        e0Var.f264828d.put("content", "TEXT default '' ");
        e0Var.f264827c[8] = "msgType";
        e0Var.f264828d.put("msgType", "TEXT default '' ");
        e0Var.f264827c[9] = "customNotify";
        e0Var.f264828d.put("customNotify", "TEXT default '' ");
        e0Var.f264827c[10] = "showTips";
        e0Var.f264828d.put("showTips", "INTEGER default '0' ");
        e0Var.f264827c[11] = "flag";
        e0Var.f264828d.put("flag", "LONG default '0' ");
        e0Var.f264827c[12] = "digest";
        e0Var.f264828d.put("digest", "TEXT default '' ");
        e0Var.f264827c[13] = "digestUser";
        e0Var.f264828d.put("digestUser", "TEXT default '' ");
        e0Var.f264827c[14] = "hasTrunc";
        e0Var.f264828d.put("hasTrunc", "INTEGER default '0' ");
        e0Var.f264827c[15] = "parentRef";
        e0Var.f264828d.put("parentRef", "TEXT");
        e0Var.f264827c[16] = "attrflag";
        e0Var.f264828d.put("attrflag", "INTEGER default '0' ");
        e0Var.f264827c[17] = "editingMsg";
        e0Var.f264828d.put("editingMsg", "TEXT default '' ");
        e0Var.f264827c[18] = "atCount";
        e0Var.f264828d.put("atCount", "INTEGER default '0' ");
        e0Var.f264827c[19] = "sightTime";
        e0Var.f264828d.put("sightTime", "LONG default '0' ");
        e0Var.f264827c[20] = "unReadMuteCount";
        e0Var.f264828d.put("unReadMuteCount", "INTEGER default '0' ");
        e0Var.f264827c[21] = "lastSeq";
        e0Var.f264828d.put("lastSeq", "LONG");
        e0Var.f264827c[22] = "UnDeliverCount";
        e0Var.f264828d.put("UnDeliverCount", "INTEGER");
        e0Var.f264827c[23] = "UnReadInvite";
        e0Var.f264828d.put("UnReadInvite", "INTEGER");
        e0Var.f264827c[24] = "firstUnDeliverSeq";
        e0Var.f264828d.put("firstUnDeliverSeq", "LONG");
        e0Var.f264827c[25] = "editingQuoteMsgId";
        e0Var.f264828d.put("editingQuoteMsgId", "LONG default '0' ");
        e0Var.f264827c[26] = "hasTodo";
        e0Var.f264828d.put("hasTodo", "INTEGER default '0' ");
        e0Var.f264827c[27] = "hbMarkRed";
        e0Var.f264828d.put("hbMarkRed", "INTEGER default '0' ");
        e0Var.f264827c[28] = "remitMarkRed";
        e0Var.f264828d.put("remitMarkRed", "INTEGER default '0' ");
        e0Var.f264827c[29] = "hasSpecialFollow";
        e0Var.f264828d.put("hasSpecialFollow", "INTEGER default '0' ");
        e0Var.f264827c[30] = "rowid";
        e0Var.f264829e = " msgCount INTEGER default '0' ,  username TEXT default ''  PRIMARY KEY ,  unReadCount INTEGER default '0' ,  chatmode INTEGER default '0' ,  status INTEGER default '0' ,  isSend INTEGER default '0' ,  conversationTime LONG default '0' ,  content TEXT default '' ,  msgType TEXT default '' ,  customNotify TEXT default '' ,  showTips INTEGER default '0' ,  flag LONG default '0' ,  digest TEXT default '' ,  digestUser TEXT default '' ,  hasTrunc INTEGER default '0' ,  parentRef TEXT,  attrflag INTEGER default '0' ,  editingMsg TEXT default '' ,  atCount INTEGER default '0' ,  sightTime LONG default '0' ,  unReadMuteCount INTEGER default '0' ,  lastSeq LONG,  UnDeliverCount INTEGER,  UnReadInvite INTEGER,  firstUnDeliverSeq LONG,  editingQuoteMsgId LONG default '0' ,  hasTodo INTEGER default '0' ,  hbMarkRed INTEGER default '0' ,  remitMarkRed INTEGER default '0' ,  hasSpecialFollow INTEGER default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public void A1(String str) {
        this.field_editingMsg = str;
        this.f249350x = true;
    }

    public void C1(long j16) {
        this.field_editingQuoteMsgId = j16;
        this.F = true;
    }

    public int D0() {
        return this.field_attrflag;
    }

    public int E0() {
        return this.field_chatmode;
    }

    public long F0() {
        return this.field_conversationTime;
    }

    public String G0() {
        return this.field_digest;
    }

    public void G1(long j16) {
        this.field_firstUnDeliverSeq = j16;
        this.E = true;
    }

    public void H1(long j16) {
        this.field_flag = j16;
        this.f249344r = true;
    }

    public String I0() {
        return this.field_digestUser;
    }

    public String J0() {
        return this.field_editingMsg;
    }

    public void J1(int i16) {
        this.field_hasSpecialFollow = i16;
        this.f249332J = true;
    }

    public long K0() {
        return this.field_editingQuoteMsgId;
    }

    public void K1(int i16) {
        this.field_hasTodo = i16;
        this.G = true;
    }

    public long L0() {
        return this.field_firstUnDeliverSeq;
    }

    public void L1(int i16) {
        this.field_hasTrunc = i16;
        this.f249347u = true;
    }

    public void M1(int i16) {
        this.field_hbMarkRed = i16;
        this.H = true;
    }

    public long O0() {
        return this.field_flag;
    }

    public int P0() {
        return this.field_hasSpecialFollow;
    }

    public void P1(int i16) {
        this.field_isSend = i16;
        this.f249338i = true;
    }

    public int Q0() {
        return this.field_hasTodo;
    }

    public int R0() {
        return this.field_hbMarkRed;
    }

    public int S0() {
        return this.field_isSend;
    }

    public void T1(long j16) {
        this.field_lastSeq = j16;
        this.B = true;
    }

    public void U1(int i16) {
        this.field_msgCount = i16;
        this.f249333d = true;
    }

    public long V0() {
        return this.field_lastSeq;
    }

    public void V1(String str) {
        this.field_msgType = str;
        this.f249341o = true;
    }

    public int W0() {
        return this.field_msgCount;
    }

    public void W1(String str) {
        this.field_parentRef = str;
        this.f249348v = true;
    }

    public void X1(int i16) {
        this.field_remitMarkRed = i16;
        this.I = true;
    }

    public String Y0() {
        return this.field_msgType;
    }

    public void Y1(long j16) {
        this.field_sightTime = j16;
        this.f249352z = true;
    }

    public String Z0() {
        return this.field_parentRef;
    }

    public void Z1(int i16) {
        this.field_status = i16;
        this.f249337h = true;
    }

    public void a2(int i16) {
        this.field_UnDeliverCount = i16;
        this.C = true;
    }

    public void b2(int i16) {
        this.field_unReadCount = i16;
        this.f249335f = true;
    }

    public int c1() {
        return this.field_remitMarkRed;
    }

    public void c2(int i16) {
        this.field_UnReadInvite = i16;
        this.D = true;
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
            if (S == iHashCode) {
                try {
                    this.field_msgCount = cursor.getInt(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f249334e = true;
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_unReadCount = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_chatmode = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_conversationTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249318p0 == iHashCode) {
                try {
                    this.field_msgType = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249327x0 == iHashCode) {
                try {
                    this.field_customNotify = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249329y0 == iHashCode) {
                try {
                    this.field_showTips = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249317l1 == iHashCode) {
                try {
                    this.field_flag = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249319p1 == iHashCode) {
                try {
                    this.field_digest = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249320q1 == iHashCode) {
                try {
                    this.field_digestUser = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249321r1 == iHashCode) {
                try {
                    this.field_hasTrunc = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249322s1 == iHashCode) {
                try {
                    this.field_parentRef = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249323t1 == iHashCode) {
                try {
                    this.field_attrflag = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249324u1 == iHashCode) {
                try {
                    this.field_editingMsg = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249325v1 == iHashCode) {
                try {
                    this.field_atCount = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249326w1 == iHashCode) {
                try {
                    this.field_sightTime = cursor.getLong(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249328x1 == iHashCode) {
                try {
                    this.field_unReadMuteCount = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249330y1 == iHashCode) {
                try {
                    this.field_lastSeq = cursor.getLong(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f249331z1 == iHashCode) {
                try {
                    this.field_UnDeliverCount = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_UnReadInvite = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_firstUnDeliverSeq = cursor.getLong(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_editingQuoteMsgId = cursor.getLong(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_hasTodo = cursor.getInt(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_hbMarkRed = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_remitMarkRed = cursor.getInt(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_hasSpecialFollow = cursor.getInt(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseConversation", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f249333d) {
            contentValues.put("msgCount", Integer.valueOf(this.field_msgCount));
        }
        if (this.field_username == null) {
            this.field_username = "";
        }
        if (this.f249334e) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.f249335f) {
            contentValues.put("unReadCount", Integer.valueOf(this.field_unReadCount));
        }
        if (this.f249336g) {
            contentValues.put("chatmode", Integer.valueOf(this.field_chatmode));
        }
        if (this.f249337h) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f249338i) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
        }
        if (this.f249339m) {
            contentValues.put("conversationTime", Long.valueOf(this.field_conversationTime));
        }
        if (this.field_content == null) {
            this.field_content = "";
        }
        if (this.f249340n) {
            contentValues.put("content", this.field_content);
        }
        if (this.field_msgType == null) {
            this.field_msgType = "";
        }
        if (this.f249341o) {
            contentValues.put("msgType", this.field_msgType);
        }
        if (this.field_customNotify == null) {
            this.field_customNotify = "";
        }
        if (this.f249342p) {
            contentValues.put("customNotify", this.field_customNotify);
        }
        if (this.f249343q) {
            contentValues.put("showTips", Integer.valueOf(this.field_showTips));
        }
        if (this.f249344r) {
            contentValues.put("flag", Long.valueOf(this.field_flag));
        }
        if (this.field_digest == null) {
            this.field_digest = "";
        }
        if (this.f249345s) {
            contentValues.put("digest", this.field_digest);
        }
        if (this.field_digestUser == null) {
            this.field_digestUser = "";
        }
        if (this.f249346t) {
            contentValues.put("digestUser", this.field_digestUser);
        }
        if (this.f249347u) {
            contentValues.put("hasTrunc", Integer.valueOf(this.field_hasTrunc));
        }
        if (this.f249348v) {
            contentValues.put("parentRef", this.field_parentRef);
        }
        if (this.f249349w) {
            contentValues.put("attrflag", Integer.valueOf(this.field_attrflag));
        }
        if (this.field_editingMsg == null) {
            this.field_editingMsg = "";
        }
        if (this.f249350x) {
            contentValues.put("editingMsg", this.field_editingMsg);
        }
        if (this.f249351y) {
            contentValues.put("atCount", Integer.valueOf(this.field_atCount));
        }
        if (this.f249352z) {
            contentValues.put("sightTime", Long.valueOf(this.field_sightTime));
        }
        if (this.A) {
            contentValues.put("unReadMuteCount", Integer.valueOf(this.field_unReadMuteCount));
        }
        if (this.B) {
            contentValues.put("lastSeq", Long.valueOf(this.field_lastSeq));
        }
        if (this.C) {
            contentValues.put("UnDeliverCount", Integer.valueOf(this.field_UnDeliverCount));
        }
        if (this.D) {
            contentValues.put("UnReadInvite", Integer.valueOf(this.field_UnReadInvite));
        }
        if (this.E) {
            contentValues.put("firstUnDeliverSeq", Long.valueOf(this.field_firstUnDeliverSeq));
        }
        if (this.F) {
            contentValues.put("editingQuoteMsgId", Long.valueOf(this.field_editingQuoteMsgId));
        }
        if (this.G) {
            contentValues.put("hasTodo", Integer.valueOf(this.field_hasTodo));
        }
        if (this.H) {
            contentValues.put("hbMarkRed", Integer.valueOf(this.field_hbMarkRed));
        }
        if (this.I) {
            contentValues.put("remitMarkRed", Integer.valueOf(this.field_remitMarkRed));
        }
        if (this.f249332J) {
            contentValues.put("hasSpecialFollow", Integer.valueOf(this.field_hasSpecialFollow));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    public int d1() {
        return this.field_showTips;
    }

    public void d2(int i16) {
        this.field_unReadMuteCount = i16;
        this.A = true;
    }

    public int e1() {
        return this.field_status;
    }

    public void e2(String str) {
        this.field_username = str;
        this.f249334e = true;
    }

    public int f1() {
        return this.field_UnDeliverCount;
    }

    public int g1() {
        return this.field_unReadCount;
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return I1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return J1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return K;
    }

    @Override // ht4.f0
    public String getTableName() {
        return K.f300486a;
    }

    public int h1() {
        return this.field_UnReadInvite;
    }

    public int i1() {
        return this.field_unReadMuteCount;
    }

    public String j() {
        return this.field_content;
    }

    public String l1() {
        return this.field_username;
    }

    public void m1(int i16) {
        this.field_atCount = i16;
        this.f249351y = true;
    }

    public void p1(int i16) {
        this.field_attrflag = i16;
        this.f249349w = true;
    }

    public void r1(int i16) {
        this.field_chatmode = i16;
        this.f249336g = true;
    }

    public void t1(String str) {
        this.field_content = str;
        this.f249340n = true;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "msgCount", Integer.valueOf(this.field_msgCount));
            oy0.f.b(jSONObject, d4.COL_USERNAME, this.field_username);
            oy0.f.b(jSONObject, "unReadCount", Integer.valueOf(this.field_unReadCount));
            oy0.f.b(jSONObject, "chatmode", Integer.valueOf(this.field_chatmode));
            oy0.f.b(jSONObject, "status", Integer.valueOf(this.field_status));
            oy0.f.b(jSONObject, "isSend", Integer.valueOf(this.field_isSend));
            oy0.f.b(jSONObject, "conversationTime", Long.valueOf(this.field_conversationTime));
            oy0.f.b(jSONObject, "content", this.field_content);
            oy0.f.b(jSONObject, "msgType", this.field_msgType);
            oy0.f.b(jSONObject, "customNotify", this.field_customNotify);
            oy0.f.b(jSONObject, "showTips", Integer.valueOf(this.field_showTips));
            oy0.f.b(jSONObject, "flag", Long.valueOf(this.field_flag));
            oy0.f.b(jSONObject, "digest", this.field_digest);
            oy0.f.b(jSONObject, "digestUser", this.field_digestUser);
            oy0.f.b(jSONObject, "hasTrunc", Integer.valueOf(this.field_hasTrunc));
            oy0.f.b(jSONObject, "parentRef", this.field_parentRef);
            oy0.f.b(jSONObject, "attrflag", Integer.valueOf(this.field_attrflag));
            oy0.f.b(jSONObject, "editingMsg", this.field_editingMsg);
            oy0.f.b(jSONObject, "atCount", Integer.valueOf(this.field_atCount));
            oy0.f.b(jSONObject, "sightTime", Long.valueOf(this.field_sightTime));
            oy0.f.b(jSONObject, "unReadMuteCount", Integer.valueOf(this.field_unReadMuteCount));
            oy0.f.b(jSONObject, "lastSeq", Long.valueOf(this.field_lastSeq));
            oy0.f.b(jSONObject, "UnDeliverCount", Integer.valueOf(this.field_UnDeliverCount));
            oy0.f.b(jSONObject, "UnReadInvite", Integer.valueOf(this.field_UnReadInvite));
            oy0.f.b(jSONObject, "firstUnDeliverSeq", Long.valueOf(this.field_firstUnDeliverSeq));
            oy0.f.b(jSONObject, "editingQuoteMsgId", Long.valueOf(this.field_editingQuoteMsgId));
            oy0.f.b(jSONObject, "hasTodo", Integer.valueOf(this.field_hasTodo));
            oy0.f.b(jSONObject, "hbMarkRed", Integer.valueOf(this.field_hbMarkRed));
            oy0.f.b(jSONObject, "remitMarkRed", Integer.valueOf(this.field_remitMarkRed));
            oy0.f.b(jSONObject, "hasSpecialFollow", Integer.valueOf(this.field_hasSpecialFollow));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void u1(long j16) {
        this.field_conversationTime = j16;
        this.f249339m = true;
    }

    public void v1(String str) {
        this.field_digest = str;
        this.f249345s = true;
    }

    public int y0() {
        return this.field_atCount;
    }

    public void y1(String str) {
        this.field_digestUser = str;
        this.f249346t = true;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgCount")) {
            this.field_msgCount = contentValues.getAsInteger("msgCount").intValue();
            if (z16) {
                this.f249333d = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f249334e = true;
            }
        }
        if (contentValues.containsKey("unReadCount")) {
            this.field_unReadCount = contentValues.getAsInteger("unReadCount").intValue();
            if (z16) {
                this.f249335f = true;
            }
        }
        if (contentValues.containsKey("chatmode")) {
            this.field_chatmode = contentValues.getAsInteger("chatmode").intValue();
            if (z16) {
                this.f249336g = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f249337h = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f249338i = true;
            }
        }
        if (contentValues.containsKey("conversationTime")) {
            this.field_conversationTime = contentValues.getAsLong("conversationTime").longValue();
            if (z16) {
                this.f249339m = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f249340n = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsString("msgType");
            if (z16) {
                this.f249341o = true;
            }
        }
        if (contentValues.containsKey("customNotify")) {
            this.field_customNotify = contentValues.getAsString("customNotify");
            if (z16) {
                this.f249342p = true;
            }
        }
        if (contentValues.containsKey("showTips")) {
            this.field_showTips = contentValues.getAsInteger("showTips").intValue();
            if (z16) {
                this.f249343q = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsLong("flag").longValue();
            if (z16) {
                this.f249344r = true;
            }
        }
        if (contentValues.containsKey("digest")) {
            this.field_digest = contentValues.getAsString("digest");
            if (z16) {
                this.f249345s = true;
            }
        }
        if (contentValues.containsKey("digestUser")) {
            this.field_digestUser = contentValues.getAsString("digestUser");
            if (z16) {
                this.f249346t = true;
            }
        }
        if (contentValues.containsKey("hasTrunc")) {
            this.field_hasTrunc = contentValues.getAsInteger("hasTrunc").intValue();
            if (z16) {
                this.f249347u = true;
            }
        }
        if (contentValues.containsKey("parentRef")) {
            this.field_parentRef = contentValues.getAsString("parentRef");
            if (z16) {
                this.f249348v = true;
            }
        }
        if (contentValues.containsKey("attrflag")) {
            this.field_attrflag = contentValues.getAsInteger("attrflag").intValue();
            if (z16) {
                this.f249349w = true;
            }
        }
        if (contentValues.containsKey("editingMsg")) {
            this.field_editingMsg = contentValues.getAsString("editingMsg");
            if (z16) {
                this.f249350x = true;
            }
        }
        if (contentValues.containsKey("atCount")) {
            this.field_atCount = contentValues.getAsInteger("atCount").intValue();
            if (z16) {
                this.f249351y = true;
            }
        }
        if (contentValues.containsKey("sightTime")) {
            this.field_sightTime = contentValues.getAsLong("sightTime").longValue();
            if (z16) {
                this.f249352z = true;
            }
        }
        if (contentValues.containsKey("unReadMuteCount")) {
            this.field_unReadMuteCount = contentValues.getAsInteger("unReadMuteCount").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("lastSeq")) {
            this.field_lastSeq = contentValues.getAsLong("lastSeq").longValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("UnDeliverCount")) {
            this.field_UnDeliverCount = contentValues.getAsInteger("UnDeliverCount").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("UnReadInvite")) {
            this.field_UnReadInvite = contentValues.getAsInteger("UnReadInvite").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("firstUnDeliverSeq")) {
            this.field_firstUnDeliverSeq = contentValues.getAsLong("firstUnDeliverSeq").longValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("editingQuoteMsgId")) {
            this.field_editingQuoteMsgId = contentValues.getAsLong("editingQuoteMsgId").longValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("hasTodo")) {
            this.field_hasTodo = contentValues.getAsInteger("hasTodo").intValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("hbMarkRed")) {
            this.field_hbMarkRed = contentValues.getAsInteger("hbMarkRed").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("remitMarkRed")) {
            this.field_remitMarkRed = contentValues.getAsInteger("remitMarkRed").intValue();
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("hasSpecialFollow")) {
            this.field_hasSpecialFollow = contentValues.getAsInteger("hasSpecialFollow").intValue();
            if (z16) {
                this.f249332J = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
