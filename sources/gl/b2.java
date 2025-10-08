package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import org.json.JSONObject;
import wq4.j50;

/* loaded from: classes7.dex */
public class b2 extends ht4.f0 {
    public static final lt4.i0 G1;
    public static final lt4.a H1;
    public static final lt4.a I1;
    public static final lt4.a J1;
    public static final lt4.a K1;
    public static final lt4.a L1;
    public static final lt4.a M1;
    public static final lt4.a N1;
    public static final lt4.a O1;
    public static final lt4.a P1;
    public static final lt4.a Q1;
    public static final lt4.a R1;
    public static final lt4.a S1;
    public static final int T1;
    public static final int U1;
    public static final int V1;
    public static final int W1;
    public static final int X1;
    public static final int Y1;
    public static final int Z1;

    /* renamed from: a2 */
    public static final int f248370a2;

    /* renamed from: b2 */
    public static final int f248371b2;

    /* renamed from: c2 */
    public static final int f248372c2;

    /* renamed from: d2 */
    public static final int f248373d2;

    /* renamed from: e2 */
    public static final int f248374e2;

    /* renamed from: f2 */
    public static final int f248375f2;

    /* renamed from: g2 */
    public static final int f248376g2;

    /* renamed from: h2 */
    public static final int f248377h2;

    /* renamed from: i2 */
    public static final int f248378i2;

    /* renamed from: j2 */
    public static final int f248379j2;

    /* renamed from: k2 */
    public static final int f248380k2;

    /* renamed from: l2 */
    public static final int f248381l2;

    /* renamed from: m2 */
    public static final int f248382m2;

    /* renamed from: n2 */
    public static final int f248383n2;

    /* renamed from: o2 */
    public static final int f248384o2;

    /* renamed from: p2 */
    public static final int f248385p2;

    /* renamed from: q2 */
    public static final int f248386q2;

    /* renamed from: r2 */
    public static final int f248387r2;

    /* renamed from: s2 */
    public static final int f248388s2;

    /* renamed from: t2 */
    public static final int f248389t2;

    /* renamed from: u2 */
    public static final int f248390u2;

    /* renamed from: v2 */
    public static final ht4.e0 f248391v2;

    /* renamed from: w2 */
    public static final kt4.e f248392w2;
    public String A1;
    public int B1;
    public String C1;
    public int D1;
    public long E1;
    public long F1;
    public int H;
    public int I;

    /* renamed from: J */
    public String f248393J;
    public long K;
    public int L;
    public String M;
    public String N;
    public int P;
    public int Q;
    public String R;
    public String S;
    public int T;
    public int U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public int Z;
    private String field_alias;
    private int field_chatroomFlag;
    private String field_conRemark;
    private String field_conRemarkPYFull;
    private String field_conRemarkPYShort;
    private j50 field_contactExtra;
    private String field_contactLabelIds;
    private long field_createTime;
    private int field_deleteFlag;
    private String field_descWordingId;
    private String field_domainList;
    private String field_encryptUsername;
    private byte[] field_lvbuff;
    private String field_nickname;
    private String field_openImAppid;
    private String field_pyInitial;
    private String field_quanPin;
    private int field_showHead;
    private String field_sourceExtInfo;
    private String field_ticket;
    private int field_type;
    private long field_uiType;
    private String field_username;
    private long field_usernameFlag;
    private int field_verifyFlag;
    private int field_weiboFlag;
    private String field_weiboNickname;

    /* renamed from: l1 */
    public String f248400l1;

    /* renamed from: p0 */
    public int f248405p0;

    /* renamed from: p1 */
    public int f248406p1;

    /* renamed from: q1 */
    public int f248408q1;

    /* renamed from: r1 */
    public String f248410r1;

    /* renamed from: s1 */
    public String f248412s1;

    /* renamed from: t1 */
    public String f248414t1;

    /* renamed from: u1 */
    public String f248416u1;

    /* renamed from: v1 */
    public String f248418v1;

    /* renamed from: w1 */
    public String f248420w1;

