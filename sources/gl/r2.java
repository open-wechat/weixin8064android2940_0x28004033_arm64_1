package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class r2 extends ht4.f0 {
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
    public static final int f252151a2;

    /* renamed from: b2 */
    public static final int f252152b2;

    /* renamed from: c2 */
    public static final int f252153c2;

    /* renamed from: d2 */
    public static final int f252154d2;

    /* renamed from: e2 */
    public static final int f252155e2;

    /* renamed from: f2 */
    public static final int f252156f2;

    /* renamed from: g2 */
    public static final int f252157g2;

    /* renamed from: h2 */
    public static final int f252158h2;

    /* renamed from: i2 */
    public static final int f252159i2;

    /* renamed from: j2 */
    public static final int f252160j2;

    /* renamed from: k2 */
    public static final int f252161k2;

    /* renamed from: l2 */
    public static final int f252162l2;

    /* renamed from: m2 */
    public static final int f252163m2;

    /* renamed from: n2 */
    public static final int f252164n2;

    /* renamed from: o2 */
    public static final int f252165o2;

    /* renamed from: p1 */
    public static final lt4.i0 f252166p1;

    /* renamed from: p2 */
    public static final ht4.e0 f252167p2;

    /* renamed from: q1 */
    public static final String[] f252168q1;

    /* renamed from: q2 */
    public static final kt4.e f252169q2;

    /* renamed from: r1 */
    public static final int f252170r1;

    /* renamed from: s1 */
    public static final int f252171s1;

    /* renamed from: t1 */
    public static final int f252172t1;

    /* renamed from: u1 */
    public static final int f252173u1;

    /* renamed from: v1 */
    public static final int f252174v1;

    /* renamed from: w1 */
    public static final int f252175w1;

    /* renamed from: x1 */
    public static final int f252176x1;

    /* renamed from: y1 */
    public static final int f252177y1;

    /* renamed from: z1 */
    public static final int f252178z1;
    public String field_activityid;
    public String field_aeskey;
    public String field_app_id;
    public String field_attachTextColor;
    public byte[] field_attachedEmojiMD5;
    public String field_attachedText;
    public String field_attr;
    public long field_captureEnterTime;
    public int field_captureScene;
    public int field_captureStatus;
    public int field_captureUploadCounter;
    public int field_captureUploadErrCode;
    public int field_catalog;
    public String field_cdnUrl;
    public String field_content;
    public String field_custom_meaning;
    public String field_designerID;
    public long field_emojiFlag;
    public String field_encrypturl;
    public String field_externMd5;
    public String field_externUrl;
    public String field_framesInfo;
    public String field_groupId;
    public int field_height;
    public int field_idx;
    public String field_imitateMd5;
    public long field_lastUseTime;
    public String field_lensId;
    public String field_linkId;
    public String field_md5;
    public String field_meanings;
    public String field_name;
    public int field_needupload;
    public String field_reserved1;
    public String field_reserved2;
    public int field_reserved3;
    public int field_reserved4;
    public int field_size;
    public int field_source;
    public int field_start;
    public int field_state;
    public String field_svrid;
    public int field_temp;
    public String field_thumbUrl;
    public String field_tpauthkey;
    public String field_tpurl;
    public int field_type;
    public int field_width;
    public String field_wxamMd5;

    /* renamed from: d */
    public boolean f252180d = true;

    /* renamed from: e */
    public boolean f252181e = true;

    /* renamed from: f */
    public boolean f252182f = true;

    /* renamed from: g */
    public boolean f252183g = true;

    /* renamed from: h */
    public boolean f252184h = true;

    /* renamed from: i */
    public boolean f252185i = true;

    /* renamed from: m */
    public boolean f252187m = true;

    /* renamed from: n */
    public boolean f252188n = true;

    /* renamed from: o */
    public boolean f252189o = true;

    /* renamed from: p */
    public boolean f252190p = true;

    /* renamed from: q */
    public boolean f252192q = true;

    /* renamed from: r */
    public boolean f252193r = true;

    /* renamed from: s */
    public boolean f252194s = true;

    /* renamed from: t */
    public boolean f252195t = true;

    /* renamed from: u */
    public boolean f252196u = true;

    /* renamed from: v */
    public boolean f252197v = true;

    /* renamed from: w */
    public boolean f252198w = true;

    /* renamed from: x */
    public boolean f252199x = true;

    /* renamed from: y */
    public boolean f252201y = true;

    /* renamed from: z */
    public boolean f252203z = true;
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
    public boolean f252179J = true;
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
    public boolean f252191p0 = true;

    /* renamed from: x0 */
    public boolean f252200x0 = true;

    /* renamed from: y0 */
    public boolean f252202y0 = true;

    /* renamed from: l1 */
    public boolean f252186l1 = true;

    static {
        lt4.i0 i0Var = new lt4.i0("EmojiInfo");
        f252166p1 = i0Var;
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
        f252168q1 = new String[]{"CREATE INDEX IF NOT EXISTS emojiGroupIndex ON EmojiInfo(catalog)"};
        f252170r1 = 107902;
        f252171s1 = 109833162;
        f252172t1 = 555704345;
        f252173u1 = 3575610;
        f252174v1 = 3530753;
        f252175w1 = 109757538;
        f252176x1 = 109757585;
        f252177y1 = 3373707;
        f252178z1 = 951530617;
        A1 = 2022955529;
        B1 = 2022955530;
        C1 = 2022955531;
        D1 = 2022955532;
        E1 = -1411074055;
        F1 = 293428218;
        G1 = 1736147326;
        H1 = -253322636;
        I1 = 104125;
        J1 = 3556308;
        K1 = -896505829;
        L1 = -363311593;
        M1 = -28946106;
        N1 = 1566917561;
        O1 = -1364966910;
        P1 = -1512620822;
        Q1 = -1421131984;
        R1 = 113126854;
        S1 = -1221029593;
        T1 = -609031761;
        U1 = -609039938;
        V1 = 2048620650;
        W1 = 110581107;
        X1 = 2063396283;
        Y1 = 1767159665;
        Z1 = -1664826127;
        f252151a2 = 1961195224;
        f252152b2 = -212895428;
        f252153c2 = -1828144229;
        f252154d2 = 1581142539;
        f252155e2 = -275695851;
        f252156f2 = -1555904225;
        f252157g2 = -1106353479;
        f252158h2 = 1822793073;
        f252159i2 = 755498214;
        f252160j2 = 3004913;
        f252161k2 = -1102667083;
        f252162l2 = -981791210;
        f252163m2 = 411788079;
        f252164n2 = 1686003922;
        f252165o2 = 108705909;
        f252167p2 = initAutoDBInfo(r2.class);
        f252169q2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[49];
        String[] strArr = new String[50];
        e0Var.f264827c = strArr;
        strArr[0] = "md5";
        e0Var.f264828d.put("md5", "TEXT PRIMARY KEY  COLLATE NOCASE ");
        e0Var.f264826b = "md5";
        e0Var.f264827c[1] = "svrid";
        e0Var.f264828d.put("svrid", "TEXT");
        e0Var.f264827c[2] = "catalog";
        e0Var.f264828d.put("catalog", "INTEGER");
        e0Var.f264827c[3] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[4] = "size";
        e0Var.f264828d.put("size", "INTEGER");
        e0Var.f264827c[5] = "start";
        e0Var.f264828d.put("start", "INTEGER");
        e0Var.f264827c[6] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[7] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "TEXT");
        e0Var.f264827c[8] = "content";
        e0Var.f264828d.put("content", "TEXT");
        e0Var.f264827c[9] = "reserved1";
        e0Var.f264828d.put("reserved1", "TEXT");
        e0Var.f264827c[10] = "reserved2";
        e0Var.f264828d.put("reserved2", "TEXT");
        e0Var.f264827c[11] = "reserved3";
        e0Var.f264828d.put("reserved3", "INTEGER");
        e0Var.f264827c[12] = "reserved4";
        e0Var.f264828d.put("reserved4", "INTEGER");
        e0Var.f264827c[13] = ConstantsKinda.INTENT_LITEAPP_APPID;
        e0Var.f264828d.put(ConstantsKinda.INTENT_LITEAPP_APPID, "TEXT");
        e0Var.f264827c[14] = "groupId";
        e0Var.f264828d.put("groupId", "TEXT default '' ");
        e0Var.f264827c[15] = "lastUseTime";
        e0Var.f264828d.put("lastUseTime", "LONG");
        e0Var.f264827c[16] = "framesInfo";
        e0Var.f264828d.put("framesInfo", "TEXT default '' ");
        e0Var.f264827c[17] = "idx";
        e0Var.f264828d.put("idx", "INTEGER default '0' ");
        e0Var.f264827c[18] = "temp";
        e0Var.f264828d.put("temp", "INTEGER default '0' ");
        e0Var.f264827c[19] = oa.b.SOURCE;
        e0Var.f264828d.put(oa.b.SOURCE, "INTEGER default '0' ");
        e0Var.f264827c[20] = "needupload";
        e0Var.f264828d.put("needupload", "INTEGER default '0' ");
        e0Var.f264827c[21] = "designerID";
        e0Var.f264828d.put("designerID", "TEXT");
        e0Var.f264827c[22] = "thumbUrl";
        e0Var.f264828d.put("thumbUrl", "TEXT");
        e0Var.f264827c[23] = "cdnUrl";
        e0Var.f264828d.put("cdnUrl", "TEXT");
        e0Var.f264827c[24] = "encrypturl";
        e0Var.f264828d.put("encrypturl", "TEXT");
        e0Var.f264827c[25] = "aeskey";
        e0Var.f264828d.put("aeskey", "TEXT");
        e0Var.f264827c[26] = "width";
        e0Var.f264828d.put("width", "INTEGER default '0' ");
        e0Var.f264827c[27] = "height";
        e0Var.f264828d.put("height", "INTEGER default '0' ");
        e0Var.f264827c[28] = "externUrl";
        e0Var.f264828d.put("externUrl", "TEXT");
        e0Var.f264827c[29] = "externMd5";
        e0Var.f264828d.put("externMd5", "TEXT");
        e0Var.f264827c[30] = "activityid";
        e0Var.f264828d.put("activityid", "TEXT");
        e0Var.f264827c[31] = "tpurl";
        e0Var.f264828d.put("tpurl", "TEXT");
        e0Var.f264827c[32] = "tpauthkey";
        e0Var.f264828d.put("tpauthkey", "TEXT");
        e0Var.f264827c[33] = "wxamMd5";
        e0Var.f264828d.put("wxamMd5", "TEXT");
        e0Var.f264827c[34] = "attachedText";
        e0Var.f264828d.put("attachedText", "TEXT");
        e0Var.f264827c[35] = "captureStatus";
        e0Var.f264828d.put("captureStatus", "INTEGER default '0' ");
        e0Var.f264827c[36] = "attachedEmojiMD5";
        e0Var.f264828d.put("attachedEmojiMD5", "BLOB default '' ");
        e0Var.f264827c[37] = "imitateMd5";
        e0Var.f264828d.put("imitateMd5", "TEXT");
        e0Var.f264827c[38] = "captureUploadErrCode";
        e0Var.f264828d.put("captureUploadErrCode", "INTEGER default '0' ");
        e0Var.f264827c[39] = "captureUploadCounter";
        e0Var.f264828d.put("captureUploadCounter", "INTEGER default '0' ");
        e0Var.f264827c[40] = "captureEnterTime";
        e0Var.f264828d.put("captureEnterTime", "LONG");
        e0Var.f264827c[41] = "lensId";
        e0Var.f264828d.put("lensId", "TEXT");
        e0Var.f264827c[42] = "attachTextColor";
        e0Var.f264828d.put("attachTextColor", "TEXT");
        e0Var.f264827c[43] = "captureScene";
        e0Var.f264828d.put("captureScene", "INTEGER");
        e0Var.f264827c[44] = "attr";
        e0Var.f264828d.put("attr", "TEXT");
        e0Var.f264827c[45] = "linkId";
        e0Var.f264828d.put("linkId", "TEXT");
        e0Var.f264827c[46] = "meanings";
        e0Var.f264828d.put("meanings", "TEXT");
        e0Var.f264827c[47] = "custom_meaning";
        e0Var.f264828d.put("custom_meaning", "TEXT");
        e0Var.f264827c[48] = "emojiFlag";
        e0Var.f264828d.put("emojiFlag", "LONG default '0' ");
        e0Var.f264827c[49] = "rowid";
        e0Var.f264829e = " md5 TEXT PRIMARY KEY  COLLATE NOCASE ,  svrid TEXT,  catalog INTEGER,  type INTEGER,  size INTEGER,  start INTEGER,  state INTEGER,  name TEXT,  content TEXT,  reserved1 TEXT,  reserved2 TEXT,  reserved3 INTEGER,  reserved4 INTEGER,  app_id TEXT,  groupId TEXT default '' ,  lastUseTime LONG,  framesInfo TEXT default '' ,  idx INTEGER default '0' ,  temp INTEGER default '0' ,  source INTEGER default '0' ,  needupload INTEGER default '0' ,  designerID TEXT,  thumbUrl TEXT,  cdnUrl TEXT,  encrypturl TEXT,  aeskey TEXT,  width INTEGER default '0' ,  height INTEGER default '0' ,  externUrl TEXT,  externMd5 TEXT,  activityid TEXT,  tpurl TEXT,  tpauthkey TEXT,  wxamMd5 TEXT,  attachedText TEXT,  captureStatus INTEGER default '0' ,  attachedEmojiMD5 BLOB default '' ,  imitateMd5 TEXT,  captureUploadErrCode INTEGER default '0' ,  captureUploadCounter INTEGER default '0' ,  captureEnterTime LONG,  lensId TEXT,  attachTextColor TEXT,  captureScene INTEGER,  attr TEXT,  linkId TEXT,  meanings TEXT,  custom_meaning TEXT,  emojiFlag LONG default '0' ";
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
            if (f252170r1 == iHashCode) {
                try {
                    this.field_md5 = cursor.getString(i16);
                    this.f252180d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252171s1 == iHashCode) {
                try {
                    this.field_svrid = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252172t1 == iHashCode) {
                try {
                    this.field_catalog = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252173u1 == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252174v1 == iHashCode) {
                try {
                    this.field_size = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252175w1 == iHashCode) {
                try {
                    this.field_start = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252176x1 == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252177y1 == iHashCode) {
                try {
                    this.field_name = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252178z1 == iHashCode) {
                try {
                    this.field_content = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_reserved1 = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_reserved2 = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_reserved3 = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_reserved4 = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_app_id = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_groupId = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_lastUseTime = cursor.getLong(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_framesInfo = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_idx = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_temp = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_source = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_needupload = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_designerID = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_thumbUrl = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_cdnUrl = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_encrypturl = cursor.getString(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_aeskey = cursor.getString(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_width = cursor.getInt(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_height = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_externUrl = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_externMd5 = cursor.getString(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_activityid = cursor.getString(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_tpurl = cursor.getString(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_tpauthkey = cursor.getString(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_wxamMd5 = cursor.getString(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    this.field_attachedText = cursor.getString(i16);
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252151a2 == iHashCode) {
                try {
                    this.field_captureStatus = cursor.getInt(i16);
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252152b2 == iHashCode) {
                try {
                    this.field_attachedEmojiMD5 = cursor.getBlob(i16);
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252153c2 == iHashCode) {
                try {
                    this.field_imitateMd5 = cursor.getString(i16);
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252154d2 == iHashCode) {
                try {
                    this.field_captureUploadErrCode = cursor.getInt(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252155e2 == iHashCode) {
                try {
                    this.field_captureUploadCounter = cursor.getInt(i16);
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252156f2 == iHashCode) {
                try {
                    this.field_captureEnterTime = cursor.getLong(i16);
                } catch (Throwable th46) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252157g2 == iHashCode) {
                try {
                    this.field_lensId = cursor.getString(i16);
                } catch (Throwable th47) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252158h2 == iHashCode) {
                try {
                    this.field_attachTextColor = cursor.getString(i16);
                } catch (Throwable th48) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252159i2 == iHashCode) {
                try {
                    this.field_captureScene = cursor.getInt(i16);
                } catch (Throwable th49) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th49, "convertFrom %s", columnNames[i16]);
                    String str44 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252160j2 == iHashCode) {
                try {
                    this.field_attr = cursor.getString(i16);
                } catch (Throwable th50) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th50, "convertFrom %s", columnNames[i16]);
                    String str45 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252161k2 == iHashCode) {
                try {
                    this.field_linkId = cursor.getString(i16);
                } catch (Throwable th51) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th51, "convertFrom %s", columnNames[i16]);
                    String str46 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252162l2 == iHashCode) {
                try {
                    this.field_meanings = cursor.getString(i16);
                } catch (Throwable th52) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th52, "convertFrom %s", columnNames[i16]);
                    String str47 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252163m2 == iHashCode) {
                try {
                    this.field_custom_meaning = cursor.getString(i16);
                } catch (Throwable th53) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th53, "convertFrom %s", columnNames[i16]);
                    String str48 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252164n2 == iHashCode) {
                try {
                    this.field_emojiFlag = cursor.getLong(i16);
                } catch (Throwable th54) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiInfo", th54, "convertFrom %s", columnNames[i16]);
                    String str49 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f252165o2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f252180d) {
            contentValues.put("md5", this.field_md5);
        }
        if (this.f252181e) {
            contentValues.put("svrid", this.field_svrid);
        }
        if (this.f252182f) {
            contentValues.put("catalog", Integer.valueOf(this.field_catalog));
        }
        if (this.f252183g) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f252184h) {
            contentValues.put("size", Integer.valueOf(this.field_size));
        }
        if (this.f252185i) {
            contentValues.put("start", Integer.valueOf(this.field_start));
        }
        if (this.f252187m) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f252188n) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.field_name);
        }
        if (this.f252189o) {
            contentValues.put("content", this.field_content);
        }
        if (this.f252190p) {
            contentValues.put("reserved1", this.field_reserved1);
        }
        if (this.f252192q) {
            contentValues.put("reserved2", this.field_reserved2);
        }
        if (this.f252193r) {
            contentValues.put("reserved3", Integer.valueOf(this.field_reserved3));
        }
        if (this.f252194s) {
            contentValues.put("reserved4", Integer.valueOf(this.field_reserved4));
        }
        if (this.f252195t) {
            contentValues.put(ConstantsKinda.INTENT_LITEAPP_APPID, this.field_app_id);
        }
        if (this.field_groupId == null) {
            this.field_groupId = "";
        }
        if (this.f252196u) {
            contentValues.put("groupId", this.field_groupId);
        }
        if (this.f252197v) {
            contentValues.put("lastUseTime", Long.valueOf(this.field_lastUseTime));
        }
        if (this.field_framesInfo == null) {
            this.field_framesInfo = "";
        }
        if (this.f252198w) {
            contentValues.put("framesInfo", this.field_framesInfo);
        }
        if (this.f252199x) {
            contentValues.put("idx", Integer.valueOf(this.field_idx));
        }
        if (this.f252201y) {
            contentValues.put("temp", Integer.valueOf(this.field_temp));
        }
        if (this.f252203z) {
            contentValues.put(oa.b.SOURCE, Integer.valueOf(this.field_source));
        }
        if (this.A) {
            contentValues.put("needupload", Integer.valueOf(this.field_needupload));
        }
        if (this.B) {
            contentValues.put("designerID", this.field_designerID);
        }
        if (this.C) {
            contentValues.put("thumbUrl", this.field_thumbUrl);
        }
        if (this.D) {
            contentValues.put("cdnUrl", this.field_cdnUrl);
        }
        if (this.E) {
            contentValues.put("encrypturl", this.field_encrypturl);
        }
        if (this.F) {
            contentValues.put("aeskey", this.field_aeskey);
        }
        if (this.G) {
            contentValues.put("width", Integer.valueOf(this.field_width));
        }
        if (this.H) {
            contentValues.put("height", Integer.valueOf(this.field_height));
        }
        if (this.I) {
            contentValues.put("externUrl", this.field_externUrl);
        }
        if (this.f252179J) {
            contentValues.put("externMd5", this.field_externMd5);
        }
        if (this.K) {
            contentValues.put("activityid", this.field_activityid);
        }
        if (this.L) {
            contentValues.put("tpurl", this.field_tpurl);
        }
        if (this.M) {
            contentValues.put("tpauthkey", this.field_tpauthkey);
        }
        if (this.N) {
            contentValues.put("wxamMd5", this.field_wxamMd5);
        }
        if (this.P) {
            contentValues.put("attachedText", this.field_attachedText);
        }
        if (this.Q) {
            contentValues.put("captureStatus", Integer.valueOf(this.field_captureStatus));
        }
        if (this.R) {
            contentValues.put("attachedEmojiMD5", this.field_attachedEmojiMD5);
        }
        if (this.S) {
            contentValues.put("imitateMd5", this.field_imitateMd5);
        }
        if (this.T) {
            contentValues.put("captureUploadErrCode", Integer.valueOf(this.field_captureUploadErrCode));
        }
        if (this.U) {
            contentValues.put("captureUploadCounter", Integer.valueOf(this.field_captureUploadCounter));
        }
        if (this.V) {
            contentValues.put("captureEnterTime", Long.valueOf(this.field_captureEnterTime));
        }
        if (this.W) {
            contentValues.put("lensId", this.field_lensId);
        }
        if (this.X) {
            contentValues.put("attachTextColor", this.field_attachTextColor);
        }
        if (this.Y) {
            contentValues.put("captureScene", Integer.valueOf(this.field_captureScene));
        }
        if (this.Z) {
            contentValues.put("attr", this.field_attr);
        }
        if (this.f252191p0) {
            contentValues.put("linkId", this.field_linkId);
        }
        if (this.f252200x0) {
            contentValues.put("meanings", this.field_meanings);
        }
        if (this.f252202y0) {
            contentValues.put("custom_meaning", this.field_custom_meaning);
        }
        if (this.f252186l1) {
            contentValues.put("emojiFlag", Long.valueOf(this.field_emojiFlag));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmojiInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmojiInfo ( ");
        ht4.e0 e0Var = f252167p2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f252168q1) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiInfo", "createTableSql %s", str2);
            i0Var.i("EmojiInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmojiInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiInfo", "updateTableSql %s", str3);
            i0Var.i("EmojiInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f252167p2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f252169q2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_md5;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f252166p1;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f252166p1.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("md5")) {
            this.field_md5 = contentValues.getAsString("md5");
            if (z16) {
                this.f252180d = true;
            }
        }
        if (contentValues.containsKey("svrid")) {
            this.field_svrid = contentValues.getAsString("svrid");
            if (z16) {
                this.f252181e = true;
            }
        }
        if (contentValues.containsKey("catalog")) {
            this.field_catalog = contentValues.getAsInteger("catalog").intValue();
            if (z16) {
                this.f252182f = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f252183g = true;
            }
        }
        if (contentValues.containsKey("size")) {
            this.field_size = contentValues.getAsInteger("size").intValue();
            if (z16) {
                this.f252184h = true;
            }
        }
        if (contentValues.containsKey("start")) {
            this.field_start = contentValues.getAsInteger("start").intValue();
            if (z16) {
                this.f252185i = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f252187m = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) {
            this.field_name = contentValues.getAsString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            if (z16) {
                this.f252188n = true;
            }
        }
        if (contentValues.containsKey("content")) {
            this.field_content = contentValues.getAsString("content");
            if (z16) {
                this.f252189o = true;
            }
        }
        if (contentValues.containsKey("reserved1")) {
            this.field_reserved1 = contentValues.getAsString("reserved1");
            if (z16) {
                this.f252190p = true;
            }
        }
        if (contentValues.containsKey("reserved2")) {
            this.field_reserved2 = contentValues.getAsString("reserved2");
            if (z16) {
                this.f252192q = true;
            }
        }
        if (contentValues.containsKey("reserved3")) {
            this.field_reserved3 = contentValues.getAsInteger("reserved3").intValue();
            if (z16) {
                this.f252193r = true;
            }
        }
        if (contentValues.containsKey("reserved4")) {
            this.field_reserved4 = contentValues.getAsInteger("reserved4").intValue();
            if (z16) {
                this.f252194s = true;
            }
        }
        if (contentValues.containsKey(ConstantsKinda.INTENT_LITEAPP_APPID)) {
            this.field_app_id = contentValues.getAsString(ConstantsKinda.INTENT_LITEAPP_APPID);
            if (z16) {
                this.f252195t = true;
            }
        }
        if (contentValues.containsKey("groupId")) {
            this.field_groupId = contentValues.getAsString("groupId");
            if (z16) {
                this.f252196u = true;
            }
        }
        if (contentValues.containsKey("lastUseTime")) {
            this.field_lastUseTime = contentValues.getAsLong("lastUseTime").longValue();
            if (z16) {
                this.f252197v = true;
            }
        }
        if (contentValues.containsKey("framesInfo")) {
            this.field_framesInfo = contentValues.getAsString("framesInfo");
            if (z16) {
                this.f252198w = true;
            }
        }
        if (contentValues.containsKey("idx")) {
            this.field_idx = contentValues.getAsInteger("idx").intValue();
            if (z16) {
                this.f252199x = true;
            }
        }
        if (contentValues.containsKey("temp")) {
            this.field_temp = contentValues.getAsInteger("temp").intValue();
            if (z16) {
                this.f252201y = true;
            }
        }
        if (contentValues.containsKey(oa.b.SOURCE)) {
            this.field_source = contentValues.getAsInteger(oa.b.SOURCE).intValue();
            if (z16) {
                this.f252203z = true;
            }
        }
        if (contentValues.containsKey("needupload")) {
            this.field_needupload = contentValues.getAsInteger("needupload").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("designerID")) {
            this.field_designerID = contentValues.getAsString("designerID");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("thumbUrl")) {
            this.field_thumbUrl = contentValues.getAsString("thumbUrl");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("cdnUrl")) {
            this.field_cdnUrl = contentValues.getAsString("cdnUrl");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("encrypturl")) {
            this.field_encrypturl = contentValues.getAsString("encrypturl");
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("aeskey")) {
            this.field_aeskey = contentValues.getAsString("aeskey");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("width")) {
            this.field_width = contentValues.getAsInteger("width").intValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("height")) {
            this.field_height = contentValues.getAsInteger("height").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("externUrl")) {
            this.field_externUrl = contentValues.getAsString("externUrl");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("externMd5")) {
            this.field_externMd5 = contentValues.getAsString("externMd5");
            if (z16) {
                this.f252179J = true;
            }
        }
        if (contentValues.containsKey("activityid")) {
            this.field_activityid = contentValues.getAsString("activityid");
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("tpurl")) {
            this.field_tpurl = contentValues.getAsString("tpurl");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("tpauthkey")) {
            this.field_tpauthkey = contentValues.getAsString("tpauthkey");
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("wxamMd5")) {
            this.field_wxamMd5 = contentValues.getAsString("wxamMd5");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("attachedText")) {
            this.field_attachedText = contentValues.getAsString("attachedText");
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("captureStatus")) {
            this.field_captureStatus = contentValues.getAsInteger("captureStatus").intValue();
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("attachedEmojiMD5")) {
            this.field_attachedEmojiMD5 = contentValues.getAsByteArray("attachedEmojiMD5");
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("imitateMd5")) {
            this.field_imitateMd5 = contentValues.getAsString("imitateMd5");
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("captureUploadErrCode")) {
            this.field_captureUploadErrCode = contentValues.getAsInteger("captureUploadErrCode").intValue();
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("captureUploadCounter")) {
            this.field_captureUploadCounter = contentValues.getAsInteger("captureUploadCounter").intValue();
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("captureEnterTime")) {
            this.field_captureEnterTime = contentValues.getAsLong("captureEnterTime").longValue();
            if (z16) {
                this.V = true;
            }
        }
        if (contentValues.containsKey("lensId")) {
            this.field_lensId = contentValues.getAsString("lensId");
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("attachTextColor")) {
            this.field_attachTextColor = contentValues.getAsString("attachTextColor");
            if (z16) {
                this.X = true;
            }
        }
        if (contentValues.containsKey("captureScene")) {
            this.field_captureScene = contentValues.getAsInteger("captureScene").intValue();
            if (z16) {
                this.Y = true;
            }
        }
        if (contentValues.containsKey("attr")) {
            this.field_attr = contentValues.getAsString("attr");
            if (z16) {
                this.Z = true;
            }
        }
        if (contentValues.containsKey("linkId")) {
            this.field_linkId = contentValues.getAsString("linkId");
            if (z16) {
                this.f252191p0 = true;
            }
        }
        if (contentValues.containsKey("meanings")) {
            this.field_meanings = contentValues.getAsString("meanings");
            if (z16) {
                this.f252200x0 = true;
            }
        }
        if (contentValues.containsKey("custom_meaning")) {
            this.field_custom_meaning = contentValues.getAsString("custom_meaning");
            if (z16) {
                this.f252202y0 = true;
            }
        }
        if (contentValues.containsKey("emojiFlag")) {
            this.field_emojiFlag = contentValues.getAsLong("emojiFlag").longValue();
            if (z16) {
                this.f252186l1 = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
