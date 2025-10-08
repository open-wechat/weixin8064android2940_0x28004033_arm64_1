package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.ey0;
import wq4.ht0;
import wq4.hw3;
import wq4.l61;
import wq4.oc2;
import wq4.p82;
import wq4.r82;
import wq4.u51;
import wq4.v82;
import wq4.x82;
import wq4.z20;

/* loaded from: classes2.dex */
public class x3 extends ht4.f0 {
    public static final int A2;
    public static final int B2;
    public static final int C2;
    public static final lt4.i0 D1;
    public static final int D2;
    public static final String[] E1;
    public static final int E2;
    public static final int F1;
    public static final int F2;
    public static final int G1;
    public static final int G2;
    public static final int H1;
    public static final int H2;
    public static final int I1;
    public static final int I2;
    public static final int J1;
    public static final int J2;
    public static final int K1;
    public static final int K2;
    public static final int L1;
    public static final int L2;
    public static final int M1;
    public static final int M2;
    public static final int N1;
    public static final int N2;
    public static final int O1;
    public static final int O2;
    public static final int P1;
    public static final int P2;
    public static final int Q1;
    public static final int Q2;
    public static final int R1;
    public static final ht4.e0 R2;
    public static final int S1;
    public static final kt4.e S2;
    public static final int T1;
    public static final int U1;
    public static final int V1;
    public static final int W1;
    public static final int X1;
    public static final int Y1;
    public static final int Z1;

    /* renamed from: a2 */
    public static final int f253484a2;

    /* renamed from: b2 */
    public static final int f253485b2;

    /* renamed from: c2 */
    public static final int f253486c2;

    /* renamed from: d2 */
    public static final int f253487d2;

    /* renamed from: e2 */
    public static final int f253488e2;

    /* renamed from: f2 */
    public static final int f253489f2;

    /* renamed from: g2 */
    public static final int f253490g2;

    /* renamed from: h2 */
    public static final int f253491h2;

    /* renamed from: i2 */
    public static final int f253492i2;

    /* renamed from: j2 */
    public static final int f253493j2;

    /* renamed from: k2 */
    public static final int f253494k2;

    /* renamed from: l2 */
    public static final int f253495l2;

    /* renamed from: m2 */
    public static final int f253496m2;

    /* renamed from: n2 */
    public static final int f253497n2;

    /* renamed from: o2 */
    public static final int f253498o2;

    /* renamed from: p2 */
    public static final int f253499p2;

    /* renamed from: q2 */
    public static final int f253500q2;

    /* renamed from: r2 */
    public static final int f253501r2;

    /* renamed from: s2 */
    public static final int f253502s2;

    /* renamed from: t2 */
    public static final int f253503t2;

    /* renamed from: u2 */
    public static final int f253504u2;

    /* renamed from: v2 */
    public static final int f253505v2;

    /* renamed from: w2 */
    public static final int f253506w2;

    /* renamed from: x2 */
    public static final int f253507x2;

    /* renamed from: y2 */
    public static final int f253508y2;

    /* renamed from: z2 */
    public static final int f253509z2;
    public String field_aggregateTitle;
    public r82 field_aggregatedContacts;
    public FinderContact field_authorContact;
    public int field_businessType;
    public String field_clientMsgId;
    public z20 field_commentContentInfo;
    public int field_commentContentType;
    public long field_commentId;
    public ht0 field_commentMentionedUser;
    public FinderContact field_contact;
    public String field_content;
    public int field_createTime;
    public String field_description;
    public int field_extFlag;
    public v82 field_extInfo;
    public long field_fansId;
    public l61 field_finderIdentity;
    public String field_finderUserName;
    public int field_flag;
    public long field_followExpireTime;
    public int field_followFlag;
    public long field_followId;
    public ey0 field_followReason;
    public int field_forceUseContent;
    public String field_headUrl;
    public u51 field_help_promotion_info;
    public long field_id;
    public int field_interactionCount;
    public int field_isSilentMention;
    public FinderJumpInfo field_jumpInfo;
    public int field_jumpType;
    public long field_likeId;
    public hw3 field_likeInfo;
    public int field_likeType;
    public int field_mediaType;
    public String field_memberProviderFinderusername;
    public int field_mentionSubtype;
    public String field_nickname;
    public oc2 field_notify;
    public long field_objectId;
    public String field_objectNonceId;
    public long field_objectType;
    public int field_orderCount;
    public String field_refContent;
    public long field_refVideoObjectId;
    public String field_refVideoObjectNonceId;
    public int field_relationType;
    public String field_replayNickname;
    public String field_replayUsername;
    public FinderContact field_replyContact;
    public long field_reply_comment_id;
    public long field_rootCommentId;
    public String field_silentMentionEntityId;
    public int field_sourceType;
    public p82 field_svrMention;
    public long field_svrMentionId;
    public String field_svrReportInfo;
    public int field_thankIconType;
    public x82 field_thankInfo;
    public String field_thumbUrl;
    public int field_type;
    public int field_userVersion;
    public String field_username;

    /* renamed from: d */
    public boolean f253511d = true;

    /* renamed from: e */
    public boolean f253512e = true;

    /* renamed from: f */
    public boolean f253513f = true;

    /* renamed from: g */
    public boolean f253514g = true;

    /* renamed from: h */
    public boolean f253515h = true;

    /* renamed from: i */
    public boolean f253516i = true;

    /* renamed from: m */
    public boolean f253518m = true;

    /* renamed from: n */
    public boolean f253519n = true;

    /* renamed from: o */
    public boolean f253520o = true;

    /* renamed from: p */
    public boolean f253521p = true;

    /* renamed from: q */
    public boolean f253524q = true;

    /* renamed from: r */
    public boolean f253526r = true;

    /* renamed from: s */
    public boolean f253528s = true;

    /* renamed from: t */
    public boolean f253530t = true;

    /* renamed from: u */
    public boolean f253532u = true;

    /* renamed from: v */
    public boolean f253534v = true;

    /* renamed from: w */
    public boolean f253536w = true;

    /* renamed from: x */
    public boolean f253538x = true;

    /* renamed from: y */
    public boolean f253541y = true;

    /* renamed from: z */
    public boolean f253544z = true;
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
    public boolean f253510J = true;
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
    public boolean f253522p0 = true;

    /* renamed from: x0 */
    public boolean f253539x0 = true;

    /* renamed from: y0 */
    public boolean f253542y0 = true;

    /* renamed from: l1 */
    public boolean f253517l1 = true;

    /* renamed from: p1 */
    public boolean f253523p1 = true;

