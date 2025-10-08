package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.IOException;
import java.lang.reflect.Field;
import org.json.JSONObject;
import wq4.e24;

/* loaded from: classes7.dex */
public class v7 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final int I1;
    public static final int J1;
    public static final int K1;
    public static final int L1;
    public static final int M1;
    public static final int N1;
    public static final int O1;
    public static final int P1;
    public static final int Q1;
    public static final int R1;
    public static final int S1;
    public static final ht4.e0 T1;
    public static final kt4.e U1;

    /* renamed from: l1 */
    public static final lt4.a f253128l1;

    /* renamed from: p1 */
    public static final lt4.a f253129p1;

    /* renamed from: q1 */
    public static final lt4.a f253130q1;

    /* renamed from: r1 */
    public static final lt4.a f253131r1;

    /* renamed from: s1 */
    public static final lt4.a f253132s1;

    /* renamed from: t1 */
    public static final lt4.a f253133t1;

    /* renamed from: u1 */
    public static final int f253134u1;

    /* renamed from: v1 */
    public static final int f253135v1;

    /* renamed from: w1 */
    public static final int f253136w1;

    /* renamed from: x1 */
    public static final int f253137x1;

    /* renamed from: y0 */
    public static final lt4.i0 f253138y0;

    /* renamed from: y1 */
    public static final int f253139y1;

    /* renamed from: z1 */
    public static final int f253140z1;
    public String E;
    public int F;
    public String G;
    public int H;
    public int I;

    /* renamed from: J */
    public int f253141J;
    public int K;
    public int L;
    public int M;
    public String N;
    public String P;
    public String Q;
    public int R;
    public String S;
    public byte[] T;
    public String U;
    public String V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    private long field_bizChatId;
    private String field_bizChatUserId;
    private String field_bizClientMsgId;
    private String field_content;
    private long field_createTime;
    private int field_flag;
    private String field_fromUsername;
    private String field_historyId;
    private String field_imgPath;
    private int field_isSend;
    private int field_isShowTimer;
    private byte[] field_lvbuffer;
    private long field_msgId;
    private long field_msgSeq;
    private long field_msgSvrId;
    private String field_reserved;
    private e24 field_solitaireFoldInfo;
    private int field_status;
    private String field_talker;
    private int field_talkerId;
    private String field_toUsername;
    private String field_transBrandWording;
    private String field_transContent;
    private int field_type;

    /* renamed from: p0 */
    public int f253152p0;

    /* renamed from: x0 */
    public String f253161x0;

    /* renamed from: d */
    public boolean f253142d = false;

    /* renamed from: e */
    public boolean f253143e = false;

    /* renamed from: f */
    public boolean f253144f = false;

    /* renamed from: g */
    public boolean f253145g = false;

    /* renamed from: h */
    public boolean f253146h = false;

    /* renamed from: i */
    public boolean f253147i = false;

    /* renamed from: m */
    public boolean f253148m = false;

    /* renamed from: n */
    public boolean f253149n = false;

    /* renamed from: o */
    public boolean f253150o = false;

    /* renamed from: p */
    public boolean f253151p = false;

    /* renamed from: q */
    public boolean f253153q = false;

    /* renamed from: r */
    public boolean f253154r = false;

    /* renamed from: s */
    public boolean f253155s = false;

    /* renamed from: t */
    public boolean f253156t = false;

    /* renamed from: u */
    public boolean f253157u = false;

    /* renamed from: v */
    public boolean f253158v = false;

    /* renamed from: w */
    public boolean f253159w = false;

    /* renamed from: x */
    public boolean f253160x = false;

    /* renamed from: y */
    public boolean f253162y = false;

    /* renamed from: z */
    public boolean f253163z = false;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;

    static {
        lt4.i0 i0Var = new lt4.i0(StateEvent.Name.MESSAGE);
        f253138y0 = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253128l1 = new lt4.a("msgId", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253129p1 = new lt4.a("type", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253130q1 = new lt4.a("isSend", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        f253131r1 = new lt4.a("createTime", "long", tableName, "");
        f253132s1 = new lt4.a("talker", "string", tableName, "");
        f253133t1 = new lt4.a("content", "string", tableName, "");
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
        f253134u1 = 104191100;
        f253135v1 = -1294411543;
        f253136w1 = 3575610;
        f253137x1 = -892481550;
        f253139y1 = -1180128302;
        f253140z1 = -735390658;
        A1 = 1369213417;
        B1 = -881080743;
        C1 = 951530617;
        D1 = 1916786312;
        E1 = -350385368;
        F1 = -486944182;
        G1 = -610034348;
        H1 = 1437142193;
        I1 = 522984921;
        J1 = 1298065502;
        K1 = 193082758;
        L1 = -2109920975;
        M1 = -1065033442;
        N1 = 3145580;
        O1 = 60550149;
        P1 = 1604237984;
        Q1 = -285781903;
        R1 = 1725503695;
        S1 = 108705909;
        T1 = initAutoDBInfo(v7.class);
        U1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[24];
        String[] strArr = new String[25];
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
        e0Var.f264827c[20] = "solitaireFoldInfo";
        e0Var.f264828d.put("solitaireFoldInfo", "BLOB");
        e0Var.f264827c[21] = "fromUsername";
        e0Var.f264828d.put("fromUsername", "TEXT");
        e0Var.f264827c[22] = "toUsername";
        e0Var.f264828d.put("toUsername", "TEXT");
        e0Var.f264827c[23] = "historyId";
        e0Var.f264828d.put("historyId", "TEXT");
        e0Var.f264827c[24] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  msgSvrId LONG,  type INTEGER,  status INTEGER,  isSend INTEGER,  isShowTimer INTEGER,  createTime LONG,  talker TEXT,  content TEXT default '' ,  imgPath TEXT,  reserved TEXT,  lvbuffer BLOB,  talkerId INTEGER,  transContent TEXT default '' ,  transBrandWording TEXT default '' ,  bizClientMsgId TEXT default '' ,  bizChatId LONG default '-1' ,  bizChatUserId TEXT default '' ,  msgSeq LONG,  flag INTEGER default '0' ,  solitaireFoldInfo BLOB,  fromUsername TEXT,  toUsername TEXT,  historyId TEXT";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public final void A1(e24 e24Var) {
        this.field_solitaireFoldInfo = e24Var;
        this.A = true;
    }

    public void C1(int i16) {
        this.field_status = i16;
        this.f253145g = true;
    }

    public String D0() {
        return this.field_bizChatUserId;
    }

    public String E0() {
        return this.field_bizClientMsgId;
    }

    public int F0() {
        return this.field_flag;
    }

    public String G0() {
        return this.field_fromUsername;
    }

    public void G1(String str) {
        this.field_talker = str;
        this.f253149n = true;
    }

    public void H1(int i16) {
        this.field_talkerId = i16;
        this.f253155s = true;
    }

    public String I0() {
        return this.field_imgPath;
    }

    public int J0() {
        return this.field_isSend;
    }

    public void J1(String str) {
        this.field_transBrandWording = str;
        this.f253157u = true;
    }

    public byte[] K0() {
        return this.field_lvbuffer;
    }

    public void K1(String str) {
        this.field_transContent = str;
        this.f253156t = true;
    }

    public long L0() {
        return this.field_msgSeq;
    }

    public String O0() {
        return this.G;
    }

    public long P0() {
        return this.field_msgSvrId;
    }

    public String Q0() {
        return this.field_reserved;
    }

    public final e24 R0() {
        return this.field_solitaireFoldInfo;
    }

    public int S0() {
        return this.field_status;
    }

    public String V0() {
        return this.field_talker;
    }

    public int W0() {
        return this.field_talkerId;
    }

    public String Y0() {
        return this.field_toUsername;
    }

    public String Z0() {
        return this.field_transBrandWording;
    }

    public String c1() {
        return this.field_transContent;
    }

    public boolean compareContent(ht4.f0 f0Var) {
        if (f0Var == null || !(f0Var instanceof v7)) {
            return false;
        }
        v7 v7Var = (v7) f0Var;
        return oy0.f.a(Long.valueOf(this.field_msgId), Long.valueOf(v7Var.field_msgId)) && oy0.f.a(Long.valueOf(this.field_msgSvrId), Long.valueOf(v7Var.field_msgSvrId)) && oy0.f.a(Integer.valueOf(this.field_type), Integer.valueOf(v7Var.field_type)) && oy0.f.a(Integer.valueOf(this.field_status), Integer.valueOf(v7Var.field_status)) && oy0.f.a(Integer.valueOf(this.field_isSend), Integer.valueOf(v7Var.field_isSend)) && oy0.f.a(Integer.valueOf(this.field_isShowTimer), Integer.valueOf(v7Var.field_isShowTimer)) && oy0.f.a(Long.valueOf(this.field_createTime), Long.valueOf(v7Var.field_createTime)) && oy0.f.a(this.field_talker, v7Var.field_talker) && oy0.f.a(this.field_content, v7Var.field_content) && oy0.f.a(this.field_imgPath, v7Var.field_imgPath) && oy0.f.a(this.field_reserved, v7Var.field_reserved) && oy0.f.a(this.field_lvbuffer, v7Var.field_lvbuffer) && oy0.f.a(Integer.valueOf(this.field_talkerId), Integer.valueOf(v7Var.field_talkerId)) && oy0.f.a(this.field_transContent, v7Var.field_transContent) && oy0.f.a(this.field_transBrandWording, v7Var.field_transBrandWording) && oy0.f.a(this.field_bizClientMsgId, v7Var.field_bizClientMsgId) && oy0.f.a(Long.valueOf(this.field_bizChatId), Long.valueOf(v7Var.field_bizChatId)) && oy0.f.a(this.field_bizChatUserId, v7Var.field_bizChatUserId) && oy0.f.a(Long.valueOf(this.field_msgSeq), Long.valueOf(v7Var.field_msgSeq)) && oy0.f.a(Integer.valueOf(this.field_flag), Integer.valueOf(v7Var.field_flag)) && oy0.f.a(this.field_solitaireFoldInfo, v7Var.field_solitaireFoldInfo) && oy0.f.a(this.field_fromUsername, v7Var.field_fromUsername) && oy0.f.a(this.field_toUsername, v7Var.field_toUsername) && oy0.f.a(this.field_historyId, v7Var.field_historyId);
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
            if (f253134u1 == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f253142d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253135v1 == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253136w1 == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253137x1 == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253139y1 == iHashCode) {
                try {
                    this.field_isSend = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253140z1 == iHashCode) {
                try {
                    this.field_isShowTimer = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_imgPath = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_reserved = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_lvbuffer = cursor.getBlob(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_talkerId = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_transContent = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_transBrandWording = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_bizClientMsgId = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_bizChatId = cursor.getLong(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_bizChatUserId = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_msgSeq = cursor.getLong(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_solitaireFoldInfo = (e24) new e24().parseFrom(blob);
                    }
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_fromUsername = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_toUsername = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_historyId = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseMsgInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
        try {
            byte[] bArr = this.field_lvbuffer;
            if (bArr != null && bArr.length != 0) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                int i17 = e2Var.i(bArr);
                if (i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMsgInfo", "parse LVBuffer error:" + i17, null);
                    return;
                }
                if (!e2Var.c()) {
                    this.E = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.F = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.G = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.H = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.I = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f253141J = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.K = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.L = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.M = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.N = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.P = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.Q = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.R = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.S = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.T = e2Var.d();
                }
                if (!e2Var.c()) {
                    this.U = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.V = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.W = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.X = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.Y = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.Z = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f253152p0 = e2Var.e();
                }
                if (e2Var.c()) {
                    return;
                }
                this.f253161x0 = e2Var.g();
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMsgInfo", "get value failed", null);
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        try {
            if (this.f253154r) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                e2Var.h();
                e2Var.m(this.E);
                e2Var.k(this.F);
                e2Var.m(this.G);
                e2Var.k(this.H);
                e2Var.k(this.I);
                e2Var.k(this.f253141J);
                e2Var.k(this.K);
                e2Var.k(this.L);
                e2Var.k(this.M);
                e2Var.m(this.N);
                e2Var.m(this.P);
                e2Var.m(this.Q);
                e2Var.k(this.R);
                e2Var.m(this.S);
                e2Var.j(this.T);
                e2Var.m(this.U);
                e2Var.m(this.V);
                e2Var.k(this.W);
                e2Var.k(this.X);
                e2Var.k(this.Y);
                e2Var.k(this.Z);
                e2Var.k(this.f253152p0);
                e2Var.m(this.f253161x0);
                this.field_lvbuffer = e2Var.a();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMsgInfo", "get value failed, %s", e16.getMessage());
        }
        ContentValues contentValues = new ContentValues();
        if (this.f253142d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f253143e) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f253144f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f253145g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f253146h) {
            contentValues.put("isSend", Integer.valueOf(this.field_isSend));
        }
        if (this.f253147i) {
            contentValues.put("isShowTimer", Integer.valueOf(this.field_isShowTimer));
        }
        if (this.f253148m) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f253149n) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_content == null) {
            this.field_content = "";
        }
        if (this.f253150o) {
            contentValues.put("content", this.field_content);
        }
        if (this.f253151p) {
            contentValues.put("imgPath", this.field_imgPath);
        }
        if (this.f253153q) {
            contentValues.put("reserved", this.field_reserved);
        }
        if (this.f253154r) {
            contentValues.put("lvbuffer", this.field_lvbuffer);
        }
        if (this.f253155s) {
            contentValues.put("talkerId", Integer.valueOf(this.field_talkerId));
        }
        if (this.field_transContent == null) {
            this.field_transContent = "";
        }
        if (this.f253156t) {
            contentValues.put("transContent", this.field_transContent);
        }
        if (this.field_transBrandWording == null) {
            this.field_transBrandWording = "";
        }
        if (this.f253157u) {
            contentValues.put("transBrandWording", this.field_transBrandWording);
        }
        if (this.field_bizClientMsgId == null) {
            this.field_bizClientMsgId = "";
        }
        if (this.f253158v) {
            contentValues.put("bizClientMsgId", this.field_bizClientMsgId);
        }
        if (this.f253159w) {
            contentValues.put("bizChatId", Long.valueOf(this.field_bizChatId));
        }
        if (this.field_bizChatUserId == null) {
            this.field_bizChatUserId = "";
        }
        if (this.f253160x) {
            contentValues.put("bizChatUserId", this.field_bizChatUserId);
        }
        if (this.f253162y) {
            contentValues.put("msgSeq", Long.valueOf(this.field_msgSeq));
        }
        if (this.f253163z) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
        }
        if (this.A) {
            e24 e24Var = this.field_solitaireFoldInfo;
            if (e24Var != null) {
                try {
                    contentValues.put("solitaireFoldInfo", e24Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMsgInfo", e17.getMessage(), null);
                }
            } else {
                contentValues.put("solitaireFoldInfo", (byte[]) null);
            }
        }
        if (this.B) {
            contentValues.put("fromUsername", this.field_fromUsername);
        }
        if (this.C) {
            contentValues.put("toUsername", this.field_toUsername);
        }
        if (this.D) {
            contentValues.put("historyId", this.field_historyId);
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    public void d1(long j16) {
        this.field_bizChatId = j16;
        this.f253159w = true;
    }

    public void e1(String str) {
        this.field_bizChatUserId = str;
        this.f253160x = true;
    }

    public void f1(String str) {
        this.field_bizClientMsgId = str;
        this.f253158v = true;
    }

    public void g1(String str) {
        this.field_content = str;
        this.f253150o = true;
    }

    public long getCreateTime() {
        return this.field_createTime;
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return T1;
    }

    public long getMsgId() {
        return this.field_msgId;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return U1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f253138y0;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f253138y0.f300486a;
    }

    public int getType() {
        return this.field_type;
    }

    public void h1(long j16) {
        this.field_createTime = j16;
        this.f253148m = true;
    }

    public void i1(int i16) {
        this.field_flag = i16;
        this.f253163z = true;
    }

    public String j() {
        return this.field_content;
    }

    public void l1(String str) {
        this.field_historyId = str;
        this.D = true;
    }

    public void m1(String str) {
        this.field_imgPath = str;
        this.f253151p = true;
    }

    public void p1(int i16) {
        this.field_isSend = i16;
        this.f253146h = true;
    }

    public void r1(byte[] bArr) {
        this.field_lvbuffer = bArr;
        this.f253154r = true;
    }

    public void setMsgId(long j16) {
        this.field_msgId = j16;
        this.f253142d = true;
    }

    public void setType(int i16) {
        this.field_type = i16;
        this.f253144f = true;
    }

    public void t1(int i16) {
        this.F = i16;
        this.f253154r = true;
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, "msgId", Long.valueOf(this.field_msgId));
            oy0.f.b(jSONObject, "msgSvrId", Long.valueOf(this.field_msgSvrId));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, "status", Integer.valueOf(this.field_status));
            oy0.f.b(jSONObject, "isSend", Integer.valueOf(this.field_isSend));
            oy0.f.b(jSONObject, "isShowTimer", Integer.valueOf(this.field_isShowTimer));
            oy0.f.b(jSONObject, "createTime", Long.valueOf(this.field_createTime));
            oy0.f.b(jSONObject, "talker", this.field_talker);
            oy0.f.b(jSONObject, "content", this.field_content);
            oy0.f.b(jSONObject, "imgPath", this.field_imgPath);
            oy0.f.b(jSONObject, "reserved", this.field_reserved);
            oy0.f.b(jSONObject, "lvbuffer", this.field_lvbuffer);
            oy0.f.b(jSONObject, "talkerId", Integer.valueOf(this.field_talkerId));
            oy0.f.b(jSONObject, "transContent", this.field_transContent);
            oy0.f.b(jSONObject, "transBrandWording", this.field_transBrandWording);
            oy0.f.b(jSONObject, "bizClientMsgId", this.field_bizClientMsgId);
            oy0.f.b(jSONObject, "bizChatId", Long.valueOf(this.field_bizChatId));
            oy0.f.b(jSONObject, "bizChatUserId", this.field_bizChatUserId);
            oy0.f.b(jSONObject, "msgSeq", Long.valueOf(this.field_msgSeq));
            oy0.f.b(jSONObject, "flag", Integer.valueOf(this.field_flag));
            oy0.f.b(jSONObject, "solitaireFoldInfo", this.field_solitaireFoldInfo);
            oy0.f.b(jSONObject, "fromUsername", this.field_fromUsername);
            oy0.f.b(jSONObject, "toUsername", this.field_toUsername);
            oy0.f.b(jSONObject, "historyId", this.field_historyId);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void u1(long j16) {
        this.field_msgSeq = j16;
        this.f253162y = true;
    }

    public void v1(long j16) {
        this.field_msgSvrId = j16;
        this.f253143e = true;
    }

    public long y0() {
        return this.field_bizChatId;
    }

    public void y1(String str) {
        this.field_reserved = str;
        this.f253153q = true;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f253142d = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f253143e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f253144f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f253145g = true;
            }
        }
        if (contentValues.containsKey("isSend")) {
            this.field_isSend = contentValues.getAsInteger("isSend").intValue();
            if (z16) {
                this.f253146h = true;
            }
        }
        if (contentValues.containsKey("isShowTimer")) {
            this.field_isShowTimer = contentValues.getAsInteger("isShowTimer").intValue();
            if (z16) {
                this.f253147i = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f253148m = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f253149n = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f253150o = true;
            }
        }
        if (contentValues.containsKey("imgPath")) {
            this.field_imgPath = contentValues.getAsString("imgPath");
            if (z16) {
                this.f253151p = true;
            }
        }
        if (contentValues.containsKey("reserved")) {
            this.field_reserved = contentValues.getAsString("reserved");
            if (z16) {
                this.f253153q = true;
            }
        }
        if (contentValues.containsKey("lvbuffer")) {
            this.field_lvbuffer = contentValues.getAsByteArray("lvbuffer");
            if (z16) {
                this.f253154r = true;
            }
        }
        if (contentValues.containsKey("talkerId")) {
            this.field_talkerId = contentValues.getAsInteger("talkerId").intValue();
            if (z16) {
                this.f253155s = true;
            }
        }
        if (contentValues.containsKey("transContent")) {
            this.field_transContent = contentValues.getAsString("transContent");
            if (z16) {
                this.f253156t = true;
            }
        }
        if (contentValues.containsKey("transBrandWording")) {
            this.field_transBrandWording = contentValues.getAsString("transBrandWording");
            if (z16) {
                this.f253157u = true;
            }
        }
        if (contentValues.containsKey("bizClientMsgId")) {
            this.field_bizClientMsgId = contentValues.getAsString("bizClientMsgId");
            if (z16) {
                this.f253158v = true;
            }
        }
        if (contentValues.containsKey("bizChatId")) {
            this.field_bizChatId = contentValues.getAsLong("bizChatId").longValue();
            if (z16) {
                this.f253159w = true;
            }
        }
        if (contentValues.containsKey("bizChatUserId")) {
            this.field_bizChatUserId = contentValues.getAsString("bizChatUserId");
            if (z16) {
                this.f253160x = true;
            }
        }
        if (contentValues.containsKey("msgSeq")) {
            this.field_msgSeq = contentValues.getAsLong("msgSeq").longValue();
            if (z16) {
                this.f253162y = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f253163z = true;
            }
        }
        if (contentValues.containsKey("solitaireFoldInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("solitaireFoldInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_solitaireFoldInfo = (e24) new e24().parseFrom(asByteArray);
                    if (z16) {
                        this.A = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseMsgInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("fromUsername")) {
            this.field_fromUsername = contentValues.getAsString("fromUsername");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("toUsername")) {
            this.field_toUsername = contentValues.getAsString("toUsername");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("historyId")) {
            this.field_historyId = contentValues.getAsString("historyId");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
