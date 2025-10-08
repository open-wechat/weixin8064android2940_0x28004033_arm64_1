package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class j1 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final ht4.e0 F1;
    public static final kt4.e G1;
    public static final lt4.i0 M;
    public static final lt4.a N;
    public static final lt4.a P;
    public static final String[] Q;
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
    public static final int f250232l1;

    /* renamed from: p0 */
    public static final int f250233p0;

    /* renamed from: p1 */
    public static final int f250234p1;

    /* renamed from: q1 */
    public static final int f250235q1;

    /* renamed from: r1 */
    public static final int f250236r1;

    /* renamed from: s1 */
    public static final int f250237s1;

    /* renamed from: t1 */
    public static final int f250238t1;

    /* renamed from: u1 */
    public static final int f250239u1;

    /* renamed from: v1 */
    public static final int f250240v1;

    /* renamed from: w1 */
    public static final int f250241w1;

    /* renamed from: x0 */
    public static final int f250242x0;

    /* renamed from: x1 */
    public static final int f250243x1;

    /* renamed from: y0 */
    public static final int f250244y0;

    /* renamed from: y1 */
    public static final int f250245y1;

    /* renamed from: z1 */
    public static final int f250246z1;
    public int I;

    /* renamed from: J */
    public String f250247J;
    public byte[] K;
    public long L;
    public wq4.y8 field_appMsgStatInfoProto;
    public int field_bitFlag;
    public String field_bizClientMsgId;
    public String field_content;
    public long field_createTime;
    public int field_hasShow;
    public String field_imgPath;
    public boolean field_isExpand;
    public int field_isRead;
    public boolean field_isValidExposed;
    public byte[] field_lvbuffer;
    public int field_mergeCount;
    public long field_mergeShowTime;
    public long field_msgId;
    public long field_msgSvrId;
    public String field_notifyMsgId;
    public long field_orderFlag;
    public int field_originBitFlag;
    public int field_placeTop;
    public String field_rankSessionId;
    public String field_recommendCardId;
    public String field_recommendReason;
    public int field_recycleCardType;
    public String field_resortBuffer;
    public int field_status;
    public String field_talker;
    public int field_talkerId;
    public int field_type;

    /* renamed from: d */
    public boolean f250248d = true;

    /* renamed from: e */
    public boolean f250249e = true;

    /* renamed from: f */
    public boolean f250250f = true;

    /* renamed from: g */
    public boolean f250251g = true;

    /* renamed from: h */
    public boolean f250252h = true;

    /* renamed from: i */
    public boolean f250253i = true;

    /* renamed from: m */
    public boolean f250254m = true;

    /* renamed from: n */
    public boolean f250255n = true;

    /* renamed from: o */
    public boolean f250256o = true;

    /* renamed from: p */
    public boolean f250257p = true;

    /* renamed from: q */
    public boolean f250258q = true;

    /* renamed from: r */
    public boolean f250259r = true;

    /* renamed from: s */
    public boolean f250260s = true;

    /* renamed from: t */
    public boolean f250261t = true;

    /* renamed from: u */
    public boolean f250262u = true;

    /* renamed from: v */
    public boolean f250263v = true;

    /* renamed from: w */
    public boolean f250264w = true;

    /* renamed from: x */
    public boolean f250265x = true;

    /* renamed from: y */
    public boolean f250266y = true;

    /* renamed from: z */
    public boolean f250267z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;

    static {
        lt4.i0 i0Var = new lt4.i0("BizTimeLineInfo");
        M = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        N = new lt4.a("msgId", "long", tableName, "");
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
        P = new lt4.a("orderFlag", "long", tableName, "");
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
        Q = new String[0];
        R = 104191100;
        S = -1294411543;
        T = 3575610;
        U = -892481550;
        V = 1369213417;
        W = -881080743;
        X = 951530617;
        Y = 1916786312;
        Z = -486944182;
        f250233p0 = -610034348;
        f250242x0 = -615133084;
        f250244y0 = -391994406;
        f250232l1 = 696911031;
        f250234p1 = 1858928334;
        f250235q1 = -78641114;
        f250236r1 = -1180158496;
        f250237s1 = -103570919;
        f250238t1 = 1298065502;
        f250239u1 = -783547515;
        f250240v1 = 1595834407;
        f250241w1 = 1365093326;
        f250243x1 = -472288783;
        f250245y1 = 631376413;
        f250246z1 = 2028474912;
        A1 = 52712467;
        B1 = -1662243902;
        C1 = -1117085769;
        D1 = -1759284557;
        E1 = 108705909;
        F1 = initAutoDBInfo(j1.class);
        G1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[28];
        String[] strArr = new String[29];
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
        e0Var.f264827c[4] = "createTime";
        e0Var.f264828d.put("createTime", "LONG");
        e0Var.f264827c[5] = "talker";
        e0Var.f264828d.put("talker", "TEXT");
        e0Var.f264827c[6] = "content";
        e0Var.f264828d.put("content", "TEXT default '' ");
        e0Var.f264827c[7] = "imgPath";
        e0Var.f264828d.put("imgPath", "TEXT");
        e0Var.f264827c[8] = "lvbuffer";
        e0Var.f264828d.put("lvbuffer", "BLOB");
        e0Var.f264827c[9] = "talkerId";
        e0Var.f264828d.put("talkerId", "INTEGER");
        e0Var.f264827c[10] = "isExpand";
        e0Var.f264828d.put("isExpand", "INTEGER");
        e0Var.f264827c[11] = "orderFlag";
        e0Var.f264828d.put("orderFlag", "LONG default '0' ");
        e0Var.f264827c[12] = "hasShow";
        e0Var.f264828d.put("hasShow", "INTEGER default '1' ");
        e0Var.f264827c[13] = "placeTop";
        e0Var.f264828d.put("placeTop", "INTEGER default '1' ");
        e0Var.f264827c[14] = "appMsgStatInfoProto";
        e0Var.f264828d.put("appMsgStatInfoProto", "BLOB");
        e0Var.f264827c[15] = "isRead";
        e0Var.f264828d.put("isRead", "INTEGER default '0' ");
        e0Var.f264827c[16] = "bitFlag";
        e0Var.f264828d.put("bitFlag", "INTEGER default '0' ");
        e0Var.f264827c[17] = "bizClientMsgId";
        e0Var.f264828d.put("bizClientMsgId", "TEXT default '' ");
        e0Var.f264827c[18] = "rankSessionId";
        e0Var.f264828d.put("rankSessionId", "TEXT default '' ");
        e0Var.f264827c[19] = "recommendCardId";
        e0Var.f264828d.put("recommendCardId", "TEXT default '' ");
        e0Var.f264827c[20] = "isValidExposed";
        e0Var.f264828d.put("isValidExposed", "INTEGER");
        e0Var.f264827c[21] = "resortBuffer";
        e0Var.f264828d.put("resortBuffer", "TEXT default '' ");
        e0Var.f264827c[22] = "recycleCardType";
        e0Var.f264828d.put("recycleCardType", "INTEGER default '0' ");
        e0Var.f264827c[23] = "recommendReason";
        e0Var.f264828d.put("recommendReason", "TEXT default '' ");
        e0Var.f264827c[24] = "originBitFlag";
        e0Var.f264828d.put("originBitFlag", "INTEGER default '0' ");
        e0Var.f264827c[25] = "mergeShowTime";
        e0Var.f264828d.put("mergeShowTime", "LONG");
        e0Var.f264827c[26] = "mergeCount";
        e0Var.f264828d.put("mergeCount", "INTEGER default '0' ");
        e0Var.f264827c[27] = "notifyMsgId";
        e0Var.f264828d.put("notifyMsgId", "TEXT default '' ");
        e0Var.f264827c[28] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  msgSvrId LONG,  type INTEGER,  status INTEGER,  createTime LONG,  talker TEXT,  content TEXT default '' ,  imgPath TEXT,  lvbuffer BLOB,  talkerId INTEGER,  isExpand INTEGER,  orderFlag LONG default '0' ,  hasShow INTEGER default '1' ,  placeTop INTEGER default '1' ,  appMsgStatInfoProto BLOB,  isRead INTEGER default '0' ,  bitFlag INTEGER default '0' ,  bizClientMsgId TEXT default '' ,  rankSessionId TEXT default '' ,  recommendCardId TEXT default '' ,  isValidExposed INTEGER,  resortBuffer TEXT default '' ,  recycleCardType INTEGER default '0' ,  recommendReason TEXT default '' ,  originBitFlag INTEGER default '0' ,  mergeShowTime LONG,  mergeCount INTEGER default '0' ,  notifyMsgId TEXT default '' ";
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
            if (R == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f250248d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_msgSvrId = cursor.getLong(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_talker = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_imgPath = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_lvbuffer = cursor.getBlob(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250233p0 == iHashCode) {
                try {
                    this.field_talkerId = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250242x0 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isExpand = z16;
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250244y0 == iHashCode) {
                try {
                    this.field_orderFlag = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250232l1 == iHashCode) {
                try {
                    this.field_hasShow = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250234p1 == iHashCode) {
                try {
                    this.field_placeTop = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250235q1 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_appMsgStatInfoProto = (wq4.y8) new wq4.y8().parseFrom(blob);
                    }
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250236r1 == iHashCode) {
                try {
                    this.field_isRead = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250237s1 == iHashCode) {
                try {
                    this.field_bitFlag = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250238t1 == iHashCode) {
                try {
                    this.field_bizClientMsgId = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250239u1 == iHashCode) {
                try {
                    this.field_rankSessionId = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250240v1 == iHashCode) {
                try {
                    this.field_recommendCardId = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250241w1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isValidExposed = z16;
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250243x1 == iHashCode) {
                try {
                    this.field_resortBuffer = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250245y1 == iHashCode) {
                try {
                    this.field_recycleCardType = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250246z1 == iHashCode) {
                try {
                    this.field_recommendReason = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_originBitFlag = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_mergeShowTime = cursor.getLong(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_mergeCount = cursor.getInt(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_notifyMsgId = cursor.getString(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseBizTimeLineInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
        try {
            byte[] bArr = this.field_lvbuffer;
            if (bArr != null && bArr.length != 0) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                int i17 = e2Var.i(bArr);
                if (i17 != 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizTimeLineInfo", "parse LVBuffer error:" + i17, null);
                    return;
                }
                if (!e2Var.c()) {
                    this.I = e2Var.e();
                }
                if (!e2Var.c()) {
                    this.f250247J = e2Var.g();
                }
                if (!e2Var.c()) {
                    this.K = e2Var.d();
                }
                if (e2Var.c()) {
                    return;
                }
                this.L = e2Var.f();
            }
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizTimeLineInfo", "get value failed", null);
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        try {
            if (this.f250256o) {
                com.tencent.mm.sdk.platformtools.e2 e2Var = new com.tencent.mm.sdk.platformtools.e2();
                e2Var.h();
                e2Var.k(this.I);
                e2Var.m(this.f250247J);
                e2Var.j(this.K);
                e2Var.l(this.L);
                this.field_lvbuffer = e2Var.a();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizTimeLineInfo", "get value failed, %s", e16.getMessage());
        }
        ContentValues contentValues = new ContentValues();
        if (this.f250248d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f250249e) {
            contentValues.put("msgSvrId", Long.valueOf(this.field_msgSvrId));
        }
        if (this.f250250f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f250251g) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f250252h) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f250253i) {
            contentValues.put("talker", this.field_talker);
        }
        if (this.field_content == null) {
            this.field_content = "";
        }
        if (this.f250254m) {
            contentValues.put("content", this.field_content);
        }
        if (this.f250255n) {
            contentValues.put("imgPath", this.field_imgPath);
        }
        if (this.f250256o) {
            contentValues.put("lvbuffer", this.field_lvbuffer);
        }
        if (this.f250257p) {
            contentValues.put("talkerId", Integer.valueOf(this.field_talkerId));
        }
        if (this.f250258q) {
            if (this.field_isExpand) {
                contentValues.put("isExpand", (Integer) 1);
            } else {
                contentValues.put("isExpand", (Integer) 0);
            }
        }
        if (this.f250259r) {
            contentValues.put("orderFlag", Long.valueOf(this.field_orderFlag));
        }
        if (this.f250260s) {
            contentValues.put("hasShow", Integer.valueOf(this.field_hasShow));
        }
        if (this.f250261t) {
            contentValues.put("placeTop", Integer.valueOf(this.field_placeTop));
        }
        if (this.f250262u) {
            wq4.y8 y8Var = this.field_appMsgStatInfoProto;
            if (y8Var != null) {
                try {
                    contentValues.put("appMsgStatInfoProto", y8Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizTimeLineInfo", e17.getMessage(), null);
                }
            } else {
                contentValues.put("appMsgStatInfoProto", (byte[]) null);
            }
        }
        if (this.f250263v) {
            contentValues.put("isRead", Integer.valueOf(this.field_isRead));
        }
        if (this.f250264w) {
            contentValues.put("bitFlag", Integer.valueOf(this.field_bitFlag));
        }
        if (this.field_bizClientMsgId == null) {
            this.field_bizClientMsgId = "";
        }
        if (this.f250265x) {
            contentValues.put("bizClientMsgId", this.field_bizClientMsgId);
        }
        if (this.field_rankSessionId == null) {
            this.field_rankSessionId = "";
        }
        if (this.f250266y) {
            contentValues.put("rankSessionId", this.field_rankSessionId);
        }
        if (this.field_recommendCardId == null) {
            this.field_recommendCardId = "";
        }
        if (this.f250267z) {
            contentValues.put("recommendCardId", this.field_recommendCardId);
        }
        if (this.A) {
            if (this.field_isValidExposed) {
                contentValues.put("isValidExposed", (Integer) 1);
            } else {
                contentValues.put("isValidExposed", (Integer) 0);
            }
        }
        if (this.field_resortBuffer == null) {
            this.field_resortBuffer = "";
        }
        if (this.B) {
            contentValues.put("resortBuffer", this.field_resortBuffer);
        }
        if (this.C) {
            contentValues.put("recycleCardType", Integer.valueOf(this.field_recycleCardType));
        }
        if (this.field_recommendReason == null) {
            this.field_recommendReason = "";
        }
        if (this.D) {
            contentValues.put("recommendReason", this.field_recommendReason);
        }
        if (this.E) {
            contentValues.put("originBitFlag", Integer.valueOf(this.field_originBitFlag));
        }
        if (this.F) {
            contentValues.put("mergeShowTime", Long.valueOf(this.field_mergeShowTime));
        }
        if (this.G) {
            contentValues.put("mergeCount", Integer.valueOf(this.field_mergeCount));
        }
        if (this.field_notifyMsgId == null) {
            this.field_notifyMsgId = "";
        }
        if (this.H) {
            contentValues.put("notifyMsgId", this.field_notifyMsgId);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizTimeLineInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS BizTimeLineInfo ( ");
        ht4.e0 e0Var = F1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : Q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizTimeLineInfo", "createTableSql %s", str2);
            i0Var.i("BizTimeLineInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "BizTimeLineInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizTimeLineInfo", "updateTableSql %s", str3);
            i0Var.i("BizTimeLineInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseBizTimeLineInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return F1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return G1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return M;
    }

    @Override // ht4.f0
    public String getTableName() {
        return M.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f250248d = true;
            }
        }
        if (contentValues.containsKey("msgSvrId")) {
            this.field_msgSvrId = contentValues.getAsLong("msgSvrId").longValue();
            if (z16) {
                this.f250249e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f250250f = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f250251g = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f250252h = true;
            }
        }
        if (contentValues.containsKey("talker")) {
            this.field_talker = contentValues.getAsString("talker");
            if (z16) {
                this.f250253i = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f250254m = true;
            }
        }
        if (contentValues.containsKey("imgPath")) {
            this.field_imgPath = contentValues.getAsString("imgPath");
            if (z16) {
                this.f250255n = true;
            }
        }
        if (contentValues.containsKey("lvbuffer")) {
            this.field_lvbuffer = contentValues.getAsByteArray("lvbuffer");
            if (z16) {
                this.f250256o = true;
            }
        }
        if (contentValues.containsKey("talkerId")) {
            this.field_talkerId = contentValues.getAsInteger("talkerId").intValue();
            if (z16) {
                this.f250257p = true;
            }
        }
        if (contentValues.containsKey("isExpand")) {
            this.field_isExpand = contentValues.getAsInteger("isExpand").intValue() != 0;
            if (z16) {
                this.f250258q = true;
            }
        }
        if (contentValues.containsKey("orderFlag")) {
            this.field_orderFlag = contentValues.getAsLong("orderFlag").longValue();
            if (z16) {
                this.f250259r = true;
            }
        }
        if (contentValues.containsKey("hasShow")) {
            this.field_hasShow = contentValues.getAsInteger("hasShow").intValue();
            if (z16) {
                this.f250260s = true;
            }
        }
        if (contentValues.containsKey("placeTop")) {
            this.field_placeTop = contentValues.getAsInteger("placeTop").intValue();
            if (z16) {
                this.f250261t = true;
            }
        }
        if (contentValues.containsKey("appMsgStatInfoProto")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("appMsgStatInfoProto");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_appMsgStatInfoProto = (wq4.y8) new wq4.y8().parseFrom(asByteArray);
                    if (z16) {
                        this.f250262u = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseBizTimeLineInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("isRead")) {
            this.field_isRead = contentValues.getAsInteger("isRead").intValue();
            if (z16) {
                this.f250263v = true;
            }
        }
        if (contentValues.containsKey("bitFlag")) {
            this.field_bitFlag = contentValues.getAsInteger("bitFlag").intValue();
            if (z16) {
                this.f250264w = true;
            }
        }
        if (contentValues.containsKey("bizClientMsgId")) {
            this.field_bizClientMsgId = contentValues.getAsString("bizClientMsgId");
            if (z16) {
                this.f250265x = true;
            }
        }
        if (contentValues.containsKey("rankSessionId")) {
            this.field_rankSessionId = contentValues.getAsString("rankSessionId");
            if (z16) {
                this.f250266y = true;
            }
        }
        if (contentValues.containsKey("recommendCardId")) {
            this.field_recommendCardId = contentValues.getAsString("recommendCardId");
            if (z16) {
                this.f250267z = true;
            }
        }
        if (contentValues.containsKey("isValidExposed")) {
            this.field_isValidExposed = contentValues.getAsInteger("isValidExposed").intValue() != 0;
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("resortBuffer")) {
            this.field_resortBuffer = contentValues.getAsString("resortBuffer");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("recycleCardType")) {
            this.field_recycleCardType = contentValues.getAsInteger("recycleCardType").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("recommendReason")) {
            this.field_recommendReason = contentValues.getAsString("recommendReason");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("originBitFlag")) {
            this.field_originBitFlag = contentValues.getAsInteger("originBitFlag").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("mergeShowTime")) {
            this.field_mergeShowTime = contentValues.getAsLong("mergeShowTime").longValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("mergeCount")) {
            this.field_mergeCount = contentValues.getAsInteger("mergeCount").intValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("notifyMsgId")) {
            this.field_notifyMsgId = contentValues.getAsString("notifyMsgId");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
