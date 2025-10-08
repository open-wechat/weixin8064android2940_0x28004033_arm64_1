package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.au0;
import wq4.fu0;
import wq4.g71;
import wq4.iz3;
import wq4.jr0;
import wq4.o51;
import wq4.tf2;
import wq4.uf1;
import wq4.uq5;
import wq4.wt0;

/* loaded from: classes9.dex */
public class u3 extends ht4.f0 {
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
    public static final int T1;
    public static final int U1;
    public static final int V1;
    public static final int W1;
    public static final int X1;
    public static final int Y1;
    public static final int Z1;

    /* renamed from: a2 */
    public static final int f252795a2;

    /* renamed from: b2 */
    public static final int f252796b2;

    /* renamed from: c2 */
    public static final int f252797c2;

    /* renamed from: d2 */
    public static final int f252798d2;

    /* renamed from: e2 */
    public static final int f252799e2;

    /* renamed from: f2 */
    public static final int f252800f2;

    /* renamed from: g2 */
    public static final int f252801g2;

    /* renamed from: h2 */
    public static final int f252802h2;

    /* renamed from: i2 */
    public static final int f252803i2;

    /* renamed from: j2 */
    public static final int f252804j2;

    /* renamed from: k2 */
    public static final int f252805k2;

    /* renamed from: l2 */
    public static final int f252806l2;

    /* renamed from: m2 */
    public static final int f252807m2;

    /* renamed from: n2 */
    public static final int f252808n2;

    /* renamed from: o2 */
    public static final int f252809o2;

    /* renamed from: p2 */
    public static final int f252810p2;

    /* renamed from: q2 */
    public static final int f252811q2;

    /* renamed from: r2 */
    public static final int f252812r2;

    /* renamed from: s1 */
    public static final lt4.i0 f252813s1;

    /* renamed from: s2 */
    public static final int f252814s2;

    /* renamed from: t1 */
    public static final String[] f252815t1;

    /* renamed from: t2 */
    public static final int f252816t2;

    /* renamed from: u1 */
    public static final int f252817u1;

    /* renamed from: u2 */
    public static final int f252818u2;

    /* renamed from: v1 */
    public static final int f252819v1;

    /* renamed from: v2 */
    public static final ht4.e0 f252820v2;

    /* renamed from: w1 */
    public static final int f252821w1;

    /* renamed from: w2 */
    public static final kt4.e f252822w2;

    /* renamed from: x1 */
    public static final int f252823x1;

    /* renamed from: y1 */
    public static final int f252824y1;

    /* renamed from: z1 */
    public static final int f252825z1;
    public long field_additionalFlag;
    public wq4.a6 field_agencyCollaborateInfo;
    public FinderAuthInfo field_authInfo;
    public String field_avatarUrl;
    public uf1 field_badgeInfoList;
    public jr0 field_bindInfoList;
    public wt0 field_clubInfo;
    public int field_coverEntranceFlag;
    public String field_coverImg;
    public String field_coverUrl;
    public int field_extFlag;
    public au0 field_extInfo;
    public int field_feedCount;
    public String field_firstPageMD5;
    public int field_followTime;
    public int field_follow_Flag;
    public int field_friendFollowCount;
    public o51 field_guestInfo;
    public long field_interactionCount;
    public boolean field_is_my_member;
    public g71 field_jumpInfoList;
    public String field_liveAlias;
    public long field_liveAnchorStatusFlag;
    public String field_liveCoverImg;
    public long field_liveMicSetting;
    public long field_liveMicSettingSwitch;
    public iz3 field_liveRoomImg;
    public int field_liveStatus;
    public long field_liveSwitchFlag;
    public long field_messageStatus;
    public String field_nickname;
    public int field_originalEntranceFlag;
    public int field_originalFlag;
    public tf2 field_originalInfo;
    public long field_personalMsgUpdateTime;
    public fu0 field_privacyInfo;
    public String field_pyInitial;
    public String field_rawAvatarUrl;
    public String field_rawNickname;
    public int field_retryCount;
    public long field_rewardTotalAmountInWecoin;
    public uq5 field_settlementInfo;
    public String field_signature;
    public int field_source;
    public int field_spamStatus;
    public long field_updateTime;
    public int field_user_flag;
    public int field_user_mode;
    public String field_username;
    public String field_v5username;
    public long field_version;
    public String field_vestNickname;

    /* renamed from: d */
    public boolean f252827d = true;

    /* renamed from: e */
    public boolean f252828e = true;

    /* renamed from: f */
    public boolean f252829f = true;

    /* renamed from: g */
    public boolean f252830g = true;

    /* renamed from: h */
    public boolean f252831h = true;

    /* renamed from: i */
    public boolean f252832i = true;

    /* renamed from: m */
    public boolean f252834m = true;

    /* renamed from: n */
    public boolean f252835n = true;

    /* renamed from: o */
    public boolean f252836o = true;

    /* renamed from: p */
    public boolean f252837p = true;

    /* renamed from: q */
    public boolean f252840q = true;

    /* renamed from: r */
    public boolean f252842r = true;

    /* renamed from: s */
    public boolean f252844s = true;

    /* renamed from: t */
    public boolean f252845t = true;

    /* renamed from: u */
    public boolean f252846u = true;

    /* renamed from: v */
    public boolean f252847v = true;

    /* renamed from: w */
    public boolean f252848w = true;

    /* renamed from: x */
    public boolean f252849x = true;

    /* renamed from: y */
    public boolean f252851y = true;

