package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.du0;
import wq4.l14;
import wq4.r14;
import wq4.tf2;

/* loaded from: classes9.dex */
public class r3 extends ht4.f0 {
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
    public static final ht4.e0 K1;
    public static final kt4.e L1;
    public static final lt4.i0 N;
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
    public static final int f252204l1;

    /* renamed from: p0 */
    public static final int f252205p0;

    /* renamed from: p1 */
    public static final int f252206p1;

    /* renamed from: q1 */
    public static final int f252207q1;

    /* renamed from: r1 */
    public static final int f252208r1;

    /* renamed from: s1 */
    public static final int f252209s1;

    /* renamed from: t1 */
    public static final int f252210t1;

    /* renamed from: u1 */
    public static final int f252211u1;

    /* renamed from: v1 */
    public static final int f252212v1;

    /* renamed from: w1 */
    public static final int f252213w1;

    /* renamed from: x0 */
    public static final int f252214x0;

    /* renamed from: x1 */
    public static final int f252215x1;

    /* renamed from: y0 */
    public static final int f252216y0;

    /* renamed from: y1 */
    public static final int f252217y1;

    /* renamed from: z1 */
    public static final int f252218z1;
    public FinderAuthInfo field_authInfo;
    public String field_avatarUrl;
    public String field_city;
    public int field_contact_user_flag;
    public String field_country;
    public String field_coverUrl;
    public int field_extFlag;
    public int field_fansAddCount;
    public String field_finder_version_username_history;
    public String field_liveCoverImgUrl;
    public du0 field_liveInfo;
    public String field_memberMessageCommentBuf;
    public String field_memberMessageJoinBuf;
    public String field_memberMessageLikeBuf;
    public String field_messageCommentBuf;
    public String field_messageFollowBuf;
    public String field_messageLikeBuf;
    public l14 field_myFinderTabShowWordingExt;
    public String field_nickname;
    public int field_originalEntranceFlag;
    public int field_originalFlag;
    public tf2 field_originalInfo;
    public r14 field_prepareFinder;
    public String field_province;
    public long field_seq;
    public int field_sex;
    public String field_signature;
    public int field_spamStatus;
    public int field_svrIndex;
    public int field_systemMsgCount;
    public long field_userVersion;
    public String field_username;
    public int field_username_history_version;

    /* renamed from: d */
    public boolean f252220d = true;

    /* renamed from: e */
    public boolean f252221e = true;

    /* renamed from: f */
    public boolean f252222f = true;

    /* renamed from: g */
    public boolean f252223g = true;

    /* renamed from: h */
    public boolean f252224h = true;

    /* renamed from: i */
    public boolean f252225i = true;

    /* renamed from: m */
    public boolean f252226m = true;

    /* renamed from: n */
    public boolean f252227n = true;

    /* renamed from: o */
    public boolean f252228o = true;

    /* renamed from: p */
    public boolean f252229p = true;

    /* renamed from: q */
    public boolean f252230q = true;

    /* renamed from: r */
    public boolean f252231r = true;

    /* renamed from: s */
    public boolean f252232s = true;

    /* renamed from: t */
    public boolean f252233t = true;

    /* renamed from: u */
    public boolean f252234u = true;

    /* renamed from: v */
    public boolean f252235v = true;

    /* renamed from: w */
    public boolean f252236w = true;

    /* renamed from: x */
    public boolean f252237x = true;

    /* renamed from: y */
    public boolean f252238y = true;