    /* renamed from: x0 */
    public String f248422x0;

    /* renamed from: x1 */
    public String f248423x1;

    /* renamed from: y0 */
    public String f248425y0;

    /* renamed from: y1 */
    public String f248426y1;

    /* renamed from: z1 */
    public int f248428z1;

    /* renamed from: d */
    public boolean f248394d = false;

    /* renamed from: e */
    public boolean f248395e = false;

    /* renamed from: f */
    public boolean f248396f = false;

    /* renamed from: g */
    public boolean f248397g = false;

    /* renamed from: h */
    public boolean f248398h = false;

    /* renamed from: i */
    public boolean f248399i = false;

    /* renamed from: m */
    public boolean f248401m = false;

    /* renamed from: n */
    public boolean f248402n = false;

    /* renamed from: o */
    public boolean f248403o = false;

    /* renamed from: p */
    public boolean f248404p = false;

    /* renamed from: q */
    public boolean f248407q = false;

    /* renamed from: r */
    public boolean f248409r = false;

    /* renamed from: s */
    public boolean f248411s = false;

    /* renamed from: t */
    public boolean f248413t = false;

    /* renamed from: u */
    public boolean f248415u = false;

    /* renamed from: v */
    public boolean f248417v = false;

    /* renamed from: w */
    public boolean f248419w = false;

    /* renamed from: x */
    public boolean f248421x = false;

    /* renamed from: y */
    public boolean f248424y = false;

    /* renamed from: z */
    public boolean f248427z = false;
    public boolean A = false;
    public boolean B = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;

