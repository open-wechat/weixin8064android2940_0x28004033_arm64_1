package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class jb extends ht4.f0 {
    public static final lt4.a A;
    public static final lt4.a B;
    public static final lt4.a C;
    public static final lt4.a D;
    public static final lt4.a E;
    public static final String[] F;
    public static final int G;
    public static final int H;
    public static final int I;

    /* renamed from: J */
    public static final int f250404J;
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

    /* renamed from: p0 */
    public static final ht4.e0 f250405p0;

    /* renamed from: x0 */
    public static final kt4.e f250406x0;

    /* renamed from: y */
    public static final lt4.i0 f250407y;

    /* renamed from: z */
    public static final lt4.a f250408z;
    private int field_abort_backend_informed;
    private long field_aliveTimestamp;
    private long field_bubbleMsgTimestamp;
    private long field_connectedTimestamp;
    private long field_id;
    private String field_identity;
    private long field_inviteTimestamp;
    private long field_inviteid;
    private int field_mainRecord;
    private int field_msgType;
    private long field_msgid;
    private int field_outCall;
    private long field_recallTipsTimestamp;
    private int field_room_state;
    private int field_room_type;
    private long field_roomid;
    private long field_roomkey;
    private String field_talkerName;

    /* renamed from: d */
    public boolean f250409d = false;

    /* renamed from: e */
    public boolean f250410e = false;

    /* renamed from: f */
    public boolean f250411f = false;

    /* renamed from: g */
    public boolean f250412g = false;

    /* renamed from: h */
    public boolean f250413h = false;

    /* renamed from: i */
    public boolean f250414i = false;

    /* renamed from: m */
    public boolean f250415m = false;

    /* renamed from: n */
    public boolean f250416n = false;

    /* renamed from: o */
    public boolean f250417o = false;

    /* renamed from: p */
    public boolean f250418p = false;

    /* renamed from: q */
    public boolean f250419q = false;

    /* renamed from: r */
    public boolean f250420r = false;

    /* renamed from: s */
    public boolean f250421s = false;

    /* renamed from: t */
    public boolean f250422t = false;

    /* renamed from: u */
    public boolean f250423u = false;

    /* renamed from: v */
    public boolean f250424v = false;

    /* renamed from: w */
    public boolean f250425w = false;

    /* renamed from: x */
    public boolean f250426x = false;

    static {
        lt4.i0 i0Var = new lt4.i0("BubbleInfo");
        f250407y = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f250408z = new lt4.a("roomid", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        A = new lt4.a("inviteid", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        B = new lt4.a("msgid", "long", tableName, "");
        C = new lt4.a("room_state", "int", tableName, "");
        D = new lt4.a("abort_backend_informed", "int", tableName, "");
        E = new lt4.a("inviteTimestamp", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        F = new String[]{"CREATE INDEX IF NOT EXISTS roomid ON BubbleInfo(roomid)", "CREATE INDEX IF NOT EXISTS inviteid ON BubbleInfo(inviteid)", "CREATE INDEX IF NOT EXISTS msgIdIdx ON BubbleInfo(msgid)"};
        G = 3355;
        H = -925318346;
        I = 1379904420;
        f250404J = 631414244;
        K = -1067378658;
        L = 53929135;
        M = -2127306620;
        N = -135761730;
        P = 104192092;
        Q = 1269913645;
        R = -1056625598;
        S = 1407382541;
        T = 39301133;
        U = -970469075;
        V = 939923777;
        W = 1343750747;
        X = 422014826;
        Y = -649312567;
        Z = 108705909;
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[18];
        String[] strArr = new String[19];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "LONG PRIMARY KEY ");
        e0Var.f264826b = d4.COL_ID;
        e0Var.f264827c[1] = "roomid";
        e0Var.f264828d.put("roomid", "LONG default '0' ");
        e0Var.f264827c[2] = "roomkey";
        e0Var.f264828d.put("roomkey", "LONG default '0' ");
        e0Var.f264827c[3] = "inviteid";
        e0Var.f264828d.put("inviteid", "LONG default '0' ");
        e0Var.f264827c[4] = "room_type";
        e0Var.f264828d.put("room_type", "INTEGER default '0' ");
        e0Var.f264827c[5] = "out_call";
        e0Var.f264828d.put("out_call", "INTEGER default 'false' ");
        e0Var.f264827c[6] = "talkerName";
        e0Var.f264828d.put("talkerName", "TEXT default '' ");
        e0Var.f264827c[7] = "identity";
        e0Var.f264828d.put("identity", "TEXT default '' ");
        e0Var.f264827c[8] = "msgid";
        e0Var.f264828d.put("msgid", "LONG default '0' ");
        e0Var.f264827c[9] = "room_state";
        e0Var.f264828d.put("room_state", "INTEGER default '0' ");
        e0Var.f264827c[10] = "abort_backend_informed";
        e0Var.f264828d.put("abort_backend_informed", "INTEGER default '0' ");
        e0Var.f264827c[11] = "inviteTimestamp";
        e0Var.f264828d.put("inviteTimestamp", "LONG default '0' ");
        e0Var.f264827c[12] = "connectedTimestamp";
        e0Var.f264828d.put("connectedTimestamp", "LONG default '0' ");
        e0Var.f264827c[13] = "recallTipsTimestamp";
        e0Var.f264828d.put("recallTipsTimestamp", "LONG default '0' ");
        e0Var.f264827c[14] = "bubbleMsgTimestamp";
        e0Var.f264828d.put("bubbleMsgTimestamp", "LONG default '0' ");
        e0Var.f264827c[15] = "msgType";
        e0Var.f264828d.put("msgType", "INTEGER default '0' ");
        e0Var.f264827c[16] = "mainRecord";
        e0Var.f264828d.put("mainRecord", "INTEGER default '0' ");
        e0Var.f264827c[17] = "aliveTimestamp";
        e0Var.f264828d.put("aliveTimestamp", "LONG default '0' ");
        e0Var.f264827c[18] = "rowid";
        e0Var.f264829e = " id LONG PRIMARY KEY ,  roomid LONG default '0' ,  roomkey LONG default '0' ,  inviteid LONG default '0' ,  room_type INTEGER default '0' ,  out_call INTEGER default 'false' ,  talkerName TEXT default '' ,  identity TEXT default '' ,  msgid LONG default '0' ,  room_state INTEGER default '0' ,  abort_backend_informed INTEGER default '0' ,  inviteTimestamp LONG default '0' ,  connectedTimestamp LONG default '0' ,  recallTipsTimestamp LONG default '0' ,  bubbleMsgTimestamp LONG default '0' ,  msgType INTEGER default '0' ,  mainRecord INTEGER default '0' ,  aliveTimestamp LONG default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        f250405p0 = e0Var;
        f250406x0 = new kt4.e();
    }

    public static final lt4.g0 Z0(long j16) {
        lt4.d0 d0VarI = f250407y.i();
        d0VarI.f300465d = A.i(Long.valueOf(j16));
        d0VarI.f300464c = "MicroMsg.SDK.BaseVoIPBubbleInfo";
        return d0VarI.a();
    }

    public static final lt4.g0 c1(long j16) {
        lt4.d0 d0VarI = f250407y.i();
        d0VarI.f300465d = f250408z.i(Long.valueOf(j16));
        d0VarI.f300464c = "MicroMsg.SDK.BaseVoIPBubbleInfo";
        return d0VarI.a();
    }

    public void A1(int i16) {
        this.field_room_type = i16;
        this.f250413h = true;
    }

    public void C1(long j16) {
        this.field_roomid = j16;
        this.f250410e = true;
    }

    public long D0() {
        return this.field_aliveTimestamp;
    }

    public long E0() {
        return this.field_bubbleMsgTimestamp;
    }

    public long F0() {
        return this.field_connectedTimestamp;
    }

    public String G0() {
        return this.field_identity;
    }

    public void G1(long j16) {
        this.field_roomkey = j16;
        this.f250411f = true;
    }

    public void H1(String str) {
        this.field_talkerName = str;
        this.f250415m = true;
    }

    public long I0() {
        return this.field_inviteTimestamp;
    }

    public long J0() {
        return this.field_inviteid;
    }

    public int K0() {
        return this.field_mainRecord;
    }

    public int L0() {
        return this.field_msgType;
    }

    public long O0() {
        return this.field_msgid;
    }

    public int P0() {
        return this.field_outCall;
    }

    public long Q0() {
        return this.field_recallTipsTimestamp;
    }

    public int R0() {
        return this.field_room_state;
    }

    public int S0() {
        return this.field_room_type;
    }

    public long V0() {
        return this.field_roomid;
    }

    public long W0() {
        return this.field_roomkey;
    }

    public String Y0() {
        return this.field_talkerName;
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
            if (G == iHashCode) {
                try {
                    this.field_id = cursor.getLong(i16);
                    this.f250409d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H == iHashCode) {
                try {
                    this.field_roomid = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I == iHashCode) {
                try {
                    this.field_roomkey = cursor.getLong(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250404J == iHashCode) {
                try {
                    this.field_inviteid = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K == iHashCode) {
                try {
                    this.field_room_type = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L == iHashCode) {
                try {
                    this.field_outCall = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M == iHashCode) {
                try {
                    this.field_talkerName = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_identity = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_msgid = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_room_state = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_abort_backend_informed = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_inviteTimestamp = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_connectedTimestamp = cursor.getLong(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_recallTipsTimestamp = cursor.getLong(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_bubbleMsgTimestamp = cursor.getLong(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_msgType = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_mainRecord = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_aliveTimestamp = cursor.getLong(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseVoIPBubbleInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250409d) {
            contentValues.put(d4.COL_ID, Long.valueOf(this.field_id));
        }
        if (this.f250410e) {
            contentValues.put("roomid", Long.valueOf(this.field_roomid));
        }
        if (this.f250411f) {
            contentValues.put("roomkey", Long.valueOf(this.field_roomkey));
        }
        if (this.f250412g) {
            contentValues.put("inviteid", Long.valueOf(this.field_inviteid));
        }
        if (this.f250413h) {
            contentValues.put("room_type", Integer.valueOf(this.field_room_type));
        }
        if (this.f250414i) {
            contentValues.put("out_call", Integer.valueOf(this.field_outCall));
        }
        if (this.field_talkerName == null) {
            this.field_talkerName = "";
        }
        if (this.f250415m) {
            contentValues.put("talkerName", this.field_talkerName);
        }
        if (this.field_identity == null) {
            this.field_identity = "";
        }
        if (this.f250416n) {
            contentValues.put("identity", this.field_identity);
        }
        if (this.f250417o) {
            contentValues.put("msgid", Long.valueOf(this.field_msgid));
        }
        if (this.f250418p) {
            contentValues.put("room_state", Integer.valueOf(this.field_room_state));
        }
        if (this.f250419q) {
            contentValues.put("abort_backend_informed", Integer.valueOf(this.field_abort_backend_informed));
        }
        if (this.f250420r) {
            contentValues.put("inviteTimestamp", Long.valueOf(this.field_inviteTimestamp));
        }
        if (this.f250421s) {
            contentValues.put("connectedTimestamp", Long.valueOf(this.field_connectedTimestamp));
        }
        if (this.f250422t) {
            contentValues.put("recallTipsTimestamp", Long.valueOf(this.field_recallTipsTimestamp));
        }
        if (this.f250423u) {
            contentValues.put("bubbleMsgTimestamp", Long.valueOf(this.field_bubbleMsgTimestamp));
        }
        if (this.f250424v) {
            contentValues.put("msgType", Integer.valueOf(this.field_msgType));
        }
        if (this.f250425w) {
            contentValues.put("mainRecord", Integer.valueOf(this.field_mainRecord));
        }
        if (this.f250426x) {
            contentValues.put("aliveTimestamp", Long.valueOf(this.field_aliveTimestamp));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseVoIPBubbleInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BubbleInfo ( ");
        ht4.e0 e0Var = f250405p0;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : F) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoIPBubbleInfo", "createTableSql %s", str2);
            i0Var.i("BubbleInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BubbleInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoIPBubbleInfo", "updateTableSql %s", str3);
            i0Var.i("BubbleInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseVoIPBubbleInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void d1(int i16) {
        this.field_abort_backend_informed = i16;
        this.f250419q = true;
    }

    public void e1(long j16) {
        this.field_aliveTimestamp = j16;
        this.f250426x = true;
    }

    public void f1(long j16) {
        this.field_bubbleMsgTimestamp = j16;
        this.f250423u = true;
    }

    public void g1(long j16) {
        this.field_connectedTimestamp = j16;
        this.f250421s = true;
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f250405p0;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f250406x0;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_id);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f250407y;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f250407y.f300486a;
    }

    public void h1(long j16) {
        this.field_id = j16;
        this.f250409d = true;
    }

    public void i1(String str) {
        this.field_identity = str;
        this.f250416n = true;
    }

    public void l1(long j16) {
        this.field_inviteTimestamp = j16;
        this.f250420r = true;
    }

    public void m1(long j16) {
        this.field_inviteid = j16;
        this.f250412g = true;
    }

    public void p1(int i16) {
        this.field_mainRecord = i16;
        this.f250425w = true;
    }

    public void r1(int i16) {
        this.field_msgType = i16;
        this.f250424v = true;
    }

    public void t1(long j16) {
        this.field_msgid = j16;
        this.f250417o = true;
    }

    public void u1(int i16) {
        this.field_outCall = i16;
        this.f250414i = true;
    }

    public void v1(long j16) {
        this.field_recallTipsTimestamp = j16;
        this.f250422t = true;
    }

    public int y0() {
        return this.field_abort_backend_informed;
    }

    public void y1(int i16) {
        this.field_room_state = i16;
        this.f250418p = true;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsLong(d4.COL_ID).longValue();
            if (z16) {
                this.f250409d = true;
            }
        }
        if (contentValues.containsKey("roomid")) {
            this.field_roomid = contentValues.getAsLong("roomid").longValue();
            if (z16) {
                this.f250410e = true;
            }
        }
        if (contentValues.containsKey("roomkey")) {
            this.field_roomkey = contentValues.getAsLong("roomkey").longValue();
            if (z16) {
                this.f250411f = true;
            }
        }
        if (contentValues.containsKey("inviteid")) {
            this.field_inviteid = contentValues.getAsLong("inviteid").longValue();
            if (z16) {
                this.f250412g = true;
            }
        }
        if (contentValues.containsKey("room_type")) {
            this.field_room_type = contentValues.getAsInteger("room_type").intValue();
            if (z16) {
                this.f250413h = true;
            }
        }
        if (contentValues.containsKey("out_call")) {
            this.field_outCall = contentValues.getAsInteger("out_call").intValue();
            if (z16) {
                this.f250414i = true;
            }
        }
        if (contentValues.containsKey("talkerName")) {
            this.field_talkerName = contentValues.getAsString("talkerName");
            if (z16) {
                this.f250415m = true;
            }
        }
        if (contentValues.containsKey("identity")) {
            this.field_identity = contentValues.getAsString("identity");
            if (z16) {
                this.f250416n = true;
            }
        }
        if (contentValues.containsKey("msgid")) {
            this.field_msgid = contentValues.getAsLong("msgid").longValue();
            if (z16) {
                this.f250417o = true;
            }
        }
        if (contentValues.containsKey("room_state")) {
            this.field_room_state = contentValues.getAsInteger("room_state").intValue();
            if (z16) {
                this.f250418p = true;
            }
        }
        if (contentValues.containsKey("abort_backend_informed")) {
            this.field_abort_backend_informed = contentValues.getAsInteger("abort_backend_informed").intValue();
            if (z16) {
                this.f250419q = true;
            }
        }
        if (contentValues.containsKey("inviteTimestamp")) {
            this.field_inviteTimestamp = contentValues.getAsLong("inviteTimestamp").longValue();
            if (z16) {
                this.f250420r = true;
            }
        }
        if (contentValues.containsKey("connectedTimestamp")) {
            this.field_connectedTimestamp = contentValues.getAsLong("connectedTimestamp").longValue();
            if (z16) {
                this.f250421s = true;
            }
        }
        if (contentValues.containsKey("recallTipsTimestamp")) {
            this.field_recallTipsTimestamp = contentValues.getAsLong("recallTipsTimestamp").longValue();
            if (z16) {
                this.f250422t = true;
            }
        }
        if (contentValues.containsKey("bubbleMsgTimestamp")) {
            this.field_bubbleMsgTimestamp = contentValues.getAsLong("bubbleMsgTimestamp").longValue();
            if (z16) {
                this.f250423u = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsInteger("msgType").intValue();
            if (z16) {
                this.f250424v = true;
            }
        }
        if (contentValues.containsKey("mainRecord")) {
            this.field_mainRecord = contentValues.getAsInteger("mainRecord").intValue();
            if (z16) {
                this.f250425w = true;
            }
        }
        if (contentValues.containsKey("aliveTimestamp")) {
            this.field_aliveTimestamp = contentValues.getAsLong("aliveTimestamp").longValue();
            if (z16) {
                this.f250426x = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