    /* renamed from: z */
    public boolean f252853z = true;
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
    public boolean f252826J = true;
    public boolean K = true;
    public boolean L = true;
    public boolean M = true;
    public boolean N = true;
    public boolean P = true;
    public boolean Q = true;
    public boolean R = true;
    public boolean S = true;
    public boolean T = true;
    public boolean U = true;
    public boolean V = true;
    public boolean W = true;
    public boolean X = true;
    public boolean Y = true;
    public boolean Z = true;

    /* renamed from: p0 */
    public boolean f252838p0 = true;

    /* renamed from: x0 */
    public boolean f252850x0 = true;

    /* renamed from: y0 */
    public boolean f252852y0 = true;

    /* renamed from: l1 */
    public boolean f252833l1 = true;

    /* renamed from: p1 */
    public boolean f252839p1 = true;

    /* renamed from: q1 */
    public boolean f252841q1 = true;

    /* renamed from: r1 */
    public boolean f252843r1 = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderContact");
        f252813s1 = i0Var;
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
        f252815t1 = new String[]{"CREATE INDEX IF NOT EXISTS FinderContact_username_index ON FinderContact(username)", "CREATE INDEX IF NOT EXISTS FinderContact_follow_flag_index ON FinderContact(follow_Flag)", "CREATE INDEX IF NOT EXISTS FinderContact_user_flag_index ON FinderContact(user_flag)"};
        f252817u1 = -265713450;
        f252819v1 = 70690926;
        f252821w1 = -428646058;
        f252823x1 = 351608024;
        f252824y1 = -882710593;
        f252825z1 = 1073584312;
        A1 = 1595250522;
        B1 = -826755845;
        C1 = -2027044322;
        D1 = -351789940;
        E1 = 293230747;
        F1 = 1431937654;
        G1 = -1306498449;
        H1 = 2137566429;
        I1 = 2137657887;
        J1 = -1306589907;
        K1 = -295931082;
        L1 = -1163811001;
        M1 = -110338125;
        N1 = 1484490136;
        O1 = 870321150;
        P1 = -886171617;
        Q1 = -858047904;
        R1 = -914110772;
        S1 = 981051588;
        T1 = -525049583;
        U1 = -2069988553;
        V1 = 1009690709;
        W1 = 1043196382;
        X1 = -1669771759;
        Y1 = -896505829;
        Z1 = -1220540395;
        f252795a2 = 1683851177;
        f252796b2 = 952905519;
        f252797c2 = -295787145;
        f252798d2 = 100947691;
        f252799e2 = -192250423;
        f252800f2 = -888513882;
        f252801g2 = 339324311;
        f252802h2 = -351778248;
        f252803i2 = 1219723417;
        f252804j2 = 339112800;
        f252805k2 = -779346762;
        f252806l2 = -1010010610;
        f252807m2 = 733727930;
        f252808n2 = 1564577309;
        f252809o2 = -1557570855;
        f252810p2 = -974389197;
        f252811q2 = 192180828;
        f252812r2 = 1248080516;
        f252814s2 = 1302207416;
        f252816t2 = 1503066198;
        f252818u2 = 108705909;
        f252820v2 = initAutoDBInfo(u3.class);
        f252822w2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[52];
        String[] strArr = new String[53];
        e0Var.f264827c = strArr;
        strArr[0] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT default ''  PRIMARY KEY ");
        e0Var.f264826b = d4.COL_USERNAME;
        e0Var.f264827c[1] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT default '' ");
        e0Var.f264827c[2] = "avatarUrl";
        e0Var.f264828d.put("avatarUrl", "TEXT default '' ");
        e0Var.f264827c[3] = ProviderConstants.API_COLNAME_FEATURE_VERSION;
        e0Var.f264828d.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, "LONG");
        e0Var.f264827c[4] = "firstPageMD5";
        e0Var.f264828d.put("firstPageMD5", "TEXT default '' ");
        e0Var.f264827c[5] = "signature";
        e0Var.f264828d.put("signature", "TEXT default '' ");
        e0Var.f264827c[6] = "follow_Flag";
        e0Var.f264828d.put("follow_Flag", "INTEGER default '0' ");
        e0Var.f264827c[7] = "pyInitial";
        e0Var.f264828d.put("pyInitial", "TEXT default '' ");
        e0Var.f264827c[8] = "followTime";
        e0Var.f264828d.put("followTime", "INTEGER default '0' ");
        e0Var.f264827c[9] = "coverImg";
        e0Var.f264828d.put("coverImg", "TEXT default '' ");
        e0Var.f264827c[10] = "spamStatus";
        e0Var.f264828d.put("spamStatus", "INTEGER");
        e0Var.f264827c[11] = "authInfo";
        e0Var.f264828d.put("authInfo", "BLOB");
        e0Var.f264827c[12] = "extInfo";
        e0Var.f264828d.put("extInfo", "BLOB");
        e0Var.f264827c[13] = "originalFlag";
        e0Var.f264828d.put("originalFlag", "INTEGER default '0' ");
        e0Var.f264827c[14] = "originalInfo";
        e0Var.f264828d.put("originalInfo", "BLOB");
        e0Var.f264827c[15] = "extFlag";
        e0Var.f264828d.put("extFlag", "INTEGER");
        e0Var.f264827c[16] = d4.COL_UPDATETIME;
        e0Var.f264828d.put(d4.COL_UPDATETIME, "LONG");
        e0Var.f264827c[17] = "retryCount";
        e0Var.f264828d.put("retryCount", "INTEGER");
        e0Var.f264827c[18] = "originalEntranceFlag";
        e0Var.f264828d.put("originalEntranceFlag", "INTEGER default '0' ");
        e0Var.f264827c[19] = "liveCoverImg";
        e0Var.f264828d.put("liveCoverImg", "TEXT default '' ");
        e0Var.f264827c[20] = "liveStatus";
        e0Var.f264828d.put("liveStatus", "INTEGER default '0' ");
        e0Var.f264827c[21] = "liveAnchorStatusFlag";
        e0Var.f264828d.put("liveAnchorStatusFlag", "LONG default '0' ");
        e0Var.f264827c[22] = "friendFollowCount";
        e0Var.f264828d.put("friendFollowCount", "INTEGER default '0' ");
        e0Var.f264827c[23] = "liveSwitchFlag";
        e0Var.f264828d.put("liveSwitchFlag", "LONG default '0' ");
        e0Var.f264827c[24] = "liveAlias";
        e0Var.f264828d.put("liveAlias", "TEXT default '' ");
        e0Var.f264827c[25] = "rewardTotalAmountInWecoin";
        e0Var.f264828d.put("rewardTotalAmountInWecoin", "LONG default '0' ");
        e0Var.f264827c[26] = "personalMsgUpdateTime";
        e0Var.f264828d.put("personalMsgUpdateTime", "LONG");
        e0Var.f264827c[27] = "v5username";
        e0Var.f264828d.put("v5username", "TEXT default '' ");
        e0Var.f264827c[28] = "vestNickname";
        e0Var.f264828d.put("vestNickname", "TEXT default '' ");
        e0Var.f264827c[29] = "feedCount";
        e0Var.f264828d.put("feedCount", "INTEGER default '0' ");
        e0Var.f264827c[30] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "INTEGER default '0' ");
        e0Var.f264827c[31] = "liveMicSetting";
        e0Var.f264828d.put("liveMicSetting", "LONG default '0' ");
        e0Var.f264827c[32] = "liveMicSettingSwitch";
        e0Var.f264828d.put("liveMicSettingSwitch", "LONG default '0' ");
        e0Var.f264827c[33] = "badgeInfoList";
        e0Var.f264828d.put("badgeInfoList", "BLOB");
        e0Var.f264827c[34] = "settlementInfo";
        e0Var.f264828d.put("settlementInfo", "BLOB");
        e0Var.f264827c[35] = "agencyCollaborateInfo";
        e0Var.f264828d.put("agencyCollaborateInfo", "BLOB");
        e0Var.f264827c[36] = "bindInfoList";
        e0Var.f264828d.put("bindInfoList", "BLOB");
        e0Var.f264827c[37] = "guestInfo";
        e0Var.f264828d.put("guestInfo", "BLOB");
        e0Var.f264827c[38] = "user_mode";
        e0Var.f264828d.put("user_mode", "INTEGER default '0' ");
        e0Var.f264827c[39] = "coverUrl";
        e0Var.f264828d.put("coverUrl", "TEXT default '' ");
        e0Var.f264827c[40] = "coverEntranceFlag";
        e0Var.f264828d.put("coverEntranceFlag", "INTEGER default '0' ");
        e0Var.f264827c[41] = "user_flag";
        e0Var.f264828d.put("user_flag", "INTEGER default '0' ");
        e0Var.f264827c[42] = "rawNickname";
        e0Var.f264828d.put("rawNickname", "TEXT default '' ");
        e0Var.f264827c[43] = "rawAvatarUrl";
        e0Var.f264828d.put("rawAvatarUrl", "TEXT default '' ");
        e0Var.f264827c[44] = "jumpInfoList";
        e0Var.f264828d.put("jumpInfoList", "BLOB");
        e0Var.f264827c[45] = "interactionCount";
        e0Var.f264828d.put("interactionCount", "LONG default '0' ");
        e0Var.f264827c[46] = "messageStatus";
        e0Var.f264828d.put("messageStatus", "LONG default '0' ");
        e0Var.f264827c[47] = "additionalFlag";
        e0Var.f264828d.put("additionalFlag", "LONG default '0' ");
        e0Var.f264827c[48] = "liveRoomImg";
        e0Var.f264828d.put("liveRoomImg", "BLOB");
        e0Var.f264827c[49] = "clubInfo";
        e0Var.f264828d.put("clubInfo", "BLOB");
        e0Var.f264827c[50] = "is_my_member";
        e0Var.f264828d.put("is_my_member", "INTEGER default 'false' ");
        e0Var.f264827c[51] = "privacyInfo";
        e0Var.f264828d.put("privacyInfo", "BLOB");
        e0Var.f264827c[52] = "rowid";
        e0Var.f264829e = " username TEXT default ''  PRIMARY KEY ,  nickname TEXT default '' ,  avatarUrl TEXT default '' ,  version LONG,  firstPageMD5 TEXT default '' ,  signature TEXT default '' ,  follow_Flag INTEGER default '0' ,  pyInitial TEXT default '' ,  followTime INTEGER default '0' ,  coverImg TEXT default '' ,  spamStatus INTEGER,  authInfo BLOB,  extInfo BLOB,  originalFlag INTEGER default '0' ,  originalInfo BLOB,  extFlag INTEGER,  updateTime LONG,  retryCount INTEGER,  originalEntranceFlag INTEGER default '0' ,  liveCoverImg TEXT default '' ,  liveStatus INTEGER default '0' ,  liveAnchorStatusFlag LONG default '0' ,  friendFollowCount INTEGER default '0' ,  liveSwitchFlag LONG default '0' ,  liveAlias TEXT default '' ,  rewardTotalAmountInWecoin LONG default '0' ,  personalMsgUpdateTime LONG,  v5username TEXT default '' ,  vestNickname TEXT default '' ,  feedCount INTEGER default '0' ,  source INTEGER default '0' ,  liveMicSetting LONG default '0' ,  liveMicSettingSwitch LONG default '0' ,  badgeInfoList BLOB,  settlementInfo BLOB,  agencyCollaborateInfo BLOB,  bindInfoList BLOB,  guestInfo BLOB,  user_mode INTEGER default '0' ,  coverUrl TEXT default '' ,  coverEntranceFlag INTEGER default '0' ,  user_flag INTEGER default '0' ,  rawNickname TEXT default '' ,  rawAvatarUrl TEXT default '' ,  jumpInfoList BLOB,  interactionCount LONG default '0' ,  messageStatus LONG default '0' ,  additionalFlag LONG default '0' ,  liveRoomImg BLOB,  clubInfo BLOB,  is_my_member INTEGER default 'false' ,  privacyInfo BLOB";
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
            if (f252817u1 == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                    this.f252827d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252819v1 == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252821w1 == iHashCode) {
                try {
                    this.field_avatarUrl = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252823x1 == iHashCode) {
                try {
                    this.field_version = cursor.getLong(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252824y1 == iHashCode) {
                try {
                    this.field_firstPageMD5 = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252825z1 == iHashCode) {
                try {
                    this.field_signature = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_follow_Flag = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_pyInitial = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_followTime = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_coverImg = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_spamStatus = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_authInfo = (FinderAuthInfo) new FinderAuthInfo().parseFrom(blob);
                    }
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_extInfo = (au0) new au0().parseFrom(blob2);
                    }
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_originalFlag = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_originalInfo = (tf2) new tf2().parseFrom(blob3);
                    }
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_extFlag = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_updateTime = cursor.getLong(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_retryCount = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_originalEntranceFlag = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_liveCoverImg = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_liveStatus = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_liveAnchorStatusFlag = cursor.getLong(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_friendFollowCount = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_liveSwitchFlag = cursor.getLong(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_liveAlias = cursor.getString(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_rewardTotalAmountInWecoin = cursor.getLong(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_personalMsgUpdateTime = cursor.getLong(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_v5username = cursor.getString(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_vestNickname = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_feedCount = cursor.getInt(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_source = cursor.getInt(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    this.field_liveMicSetting = cursor.getLong(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252795a2 == iHashCode) {
                try {
                    this.field_liveMicSettingSwitch = cursor.getLong(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252796b2 == iHashCode) {
                try {
                    byte[] blob4 = cursor.getBlob(i16);
                    if (blob4 != null && blob4.length > 0) {
                        this.field_badgeInfoList = (uf1) new uf1().parseFrom(blob4);
                    }
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252797c2 == iHashCode) {
                try {
                    byte[] blob5 = cursor.getBlob(i16);
                    if (blob5 != null && blob5.length > 0) {
                        this.field_settlementInfo = (uq5) new uq5().parseFrom(blob5);
                    }
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252798d2 == iHashCode) {
                try {
                    byte[] blob6 = cursor.getBlob(i16);
                    if (blob6 != null && blob6.length > 0) {
                        this.field_agencyCollaborateInfo = (wq4.a6) new wq4.a6().parseFrom(blob6);
                    }
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252799e2 == iHashCode) {
                try {
                    byte[] blob7 = cursor.getBlob(i16);
                    if (blob7 != null && blob7.length > 0) {
                        this.field_bindInfoList = (jr0) new jr0().parseFrom(blob7);
                    }
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252800f2 == iHashCode) {
                try {
                    byte[] blob8 = cursor.getBlob(i16);
                    if (blob8 != null && blob8.length > 0) {
                        this.field_guestInfo = (o51) new o51().parseFrom(blob8);
                    }
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252801g2 == iHashCode) {
                try {
                    this.field_user_mode = cursor.getInt(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252802h2 == iHashCode) {
                try {
                    this.field_coverUrl = cursor.getString(i16);
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252803i2 == iHashCode) {
                try {
                    this.field_coverEntranceFlag = cursor.getInt(i16);
                } catch (Throwable th46) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252804j2 == iHashCode) {
                try {
                    this.field_user_flag = cursor.getInt(i16);
                } catch (Throwable th47) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252805k2 == iHashCode) {
                try {
                    this.field_rawNickname = cursor.getString(i16);
                } catch (Throwable th48) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252806l2 == iHashCode) {
                try {
                    this.field_rawAvatarUrl = cursor.getString(i16);
                } catch (Throwable th49) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th49, "convertFrom %s", columnNames[i16]);
                    String str44 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252807m2 == iHashCode) {
                try {
                    byte[] blob9 = cursor.getBlob(i16);
                    if (blob9 != null && blob9.length > 0) {
                        this.field_jumpInfoList = (g71) new g71().parseFrom(blob9);
                    }
                } catch (Throwable th50) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th50, "convertFrom %s", columnNames[i16]);
                    String str45 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252808n2 == iHashCode) {
                try {
                    this.field_interactionCount = cursor.getLong(i16);
                } catch (Throwable th51) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th51, "convertFrom %s", columnNames[i16]);
                    String str46 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252809o2 == iHashCode) {
                try {
                    this.field_messageStatus = cursor.getLong(i16);
                } catch (Throwable th52) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th52, "convertFrom %s", columnNames[i16]);
                    String str47 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252810p2 == iHashCode) {
                try {
                    this.field_additionalFlag = cursor.getLong(i16);
                } catch (Throwable th53) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th53, "convertFrom %s", columnNames[i16]);
                    String str48 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252811q2 == iHashCode) {
                try {
                    byte[] blob10 = cursor.getBlob(i16);
                    if (blob10 != null && blob10.length > 0) {
                        this.field_liveRoomImg = (iz3) new iz3().parseFrom(blob10);
                    }
                } catch (Throwable th54) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th54, "convertFrom %s", columnNames[i16]);
                    String str49 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252812r2 == iHashCode) {
                try {
                    byte[] blob11 = cursor.getBlob(i16);
                    if (blob11 != null && blob11.length > 0) {
                        this.field_clubInfo = (wt0) new wt0().parseFrom(blob11);
                    }
                } catch (Throwable th55) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th55, "convertFrom %s", columnNames[i16]);
                    String str50 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252814s2 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_is_my_member = z16;
                } catch (Throwable th56) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th56, "convertFrom %s", columnNames[i16]);
                    String str51 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252816t2 == iHashCode) {
                try {
                    byte[] blob12 = cursor.getBlob(i16);
                    if (blob12 != null && blob12.length > 0) {
                        this.field_privacyInfo = (fu0) new fu0().parseFrom(blob12);
                    }
                } catch (Throwable th57) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderContact", th57, "convertFrom %s", columnNames[i16]);
                    String str52 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252818u2 == iHashCode) {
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
        if (this.f252827d) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.field_nickname == null) {
            this.field_nickname = "";
        }
        if (this.f252828e) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.field_avatarUrl == null) {
            this.field_avatarUrl = "";
        }
        if (this.f252829f) {
            contentValues.put("avatarUrl", this.field_avatarUrl);
        }
        if (this.f252830g) {
            contentValues.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, Long.valueOf(this.field_version));
        }
        if (this.field_firstPageMD5 == null) {
            this.field_firstPageMD5 = "";
        }
        if (this.f252831h) {
            contentValues.put("firstPageMD5", this.field_firstPageMD5);
        }
        if (this.field_signature == null) {
            this.field_signature = "";
        }
        if (this.f252832i) {
            contentValues.put("signature", this.field_signature);
        }
        if (this.f252834m) {
            contentValues.put("follow_Flag", Integer.valueOf(this.field_follow_Flag));
        }
        if (this.field_pyInitial == null) {
            this.field_pyInitial = "";
        }
        if (this.f252835n) {
            contentValues.put("pyInitial", this.field_pyInitial);
        }
        if (this.f252836o) {
            contentValues.put("followTime", Integer.valueOf(this.field_followTime));
        }
        if (this.field_coverImg == null) {
            this.field_coverImg = "";
        }
        if (this.f252837p) {
            contentValues.put("coverImg", this.field_coverImg);
        }
        if (this.f252840q) {
            contentValues.put("spamStatus", Integer.valueOf(this.field_spamStatus));
        }
        if (this.f252842r) {
            FinderAuthInfo finderAuthInfo = this.field_authInfo;
            if (finderAuthInfo != null) {
                try {
                    contentValues.put("authInfo", finderAuthInfo.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e16.getMessage(), null);
                }
            } else {
                contentValues.put("authInfo", (byte[]) null);
            }
        }
        if (this.f252844s) {
            au0 au0Var = this.field_extInfo;
            if (au0Var != null) {
                try {
                    contentValues.put("extInfo", au0Var.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e17.getMessage(), null);
                }
            } else {
                contentValues.put("extInfo", (byte[]) null);
            }
        }
        if (this.f252845t) {
            contentValues.put("originalFlag", Integer.valueOf(this.field_originalFlag));
        }
        if (this.f252846u) {
            tf2 tf2Var = this.field_originalInfo;
            if (tf2Var != null) {
                try {
                    contentValues.put("originalInfo", tf2Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e18.getMessage(), null);
                }
            } else {
                contentValues.put("originalInfo", (byte[]) null);
            }
        }
        if (this.f252847v) {
            contentValues.put("extFlag", Integer.valueOf(this.field_extFlag));
        }
        if (this.f252848w) {
            contentValues.put(d4.COL_UPDATETIME, Long.valueOf(this.field_updateTime));
        }
        if (this.f252849x) {
            contentValues.put("retryCount", Integer.valueOf(this.field_retryCount));
        }
        if (this.f252851y) {
            contentValues.put("originalEntranceFlag", Integer.valueOf(this.field_originalEntranceFlag));
        }
        if (this.field_liveCoverImg == null) {
            this.field_liveCoverImg = "";
        }
        if (this.f252853z) {
            contentValues.put("liveCoverImg", this.field_liveCoverImg);
        }
        if (this.A) {
            contentValues.put("liveStatus", Integer.valueOf(this.field_liveStatus));
        }
        if (this.B) {
            contentValues.put("liveAnchorStatusFlag", Long.valueOf(this.field_liveAnchorStatusFlag));
        }
        if (this.C) {
            contentValues.put("friendFollowCount", Integer.valueOf(this.field_friendFollowCount));
        }
        if (this.D) {
            contentValues.put("liveSwitchFlag", Long.valueOf(this.field_liveSwitchFlag));
        }
        if (this.field_liveAlias == null) {
            this.field_liveAlias = "";
        }
        if (this.E) {
            contentValues.put("liveAlias", this.field_liveAlias);
        }
        if (this.F) {
            contentValues.put("rewardTotalAmountInWecoin", Long.valueOf(this.field_rewardTotalAmountInWecoin));
        }
        if (this.G) {
            contentValues.put("personalMsgUpdateTime", Long.valueOf(this.field_personalMsgUpdateTime));
        }
        if (this.field_v5username == null) {
            this.field_v5username = "";
        }
        if (this.H) {
            contentValues.put("v5username", this.field_v5username);
        }
        if (this.field_vestNickname == null) {
            this.field_vestNickname = "";
        }
        if (this.I) {
            contentValues.put("vestNickname", this.field_vestNickname);
        }
        if (this.f252826J) {
            contentValues.put("feedCount", Integer.valueOf(this.field_feedCount));
        }
        if (this.K) {
            contentValues.put(oa.b.SOURCE, Integer.valueOf(this.field_source));
        }
        if (this.L) {
            contentValues.put("liveMicSetting", Long.valueOf(this.field_liveMicSetting));
        }
        if (this.M) {
            contentValues.put("liveMicSettingSwitch", Long.valueOf(this.field_liveMicSettingSwitch));
        }
        if (this.N) {
            uf1 uf1Var = this.field_badgeInfoList;
            if (uf1Var != null) {
                try {
                    contentValues.put("badgeInfoList", uf1Var.toByteArray());
                } catch (IOException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e19.getMessage(), null);
                }
            } else {
                contentValues.put("badgeInfoList", (byte[]) null);
            }
        }
        if (this.P) {
            uq5 uq5Var = this.field_settlementInfo;
            if (uq5Var != null) {
                try {
                    contentValues.put("settlementInfo", uq5Var.toByteArray());
                } catch (IOException e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e26.getMessage(), null);
                }
            } else {
                contentValues.put("settlementInfo", (byte[]) null);
            }
        }
        if (this.Q) {
            wq4.a6 a6Var = this.field_agencyCollaborateInfo;
            if (a6Var != null) {
                try {
                    contentValues.put("agencyCollaborateInfo", a6Var.toByteArray());
                } catch (IOException e27) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e27.getMessage(), null);
                }
            } else {
                contentValues.put("agencyCollaborateInfo", (byte[]) null);
            }
        }
        if (this.R) {
            jr0 jr0Var = this.field_bindInfoList;
            if (jr0Var != null) {
                try {
                    contentValues.put("bindInfoList", jr0Var.toByteArray());
                } catch (IOException e28) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e28.getMessage(), null);
                }
            } else {
                contentValues.put("bindInfoList", (byte[]) null);
            }
        }
        if (this.S) {
            o51 o51Var = this.field_guestInfo;
            if (o51Var != null) {
                try {
                    contentValues.put("guestInfo", o51Var.toByteArray());
                } catch (IOException e29) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e29.getMessage(), null);
                }
            } else {
                contentValues.put("guestInfo", (byte[]) null);
            }
        }
        if (this.T) {
            contentValues.put("user_mode", Integer.valueOf(this.field_user_mode));
        }
        if (this.field_coverUrl == null) {
            this.field_coverUrl = "";
        }
        if (this.U) {
            contentValues.put("coverUrl", this.field_coverUrl);
        }
        if (this.V) {
            contentValues.put("coverEntranceFlag", Integer.valueOf(this.field_coverEntranceFlag));
        }
        if (this.W) {
            contentValues.put("user_flag", Integer.valueOf(this.field_user_flag));
        }
        if (this.field_rawNickname == null) {
            this.field_rawNickname = "";
        }
        if (this.X) {
            contentValues.put("rawNickname", this.field_rawNickname);
        }
        if (this.field_rawAvatarUrl == null) {
            this.field_rawAvatarUrl = "";
        }
        if (this.Y) {
            contentValues.put("rawAvatarUrl", this.field_rawAvatarUrl);
        }
        if (this.Z) {
            g71 g71Var = this.field_jumpInfoList;
            if (g71Var != null) {
                try {
                    contentValues.put("jumpInfoList", g71Var.toByteArray());
                } catch (IOException e36) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e36.getMessage(), null);
                }
            } else {
                contentValues.put("jumpInfoList", (byte[]) null);
            }
        }
        if (this.f252838p0) {
            contentValues.put("interactionCount", Long.valueOf(this.field_interactionCount));
        }
        if (this.f252850x0) {
            contentValues.put("messageStatus", Long.valueOf(this.field_messageStatus));
        }
        if (this.f252852y0) {
            contentValues.put("additionalFlag", Long.valueOf(this.field_additionalFlag));
        }
        if (this.f252833l1) {
            iz3 iz3Var = this.field_liveRoomImg;
            if (iz3Var != null) {
                try {
                    contentValues.put("liveRoomImg", iz3Var.toByteArray());
                } catch (IOException e37) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e37.getMessage(), null);
                }
            } else {
                contentValues.put("liveRoomImg", (byte[]) null);
            }
        }
        if (this.f252839p1) {
            wt0 wt0Var = this.field_clubInfo;
            if (wt0Var != null) {
                try {
                    contentValues.put("clubInfo", wt0Var.toByteArray());
                } catch (IOException e38) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e38.getMessage(), null);
                }
            } else {
                contentValues.put("clubInfo", (byte[]) null);
            }
        }
        if (this.f252841q1) {
            if (this.field_is_my_member) {
                contentValues.put("is_my_member", (Integer) 1);
            } else {
                contentValues.put("is_my_member", (Integer) 0);
            }
        }
        if (this.f252843r1) {
            fu0 fu0Var = this.field_privacyInfo;
            if (fu0Var != null) {
                try {
                    contentValues.put("privacyInfo", fu0Var.toByteArray());
                } catch (IOException e39) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e39.getMessage(), null);
                }
            } else {
                contentValues.put("privacyInfo", (byte[]) null);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderContact ( ");
        ht4.e0 e0Var = f252820v2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252815t1) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderContact", "createTableSql %s", str2);
            i0Var.i("FinderContact", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderContact", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderContact", "updateTableSql %s", str3);
            i0Var.i("FinderContact", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderContact", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252820v2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252822w2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_username;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252813s1;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252813s1.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f252827d = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f252828e = true;
            }
        }
        if (contentValues.containsKey("avatarUrl")) {
            this.field_avatarUrl = contentValues.getAsString("avatarUrl");
            if (z16) {
                this.f252829f = true;
            }
        }
        if (contentValues.containsKey(ProviderConstants.API_COLNAME_FEATURE_VERSION)) {
            this.field_version = contentValues.getAsLong(ProviderConstants.API_COLNAME_FEATURE_VERSION).longValue();
            if (z16) {
                this.f252830g = true;
            }
        }
        if (contentValues.containsKey("firstPageMD5")) {
            this.field_firstPageMD5 = contentValues.getAsString("firstPageMD5");
            if (z16) {
                this.f252831h = true;
            }
        }
        if (contentValues.containsKey("signature")) {
            this.field_signature = contentValues.getAsString("signature");
            if (z16) {
                this.f252832i = true;
            }
        }
        if (contentValues.containsKey("follow_Flag")) {
            this.field_follow_Flag = contentValues.getAsInteger("follow_Flag").intValue();
            if (z16) {
                this.f252834m = true;
            }
        }
        if (contentValues.containsKey("pyInitial")) {
            this.field_pyInitial = contentValues.getAsString("pyInitial");
            if (z16) {
                this.f252835n = true;
            }
        }
        if (contentValues.containsKey("followTime")) {
            this.field_followTime = contentValues.getAsInteger("followTime").intValue();
            if (z16) {
                this.f252836o = true;
            }
        }
        if (contentValues.containsKey("coverImg")) {
            this.field_coverImg = contentValues.getAsString("coverImg");
            if (z16) {
                this.f252837p = true;
            }
        }
        if (contentValues.containsKey("spamStatus")) {
            this.field_spamStatus = contentValues.getAsInteger("spamStatus").intValue();
            if (z16) {
                this.f252840q = true;
            }
        }
        if (contentValues.containsKey("authInfo")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("authInfo");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_authInfo = (FinderAuthInfo) new FinderAuthInfo().parseFrom(asByteArray);
                    if (z16) {
                        this.f252842r = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("extInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("extInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_extInfo = (au0) new au0().parseFrom(asByteArray2);
                    if (z16) {
                        this.f252844s = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("originalFlag")) {
            this.field_originalFlag = contentValues.getAsInteger("originalFlag").intValue();
            if (z16) {
                this.f252845t = true;
            }
        }
        if (contentValues.containsKey("originalInfo")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("originalInfo");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_originalInfo = (tf2) new tf2().parseFrom(asByteArray3);
                    if (z16) {
                        this.f252846u = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("extFlag")) {
            this.field_extFlag = contentValues.getAsInteger("extFlag").intValue();
            if (z16) {
                this.f252847v = true;
            }
        }
        if (contentValues.containsKey(d4.COL_UPDATETIME)) {
            this.field_updateTime = contentValues.getAsLong(d4.COL_UPDATETIME).longValue();
            if (z16) {
                this.f252848w = true;
            }
        }
        if (contentValues.containsKey("retryCount")) {
            this.field_retryCount = contentValues.getAsInteger("retryCount").intValue();
            if (z16) {
                this.f252849x = true;
            }
        }
        if (contentValues.containsKey("originalEntranceFlag")) {
            this.field_originalEntranceFlag = contentValues.getAsInteger("originalEntranceFlag").intValue();
            if (z16) {
                this.f252851y = true;
            }
        }
        if (contentValues.containsKey("liveCoverImg")) {
            this.field_liveCoverImg = contentValues.getAsString("liveCoverImg");
            if (z16) {
                this.f252853z = true;
            }
        }
        if (contentValues.containsKey("liveStatus")) {
            this.field_liveStatus = contentValues.getAsInteger("liveStatus").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("liveAnchorStatusFlag")) {
            this.field_liveAnchorStatusFlag = contentValues.getAsLong("liveAnchorStatusFlag").longValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("friendFollowCount")) {
            this.field_friendFollowCount = contentValues.getAsInteger("friendFollowCount").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("liveSwitchFlag")) {
            this.field_liveSwitchFlag = contentValues.getAsLong("liveSwitchFlag").longValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("liveAlias")) {
            this.field_liveAlias = contentValues.getAsString("liveAlias");
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("rewardTotalAmountInWecoin")) {
            this.field_rewardTotalAmountInWecoin = contentValues.getAsLong("rewardTotalAmountInWecoin").longValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("personalMsgUpdateTime")) {
            this.field_personalMsgUpdateTime = contentValues.getAsLong("personalMsgUpdateTime").longValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("v5username")) {
            this.field_v5username = contentValues.getAsString("v5username");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("vestNickname")) {
            this.field_vestNickname = contentValues.getAsString("vestNickname");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("feedCount")) {
            this.field_feedCount = contentValues.getAsInteger("feedCount").intValue();
            if (z16) {
                this.f252826J = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsInteger(oa.b.SOURCE).intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("liveMicSetting")) {
            this.field_liveMicSetting = contentValues.getAsLong("liveMicSetting").longValue();
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("liveMicSettingSwitch")) {
            this.field_liveMicSettingSwitch = contentValues.getAsLong("liveMicSettingSwitch").longValue();
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("badgeInfoList")) {
            try {
                byte[] asByteArray4 = contentValues.getAsByteArray("badgeInfoList");
                if (asByteArray4 != null && asByteArray4.length > 0) {
                    this.field_badgeInfoList = (uf1) new uf1().parseFrom(asByteArray4);
                    if (z16) {
                        this.N = true;
                    }
                }
            } catch (IOException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e19.getMessage(), null);
            }
        }
        if (contentValues.containsKey("settlementInfo")) {
            try {
                byte[] asByteArray5 = contentValues.getAsByteArray("settlementInfo");
                if (asByteArray5 != null && asByteArray5.length > 0) {
                    this.field_settlementInfo = (uq5) new uq5().parseFrom(asByteArray5);
                    if (z16) {
                        this.P = true;
                    }
                }
            } catch (IOException e26) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e26.getMessage(), null);
            }
        }
        if (contentValues.containsKey("agencyCollaborateInfo")) {
            try {
                byte[] asByteArray6 = contentValues.getAsByteArray("agencyCollaborateInfo");
                if (asByteArray6 != null && asByteArray6.length > 0) {
                    this.field_agencyCollaborateInfo = (wq4.a6) new wq4.a6().parseFrom(asByteArray6);
                    if (z16) {
                        this.Q = true;
                    }
                }
            } catch (IOException e27) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e27.getMessage(), null);
            }
        }
        if (contentValues.containsKey("bindInfoList")) {
            try {
                byte[] asByteArray7 = contentValues.getAsByteArray("bindInfoList");
                if (asByteArray7 != null && asByteArray7.length > 0) {
                    this.field_bindInfoList = (jr0) new jr0().parseFrom(asByteArray7);
                    if (z16) {
                        this.R = true;
                    }
                }
            } catch (IOException e28) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e28.getMessage(), null);
            }
        }
        if (contentValues.containsKey("guestInfo")) {
            try {
                byte[] asByteArray8 = contentValues.getAsByteArray("guestInfo");
                if (asByteArray8 != null && asByteArray8.length > 0) {
                    this.field_guestInfo = (o51) new o51().parseFrom(asByteArray8);
                    if (z16) {
                        this.S = true;
                    }
                }
            } catch (IOException e29) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e29.getMessage(), null);
            }
        }
        if (contentValues.containsKey("user_mode")) {
            this.field_user_mode = contentValues.getAsInteger("user_mode").intValue();
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("coverUrl")) {
            this.field_coverUrl = contentValues.getAsString("coverUrl");
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("coverEntranceFlag")) {
            this.field_coverEntranceFlag = contentValues.getAsInteger("coverEntranceFlag").intValue();
            if (z16) {
                this.V = true;
            }
        }
        if (contentValues.containsKey("user_flag")) {
            this.field_user_flag = contentValues.getAsInteger("user_flag").intValue();
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("rawNickname")) {
            this.field_rawNickname = contentValues.getAsString("rawNickname");
            if (z16) {
                this.X = true;
            }
        }
        if (contentValues.containsKey("rawAvatarUrl")) {
            this.field_rawAvatarUrl = contentValues.getAsString("rawAvatarUrl");
            if (z16) {
                this.Y = true;
            }
        }
        if (contentValues.containsKey("jumpInfoList")) {
            try {
                byte[] asByteArray9 = contentValues.getAsByteArray("jumpInfoList");
                if (asByteArray9 != null && asByteArray9.length > 0) {
                    this.field_jumpInfoList = (g71) new g71().parseFrom(asByteArray9);
                    if (z16) {
                        this.Z = true;
                    }
                }
            } catch (IOException e36) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e36.getMessage(), null);
            }
        }
        if (contentValues.containsKey("interactionCount")) {
            this.field_interactionCount = contentValues.getAsLong("interactionCount").longValue();
            if (z16) {
                this.f252838p0 = true;
            }
        }
        if (contentValues.containsKey("messageStatus")) {
            this.field_messageStatus = contentValues.getAsLong("messageStatus").longValue();
            if (z16) {
                this.f252850x0 = true;
            }
        }
        if (contentValues.containsKey("additionalFlag")) {
            this.field_additionalFlag = contentValues.getAsLong("additionalFlag").longValue();
            if (z16) {
                this.f252852y0 = true;
            }
        }
        if (contentValues.containsKey("liveRoomImg")) {
            try {
                byte[] asByteArray10 = contentValues.getAsByteArray("liveRoomImg");
                if (asByteArray10 != null && asByteArray10.length > 0) {
                    this.field_liveRoomImg = (iz3) new iz3().parseFrom(asByteArray10);
                    if (z16) {
                        this.f252833l1 = true;
                    }
                }
            } catch (IOException e37) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e37.getMessage(), null);
            }
        }
        if (contentValues.containsKey("clubInfo")) {
            try {
                byte[] asByteArray11 = contentValues.getAsByteArray("clubInfo");
                if (asByteArray11 != null && asByteArray11.length > 0) {
                    this.field_clubInfo = (wt0) new wt0().parseFrom(asByteArray11);
                    if (z16) {
                        this.f252839p1 = true;
                    }
                }
            } catch (IOException e38) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e38.getMessage(), null);
            }
        }
        if (contentValues.containsKey("is_my_member")) {
            this.field_is_my_member = contentValues.getAsInteger("is_my_member").intValue() != 0;
            if (z16) {
                this.f252841q1 = true;
            }
        }
        if (contentValues.containsKey("privacyInfo")) {
            try {
                byte[] asByteArray12 = contentValues.getAsByteArray("privacyInfo");
                if (asByteArray12 != null && asByteArray12.length > 0) {
                    this.field_privacyInfo = (fu0) new fu0().parseFrom(asByteArray12);
                    if (z16) {
                        this.f252843r1 = true;
                    }
                }
            } catch (IOException e39) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderContact", e39.getMessage(), null);
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