    static {
        lt4.i0 i0Var = new lt4.i0("rcontact");
        G1 = i0Var;
        String tableName = i0Var.f300486a;
        H1 = new lt4.a("rowid", "long", tableName, "");
        I1 = new lt4.a(d4.COL_USERNAME, "string", tableName, "");
        J1 = new lt4.a("alias", "string", tableName, "");
        K1 = new lt4.a("conRemark", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        L1 = new lt4.a("nickname", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        M1 = new lt4.a("type", "int", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        N1 = new lt4.a("verifyFlag", "int", tableName, "");
        O1 = new lt4.a("encryptUsername", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        P1 = new lt4.a("deleteFlag", "int", tableName, "");
        Q1 = new lt4.a("contactLabelIds", "string", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        R1 = new lt4.a("usernameFlag", "long", tableName, "");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        S1 = new lt4.a("createTime", "long", tableName, "");
        T1 = -265713450;
        U1 = 92902992;
        V1 = -1380546654;
        W1 = -1244137598;
        X1 = 70690926;
        Y1 = -826755845;
        Z1 = 651250308;
        f248370a2 = -339192195;
        f248371b2 = 3575610;
        f248372c2 = -845764626;
        f248373d2 = 1200434292;
        f248374e2 = -811200138;
        f248375f2 = 2108832346;
        f248376g2 = 960914961;
        f248377h2 = -1091008291;
        f248378i2 = -1033431163;
        f248379j2 = -1914377637;
        f248380k2 = 722913855;
        f248381l2 = 1764174775;
        f248382m2 = 1223897956;
        f248383n2 = 1014117442;
        f248384o2 = 1685833358;
        f248385p2 = -1211935276;
        f248386q2 = -873960692;
        f248387r2 = 1007591778;
        f248388s2 = 1254036432;
        f248389t2 = 1369213417;
        f248390u2 = 108705909;
        f248391v2 = initAutoDBInfo(b2.class);
        f248392w2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[27];
        String[] strArr = new String[28];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "alias";
        e0Var.f264828d.put("alias", "TEXT default '' ");
        e0Var.f264827c[2] = "conRemark";
        e0Var.f264828d.put("conRemark", "TEXT default '' ");
        e0Var.f264827c[3] = "domainList";
        e0Var.f264828d.put("domainList", "TEXT default '' ");
        e0Var.f264827c[4] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT default '' ");
        e0Var.f264827c[5] = "pyInitial";
        e0Var.f264828d.put("pyInitial", "TEXT default '' ");
        e0Var.f264827c[6] = "quanPin";
        e0Var.f264828d.put("quanPin", "TEXT default '' ");
        e0Var.f264827c[7] = "showHead";
        e0Var.f264828d.put("showHead", "INTEGER default '0' ");
        e0Var.f264827c[8] = "type";
        e0Var.f264828d.put("type", "INTEGER default '0' ");
        e0Var.f264827c[9] = "uiType";
        e0Var.f264828d.put("uiType", "LONG default '0' ");
        e0Var.f264827c[10] = "weiboFlag";
        e0Var.f264828d.put("weiboFlag", "INTEGER default '0' ");
        e0Var.f264827c[11] = "weiboNickname";
        e0Var.f264828d.put("weiboNickname", "TEXT default '' ");
        e0Var.f264827c[12] = "conRemarkPYFull";
        e0Var.f264828d.put("conRemarkPYFull", "TEXT default '' ");
        e0Var.f264827c[13] = "conRemarkPYShort";
        e0Var.f264828d.put("conRemarkPYShort", "TEXT default '' ");
        e0Var.f264827c[14] = "lvbuff";
        e0Var.f264828d.put("lvbuff", "BLOB");
        e0Var.f264827c[15] = "verifyFlag";
        e0Var.f264828d.put("verifyFlag", "INTEGER default '0' ");
        e0Var.f264827c[16] = "encryptUsername";
        e0Var.f264828d.put("encryptUsername", "TEXT default '' ");
        e0Var.f264827c[17] = "chatroomFlag";
        e0Var.f264828d.put("chatroomFlag", "INTEGER");
        e0Var.f264827c[18] = "deleteFlag";
        e0Var.f264828d.put("deleteFlag", "INTEGER default '0' ");
        e0Var.f264827c[19] = "contactLabelIds";
        e0Var.f264828d.put("contactLabelIds", "TEXT default '' ");
        e0Var.f264827c[20] = "descWordingId";
        e0Var.f264828d.put("descWordingId", "TEXT default '' ");
        e0Var.f264827c[21] = "openImAppid";
        e0Var.f264828d.put("openImAppid", "TEXT");
        e0Var.f264827c[22] = "sourceExtInfo";
        e0Var.f264828d.put("sourceExtInfo", "TEXT");
        e0Var.f264827c[23] = "ticket";
        e0Var.f264828d.put("ticket", "TEXT default '' ");
        e0Var.f264827c[24] = "usernameFlag";
        e0Var.f264828d.put("usernameFlag", "LONG default '0' ");
        e0Var.f264827c[25] = "contactExtra";
        e0Var.f264828d.put("contactExtra", "BLOB");
        e0Var.f264827c[26] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[27] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  alias TEXT default '' ,  conRemark TEXT default '' ,  domainList TEXT default '' ,  nickname TEXT default '' ,  pyInitial TEXT default '' ,  quanPin TEXT default '' ,  showHead INTEGER default '0' ,  type INTEGER default '0' ,  uiType LONG default '0' ,  weiboFlag INTEGER default '0' ,  weiboNickname TEXT default '' ,  conRemarkPYFull TEXT default '' ,  conRemarkPYShort TEXT default '' ,  lvbuff BLOB,  verifyFlag INTEGER default '0' ,  encryptUsername TEXT default '' ,  chatroomFlag INTEGER,  deleteFlag INTEGER default '0' ,  contactLabelIds TEXT default '' ,  descWordingId TEXT default '' ,  openImAppid TEXT,  sourceExtInfo TEXT,  ticket TEXT default '' ,  usernameFlag LONG default '0' ,  contactExtra BLOB,  createTime LONG default '0' ";
        if (e0Var.f264826b == null) {
            e0Var.f264826b = "rowid";
        }
        return e0Var;
    }

    public void A1(String str) {
        this.field_conRemarkPYFull = str;
        this.f248411s = true;
    }

    public void C1(String str) {
        this.field_conRemarkPYShort = str;
        this.f248413t = true;
    }

    public int D0() {
        return this.field_chatroomFlag;
    }

    public String E0() {
        return this.X;
    }

    public String F0() {
        return this.field_conRemark;
    }

    public String G0() {
        return this.field_conRemarkPYFull;
    }

    public final void G1(j50 j50Var) {
        this.field_contactExtra = j50Var;
        this.F = true;
    }

    public void H1(String str) {
        this.field_contactLabelIds = str;
        this.f248427z = true;
    }

    public String I0() {
        return this.field_conRemarkPYShort;
    }

    public final j50 J0() {
        return this.field_contactExtra;
    }

    public void J1(long j16) {
        this.field_createTime = j16;
        this.G = true;
    }

    public String K0() {
        return this.field_contactLabelIds;
    }

    public void K1(int i16) {
        this.field_deleteFlag = i16;
        this.f248424y = true;
    }

    public int L0() {
        return this.field_deleteFlag;
    }

    public void L1(String str) {
        this.field_descWordingId = str;
        this.A = true;
    }

    public void M1(String str) {
        this.field_domainList = str;
        this.f248397g = true;
    }

    public String O0() {
        return this.field_descWordingId;
    }

    public String P0() {
        return this.field_domainList;
    }

    public void P1(String str) {
        this.field_encryptUsername = str;
        this.f248419w = true;
    }

    public String Q0() {
        return this.field_encryptUsername;
    }

    public byte[] R0() {
        return this.field_lvbuff;
    }

    public String S0() {
        return this.field_nickname;
    }

    public void T1(byte[] bArr) {
        this.field_lvbuff = bArr;
        this.f248415u = true;
    }

    public void U1(String str) {
        this.field_nickname = str;
        this.f248398h = true;
    }

    public String V0() {
        return this.field_openImAppid;
    }

    public void V1(String str) {
        this.field_openImAppid = str;
        this.B = true;
    }

    public String W0() {
        return this.W;
    }

    public void W1(String str) {
        this.field_pyInitial = str;
        this.f248399i = true;
    }

    public void X1(String str) {
        this.field_quanPin = str;
        this.f248401m = true;
    }

    public String Y0() {
        return this.field_pyInitial;
    }

    public void Y1(int i16) {
        this.field_showHead = i16;
        this.f248402n = true;
    }

    public String Z0() {
        return this.field_quanPin;
    }

    public void Z1(String str) {
        this.field_sourceExtInfo = str;
        this.C = true;
    }

    public void a2(String str) {
        this.field_ticket = str;
        this.D = true;
    }

    public void b2(long j16) {
        this.field_uiType = j16;
        this.f248404p = true;
    }

    public int c1() {
        return this.field_showHead;
    }

    public void c2(String str) {
        this.field_username = str;
        this.f248394d = true;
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
            if (T1 == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f248394d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_alias = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_conRemark = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_domainList = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_pyInitial = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    this.field_quanPin = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248370a2 == iHashCode) {
                try {
                    this.field_showHead = cursor.getInt(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248371b2 == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248372c2 == iHashCode) {
                try {
                    this.field_uiType = cursor.getLong(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248373d2 == iHashCode) {
                try {
                    this.field_weiboFlag = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248374e2 == iHashCode) {
                try {
                    this.field_weiboNickname = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248375f2 == iHashCode) {
                try {
                    this.field_conRemarkPYFull = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248376g2 == iHashCode) {
                try {
                    this.field_conRemarkPYShort = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248377h2 == iHashCode) {
                try {
                    this.field_lvbuff = cursor.getBlob(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248378i2 == iHashCode) {
                try {
                    this.field_verifyFlag = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248379j2 == iHashCode) {
                try {
                    this.field_encryptUsername = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248380k2 == iHashCode) {
                try {
                    this.field_chatroomFlag = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248381l2 == iHashCode) {
                try {
                    this.field_deleteFlag = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248382m2 == iHashCode) {
                try {
                    this.field_contactLabelIds = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248383n2 == iHashCode) {
                try {
                    this.field_descWordingId = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248384o2 == iHashCode) {
                try {
                    this.field_openImAppid = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248385p2 == iHashCode) {
                try {
                    this.field_sourceExtInfo = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248386q2 == iHashCode) {
                try {
                    this.field_ticket = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248387r2 == iHashCode) {
                try {
                    this.field_usernameFlag = cursor.getLong(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248388s2 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_contactExtra = (j50) new j50().parseFrom(blob);
                    }
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248389t2 == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseContact", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248390u2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
        t1();
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        try {
            if (this.f248415u) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                e2Var.h();
                e2Var.k(this.H);
                e2Var.k(this.I);
                e2Var.m(this.f248393J);
                e2Var.l(this.K);
                e2Var.k(this.L);
                e2Var.m(this.M);
                e2Var.m(this.N);
                e2Var.k(this.P);
                e2Var.k(this.Q);
                e2Var.m(this.R);
                e2Var.m(this.S);
                e2Var.k(this.T);
                e2Var.k(this.U);
                e2Var.m(this.V);
                e2Var.m(this.W);
                e2Var.m(this.X);
                e2Var.m(this.Y);
                e2Var.k(this.Z);
                e2Var.k(this.f248405p0);
                e2Var.m(this.f248422x0);
                e2Var.k(this.field_verifyFlag);
                e2Var.m(this.f248425y0);
                e2Var.m(this.f248400l1);
                e2Var.k(this.f248406p1);
                e2Var.k(this.f248408q1);
                e2Var.m(this.f248410r1);
                e2Var.m(this.f248412s1);
                e2Var.m(this.f248414t1);
                e2Var.m(this.f248416u1);
                e2Var.m(this.f248418v1);
                e2Var.m(this.f248420w1);
                e2Var.m(this.f248423x1);
                e2Var.m(this.f248426y1);
                e2Var.k(this.f248428z1);
                e2Var.m(this.A1);
                e2Var.k(this.B1);
                e2Var.m(this.C1);
                e2Var.k(this.D1);
                e2Var.l(this.E1);
                e2Var.l(this.F1);
                this.field_lvbuff = e2Var.a();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseContact", "get value failed, %s", e16.getMessage());
        }
        ContentValues contentValues = new ContentValues();
        if (this.field_username == null) {
            this.field_username = "";
        }
        if (this.f248394d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.field_alias == null) {
            this.field_alias = "";
        }
        if (this.f248395e) {
            contentValues.put("alias", this.field_alias);
        }
        if (this.field_conRemark == null) {
            this.field_conRemark = "";
        }
        if (this.f248396f) {
            contentValues.put("conRemark", this.field_conRemark);
        }
        if (this.field_domainList == null) {
            this.field_domainList = "";
        }
        if (this.f248397g) {
            contentValues.put("domainList", this.field_domainList);
        }
        if (this.field_nickname == null) {
            this.field_nickname = "";
        }
        if (this.f248398h) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.field_pyInitial == null) {
            this.field_pyInitial = "";
        }
        if (this.f248399i) {
            contentValues.put("pyInitial", this.field_pyInitial);
        }
        if (this.field_quanPin == null) {
            this.field_quanPin = "";
        }
        if (this.f248401m) {
            contentValues.put("quanPin", this.field_quanPin);
        }
        if (this.f248402n) {
            contentValues.put("showHead", Integer.valueOf(this.field_showHead));
        }
        if (this.f248403o) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f248404p) {
            contentValues.put("uiType", Long.valueOf(this.field_uiType));
        }
        if (this.f248407q) {
            contentValues.put("weiboFlag", Integer.valueOf(this.field_weiboFlag));
        }
        if (this.field_weiboNickname == null) {
            this.field_weiboNickname = "";
        }
        if (this.f248409r) {
            contentValues.put("weiboNickname", this.field_weiboNickname);
        }
        if (this.field_conRemarkPYFull == null) {
            this.field_conRemarkPYFull = "";
        }
        if (this.f248411s) {
            contentValues.put("conRemarkPYFull", this.field_conRemarkPYFull);
        }
        if (this.field_conRemarkPYShort == null) {
            this.field_conRemarkPYShort = "";
        }
        if (this.f248413t) {
            contentValues.put("conRemarkPYShort", this.field_conRemarkPYShort);
        }
        if (this.f248415u) {
            contentValues.put("lvbuff", this.field_lvbuff);
        }
        if (this.f248417v) {
            contentValues.put("verifyFlag", Integer.valueOf(this.field_verifyFlag));
        }
        if (this.field_encryptUsername == null) {
            this.field_encryptUsername = "";
        }
        if (this.f248419w) {
            contentValues.put("encryptUsername", this.field_encryptUsername);
        }
        if (this.f248421x) {
            contentValues.put("chatroomFlag", Integer.valueOf(this.field_chatroomFlag));
        }
        if (this.f248424y) {
            contentValues.put("deleteFlag", Integer.valueOf(this.field_deleteFlag));
        }
        if (this.field_contactLabelIds == null) {
            this.field_contactLabelIds = "";
        }
        if (this.f248427z) {
            contentValues.put("contactLabelIds", this.field_contactLabelIds);
        }
        if (this.field_descWordingId == null) {
            this.field_descWordingId = "";
        }
        if (this.A) {
            contentValues.put("descWordingId", this.field_descWordingId);
        }
        if (this.B) {
            contentValues.put("openImAppid", this.field_openImAppid);
        }
        if (this.C) {
            contentValues.put("sourceExtInfo", this.field_sourceExtInfo);
        }
        if (this.field_ticket == null) {
            this.field_ticket = "";
        }
        if (this.D) {
            contentValues.put("ticket", this.field_ticket);
        }
        if (this.E) {
            contentValues.put("usernameFlag", Long.valueOf(this.field_usernameFlag));
        }
        if (this.F) {
            j50 j50Var = this.field_contactExtra;
            if (j50Var != null) {
                try {
                    contentValues.put("contactExtra", j50Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseContact", e17.getMessage(), null);
                }
            } else {
                contentValues.put("contactExtra", (byte[]) null);
            }
        }
        if (this.G) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        long j16 = this.systemRowid;
        if (j16 > 0) {
            contentValues.put("rowid", Long.valueOf(j16));
        }
        return contentValues;
    }

    public String d1() {
        return this.V;
    }

    public void d2(long j16) {
        this.field_usernameFlag = j16;
        this.E = true;
    }

    public String e1() {
        return this.field_sourceExtInfo;
    }

    public void e2(int i16) {
        this.field_verifyFlag = i16;
        this.f248417v = true;
    }

    public String f1() {
        return this.field_ticket;
    }

    public void f2(int i16) {
        this.field_weiboFlag = i16;
        this.f248407q = true;
    }

    public long g1() {
        return this.field_uiType;
    }

    public void g2(String str) {
        this.field_weiboNickname = str;
        this.f248409r = true;
    }

    public long getCreateTime() {
        return this.field_createTime;
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248391v2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248392w2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return G1;
    }

    @Override // ht4.f0
    public String getTableName() {
        return G1.f300486a;
    }

    public int getType() {
        return this.field_type;
    }

    public String h1() {
        return this.field_username;
    }

    public long i1() {
        return this.field_usernameFlag;
    }

    public int l1() {
        return this.field_verifyFlag;
    }

    public String m1() {
        return this.f248422x0;
    }

    public int p1() {
        return this.field_weiboFlag;
    }

    public String r1() {
        return this.field_weiboNickname;
    }

    public void setType(int i16) {
        this.field_type = i16;
        this.f248403o = true;
    }

    public final void t1() {
        try {
            byte[] bArr = this.field_lvbuff;
            if (bArr != null && bArr.length != 0) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                int i16 = e2Var.i(bArr);
                if (i16 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseContact", "parse LVBuffer error:" + i16, null);
                    return;
                }
                this.H = e2Var.e();
                this.I = e2Var.e();
                this.f248393J = e2Var.g();
                this.K = e2Var.f();
                this.L = e2Var.e();
                this.M = e2Var.g();
                this.N = e2Var.g();
                this.P = e2Var.e();
                this.Q = e2Var.e();
                this.R = e2Var.g();
                this.S = e2Var.g();
                this.T = e2Var.e();
                this.U = e2Var.e();
                this.V = e2Var.g();
                this.W = e2Var.g();
                this.X = e2Var.g();
                this.Y = e2Var.g();
                this.Z = e2Var.e();
                this.f248405p0 = e2Var.e();
                this.f248422x0 = e2Var.g();
                this.field_verifyFlag = e2Var.e();
                this.f248425y0 = e2Var.g();
                if (!e2Var.c()) {
                    this.f248400l1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248406p1 = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f248408q1 = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f248410r1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248412s1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248414t1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248416u1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248418v1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248420w1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248423x1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248426y1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.f248428z1 = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.A1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.B1 = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.C1 = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.D1 = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.E1 = e2Var.f();
                }
                if (e2Var.c()) {
                    return;
                }
                this.F1 = e2Var.f();
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseContact", "get value failed", null);
        }
    }

    @Override // ht4.f0
    public Object toJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            oy0.f.b(jSONObject, d4.COL_USERNAME, this.field_username);
            oy0.f.b(jSONObject, "alias", this.field_alias);
            oy0.f.b(jSONObject, "conRemark", this.field_conRemark);
            oy0.f.b(jSONObject, "domainList", this.field_domainList);
            oy0.f.b(jSONObject, "nickname", this.field_nickname);
            oy0.f.b(jSONObject, "pyInitial", this.field_pyInitial);
            oy0.f.b(jSONObject, "quanPin", this.field_quanPin);
            oy0.f.b(jSONObject, "showHead", Integer.valueOf(this.field_showHead));
            oy0.f.b(jSONObject, "type", Integer.valueOf(this.field_type));
            oy0.f.b(jSONObject, "uiType", Long.valueOf(this.field_uiType));
            oy0.f.b(jSONObject, "weiboFlag", Integer.valueOf(this.field_weiboFlag));
            oy0.f.b(jSONObject, "weiboNickname", this.field_weiboNickname);
            oy0.f.b(jSONObject, "conRemarkPYFull", this.field_conRemarkPYFull);
            oy0.f.b(jSONObject, "conRemarkPYShort", this.field_conRemarkPYShort);
            oy0.f.b(jSONObject, "lvbuff", this.field_lvbuff);
            oy0.f.b(jSONObject, "verifyFlag", Integer.valueOf(this.field_verifyFlag));
            oy0.f.b(jSONObject, "encryptUsername", this.field_encryptUsername);
            oy0.f.b(jSONObject, "chatroomFlag", Integer.valueOf(this.field_chatroomFlag));
            oy0.f.b(jSONObject, "deleteFlag", Integer.valueOf(this.field_deleteFlag));
            oy0.f.b(jSONObject, "contactLabelIds", this.field_contactLabelIds);
            oy0.f.b(jSONObject, "descWordingId", this.field_descWordingId);
            oy0.f.b(jSONObject, "openImAppid", this.field_openImAppid);
            oy0.f.b(jSONObject, "sourceExtInfo", this.field_sourceExtInfo);
            oy0.f.b(jSONObject, "ticket", this.field_ticket);
            oy0.f.b(jSONObject, "usernameFlag", Long.valueOf(this.field_usernameFlag));
            oy0.f.b(jSONObject, "contactExtra", this.field_contactExtra);
            oy0.f.b(jSONObject, "createTime", Long.valueOf(this.field_createTime));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public void u1(String str) {
        this.field_alias = str;
        this.f248395e = true;
    }

    public void v1(int i16) {
        this.field_chatroomFlag = i16;
        this.f248421x = true;
    }

    public String y0() {
        return this.field_alias;
    }

    public void y1(String str) {
        this.field_conRemark = str;
        this.f248396f = true;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f248394d = true;
            }
        }
        if (contentValues.containsKey("alias")) {
            this.field_alias = contentValues.getAsString("alias");
            if (z16) {
                this.f248395e = true;
            }
        }
        if (contentValues.containsKey("conRemark")) {
            this.field_conRemark = contentValues.getAsString("conRemark");
            if (z16) {
                this.f248396f = true;
            }
        }
        if (contentValues.containsKey("domainList")) {
            this.field_domainList = contentValues.getAsString("domainList");
            if (z16) {
                this.f248397g = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f248398h = true;
            }
        }
        if (contentValues.containsKey("pyInitial")) {
            this.field_pyInitial = contentValues.getAsString("pyInitial");
            if (z16) {
                this.f248399i = true;
            }
        }
        if (contentValues.containsKey("quanPin")) {
            this.field_quanPin = contentValues.getAsString("quanPin");
            if (z16) {
                this.f248401m = true;
            }
        }
        if (contentValues.containsKey("showHead")) {
            this.field_showHead = contentValues.getAsInteger("showHead").intValue();
            if (z16) {
                this.f248402n = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f248403o = true;
            }
        }
        if (contentValues.containsKey("uiType")) {
            this.field_uiType = contentValues.getAsLong("uiType").longValue();
            if (z16) {
                this.f248404p = true;
            }
        }
        if (contentValues.containsKey("weiboFlag")) {
            this.field_weiboFlag = contentValues.getAsInteger("weiboFlag").intValue();
            if (z16) {
                this.f248407q = true;
            }
        }
        if (contentValues.containsKey("weiboNickname")) {
            this.field_weiboNickname = contentValues.getAsString("weiboNickname");
            if (z16) {
                this.f248409r = true;
            }
        }
        if (contentValues.containsKey("conRemarkPYFull")) {
            this.field_conRemarkPYFull = contentValues.getAsString("conRemarkPYFull");
            if (z16) {
                this.f248411s = true;
            }
        }
        if (contentValues.containsKey("conRemarkPYShort")) {
            this.field_conRemarkPYShort = contentValues.getAsString("conRemarkPYShort");
            if (z16) {
                this.f248413t = true;
            }
        }
        if (contentValues.containsKey("lvbuff")) {
            this.field_lvbuff = contentValues.getAsByteArray("lvbuff");
            if (z16) {
                this.f248415u = true;
            }
        }
        if (contentValues.containsKey("verifyFlag")) {
            this.field_verifyFlag = contentValues.getAsInteger("verifyFlag").intValue();
            if (z16) {
                this.f248417v = true;
            }
        }
        if (contentValues.containsKey("encryptUsername")) {
            this.field_encryptUsername = contentValues.getAsString("encryptUsername");
            if (z16) {
                this.f248419w = true;
            }
        }
        if (contentValues.containsKey("chatroomFlag")) {
            this.field_chatroomFlag = contentValues.getAsInteger("chatroomFlag").intValue();
            if (z16) {
                this.f248421x = true;
            }
        }
        if (contentValues.containsKey("deleteFlag")) {
            this.field_deleteFlag = contentValues.getAsInteger("deleteFlag").intValue();
            if (z16) {
                this.f248424y = true;
            }
        }
        if (contentValues.containsKey("contactLabelIds")) {
            this.field_contactLabelIds = contentValues.getAsString("contactLabelIds");
            if (z16) {
                this.f248427z = true;
            }
        }
        if (contentValues.containsKey("descWordingId")) {
            this.field_descWordingId = contentValues.getAsString("descWordingId");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("openImAppid")) {
            this.field_openImAppid = contentValues.getAsString("openImAppid");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("sourceExtInfo")) {
            this.field_sourceExtInfo = contentValues.getAsString("sourceExtInfo");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("ticket")) {
            this.field_ticket = contentValues.getAsString("ticket");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("usernameFlag")) {
            this.field_usernameFlag = contentValues.getAsLong("usernameFlag").longValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("contactExtra")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("contactExtra");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_contactExtra = (j50) new j50().parseFrom(asByteArray);
                    if (z16) {
                        this.F = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseContact", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