    /* renamed from: z */
    public boolean f252239z = true;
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
    public boolean f252219J = true;
    public boolean K = true;
    public boolean L = true;
    public boolean M = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderAccount");
        N = i0Var;
        String tableName = i0Var.f300486a;
        kotlin.jvm.internal.o.g(tableName, "tableName");
        P = new lt4.a(d4.COL_USERNAME, "string", tableName, "");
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
        Q = new String[]{"CREATE INDEX IF NOT EXISTS FinderAccount_username_index ON FinderAccount(username)"};
        R = -265713450;
        S = 70690926;
        T = 1073584312;
        U = -428646058;
        V = -351778248;
        W = -832520009;
        X = 113766;
        Y = 957831062;
        Z = -987485392;
        f252205p0 = 3053931;
        f252214x0 = 49741453;
        f252216y0 = 113759;
        f252204l1 = -1306589907;
        f252206p1 = -966745906;
        f252207q1 = -2128090623;
        f252208r1 = 293230747;
        f252209s1 = 1431937654;
        f252210t1 = 1156112555;
        f252211u1 = -1284815164;
        f252212v1 = 1031171413;
        f252213w1 = 232081147;
        f252215x1 = -225470277;
        f252217y1 = 1417360314;
        f252218z1 = 2137657887;
        A1 = 2137566429;
        B1 = -110338125;
        C1 = 826429453;
        D1 = 1458141533;
        E1 = -754505821;
        F1 = 1531195023;
        G1 = 1488864129;
        H1 = -73616356;
        I1 = 1687302505;
        J1 = 108705909;
        K1 = initAutoDBInfo(r3.class);
        L1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[33];
        String[] strArr = new String[34];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT default '' ");
        e0Var.f264827c[2] = "signature";
        e0Var.f264828d.put("signature", "TEXT default '' ");
        e0Var.f264827c[3] = "avatarUrl";
        e0Var.f264828d.put("avatarUrl", "TEXT default '' ");
        e0Var.f264827c[4] = "coverUrl";
        e0Var.f264828d.put("coverUrl", "TEXT default '' ");
        e0Var.f264827c[5] = "liveCoverImgUrl";
        e0Var.f264828d.put("liveCoverImgUrl", "TEXT default '' ");
        e0Var.f264827c[6] = "sex";
        e0Var.f264828d.put("sex", "INTEGER default '0' ");
        e0Var.f264827c[7] = "country";
        e0Var.f264828d.put("country", "TEXT default '' ");
        e0Var.f264827c[8] = "province";
        e0Var.f264828d.put("province", "TEXT default '' ");
        e0Var.f264827c[9] = "city";
        e0Var.f264828d.put("city", "TEXT default '' ");
        e0Var.f264827c[10] = "userVersion";
        e0Var.f264828d.put("userVersion", "LONG");
        e0Var.f264827c[11] = TPReportKeys.Common.COMMON_SEQ;
        e0Var.f264828d.put(TPReportKeys.Common.COMMON_SEQ, "LONG");
        e0Var.f264827c[12] = "extFlag";
        e0Var.f264828d.put("extFlag", "INTEGER default '0' ");
        e0Var.f264827c[13] = "fansAddCount";
        e0Var.f264828d.put("fansAddCount", "INTEGER default '0' ");
        e0Var.f264827c[14] = "contact_user_flag";
        e0Var.f264828d.put("contact_user_flag", "INTEGER default '0' ");
        e0Var.f264827c[15] = "spamStatus";
        e0Var.f264828d.put("spamStatus", "INTEGER default '0' ");
        e0Var.f264827c[16] = "authInfo";
        e0Var.f264828d.put("authInfo", "BLOB");
        e0Var.f264827c[17] = "finder_version_username_history";
        e0Var.f264828d.put("finder_version_username_history", "TEXT default '' ");
        e0Var.f264827c[18] = "username_history_version";
        e0Var.f264828d.put("username_history_version", "INTEGER");
        e0Var.f264827c[19] = "messageLikeBuf";
        e0Var.f264828d.put("messageLikeBuf", "TEXT default '' ");
        e0Var.f264827c[20] = "messageCommentBuf";
        e0Var.f264828d.put("messageCommentBuf", "TEXT default '' ");
        e0Var.f264827c[21] = "messageFollowBuf";
        e0Var.f264828d.put("messageFollowBuf", "TEXT default '' ");
        e0Var.f264827c[22] = "liveInfo";
        e0Var.f264828d.put("liveInfo", "BLOB");
        e0Var.f264827c[23] = "originalInfo";
        e0Var.f264828d.put("originalInfo", "BLOB");
        e0Var.f264827c[24] = "originalFlag";
        e0Var.f264828d.put("originalFlag", "INTEGER default '0' ");
        e0Var.f264827c[25] = "originalEntranceFlag";
        e0Var.f264828d.put("originalEntranceFlag", "INTEGER default '0' ");
        e0Var.f264827c[26] = "prepareFinder";
        e0Var.f264828d.put("prepareFinder", "BLOB");
        e0Var.f264827c[27] = "systemMsgCount";
        e0Var.f264828d.put("systemMsgCount", "INTEGER default '0' ");
        e0Var.f264827c[28] = "svrIndex";
        e0Var.f264828d.put("svrIndex", "INTEGER default '0' ");
        e0Var.f264827c[29] = "memberMessageLikeBuf";
        e0Var.f264828d.put("memberMessageLikeBuf", "TEXT default '' ");
        e0Var.f264827c[30] = "memberMessageCommentBuf";
        e0Var.f264828d.put("memberMessageCommentBuf", "TEXT default '' ");
        e0Var.f264827c[31] = "memberMessageJoinBuf";
        e0Var.f264828d.put("memberMessageJoinBuf", "TEXT default '' ");
        e0Var.f264827c[32] = "myFinderTabShowWordingExt";
        e0Var.f264828d.put("myFinderTabShowWordingExt", "BLOB");
        e0Var.f264827c[33] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  nickname TEXT default '' ,  signature TEXT default '' ,  avatarUrl TEXT default '' ,  coverUrl TEXT default '' ,  liveCoverImgUrl TEXT default '' ,  sex INTEGER default '0' ,  country TEXT default '' ,  province TEXT default '' ,  city TEXT default '' ,  userVersion LONG,  seq LONG,  extFlag INTEGER default '0' ,  fansAddCount INTEGER default '0' ,  contact_user_flag INTEGER default '0' ,  spamStatus INTEGER default '0' ,  authInfo BLOB,  finder_version_username_history TEXT default '' ,  username_history_version INTEGER,  messageLikeBuf TEXT default '' ,  messageCommentBuf TEXT default '' ,  messageFollowBuf TEXT default '' ,  liveInfo BLOB,  originalInfo BLOB,  originalFlag INTEGER default '0' ,  originalEntranceFlag INTEGER default '0' ,  prepareFinder BLOB,  systemMsgCount INTEGER default '0' ,  svrIndex INTEGER default '0' ,  memberMessageLikeBuf TEXT default '' ,  memberMessageCommentBuf TEXT default '' ,  memberMessageJoinBuf TEXT default '' ,  myFinderTabShowWordingExt BLOB";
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
            if (R == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f252220d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_avatarUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_coverUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_liveCoverImgUrl = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_sex = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_country = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_province = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252205p0 == iHashCode) {
                try {
                    this.field_city = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252214x0 == iHashCode) {
                try {
                    this.field_userVersion = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252216y0 == iHashCode) {
                try {
                    this.field_seq = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252204l1 == iHashCode) {
                try {
                    this.field_extFlag = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252206p1 == iHashCode) {
                try {
                    this.field_fansAddCount = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252207q1 == iHashCode) {
                try {
                    this.field_contact_user_flag = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252208r1 == iHashCode) {
                try {
                    this.field_spamStatus = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252209s1 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_authInfo = (FinderAuthInfo) new FinderAuthInfo().parseFrom(blob);
                    }
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252210t1 == iHashCode) {
                try {
                    this.field_finder_version_username_history = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252211u1 == iHashCode) {
                try {
                    this.field_username_history_version = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252212v1 == iHashCode) {
                try {
                    this.field_messageLikeBuf = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252213w1 == iHashCode) {
                try {
                    this.field_messageCommentBuf = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252215x1 == iHashCode) {
                try {
                    this.field_messageFollowBuf = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252217y1 == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_liveInfo = (du0) new du0().parseFrom(blob2);
                    }
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252218z1 == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_originalInfo = (tf2) new tf2().parseFrom(blob3);
                    }
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_originalFlag = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_originalEntranceFlag = cursor.getInt(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    byte[] blob4 = cursor.getBlob(i16);
                    if (blob4 != null && blob4.length > 0) {
                        this.field_prepareFinder = (r14) new r14().parseFrom(blob4);
                    }
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_systemMsgCount = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_svrIndex = cursor.getInt(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_memberMessageLikeBuf = cursor.getString(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_memberMessageCommentBuf = cursor.getString(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_memberMessageJoinBuf = cursor.getString(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    byte[] blob5 = cursor.getBlob(i16);
                    if (blob5 != null && blob5.length > 0) {
                        this.field_myFinderTabShowWordingExt = (l14) new l14().parseFrom(blob5);
                    }
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderAccount", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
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
        if (this.f252220d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.field_nickname == null) {
            this.field_nickname = "";
        }
        if (this.f252221e) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.field_signature == null) {
            this.field_signature = "";
        }
        if (this.f252222f) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.field_avatarUrl == null) {
            this.field_avatarUrl = "";
        }
        if (this.f252223g) {
            contentValues.put("avatarUrl", this.field_avatarUrl);
        }
        if (this.field_coverUrl == null) {
            this.field_coverUrl = "";
        }
        if (this.f252224h) {
            contentValues.put("coverUrl", this.field_coverUrl);
        }
        if (this.field_liveCoverImgUrl == null) {
            this.field_liveCoverImgUrl = "";
        }
        if (this.f252225i) {
            contentValues.put("liveCoverImgUrl", this.field_liveCoverImgUrl);
        }
        if (this.f252226m) {
            contentValues.put("sex", Integer.valueOf(this.field_sex));
        }
        if (this.field_country == null) {
            this.field_country = "";
        }
        if (this.f252227n) {
            contentValues.put("country", this.field_country);
        }
        if (this.field_province == null) {
            this.field_province = "";
        }
        if (this.f252228o) {
            contentValues.put("province", this.field_province);
        }
        if (this.field_city == null) {
            this.field_city = "";
        }
        if (this.f252229p) {
            contentValues.put("city", this.field_city);
        }
        if (this.f252230q) {
            contentValues.put("userVersion", Long.valueOf(this.field_userVersion));
        }
        if (this.f252231r) {
            contentValues.put(TPReportKeys.Common.COMMON_SEQ, Long.valueOf(this.field_seq));
        }
        if (this.f252232s) {
            contentValues.put("extFlag", Integer.valueOf(this.field_extFlag));
        }
        if (this.f252233t) {
            contentValues.put("fansAddCount", Integer.valueOf(this.field_fansAddCount));
        }
        if (this.f252234u) {
            contentValues.put("contact_user_flag", Integer.valueOf(this.field_contact_user_flag));
        }
        if (this.f252235v) {
            contentValues.put("spamStatus", Integer.valueOf(this.field_spamStatus));
        }
        if (this.f252236w) {
            FinderAuthInfo finderAuthInfo = this.field_authInfo;
            if (finderAuthInfo != null) {
                try {
                    contentValues.put("authInfo", finderAuthInfo.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e16.getMessage(), null);
                }
            } else {
                contentValues.put("authInfo", (byte[]) null);
            }
        }
        if (this.field_finder_version_username_history == null) {
            this.field_finder_version_username_history = "";
        }
        if (this.f252237x) {
            contentValues.put("finder_version_username_history", this.field_finder_version_username_history);
        }
        if (this.f252238y) {
            contentValues.put("username_history_version", Integer.valueOf(this.field_username_history_version));
        }
        if (this.field_messageLikeBuf == null) {
            this.field_messageLikeBuf = "";
        }
        if (this.f252239z) {
            contentValues.put("messageLikeBuf", this.field_messageLikeBuf);
        }
        if (this.field_messageCommentBuf == null) {
            this.field_messageCommentBuf = "";
        }
        if (this.A) {
            contentValues.put("messageCommentBuf", this.field_messageCommentBuf);
        }
        if (this.field_messageFollowBuf == null) {
            this.field_messageFollowBuf = "";
        }
        if (this.B) {
            contentValues.put("messageFollowBuf", this.field_messageFollowBuf);
        }
        if (this.C) {
            du0 du0Var = this.field_liveInfo;
            if (du0Var != null) {
                try {
                    contentValues.put("liveInfo", du0Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e17.getMessage(), null);
                }
            } else {
                contentValues.put("liveInfo", (byte[]) null);
            }
        }
        if (this.D) {
            tf2 tf2Var = this.field_originalInfo;
            if (tf2Var != null) {
                try {
                    contentValues.put("originalInfo", tf2Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e18.getMessage(), null);
                }
            } else {
                contentValues.put("originalInfo", (byte[]) null);
            }
        }
        if (this.E) {
            contentValues.put("originalFlag", Integer.valueOf(this.field_originalFlag));
        }
        if (this.F) {
            contentValues.put("originalEntranceFlag", Integer.valueOf(this.field_originalEntranceFlag));
        }
        if (this.G) {
            r14 r14Var = this.field_prepareFinder;
            if (r14Var != null) {
                try {
                    contentValues.put("prepareFinder", r14Var.toByteArray());
                } catch (IOException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e19.getMessage(), null);
                }
            } else {
                contentValues.put("prepareFinder", (byte[]) null);
            }
        }
        if (this.H) {
            contentValues.put("systemMsgCount", Integer.valueOf(this.field_systemMsgCount));
        }
        if (this.I) {
            contentValues.put("svrIndex", Integer.valueOf(this.field_svrIndex));
        }
        if (this.field_memberMessageLikeBuf == null) {
            this.field_memberMessageLikeBuf = "";
        }
        if (this.f252219J) {
            contentValues.put("memberMessageLikeBuf", this.field_memberMessageLikeBuf);
        }
        if (this.field_memberMessageCommentBuf == null) {
            this.field_memberMessageCommentBuf = "";
        }
        if (this.K) {
            contentValues.put("memberMessageCommentBuf", this.field_memberMessageCommentBuf);
        }
        if (this.field_memberMessageJoinBuf == null) {
            this.field_memberMessageJoinBuf = "";
        }
        if (this.L) {
            contentValues.put("memberMessageJoinBuf", this.field_memberMessageJoinBuf);
        }
        if (this.M) {
            l14 l14Var = this.field_myFinderTabShowWordingExt;
            if (l14Var != null) {
                try {
                    contentValues.put("myFinderTabShowWordingExt", l14Var.toByteArray());
                } catch (IOException e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e26.getMessage(), null);
                }
            } else {
                contentValues.put("myFinderTabShowWordingExt", (byte[]) null);
            }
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderAccount ( ");
        ht4.e0 e0Var = K1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : Q) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderAccount", "createTableSql %s", str2);
            i0Var.i("FinderAccount", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderAccount", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderAccount", "updateTableSql %s", str3);
            i0Var.i("FinderAccount", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderAccount", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return K1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return L1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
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
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252220d = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f252221e = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f252222f = true;
            }
        }
        if (contentValues.containsKey("avatarUrl")) {
            this.field_avatarUrl = contentValues.getAsString("avatarUrl");
            if (z16) {
                this.f252223g = true;
            }
        }
        if (contentValues.containsKey("coverUrl")) {
            this.field_coverUrl = contentValues.getAsString("coverUrl");
            if (z16) {
                this.f252224h = true;
            }
        }
        if (contentValues.containsKey("liveCoverImgUrl")) {
            this.field_liveCoverImgUrl = contentValues.getAsString("liveCoverImgUrl");
            if (z16) {
                this.f252225i = true;
            }
        }
        if (contentValues.containsKey("sex")) {
            this.field_sex = contentValues.getAsInteger("sex").intValue();
            if (z16) {
                this.f252226m = true;
            }
        }
        if (contentValues.containsKey("country")) {
            this.field_country = contentValues.getAsString("country");
            if (z16) {
                this.f252227n = true;
            }
        }
        if (contentValues.containsKey("province")) {
            this.field_province = contentValues.getAsString("province");
            if (z16) {
                this.f252228o = true;
            }
        }
        if (contentValues.containsKey("city")) {
            this.field_city = contentValues.getAsString("city");
            if (z16) {
                this.f252229p = true;
            }
        }
        if (contentValues.containsKey("userVersion")) {
            this.field_userVersion = contentValues.getAsLong("userVersion").longValue();
            if (z16) {
                this.f252230q = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.Common.COMMON_SEQ)) {
            this.field_seq = contentValues.getAsLong(TPReportKeys.Common.COMMON_SEQ).longValue();
            if (z16) {
                this.f252231r = true;
            }
        }
        if (contentValues.containsKey("extFlag")) {
            this.field_extFlag = contentValues.getAsInteger("extFlag").intValue();
            if (z16) {
                this.f252232s = true;
            }
        }
        if (contentValues.containsKey("fansAddCount")) {
            this.field_fansAddCount = contentValues.getAsInteger("fansAddCount").intValue();
            if (z16) {
                this.f252233t = true;
            }
        }
        if (contentValues.containsKey("contact_user_flag")) {
            this.field_contact_user_flag = contentValues.getAsInteger("contact_user_flag").intValue();
            if (z16) {
                this.f252234u = true;
            }
        }
        if (contentValues.containsKey("spamStatus")) {
            this.field_spamStatus = contentValues.getAsInteger("spamStatus").intValue();
            if (z16) {
                this.f252235v = true;
            }
        }
        if (contentValues.containsKey("authInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("authInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_authInfo = (FinderAuthInfo) new FinderAuthInfo().parseFrom(asByteArray);
                    if (z16) {
                        this.f252236w = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("finder_version_username_history")) {
            this.field_finder_version_username_history = contentValues.getAsString("finder_version_username_history");
            if (z16) {
                this.f252237x = true;
            }
        }
        if (contentValues.containsKey("username_history_version")) {
            this.field_username_history_version = contentValues.getAsInteger("username_history_version").intValue();
            if (z16) {
                this.f252238y = true;
            }
        }
        if (contentValues.containsKey("messageLikeBuf")) {
            this.field_messageLikeBuf = contentValues.getAsString("messageLikeBuf");
            if (z16) {
                this.f252239z = true;
            }
        }
        if (contentValues.containsKey("messageCommentBuf")) {
            this.field_messageCommentBuf = contentValues.getAsString("messageCommentBuf");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("messageFollowBuf")) {
            this.field_messageFollowBuf = contentValues.getAsString("messageFollowBuf");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("liveInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("liveInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_liveInfo = (du0) new du0().parseFrom(asByteArray2);
                    if (z16) {
                        this.C = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("originalInfo")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("originalInfo");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_originalInfo = (tf2) new tf2().parseFrom(asByteArray3);
                    if (z16) {
                        this.D = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("originalFlag")) {
            this.field_originalFlag = contentValues.getAsInteger("originalFlag").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("originalEntranceFlag")) {
            this.field_originalEntranceFlag = contentValues.getAsInteger("originalEntranceFlag").intValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("prepareFinder")) {
            try {
                byte[] asByteArray4 = contentValues.getAsByteArray("prepareFinder");
                if (asByteArray4 != null && asByteArray4.length > 0) {
                    this.field_prepareFinder = (r14) new r14().parseFrom(asByteArray4);
                    if (z16) {
                        this.G = true;
                    }
                }
            } catch (IOException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e19.getMessage(), null);
            }
        }
        if (contentValues.containsKey("systemMsgCount")) {
            this.field_systemMsgCount = contentValues.getAsInteger("systemMsgCount").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("svrIndex")) {
            this.field_svrIndex = contentValues.getAsInteger("svrIndex").intValue();
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("memberMessageLikeBuf")) {
            this.field_memberMessageLikeBuf = contentValues.getAsString("memberMessageLikeBuf");
            if (z16) {
                this.f252219J = true;
            }
        }
        if (contentValues.containsKey("memberMessageCommentBuf")) {
            this.field_memberMessageCommentBuf = contentValues.getAsString("memberMessageCommentBuf");
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("memberMessageJoinBuf")) {
            this.field_memberMessageJoinBuf = contentValues.getAsString("memberMessageJoinBuf");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("myFinderTabShowWordingExt")) {
            try {
                byte[] asByteArray5 = contentValues.getAsByteArray("myFinderTabShowWordingExt");
                if (asByteArray5 != null && asByteArray5.length > 0) {
                    this.field_myFinderTabShowWordingExt = (l14) new l14().parseFrom(asByteArray5);
                    if (z16) {
                        this.M = true;
                    }
                }
            } catch (IOException e26) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderAccount", e26.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
