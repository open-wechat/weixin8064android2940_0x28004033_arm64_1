package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class n5 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final int I1;
    public static final ht4.e0 J1;
    public static final kt4.e K1;
    public static final lt4.i0 N;
    public static final String[] P;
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
    public static final int f251173l1;

    /* renamed from: p0 */
    public static final int f251174p0;

    /* renamed from: p1 */
    public static final int f251175p1;

    /* renamed from: q1 */
    public static final int f251176q1;

    /* renamed from: r1 */
    public static final int f251177r1;

    /* renamed from: s1 */
    public static final int f251178s1;

    /* renamed from: t1 */
    public static final int f251179t1;

    /* renamed from: u1 */
    public static final int f251180u1;

    /* renamed from: v1 */
    public static final int f251181v1;

    /* renamed from: w1 */
    public static final int f251182w1;

    /* renamed from: x0 */
    public static final int f251183x0;

    /* renamed from: x1 */
    public static final int f251184x1;

    /* renamed from: y0 */
    public static final int f251185y0;

    /* renamed from: y1 */
    public static final int f251186y1;

    /* renamed from: z1 */
    public static final int f251187z1;
    public String field_appId;
    public int field_channel;
    public float field_clickScore;
    public int field_completeExposuredCount;
    public String field_contentId;
    public long field_createTime;
    public boolean field_entranceExposure;
    public long field_expireTime;
    public int field_exposuredCount;
    public String field_gameMsgId;
    public int field_hasMergedCount;
    public String field_interactiveMergeId;
    public boolean field_isGreet;
    public int field_isHidden;
    public boolean field_isRead;
    public boolean field_isRedDotExited;
    public String field_label;
    public String field_mergeSenderIcon;
    public String field_mergerId;
    public long field_msgId;
    public int field_msgType;
    public boolean field_needReport;
    public String field_pushId;
    public String field_quickResponseContentId;
    public String field_rawXML;
    public boolean field_reappearable;
    public long field_receiveTime;
    public long field_redDotExpireTime;
    public int field_relationType;
    public int field_reportType;
    public boolean field_showInMsgList;
    public int field_showType;
    public String field_weight;

    /* renamed from: d */
    public boolean f251189d = true;

    /* renamed from: e */
    public boolean f251190e = true;

    /* renamed from: f */
    public boolean f251191f = true;

    /* renamed from: g */
    public boolean f251192g = true;

    /* renamed from: h */
    public boolean f251193h = true;

    /* renamed from: i */
    public boolean f251194i = true;

    /* renamed from: m */
    public boolean f251195m = true;

    /* renamed from: n */
    public boolean f251196n = true;

    /* renamed from: o */
    public boolean f251197o = true;

    /* renamed from: p */
    public boolean f251198p = true;

    /* renamed from: q */
    public boolean f251199q = true;

    /* renamed from: r */
    public boolean f251200r = true;

    /* renamed from: s */
    public boolean f251201s = true;

    /* renamed from: t */
    public boolean f251202t = true;

    /* renamed from: u */
    public boolean f251203u = true;

    /* renamed from: v */
    public boolean f251204v = true;

    /* renamed from: w */
    public boolean f251205w = true;

    /* renamed from: x */
    public boolean f251206x = true;

    /* renamed from: y */
    public boolean f251207y = true;

    /* renamed from: z */
    public boolean f251208z = true;
    public boolean A = true;
    public boolean B = true;
    public boolean C = true;
    public boolean D = true;
    public boolean E = true;
    public boolean F = true;
    public boolean G = true;
    public boolean H = true;
    public boolean I = true;

    /* renamed from: J */
    public boolean f251188J = true;
    public boolean K = true;
    public boolean L = true;
    public boolean M = true;

    static {
        lt4.i0 i0Var = new lt4.i0("GameRawMessage");
        N = i0Var;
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
        P = new String[0];
        Q = 104191100;
        R = -501676555;
        S = 984498090;
        T = 1343750747;
        U = 1369213417;
        V = -834724724;
        W = 1280506271;
        X = 93028124;
        Y = -1713059;
        Z = -1180158496;
        f251174p0 = 102727412;
        f251183x0 = -543453324;
        f251185y0 = -791592328;
        f251173l1 = -938030385;
        f251175p1 = -2103439280;
        f251176q1 = -338815017;
        f251177r1 = 2043356721;
        f251178s1 = 532736585;
        f251179t1 = -1901141596;
        f251180u1 = -1375370902;
        f251181v1 = 1931386510;
        f251182w1 = -1771193630;
        f251184x1 = -1766500899;
        f251186y1 = 649485010;
        f251187z1 = 1806909547;
        A1 = -976922155;
        B1 = -788480534;
        C1 = 738950403;
        D1 = 902126022;
        E1 = 2060024831;
        F1 = -262758570;
        G1 = 507265702;
        H1 = -407108748;
        I1 = 108705909;
        J1 = initAutoDBInfo(n5.class);
        K1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[33];
        String[] strArr = new String[34];
        e0Var.f264827c = strArr;
        strArr[0] = "msgId";
        e0Var.f264828d.put("msgId", "LONG PRIMARY KEY ");
        e0Var.f264826b = "msgId";
        e0Var.f264827c[1] = "mergerId";
        e0Var.f264828d.put("mergerId", "TEXT");
        e0Var.f264827c[2] = "gameMsgId";
        e0Var.f264828d.put("gameMsgId", "TEXT");
        e0Var.f264827c[3] = "msgType";
        e0Var.f264828d.put("msgType", "INTEGER");
        e0Var.f264827c[4] = "createTime";
        e0Var.f264828d.put("createTime", "LONG default '0' ");
        e0Var.f264827c[5] = "expireTime";
        e0Var.f264828d.put("expireTime", "LONG default '0' ");
        e0Var.f264827c[6] = "isRedDotExited";
        e0Var.f264828d.put("isRedDotExited", "INTEGER default 'false' ");
        e0Var.f264827c[7] = "appId";
        e0Var.f264828d.put("appId", "TEXT");
        e0Var.f264827c[8] = "showInMsgList";
        e0Var.f264828d.put("showInMsgList", "INTEGER default 'true' ");
        e0Var.f264827c[9] = "isRead";
        e0Var.f264828d.put("isRead", "INTEGER default 'false' ");
        e0Var.f264827c[10] = "label";
        e0Var.f264828d.put("label", "TEXT default '' ");
        e0Var.f264827c[11] = "isHidden";
        e0Var.f264828d.put("isHidden", "INTEGER default '0' ");
        e0Var.f264827c[12] = "weight";
        e0Var.f264828d.put("weight", "TEXT default '' ");
        e0Var.f264827c[13] = "rawXML";
        e0Var.f264828d.put("rawXML", "TEXT default '' ");
        e0Var.f264827c[14] = "receiveTime";
        e0Var.f264828d.put("receiveTime", "LONG default '0' ");
        e0Var.f264827c[15] = "showType";
        e0Var.f264828d.put("showType", "INTEGER default '0' ");
        e0Var.f264827c[16] = "interactiveMergeId";
        e0Var.f264828d.put("interactiveMergeId", "TEXT default '' ");
        e0Var.f264827c[17] = "hasMergedCount";
        e0Var.f264828d.put("hasMergedCount", "INTEGER default '1' ");
        e0Var.f264827c[18] = "redDotExpireTime";
        e0Var.f264828d.put("redDotExpireTime", "LONG default '0' ");
        e0Var.f264827c[19] = "needReport";
        e0Var.f264828d.put("needReport", "INTEGER default 'false' ");
        e0Var.f264827c[20] = "reportType";
        e0Var.f264828d.put("reportType", "INTEGER default '0' ");
        e0Var.f264827c[21] = "reappearable";
        e0Var.f264828d.put("reappearable", "INTEGER default 'false' ");
        e0Var.f264827c[22] = "entranceExposure";
        e0Var.f264828d.put("entranceExposure", "INTEGER default 'false' ");
        e0Var.f264827c[23] = "exposuredCount";
        e0Var.f264828d.put("exposuredCount", "INTEGER default '0' ");
        e0Var.f264827c[24] = "completeExposuredCount";
        e0Var.f264828d.put("completeExposuredCount", "INTEGER default '0' ");
        e0Var.f264827c[25] = "pushId";
        e0Var.f264828d.put("pushId", "TEXT default '-1' ");
        e0Var.f264827c[26] = "clickScore";
        e0Var.f264828d.put("clickScore", "FLOAT default '0.5' ");
        e0Var.f264827c[27] = "channel";
        e0Var.f264828d.put("channel", "INTEGER default '0' ");
        e0Var.f264827c[28] = "quickResponseContentId";
        e0Var.f264828d.put("quickResponseContentId", "TEXT default '' ");
        e0Var.f264827c[29] = "isGreet";
        e0Var.f264828d.put("isGreet", "INTEGER default 'false' ");
        e0Var.f264827c[30] = "relationType";
        e0Var.f264828d.put("relationType", "INTEGER default '0' ");
        e0Var.f264827c[31] = "mergeSenderIcon";
        e0Var.f264828d.put("mergeSenderIcon", "TEXT default '' ");
        e0Var.f264827c[32] = "contentId";
        e0Var.f264828d.put("contentId", "TEXT default '' ");
        e0Var.f264827c[33] = "rowid";
        e0Var.f264829e = " msgId LONG PRIMARY KEY ,  mergerId TEXT,  gameMsgId TEXT,  msgType INTEGER,  createTime LONG default '0' ,  expireTime LONG default '0' ,  isRedDotExited INTEGER default 'false' ,  appId TEXT,  showInMsgList INTEGER default 'true' ,  isRead INTEGER default 'false' ,  label TEXT default '' ,  isHidden INTEGER default '0' ,  weight TEXT default '' ,  rawXML TEXT default '' ,  receiveTime LONG default '0' ,  showType INTEGER default '0' ,  interactiveMergeId TEXT default '' ,  hasMergedCount INTEGER default '1' ,  redDotExpireTime LONG default '0' ,  needReport INTEGER default 'false' ,  reportType INTEGER default '0' ,  reappearable INTEGER default 'false' ,  entranceExposure INTEGER default 'false' ,  exposuredCount INTEGER default '0' ,  completeExposuredCount INTEGER default '0' ,  pushId TEXT default '-1' ,  clickScore FLOAT default '0.5' ,  channel INTEGER default '0' ,  quickResponseContentId TEXT default '' ,  isGreet INTEGER default 'false' ,  relationType INTEGER default '0' ,  mergeSenderIcon TEXT default '' ,  contentId TEXT default '' ";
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
            if (Q == iHashCode) {
                try {
                    this.field_msgId = cursor.getLong(i16);
                    this.f251189d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_mergerId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_gameMsgId = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_msgType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_createTime = cursor.getLong(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_expireTime = cursor.getLong(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isRedDotExited = z16;
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_appId = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_showInMsgList = z16;
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isRead = z16;
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251174p0 == iHashCode) {
                try {
                    this.field_label = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251183x0 == iHashCode) {
                try {
                    this.field_isHidden = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251185y0 == iHashCode) {
                try {
                    this.field_weight = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251173l1 == iHashCode) {
                try {
                    this.field_rawXML = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251175p1 == iHashCode) {
                try {
                    this.field_receiveTime = cursor.getLong(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251176q1 == iHashCode) {
                try {
                    this.field_showType = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251177r1 == iHashCode) {
                try {
                    this.field_interactiveMergeId = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251178s1 == iHashCode) {
                try {
                    this.field_hasMergedCount = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251179t1 == iHashCode) {
                try {
                    this.field_redDotExpireTime = cursor.getLong(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251180u1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_needReport = z16;
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251181v1 == iHashCode) {
                try {
                    this.field_reportType = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251182w1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_reappearable = z16;
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251184x1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_entranceExposure = z16;
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251186y1 == iHashCode) {
                try {
                    this.field_exposuredCount = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251187z1 == iHashCode) {
                try {
                    this.field_completeExposuredCount = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_pushId = cursor.getString(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_clickScore = cursor.getFloat(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_channel = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_quickResponseContentId = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isGreet = z16;
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_relationType = cursor.getInt(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_mergeSenderIcon = cursor.getString(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_contentId = cursor.getString(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseGameRawMessage", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251189d) {
            contentValues.put("msgId", Long.valueOf(this.field_msgId));
        }
        if (this.f251190e) {
            contentValues.put("mergerId", this.field_mergerId);
        }
        if (this.f251191f) {
            contentValues.put("gameMsgId", this.field_gameMsgId);
        }
        if (this.f251192g) {
            contentValues.put("msgType", Integer.valueOf(this.field_msgType));
        }
        if (this.f251193h) {
            contentValues.put("createTime", Long.valueOf(this.field_createTime));
        }
        if (this.f251194i) {
            contentValues.put("expireTime", Long.valueOf(this.field_expireTime));
        }
        if (this.f251195m) {
            if (this.field_isRedDotExited) {
                contentValues.put("isRedDotExited", (Integer) 1);
            } else {
                contentValues.put("isRedDotExited", (Integer) 0);
            }
        }
        if (this.f251196n) {
            contentValues.put("appId", this.field_appId);
        }
        if (this.f251197o) {
            if (this.field_showInMsgList) {
                contentValues.put("showInMsgList", (Integer) 1);
            } else {
                contentValues.put("showInMsgList", (Integer) 0);
            }
        }
        if (this.f251198p) {
            if (this.field_isRead) {
                contentValues.put("isRead", (Integer) 1);
            } else {
                contentValues.put("isRead", (Integer) 0);
            }
        }
        if (this.field_label == null) {
            this.field_label = "";
        }
        if (this.f251199q) {
            contentValues.put("label", this.field_label);
        }
        if (this.f251200r) {
            contentValues.put("isHidden", Integer.valueOf(this.field_isHidden));
        }
        if (this.field_weight == null) {
            this.field_weight = "";
        }
        if (this.f251201s) {
            contentValues.put("weight", this.field_weight);
        }
        if (this.field_rawXML == null) {
            this.field_rawXML = "";
        }
        if (this.f251202t) {
            contentValues.put("rawXML", this.field_rawXML);
        }
        if (this.f251203u) {
            contentValues.put("receiveTime", Long.valueOf(this.field_receiveTime));
        }
        if (this.f251204v) {
            contentValues.put("showType", Integer.valueOf(this.field_showType));
        }
        if (this.field_interactiveMergeId == null) {
            this.field_interactiveMergeId = "";
        }
        if (this.f251205w) {
            contentValues.put("interactiveMergeId", this.field_interactiveMergeId);
        }
        if (this.f251206x) {
            contentValues.put("hasMergedCount", Integer.valueOf(this.field_hasMergedCount));
        }
        if (this.f251207y) {
            contentValues.put("redDotExpireTime", Long.valueOf(this.field_redDotExpireTime));
        }
        if (this.f251208z) {
            if (this.field_needReport) {
                contentValues.put("needReport", (Integer) 1);
            } else {
                contentValues.put("needReport", (Integer) 0);
            }
        }
        if (this.A) {
            contentValues.put("reportType", Integer.valueOf(this.field_reportType));
        }
        if (this.B) {
            if (this.field_reappearable) {
                contentValues.put("reappearable", (Integer) 1);
            } else {
                contentValues.put("reappearable", (Integer) 0);
            }
        }
        if (this.C) {
            if (this.field_entranceExposure) {
                contentValues.put("entranceExposure", (Integer) 1);
            } else {
                contentValues.put("entranceExposure", (Integer) 0);
            }
        }
        if (this.D) {
            contentValues.put("exposuredCount", Integer.valueOf(this.field_exposuredCount));
        }
        if (this.E) {
            contentValues.put("completeExposuredCount", Integer.valueOf(this.field_completeExposuredCount));
        }
        if (this.field_pushId == null) {
            this.field_pushId = "-1";
        }
        if (this.F) {
            contentValues.put("pushId", this.field_pushId);
        }
        if (this.G) {
            contentValues.put("clickScore", Float.valueOf(this.field_clickScore));
        }
        if (this.H) {
            contentValues.put("channel", Integer.valueOf(this.field_channel));
        }
        if (this.field_quickResponseContentId == null) {
            this.field_quickResponseContentId = "";
        }
        if (this.I) {
            contentValues.put("quickResponseContentId", this.field_quickResponseContentId);
        }
        if (this.f251188J) {
            if (this.field_isGreet) {
                contentValues.put("isGreet", (Integer) 1);
            } else {
                contentValues.put("isGreet", (Integer) 0);
            }
        }
        if (this.K) {
            contentValues.put("relationType", Integer.valueOf(this.field_relationType));
        }
        if (this.field_mergeSenderIcon == null) {
            this.field_mergeSenderIcon = "";
        }
        if (this.L) {
            contentValues.put("mergeSenderIcon", this.field_mergeSenderIcon);
        }
        if (this.field_contentId == null) {
            this.field_contentId = "";
        }
        if (this.M) {
            contentValues.put("contentId", this.field_contentId);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseGameRawMessage", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS GameRawMessage ( ");
        ht4.e0 e0Var = J1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : P) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameRawMessage", "createTableSql %s", str2);
            i0Var.i("GameRawMessage", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "GameRawMessage", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameRawMessage", "updateTableSql %s", str3);
            i0Var.i("GameRawMessage", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseGameRawMessage", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return J1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.field_msgId);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return N;
    }

    @Override // ht4.f0
    public String getTableName() {
        return N.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("msgId")) {
            this.field_msgId = contentValues.getAsLong("msgId").longValue();
            if (z16) {
                this.f251189d = true;
            }
        }
        if (contentValues.containsKey("mergerId")) {
            this.field_mergerId = contentValues.getAsString("mergerId");
            if (z16) {
                this.f251190e = true;
            }
        }
        if (contentValues.containsKey("gameMsgId")) {
            this.field_gameMsgId = contentValues.getAsString("gameMsgId");
            if (z16) {
                this.f251191f = true;
            }
        }
        if (contentValues.containsKey("msgType")) {
            this.field_msgType = contentValues.getAsInteger("msgType").intValue();
            if (z16) {
                this.f251192g = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsLong("createTime").longValue();
            if (z16) {
                this.f251193h = true;
            }
        }
        if (contentValues.containsKey("expireTime")) {
            this.field_expireTime = contentValues.getAsLong("expireTime").longValue();
            if (z16) {
                this.f251194i = true;
            }
        }
        if (contentValues.containsKey("isRedDotExited")) {
            this.field_isRedDotExited = contentValues.getAsInteger("isRedDotExited").intValue() != 0;
            if (z16) {
                this.f251195m = true;
            }
        }
        if (contentValues.containsKey("appId")) {
            this.field_appId = contentValues.getAsString("appId");
            if (z16) {
                this.f251196n = true;
            }
        }
        if (contentValues.containsKey("showInMsgList")) {
            this.field_showInMsgList = contentValues.getAsInteger("showInMsgList").intValue() != 0;
            if (z16) {
                this.f251197o = true;
            }
        }
        if (contentValues.containsKey("isRead")) {
            this.field_isRead = contentValues.getAsInteger("isRead").intValue() != 0;
            if (z16) {
                this.f251198p = true;
            }
        }
        if (contentValues.containsKey("label")) {
            this.field_label = contentValues.getAsString("label");
            if (z16) {
                this.f251199q = true;
            }
        }
        if (contentValues.containsKey("isHidden")) {
            this.field_isHidden = contentValues.getAsInteger("isHidden").intValue();
            if (z16) {
                this.f251200r = true;
            }
        }
        if (contentValues.containsKey("weight")) {
            this.field_weight = contentValues.getAsString("weight");
            if (z16) {
                this.f251201s = true;
            }
        }
        if (contentValues.containsKey("rawXML")) {
            this.field_rawXML = contentValues.getAsString("rawXML");
            if (z16) {
                this.f251202t = true;
            }
        }
        if (contentValues.containsKey("receiveTime")) {
            this.field_receiveTime = contentValues.getAsLong("receiveTime").longValue();
            if (z16) {
                this.f251203u = true;
            }
        }
        if (contentValues.containsKey("showType")) {
            this.field_showType = contentValues.getAsInteger("showType").intValue();
            if (z16) {
                this.f251204v = true;
            }
        }
        if (contentValues.containsKey("interactiveMergeId")) {
            this.field_interactiveMergeId = contentValues.getAsString("interactiveMergeId");
            if (z16) {
                this.f251205w = true;
            }
        }
        if (contentValues.containsKey("hasMergedCount")) {
            this.field_hasMergedCount = contentValues.getAsInteger("hasMergedCount").intValue();
            if (z16) {
                this.f251206x = true;
            }
        }
        if (contentValues.containsKey("redDotExpireTime")) {
            this.field_redDotExpireTime = contentValues.getAsLong("redDotExpireTime").longValue();
            if (z16) {
                this.f251207y = true;
            }
        }
        if (contentValues.containsKey("needReport")) {
            this.field_needReport = contentValues.getAsInteger("needReport").intValue() != 0;
            if (z16) {
                this.f251208z = true;
            }
        }
        if (contentValues.containsKey("reportType")) {
            this.field_reportType = contentValues.getAsInteger("reportType").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("reappearable")) {
            this.field_reappearable = contentValues.getAsInteger("reappearable").intValue() != 0;
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("entranceExposure")) {
            this.field_entranceExposure = contentValues.getAsInteger("entranceExposure").intValue() != 0;
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("exposuredCount")) {
            this.field_exposuredCount = contentValues.getAsInteger("exposuredCount").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("completeExposuredCount")) {
            this.field_completeExposuredCount = contentValues.getAsInteger("completeExposuredCount").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("pushId")) {
            this.field_pushId = contentValues.getAsString("pushId");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("clickScore")) {
            this.field_clickScore = contentValues.getAsFloat("clickScore").floatValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("channel")) {
            this.field_channel = contentValues.getAsInteger("channel").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("quickResponseContentId")) {
            this.field_quickResponseContentId = contentValues.getAsString("quickResponseContentId");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("isGreet")) {
            this.field_isGreet = contentValues.getAsInteger("isGreet").intValue() != 0;
            if (z16) {
                this.f251188J = true;
            }
        }
        if (contentValues.containsKey("relationType")) {
            this.field_relationType = contentValues.getAsInteger("relationType").intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("mergeSenderIcon")) {
            this.field_mergeSenderIcon = contentValues.getAsString("mergeSenderIcon");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("contentId")) {
            this.field_contentId = contentValues.getAsString("contentId");
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