    /* renamed from: q1 */
    public boolean f253525q1 = true;

    /* renamed from: r1 */
    public boolean f253527r1 = true;

    /* renamed from: s1 */
    public boolean f253529s1 = true;

    /* renamed from: t1 */
    public boolean f253531t1 = true;

    /* renamed from: u1 */
    public boolean f253533u1 = true;

    /* renamed from: v1 */
    public boolean f253535v1 = true;

    /* renamed from: w1 */
    public boolean f253537w1 = true;

    /* renamed from: x1 */
    public boolean f253540x1 = true;

    /* renamed from: y1 */
    public boolean f253543y1 = true;

    /* renamed from: z1 */
    public boolean f253545z1 = true;
    public boolean A1 = true;
    public boolean B1 = true;
    public boolean C1 = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderDbMention");
        D1 = i0Var;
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
        E1 = new String[]{"CREATE INDEX IF NOT EXISTS Finder_Mention_Type ON FinderDbMention(type)", "CREATE INDEX IF NOT EXISTS Finder_Object_Id ON FinderDbMention(objectId)", "CREATE INDEX IF NOT EXISTS Finder_Comment_Id ON FinderDbMention(commentId)", "CREATE INDEX IF NOT EXISTS FinderDbMention_Username ON FinderDbMention(finderUserName)", "CREATE INDEX IF NOT EXISTS Finder_Business_Type ON FinderDbMention(businessType)"};
        F1 = 795292527;
        G1 = 70690926;
        H1 = 3575610;
        I1 = 951530617;
        J1 = 1369213417;
        K1 = 1566917561;
        L1 = 3355;
        M1 = 90495162;
        N1 = -1495016486;
        O1 = 3145580;
        P1 = 1197201510;
        Q1 = -1306589907;
        R1 = 2140463422;
        S1 = -1724546052;
        T1 = -1039689911;
        U1 = 1960402397;
        V1 = -1998160523;
        W1 = -1362583253;
        X1 = 49741453;
        Y1 = -265713450;
        Z1 = 951526432;
        f253484a2 = 1303670230;
        f253485b2 = 1474963960;
        f253486c2 = -1870656739;
        f253487d2 = -190343311;
        f253488e2 = 301800620;
        f253489f2 = 1066856217;
        f253490g2 = 167765122;
        f253491h2 = 1839575651;
        f253492i2 = -1102762222;
        f253493j2 = -1281822469;
        f253494k2 = -1053894635;
        f253495l2 = 1102778225;
        f253496m2 = 2011848533;
        f253497n2 = -262758570;
        f253498o2 = -1306498449;
        f253499p2 = -97287434;
        f253500q2 = -1523625156;
        f253501r2 = -2027458883;
        f253502s2 = 1102439653;
        f253503t2 = 796179128;
        f253504u2 = -672734438;
        f253505v2 = -1392720124;
        f253506w2 = -1111431691;
        f253507x2 = 495651888;
        f253508y2 = 1864266069;
        f253509z2 = 730413665;
        A2 = 1564577309;
        B2 = 1819179655;
        C2 = -104591811;
        D2 = -349808360;
        E2 = -394194991;
        F2 = 1715051613;
        G2 = 1419748232;
        H2 = -223564677;
        I2 = 1656413899;
        J2 = 813942611;
        K2 = 6550489;
        L2 = -1390564492;
        M2 = -1390903064;
        N2 = -255315832;
        O2 = -255654404;
        P2 = 1883381616;
        Q2 = 108705909;
        R2 = initAutoDBInfo(x3.class);
        S2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[63];
        String[] strArr = new String[64];
        e0Var.f264827c = strArr;
        strArr[0] = "headUrl";
        e0Var.f264828d.put("headUrl", "TEXT");
        e0Var.f264827c[1] = "nickname";
        e0Var.f264828d.put("nickname", "TEXT");
        e0Var.f264827c[2] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[3] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[4] = "createTime";
        e0Var.f264828d.put("createTime", "INTEGER");
        e0Var.f264827c[5] = "thumbUrl";
        e0Var.f264828d.put("thumbUrl", "TEXT");
        e0Var.f264827c[6] = d4.COL_ID;
        e0Var.f264828d.put(d4.COL_ID, "LONG");
        e0Var.f264827c[7] = "objectId";
        e0Var.f264828d.put("objectId", "LONG");
        e0Var.f264827c[8] = "commentId";
        e0Var.f264828d.put("commentId", "LONG");
        e0Var.f264827c[9] = "flag";
        e0Var.f264828d.put("flag", "INTEGER");
        e0Var.f264827c[10] = "refContent";
        e0Var.f264828d.put("refContent", "TEXT");
        e0Var.f264827c[11] = "extFlag";
        e0Var.f264828d.put("extFlag", "INTEGER");
        e0Var.f264827c[12] = "mediaType";
        e0Var.f264828d.put("mediaType", "INTEGER");
        e0Var.f264827c[13] = "description";
        e0Var.f264828d.put("description", "TEXT");
        e0Var.f264827c[14] = "notify";
        e0Var.f264828d.put("notify", "BLOB");
        e0Var.f264827c[15] = "replayUsername";
        e0Var.f264828d.put("replayUsername", "TEXT");
        e0Var.f264827c[16] = "replayNickname";
        e0Var.f264828d.put("replayNickname", "TEXT");
        e0Var.f264827c[17] = "objectNonceId";
        e0Var.f264828d.put("objectNonceId", "TEXT");
        e0Var.f264827c[18] = "userVersion";
        e0Var.f264828d.put("userVersion", "INTEGER");
        e0Var.f264827c[19] = d4.COL_USERNAME;
        e0Var.f264828d.put(d4.COL_USERNAME, "TEXT");
        e0Var.f264827c[20] = "contact";
        e0Var.f264828d.put("contact", "BLOB");
        e0Var.f264827c[21] = "replyContact";
        e0Var.f264828d.put("replyContact", "BLOB");
        e0Var.f264827c[22] = "aggregatedContacts";
        e0Var.f264828d.put("aggregatedContacts", "BLOB");
        e0Var.f264827c[23] = "followExpireTime";
        e0Var.f264828d.put("followExpireTime", "LONG");
        e0Var.f264827c[24] = "clientMsgId";
        e0Var.f264828d.put("clientMsgId", "TEXT");
        e0Var.f264827c[25] = "followId";
        e0Var.f264828d.put("followId", "LONG");
        e0Var.f264827c[26] = "objectType";
        e0Var.f264828d.put("objectType", "LONG");
        e0Var.f264827c[27] = "refVideoObjectId";
        e0Var.f264828d.put("refVideoObjectId", "LONG");
        e0Var.f264827c[28] = "refVideoObjectNonceId";
        e0Var.f264828d.put("refVideoObjectNonceId", "TEXT");
        e0Var.f264827c[29] = "likeId";
        e0Var.f264828d.put("likeId", "LONG");
        e0Var.f264827c[30] = "fansId";
        e0Var.f264828d.put("fansId", "LONG");
        e0Var.f264827c[31] = "authorContact";
        e0Var.f264828d.put("authorContact", "BLOB");
        e0Var.f264827c[32] = "likeType";
        e0Var.f264828d.put("likeType", "INTEGER");
        e0Var.f264827c[33] = "commentMentionedUser";
        e0Var.f264828d.put("commentMentionedUser", "BLOB");
        e0Var.f264827c[34] = "relationType";
        e0Var.f264828d.put("relationType", "INTEGER");
        e0Var.f264827c[35] = "extInfo";
        e0Var.f264828d.put("extInfo", "BLOB");
        e0Var.f264827c[36] = "svrMentionId";
        e0Var.f264828d.put("svrMentionId", "LONG");
        e0Var.f264827c[37] = "finderUserName";
        e0Var.f264828d.put("finderUserName", "TEXT default '' ");
        e0Var.f264827c[38] = "followFlag";
        e0Var.f264828d.put("followFlag", "INTEGER");
        e0Var.f264827c[39] = "likeInfo";
        e0Var.f264828d.put("likeInfo", "BLOB");
        e0Var.f264827c[40] = "thankInfo";
        e0Var.f264828d.put("thankInfo", "BLOB");
        e0Var.f264827c[41] = "businessType";
        e0Var.f264828d.put("businessType", "INTEGER default '0' ");
        e0Var.f264827c[42] = "finderIdentity";
        e0Var.f264828d.put("finderIdentity", "BLOB");
        e0Var.f264827c[43] = "sourceType";
        e0Var.f264828d.put("sourceType", "INTEGER default '0' ");
        e0Var.f264827c[44] = "mentionSubtype";
        e0Var.f264828d.put("mentionSubtype", "INTEGER default '0' ");
        e0Var.f264827c[45] = "followReason";
        e0Var.f264828d.put("followReason", "BLOB");
        e0Var.f264827c[46] = "orderCount";
        e0Var.f264828d.put("orderCount", "INTEGER default '0' ");
        e0Var.f264827c[47] = "interactionCount";
        e0Var.f264828d.put("interactionCount", "INTEGER default '0' ");
        e0Var.f264827c[48] = "memberProviderFinderusername";
        e0Var.f264828d.put("memberProviderFinderusername", "TEXT");
        e0Var.f264827c[49] = "forceUseContent";
        e0Var.f264828d.put("forceUseContent", "INTEGER default '0' ");
        e0Var.f264827c[50] = "rootCommentId";
        e0Var.f264828d.put("rootCommentId", "LONG default '0' ");
        e0Var.f264827c[51] = "svrReportInfo";
        e0Var.f264828d.put("svrReportInfo", "TEXT");
        e0Var.f264827c[52] = "thankIconType";
        e0Var.f264828d.put("thankIconType", "INTEGER default '0' ");
        e0Var.f264827c[53] = "help_promotion_info";
        e0Var.f264828d.put("help_promotion_info", "BLOB");
        e0Var.f264827c[54] = "svrMention";
        e0Var.f264828d.put("svrMention", "BLOB");
        e0Var.f264827c[55] = "isSilentMention";
        e0Var.f264828d.put("isSilentMention", "INTEGER default '0' ");
        e0Var.f264827c[56] = "silentMentionEntityId";
        e0Var.f264828d.put("silentMentionEntityId", "TEXT");
        e0Var.f264827c[57] = "aggregateTitle";
        e0Var.f264828d.put("aggregateTitle", "TEXT");
        e0Var.f264827c[58] = "commentContentType";
        e0Var.f264828d.put("commentContentType", "INTEGER default '0' ");
        e0Var.f264827c[59] = "commentContentInfo";
        e0Var.f264828d.put("commentContentInfo", "BLOB");
        e0Var.f264827c[60] = "jumpType";
        e0Var.f264828d.put("jumpType", "INTEGER default '0' ");
        e0Var.f264827c[61] = "jumpInfo";
        e0Var.f264828d.put("jumpInfo", "BLOB");
        e0Var.f264827c[62] = "reply_comment_id";
        e0Var.f264828d.put("reply_comment_id", "LONG default '0' ");
        e0Var.f264827c[63] = "rowid";
        e0Var.f264829e = " headUrl TEXT,  nickname TEXT,  type INTEGER,  content TEXT,  createTime INTEGER,  thumbUrl TEXT,  id LONG,  objectId LONG,  commentId LONG,  flag INTEGER,  refContent TEXT,  extFlag INTEGER,  mediaType INTEGER,  description TEXT,  notify BLOB,  replayUsername TEXT,  replayNickname TEXT,  objectNonceId TEXT,  userVersion INTEGER,  username TEXT,  contact BLOB,  replyContact BLOB,  aggregatedContacts BLOB,  followExpireTime LONG,  clientMsgId TEXT,  followId LONG,  objectType LONG,  refVideoObjectId LONG,  refVideoObjectNonceId TEXT,  likeId LONG,  fansId LONG,  authorContact BLOB,  likeType INTEGER,  commentMentionedUser BLOB,  relationType INTEGER,  extInfo BLOB,  svrMentionId LONG,  finderUserName TEXT default '' ,  followFlag INTEGER,  likeInfo BLOB,  thankInfo BLOB,  businessType INTEGER default '0' ,  finderIdentity BLOB,  sourceType INTEGER default '0' ,  mentionSubtype INTEGER default '0' ,  followReason BLOB,  orderCount INTEGER default '0' ,  interactionCount INTEGER default '0' ,  memberProviderFinderusername TEXT,  forceUseContent INTEGER default '0' ,  rootCommentId LONG default '0' ,  svrReportInfo TEXT,  thankIconType INTEGER default '0' ,  help_promotion_info BLOB,  svrMention BLOB,  isSilentMention INTEGER default '0' ,  silentMentionEntityId TEXT,  aggregateTitle TEXT,  commentContentType INTEGER default '0' ,  commentContentInfo BLOB,  jumpType INTEGER default '0' ,  jumpInfo BLOB,  reply_comment_id LONG default '0' ";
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
            if (F1 == iHashCode) {
                try {
                    this.field_headUrl = cursor.getString(i16);
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_nickname = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_createTime = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_thumbUrl = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_id = cursor.getLong(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_objectId = cursor.getLong(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_commentId = cursor.getLong(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_refContent = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_extFlag = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_mediaType = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_description = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_notify = (oc2) new oc2().parseFrom(blob);
                    }
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_replayUsername = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_replayNickname = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_objectNonceId = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_userVersion = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_username = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_contact = (FinderContact) new FinderContact().parseFrom(blob2);
                    }
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253484a2 == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_replyContact = (FinderContact) new FinderContact().parseFrom(blob3);
                    }
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253485b2 == iHashCode) {
                try {
                    byte[] blob4 = cursor.getBlob(i16);
                    if (blob4 != null && blob4.length > 0) {
                        this.field_aggregatedContacts = (r82) new r82().parseFrom(blob4);
                    }
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253486c2 == iHashCode) {
                try {
                    this.field_followExpireTime = cursor.getLong(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253487d2 == iHashCode) {
                try {
                    this.field_clientMsgId = cursor.getString(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253488e2 == iHashCode) {
                try {
                    this.field_followId = cursor.getLong(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253489f2 == iHashCode) {
                try {
                    this.field_objectType = cursor.getLong(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253490g2 == iHashCode) {
                try {
                    this.field_refVideoObjectId = cursor.getLong(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253491h2 == iHashCode) {
                try {
                    this.field_refVideoObjectNonceId = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253492i2 == iHashCode) {
                try {
                    this.field_likeId = cursor.getLong(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253493j2 == iHashCode) {
                try {
                    this.field_fansId = cursor.getLong(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253494k2 == iHashCode) {
                try {
                    byte[] blob5 = cursor.getBlob(i16);
                    if (blob5 != null && blob5.length > 0) {
                        this.field_authorContact = (FinderContact) new FinderContact().parseFrom(blob5);
                    }
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253495l2 == iHashCode) {
                try {
                    this.field_likeType = cursor.getInt(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253496m2 == iHashCode) {
                try {
                    byte[] blob6 = cursor.getBlob(i16);
                    if (blob6 != null && blob6.length > 0) {
                        this.field_commentMentionedUser = (ht0) new ht0().parseFrom(blob6);
                    }
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253497n2 == iHashCode) {
                try {
                    this.field_relationType = cursor.getInt(i16);
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253498o2 == iHashCode) {
                try {
                    byte[] blob7 = cursor.getBlob(i16);
                    if (blob7 != null && blob7.length > 0) {
                        this.field_extInfo = (v82) new v82().parseFrom(blob7);
                    }
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253499p2 == iHashCode) {
                try {
                    this.field_svrMentionId = cursor.getLong(i16);
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253500q2 == iHashCode) {
                try {
                    this.field_finderUserName = cursor.getString(i16);
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253501r2 == iHashCode) {
                try {
                    this.field_followFlag = cursor.getInt(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253502s2 == iHashCode) {
                try {
                    byte[] blob8 = cursor.getBlob(i16);
                    if (blob8 != null && blob8.length > 0) {
                        this.field_likeInfo = (hw3) new hw3().parseFrom(blob8);
                    }
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253503t2 == iHashCode) {
                try {
                    byte[] blob9 = cursor.getBlob(i16);
                    if (blob9 != null && blob9.length > 0) {
                        this.field_thankInfo = (x82) new x82().parseFrom(blob9);
                    }
                } catch (Throwable th46) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253504u2 == iHashCode) {
                try {
                    this.field_businessType = cursor.getInt(i16);
                } catch (Throwable th47) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253505v2 == iHashCode) {
                try {
                    byte[] blob10 = cursor.getBlob(i16);
                    if (blob10 != null && blob10.length > 0) {
                        this.field_finderIdentity = (l61) new l61().parseFrom(blob10);
                    }
                } catch (Throwable th48) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253506w2 == iHashCode) {
                try {
                    this.field_sourceType = cursor.getInt(i16);
                } catch (Throwable th49) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th49, "convertFrom %s", columnNames[i16]);
                    String str44 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253507x2 == iHashCode) {
                try {
                    this.field_mentionSubtype = cursor.getInt(i16);
                } catch (Throwable th50) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th50, "convertFrom %s", columnNames[i16]);
                    String str45 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253508y2 == iHashCode) {
                try {
                    byte[] blob11 = cursor.getBlob(i16);
                    if (blob11 != null && blob11.length > 0) {
                        this.field_followReason = (ey0) new ey0().parseFrom(blob11);
                    }
                } catch (Throwable th51) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th51, "convertFrom %s", columnNames[i16]);
                    String str46 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253509z2 == iHashCode) {
                try {
                    this.field_orderCount = cursor.getInt(i16);
                } catch (Throwable th52) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th52, "convertFrom %s", columnNames[i16]);
                    String str47 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A2 == iHashCode) {
                try {
                    this.field_interactionCount = cursor.getInt(i16);
                } catch (Throwable th53) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th53, "convertFrom %s", columnNames[i16]);
                    String str48 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B2 == iHashCode) {
                try {
                    this.field_memberProviderFinderusername = cursor.getString(i16);
                } catch (Throwable th54) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th54, "convertFrom %s", columnNames[i16]);
                    String str49 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C2 == iHashCode) {
                try {
                    this.field_forceUseContent = cursor.getInt(i16);
                } catch (Throwable th55) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th55, "convertFrom %s", columnNames[i16]);
                    String str50 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D2 == iHashCode) {
                try {
                    this.field_rootCommentId = cursor.getLong(i16);
                } catch (Throwable th56) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th56, "convertFrom %s", columnNames[i16]);
                    String str51 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E2 == iHashCode) {
                try {
                    this.field_svrReportInfo = cursor.getString(i16);
                } catch (Throwable th57) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th57, "convertFrom %s", columnNames[i16]);
                    String str52 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F2 == iHashCode) {
                try {
                    this.field_thankIconType = cursor.getInt(i16);
                } catch (Throwable th58) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th58, "convertFrom %s", columnNames[i16]);
                    String str53 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G2 == iHashCode) {
                try {
                    byte[] blob12 = cursor.getBlob(i16);
                    if (blob12 != null && blob12.length > 0) {
                        this.field_help_promotion_info = (u51) new u51().parseFrom(blob12);
                    }
                } catch (Throwable th59) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th59, "convertFrom %s", columnNames[i16]);
                    String str54 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H2 == iHashCode) {
                try {
                    byte[] blob13 = cursor.getBlob(i16);
                    if (blob13 != null && blob13.length > 0) {
                        this.field_svrMention = (p82) new p82().parseFrom(blob13);
                    }
                } catch (Throwable th60) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th60, "convertFrom %s", columnNames[i16]);
                    String str55 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I2 == iHashCode) {
                try {
                    this.field_isSilentMention = cursor.getInt(i16);
                } catch (Throwable th61) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th61, "convertFrom %s", columnNames[i16]);
                    String str56 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J2 == iHashCode) {
                try {
                    this.field_silentMentionEntityId = cursor.getString(i16);
                } catch (Throwable th62) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th62, "convertFrom %s", columnNames[i16]);
                    String str57 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K2 == iHashCode) {
                try {
                    this.field_aggregateTitle = cursor.getString(i16);
                } catch (Throwable th63) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th63, "convertFrom %s", columnNames[i16]);
                    String str58 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L2 == iHashCode) {
                try {
                    this.field_commentContentType = cursor.getInt(i16);
                } catch (Throwable th64) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th64, "convertFrom %s", columnNames[i16]);
                    String str59 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M2 == iHashCode) {
                try {
                    byte[] blob14 = cursor.getBlob(i16);
                    if (blob14 != null && blob14.length > 0) {
                        this.field_commentContentInfo = (z20) new z20().parseFrom(blob14);
                    }
                } catch (Throwable th65) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th65, "convertFrom %s", columnNames[i16]);
                    String str60 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N2 == iHashCode) {
                try {
                    this.field_jumpType = cursor.getInt(i16);
                } catch (Throwable th66) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th66, "convertFrom %s", columnNames[i16]);
                    String str61 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O2 == iHashCode) {
                try {
                    byte[] blob15 = cursor.getBlob(i16);
                    if (blob15 != null && blob15.length > 0) {
                        this.field_jumpInfo = (FinderJumpInfo) new FinderJumpInfo().parseFrom(blob15);
                    }
                } catch (Throwable th67) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th67, "convertFrom %s", columnNames[i16]);
                    String str62 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P2 == iHashCode) {
                try {
                    this.field_reply_comment_id = cursor.getLong(i16);
                } catch (Throwable th68) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderDbMention", th68, "convertFrom %s", columnNames[i16]);
                    String str63 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253511d) {
            contentValues.put("headUrl", this.field_headUrl);
        }
        if (this.f253512e) {
            contentValues.put("nickname", this.field_nickname);
        }
        if (this.f253513f) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f253514g) {
            contentValues.put("content", this.field_content);
        }
        if (this.f253515h) {
            contentValues.put("createTime", Integer.valueOf(this.field_createTime));
        }
        if (this.f253516i) {
            contentValues.put("thumbUrl", this.field_thumbUrl);
        }
        if (this.f253518m) {
            contentValues.put(d4.COL_ID, Long.valueOf(this.field_id));
        }
        if (this.f253519n) {
            contentValues.put("objectId", Long.valueOf(this.field_objectId));
        }
        if (this.f253520o) {
            contentValues.put("commentId", Long.valueOf(this.field_commentId));
        }
        if (this.f253521p) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
        }
        if (this.f253524q) {
            contentValues.put("refContent", this.field_refContent);
        }
        if (this.f253526r) {
            contentValues.put("extFlag", Integer.valueOf(this.field_extFlag));
        }
        if (this.f253528s) {
            contentValues.put("mediaType", Integer.valueOf(this.field_mediaType));
        }
        if (this.f253530t) {
            contentValues.put("description", this.field_description);
        }
        if (this.f253532u) {
            oc2 oc2Var = this.field_notify;
            if (oc2Var != null) {
                try {
                    contentValues.put("notify", oc2Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e16.getMessage(), null);
                }
            } else {
                contentValues.put("notify", (byte[]) null);
            }
        }
        if (this.f253534v) {
            contentValues.put("replayUsername", this.field_replayUsername);
        }
        if (this.f253536w) {
            contentValues.put("replayNickname", this.field_replayNickname);
        }
        if (this.f253538x) {
            contentValues.put("objectNonceId", this.field_objectNonceId);
        }
        if (this.f253541y) {
            contentValues.put("userVersion", Integer.valueOf(this.field_userVersion));
        }
        if (this.f253544z) {
            contentValues.put(d4.COL_USERNAME, this.field_username);
        }
        if (this.A) {
            FinderContact finderContact = this.field_contact;
            if (finderContact != null) {
                try {
                    contentValues.put("contact", finderContact.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e17.getMessage(), null);
                }
            } else {
                contentValues.put("contact", (byte[]) null);
            }
        }
        if (this.B) {
            FinderContact finderContact2 = this.field_replyContact;
            if (finderContact2 != null) {
                try {
                    contentValues.put("replyContact", finderContact2.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e18.getMessage(), null);
                }
            } else {
                contentValues.put("replyContact", (byte[]) null);
            }
        }
        if (this.C) {
            r82 r82Var = this.field_aggregatedContacts;
            if (r82Var != null) {
                try {
                    contentValues.put("aggregatedContacts", r82Var.toByteArray());
                } catch (IOException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e19.getMessage(), null);
                }
            } else {
                contentValues.put("aggregatedContacts", (byte[]) null);
            }
        }
        if (this.D) {
            contentValues.put("followExpireTime", Long.valueOf(this.field_followExpireTime));
        }
        if (this.E) {
            contentValues.put("clientMsgId", this.field_clientMsgId);
        }
        if (this.F) {
            contentValues.put("followId", Long.valueOf(this.field_followId));
        }
        if (this.G) {
            contentValues.put("objectType", Long.valueOf(this.field_objectType));
        }
        if (this.H) {
            contentValues.put("refVideoObjectId", Long.valueOf(this.field_refVideoObjectId));
        }
        if (this.I) {
            contentValues.put("refVideoObjectNonceId", this.field_refVideoObjectNonceId);
        }
        if (this.f253510J) {
            contentValues.put("likeId", Long.valueOf(this.field_likeId));
        }
        if (this.K) {
            contentValues.put("fansId", Long.valueOf(this.field_fansId));
        }
        if (this.L) {
            FinderContact finderContact3 = this.field_authorContact;
            if (finderContact3 != null) {
                try {
                    contentValues.put("authorContact", finderContact3.toByteArray());
                } catch (IOException e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e26.getMessage(), null);
                }
            } else {
                contentValues.put("authorContact", (byte[]) null);
            }
        }
        if (this.M) {
            contentValues.put("likeType", Integer.valueOf(this.field_likeType));
        }
        if (this.N) {
            ht0 ht0Var = this.field_commentMentionedUser;
            if (ht0Var != null) {
                try {
                    contentValues.put("commentMentionedUser", ht0Var.toByteArray());
                } catch (IOException e27) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e27.getMessage(), null);
                }
            } else {
                contentValues.put("commentMentionedUser", (byte[]) null);
            }
        }
        if (this.P) {
            contentValues.put("relationType", Integer.valueOf(this.field_relationType));
        }
        if (this.Q) {
            v82 v82Var = this.field_extInfo;
            if (v82Var != null) {
                try {
                    contentValues.put("extInfo", v82Var.toByteArray());
                } catch (IOException e28) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e28.getMessage(), null);
                }
            } else {
                contentValues.put("extInfo", (byte[]) null);
            }
        }
        if (this.R) {
            contentValues.put("svrMentionId", Long.valueOf(this.field_svrMentionId));
        }
        if (this.field_finderUserName == null) {
            this.field_finderUserName = "";
        }
        if (this.S) {
            contentValues.put("finderUserName", this.field_finderUserName);
        }
        if (this.T) {
            contentValues.put("followFlag", Integer.valueOf(this.field_followFlag));
        }
        if (this.U) {
            hw3 hw3Var = this.field_likeInfo;
            if (hw3Var != null) {
                try {
                    contentValues.put("likeInfo", hw3Var.toByteArray());
                } catch (IOException e29) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e29.getMessage(), null);
                }
            } else {
                contentValues.put("likeInfo", (byte[]) null);
            }
        }
        if (this.V) {
            x82 x82Var = this.field_thankInfo;
            if (x82Var != null) {
                try {
                    contentValues.put("thankInfo", x82Var.toByteArray());
                } catch (IOException e36) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e36.getMessage(), null);
                }
            } else {
                contentValues.put("thankInfo", (byte[]) null);
            }
        }
        if (this.W) {
            contentValues.put("businessType", Integer.valueOf(this.field_businessType));
        }
        if (this.X) {
            l61 l61Var = this.field_finderIdentity;
            if (l61Var != null) {
                try {
                    contentValues.put("finderIdentity", l61Var.toByteArray());
                } catch (IOException e37) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e37.getMessage(), null);
                }
            } else {
                contentValues.put("finderIdentity", (byte[]) null);
            }
        }
        if (this.Y) {
            contentValues.put("sourceType", Integer.valueOf(this.field_sourceType));
        }
        if (this.Z) {
            contentValues.put("mentionSubtype", Integer.valueOf(this.field_mentionSubtype));
        }
        if (this.f253522p0) {
            ey0 ey0Var = this.field_followReason;
            if (ey0Var != null) {
                try {
                    contentValues.put("followReason", ey0Var.toByteArray());
                } catch (IOException e38) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e38.getMessage(), null);
                }
            } else {
                contentValues.put("followReason", (byte[]) null);
            }
        }
        if (this.f253539x0) {
            contentValues.put("orderCount", Integer.valueOf(this.field_orderCount));
        }
        if (this.f253542y0) {
            contentValues.put("interactionCount", Integer.valueOf(this.field_interactionCount));
        }
        if (this.f253517l1) {
            contentValues.put("memberProviderFinderusername", this.field_memberProviderFinderusername);
        }
        if (this.f253523p1) {
            contentValues.put("forceUseContent", Integer.valueOf(this.field_forceUseContent));
        }
        if (this.f253525q1) {
            contentValues.put("rootCommentId", Long.valueOf(this.field_rootCommentId));
        }
        if (this.f253527r1) {
            contentValues.put("svrReportInfo", this.field_svrReportInfo);
        }
        if (this.f253529s1) {
            contentValues.put("thankIconType", Integer.valueOf(this.field_thankIconType));
        }
        if (this.f253531t1) {
            u51 u51Var = this.field_help_promotion_info;
            if (u51Var != null) {
                try {
                    contentValues.put("help_promotion_info", u51Var.toByteArray());
                } catch (IOException e39) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e39.getMessage(), null);
                }
            } else {
                contentValues.put("help_promotion_info", (byte[]) null);
            }
        }
        if (this.f253533u1) {
            p82 p82Var = this.field_svrMention;
            if (p82Var != null) {
                try {
                    contentValues.put("svrMention", p82Var.toByteArray());
                } catch (IOException e46) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e46.getMessage(), null);
                }
            } else {
                contentValues.put("svrMention", (byte[]) null);
            }
        }
        if (this.f253535v1) {
            contentValues.put("isSilentMention", Integer.valueOf(this.field_isSilentMention));
        }
        if (this.f253537w1) {
            contentValues.put("silentMentionEntityId", this.field_silentMentionEntityId);
        }
        if (this.f253540x1) {
            contentValues.put("aggregateTitle", this.field_aggregateTitle);
        }
        if (this.f253543y1) {
            contentValues.put("commentContentType", Integer.valueOf(this.field_commentContentType));
        }
        if (this.f253545z1) {
            z20 z20Var = this.field_commentContentInfo;
            if (z20Var != null) {
                try {
                    contentValues.put("commentContentInfo", z20Var.toByteArray());
                } catch (IOException e47) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e47.getMessage(), null);
                }
            } else {
                contentValues.put("commentContentInfo", (byte[]) null);
            }
        }
        if (this.A1) {
            contentValues.put("jumpType", Integer.valueOf(this.field_jumpType));
        }
        if (this.B1) {
            FinderJumpInfo finderJumpInfo = this.field_jumpInfo;
            if (finderJumpInfo != null) {
                try {
                    contentValues.put("jumpInfo", finderJumpInfo.toByteArray());
                } catch (IOException e48) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e48.getMessage(), null);
                }
            } else {
                contentValues.put("jumpInfo", (byte[]) null);
            }
        }
        if (this.C1) {
            contentValues.put("reply_comment_id", Long.valueOf(this.field_reply_comment_id));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderDbMention ( ");
        ht4.e0 e0Var = R2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : E1) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderDbMention", "createTableSql %s", str2);
            i0Var.i("FinderDbMention", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderDbMention", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderDbMention", "updateTableSql %s", str3);
            i0Var.i("FinderDbMention", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderDbMention", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return R2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return S2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return D1;
    }

    @Override // ht4.f0
    public String getTableName() {
        return D1.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("headUrl")) {
            this.field_headUrl = contentValues.getAsString("headUrl");
            if (z16) {
                this.f253511d = true;
            }
        }
        if (contentValues.containsKey("nickname")) {
            this.field_nickname = contentValues.getAsString("nickname");
            if (z16) {
                this.f253512e = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f253513f = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f253514g = true;
            }
        }
        if (contentValues.containsKey("createTime")) {
            this.field_createTime = contentValues.getAsInteger("createTime").intValue();
            if (z16) {
                this.f253515h = true;
            }
        }
        if (contentValues.containsKey("thumbUrl")) {
            this.field_thumbUrl = contentValues.getAsString("thumbUrl");
            if (z16) {
                this.f253516i = true;
            }
        }
        if (contentValues.containsKey(d4.COL_ID)) {
            this.field_id = contentValues.getAsLong(d4.COL_ID).longValue();
            if (z16) {
                this.f253518m = true;
            }
        }
        if (contentValues.containsKey("objectId")) {
            this.field_objectId = contentValues.getAsLong("objectId").longValue();
            if (z16) {
                this.f253519n = true;
            }
        }
        if (contentValues.containsKey("commentId")) {
            this.field_commentId = contentValues.getAsLong("commentId").longValue();
            if (z16) {
                this.f253520o = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f253521p = true;
            }
        }
        if (contentValues.containsKey("refContent")) {
            this.field_refContent = contentValues.getAsString("refContent");
            if (z16) {
                this.f253524q = true;
            }
        }
        if (contentValues.containsKey("extFlag")) {
            this.field_extFlag = contentValues.getAsInteger("extFlag").intValue();
            if (z16) {
                this.f253526r = true;
            }
        }
        if (contentValues.containsKey("mediaType")) {
            this.field_mediaType = contentValues.getAsInteger("mediaType").intValue();
            if (z16) {
                this.f253528s = true;
            }
        }
        if (contentValues.containsKey("description")) {
            this.field_description = contentValues.getAsString("description");
            if (z16) {
                this.f253530t = true;
            }
        }
        if (contentValues.containsKey("notify")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("notify");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_notify = (oc2) new oc2().parseFrom(asByteArray);
                    if (z16) {
                        this.f253532u = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("replayUsername")) {
            this.field_replayUsername = contentValues.getAsString("replayUsername");
            if (z16) {
                this.f253534v = true;
            }
        }
        if (contentValues.containsKey("replayNickname")) {
            this.field_replayNickname = contentValues.getAsString("replayNickname");
            if (z16) {
                this.f253536w = true;
            }
        }
        if (contentValues.containsKey("objectNonceId")) {
            this.field_objectNonceId = contentValues.getAsString("objectNonceId");
            if (z16) {
                this.f253538x = true;
            }
        }
        if (contentValues.containsKey("userVersion")) {
            this.field_userVersion = contentValues.getAsInteger("userVersion").intValue();
            if (z16) {
                this.f253541y = true;
            }
        }
        if (contentValues.containsKey(d4.COL_USERNAME)) {
            this.field_username = contentValues.getAsString(d4.COL_USERNAME);
            if (z16) {
                this.f253544z = true;
            }
        }
        if (contentValues.containsKey("contact")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("contact");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_contact = (FinderContact) new FinderContact().parseFrom(asByteArray2);
                    if (z16) {
                        this.A = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("replyContact")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("replyContact");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_replyContact = (FinderContact) new FinderContact().parseFrom(asByteArray3);
                    if (z16) {
                        this.B = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("aggregatedContacts")) {
            try {
                byte[] asByteArray4 = contentValues.getAsByteArray("aggregatedContacts");
                if (asByteArray4 != null && asByteArray4.length > 0) {
                    this.field_aggregatedContacts = (r82) new r82().parseFrom(asByteArray4);
                    if (z16) {
                        this.C = true;
                    }
                }
            } catch (IOException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e19.getMessage(), null);
            }
        }
        if (contentValues.containsKey("followExpireTime")) {
            this.field_followExpireTime = contentValues.getAsLong("followExpireTime").longValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("clientMsgId")) {
            this.field_clientMsgId = contentValues.getAsString("clientMsgId");
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("followId")) {
            this.field_followId = contentValues.getAsLong("followId").longValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("objectType")) {
            this.field_objectType = contentValues.getAsLong("objectType").longValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("refVideoObjectId")) {
            this.field_refVideoObjectId = contentValues.getAsLong("refVideoObjectId").longValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("refVideoObjectNonceId")) {
            this.field_refVideoObjectNonceId = contentValues.getAsString("refVideoObjectNonceId");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("likeId")) {
            this.field_likeId = contentValues.getAsLong("likeId").longValue();
            if (z16) {
                this.f253510J = true;
            }
        }
        if (contentValues.containsKey("fansId")) {
            this.field_fansId = contentValues.getAsLong("fansId").longValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("authorContact")) {
            try {
                byte[] asByteArray5 = contentValues.getAsByteArray("authorContact");
                if (asByteArray5 != null && asByteArray5.length > 0) {
                    this.field_authorContact = (FinderContact) new FinderContact().parseFrom(asByteArray5);
                    if (z16) {
                        this.L = true;
                    }
                }
            } catch (IOException e26) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e26.getMessage(), null);
            }
        }
        if (contentValues.containsKey("likeType")) {
            this.field_likeType = contentValues.getAsInteger("likeType").intValue();
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("commentMentionedUser")) {
            try {
                byte[] asByteArray6 = contentValues.getAsByteArray("commentMentionedUser");
                if (asByteArray6 != null && asByteArray6.length > 0) {
                    this.field_commentMentionedUser = (ht0) new ht0().parseFrom(asByteArray6);
                    if (z16) {
                        this.N = true;
                    }
                }
            } catch (IOException e27) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e27.getMessage(), null);
            }
        }
        if (contentValues.containsKey("relationType")) {
            this.field_relationType = contentValues.getAsInteger("relationType").intValue();
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("extInfo")) {
            try {
                byte[] asByteArray7 = contentValues.getAsByteArray("extInfo");
                if (asByteArray7 != null && asByteArray7.length > 0) {
                    this.field_extInfo = (v82) new v82().parseFrom(asByteArray7);
                    if (z16) {
                        this.Q = true;
                    }
                }
            } catch (IOException e28) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e28.getMessage(), null);
            }
        }
        if (contentValues.containsKey("svrMentionId")) {
            this.field_svrMentionId = contentValues.getAsLong("svrMentionId").longValue();
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("finderUserName")) {
            this.field_finderUserName = contentValues.getAsString("finderUserName");
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("followFlag")) {
            this.field_followFlag = contentValues.getAsInteger("followFlag").intValue();
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("likeInfo")) {
            try {
                byte[] asByteArray8 = contentValues.getAsByteArray("likeInfo");
                if (asByteArray8 != null && asByteArray8.length > 0) {
                    this.field_likeInfo = (hw3) new hw3().parseFrom(asByteArray8);
                    if (z16) {
                        this.U = true;
                    }
                }
            } catch (IOException e29) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e29.getMessage(), null);
            }
        }
        if (contentValues.containsKey("thankInfo")) {
            try {
                byte[] asByteArray9 = contentValues.getAsByteArray("thankInfo");
                if (asByteArray9 != null && asByteArray9.length > 0) {
                    this.field_thankInfo = (x82) new x82().parseFrom(asByteArray9);
                    if (z16) {
                        this.V = true;
                    }
                }
            } catch (IOException e36) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e36.getMessage(), null);
            }
        }
        if (contentValues.containsKey("businessType")) {
            this.field_businessType = contentValues.getAsInteger("businessType").intValue();
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("finderIdentity")) {
            try {
                byte[] asByteArray10 = contentValues.getAsByteArray("finderIdentity");
                if (asByteArray10 != null && asByteArray10.length > 0) {
                    this.field_finderIdentity = (l61) new l61().parseFrom(asByteArray10);
                    if (z16) {
                        this.X = true;
                    }
                }
            } catch (IOException e37) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e37.getMessage(), null);
            }
        }
        if (contentValues.containsKey("sourceType")) {
            this.field_sourceType = contentValues.getAsInteger("sourceType").intValue();
            if (z16) {
                this.Y = true;
            }
        }
        if (contentValues.containsKey("mentionSubtype")) {
            this.field_mentionSubtype = contentValues.getAsInteger("mentionSubtype").intValue();
            if (z16) {
                this.Z = true;
            }
        }
        if (contentValues.containsKey("followReason")) {
            try {
                byte[] asByteArray11 = contentValues.getAsByteArray("followReason");
                if (asByteArray11 != null && asByteArray11.length > 0) {
                    this.field_followReason = (ey0) new ey0().parseFrom(asByteArray11);
                    if (z16) {
                        this.f253522p0 = true;
                    }
                }
            } catch (IOException e38) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e38.getMessage(), null);
            }
        }
        if (contentValues.containsKey("orderCount")) {
            this.field_orderCount = contentValues.getAsInteger("orderCount").intValue();
            if (z16) {
                this.f253539x0 = true;
            }
        }
        if (contentValues.containsKey("interactionCount")) {
            this.field_interactionCount = contentValues.getAsInteger("interactionCount").intValue();
            if (z16) {
                this.f253542y0 = true;
            }
        }
        if (contentValues.containsKey("memberProviderFinderusername")) {
            this.field_memberProviderFinderusername = contentValues.getAsString("memberProviderFinderusername");
            if (z16) {
                this.f253517l1 = true;
            }
        }
        if (contentValues.containsKey("forceUseContent")) {
            this.field_forceUseContent = contentValues.getAsInteger("forceUseContent").intValue();
            if (z16) {
                this.f253523p1 = true;
            }
        }
        if (contentValues.containsKey("rootCommentId")) {
            this.field_rootCommentId = contentValues.getAsLong("rootCommentId").longValue();
            if (z16) {
                this.f253525q1 = true;
            }
        }
        if (contentValues.containsKey("svrReportInfo")) {
            this.field_svrReportInfo = contentValues.getAsString("svrReportInfo");
            if (z16) {
                this.f253527r1 = true;
            }
        }
        if (contentValues.containsKey("thankIconType")) {
            this.field_thankIconType = contentValues.getAsInteger("thankIconType").intValue();
            if (z16) {
                this.f253529s1 = true;
            }
        }
        if (contentValues.containsKey("help_promotion_info")) {
            try {
                byte[] asByteArray12 = contentValues.getAsByteArray("help_promotion_info");
                if (asByteArray12 != null && asByteArray12.length > 0) {
                    this.field_help_promotion_info = (u51) new u51().parseFrom(asByteArray12);
                    if (z16) {
                        this.f253531t1 = true;
                    }
                }
            } catch (IOException e39) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e39.getMessage(), null);
            }
        }
        if (contentValues.containsKey("svrMention")) {
            try {
                byte[] asByteArray13 = contentValues.getAsByteArray("svrMention");
                if (asByteArray13 != null && asByteArray13.length > 0) {
                    this.field_svrMention = (p82) new p82().parseFrom(asByteArray13);
                    if (z16) {
                        this.f253533u1 = true;
                    }
                }
            } catch (IOException e46) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e46.getMessage(), null);
            }
        }
        if (contentValues.containsKey("isSilentMention")) {
            this.field_isSilentMention = contentValues.getAsInteger("isSilentMention").intValue();
            if (z16) {
                this.f253535v1 = true;
            }
        }
        if (contentValues.containsKey("silentMentionEntityId")) {
            this.field_silentMentionEntityId = contentValues.getAsString("silentMentionEntityId");
            if (z16) {
                this.f253537w1 = true;
            }
        }
        if (contentValues.containsKey("aggregateTitle")) {
            this.field_aggregateTitle = contentValues.getAsString("aggregateTitle");
            if (z16) {
                this.f253540x1 = true;
            }
        }
        if (contentValues.containsKey("commentContentType")) {
            this.field_commentContentType = contentValues.getAsInteger("commentContentType").intValue();
            if (z16) {
                this.f253543y1 = true;
            }
        }
        if (contentValues.containsKey("commentContentInfo")) {
            try {
                byte[] asByteArray14 = contentValues.getAsByteArray("commentContentInfo");
                if (asByteArray14 != null && asByteArray14.length > 0) {
                    this.field_commentContentInfo = (z20) new z20().parseFrom(asByteArray14);
                    if (z16) {
                        this.f253545z1 = true;
                    }
                }
            } catch (IOException e47) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e47.getMessage(), null);
            }
        }
        if (contentValues.containsKey("jumpType")) {
            this.field_jumpType = contentValues.getAsInteger("jumpType").intValue();
            if (z16) {
                this.A1 = true;
            }
        }
        if (contentValues.containsKey("jumpInfo")) {
            try {
                byte[] asByteArray15 = contentValues.getAsByteArray("jumpInfo");
                if (asByteArray15 != null && asByteArray15.length > 0) {
                    this.field_jumpInfo = (FinderJumpInfo) new FinderJumpInfo().parseFrom(asByteArray15);
                    if (z16) {
                        this.B1 = true;
                    }
                }
            } catch (IOException e48) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderDbMention", e48.getMessage(), null);
            }
        }
        if (contentValues.containsKey("reply_comment_id")) {
            this.field_reply_comment_id = contentValues.getAsLong("reply_comment_id").longValue();
            if (z16) {
                this.C1 = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
