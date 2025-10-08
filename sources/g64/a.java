package g64;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import ht4.e0;
import ht4.f0;
import ht4.l0;
import java.lang.reflect.Field;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import lt4.i0;

/* loaded from: classes10.dex */
public class a extends f0 {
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
    public static final i0 Z;
    public static final int Z1;

    /* renamed from: a2 */
    public static final int f236241a2;

    /* renamed from: b2 */
    public static final int f236242b2;

    /* renamed from: c2 */
    public static final int f236243c2;

    /* renamed from: d2 */
    public static final int f236244d2;

    /* renamed from: e2 */
    public static final int f236245e2;

    /* renamed from: f2 */
    public static final e0 f236246f2;

    /* renamed from: g2 */
    public static final kt4.e f236247g2;

    /* renamed from: l1 */
    public static final int f236248l1;

    /* renamed from: p0 */
    public static final String[] f236249p0;

    /* renamed from: p1 */
    public static final int f236250p1;

    /* renamed from: q1 */
    public static final int f236251q1;

    /* renamed from: r1 */
    public static final int f236252r1;

    /* renamed from: s1 */
    public static final int f236253s1;

    /* renamed from: t1 */
    public static final int f236254t1;

    /* renamed from: u1 */
    public static final int f236255u1;

    /* renamed from: v1 */
    public static final int f236256v1;

    /* renamed from: w1 */
    public static final int f236257w1;

    /* renamed from: x0 */
    public static final int f236258x0;

    /* renamed from: x1 */
    public static final int f236259x1;

    /* renamed from: y0 */
    public static final int f236260y0;

    /* renamed from: y1 */
    public static final int f236261y1;

    /* renamed from: z1 */
    public static final int f236262z1;
    public String field_City;
    public String field_ClusterId;
    public byte[] field_ClusterShowInfo;
    public int field_CommentCount;
    public int field_CreateTime;
    public String field_Description;
    public byte[] field_EmojiInfo;
    public int field_ExpireTime;
    public int field_HasHb;
    public String field_IconID;
    public double field_Latitude;
    public int field_LikeCount;
    public int field_LikeCountVersion;
    public double field_Longitude;
    public String field_MediaAESKey;
    public String field_MediaThumbAESKey;
    public String field_MediaThumbUrl;
    public int field_MediaType;
    public String field_MediaUrl;
    public String field_PoiID;
    public String field_PoiName;
    public byte[] field_PrivateInfo;
    public byte[] field_PublicInfo;
    public String field_SourceID;
    public String field_StatusID;
    public String field_TopicId;
    public byte[] field_TopicInfo;
    public String field_UserName;
    public int field_Visibility;
    public String field_backgroundId;
    public float field_contentScore;
    public String field_duplicateTextStatusId;
    public String field_duplicateUserName;
    public int field_mediaHeight;
    public int field_mediaWidth;
    public Long field_option;
    public long field_profileSeq;
    public int field_referenceCount;
    public String field_referenceTextStatusId;
    public String field_referenceUserName;
    public int field_sceneType;
    public int field_state;
    public byte[] field_statusExtInfoOriBytes;
    public String field_visibilityInfo;

    /* renamed from: d */
    public boolean f236264d = true;

    /* renamed from: e */
    public boolean f236265e = true;

    /* renamed from: f */
    public boolean f236266f = true;

    /* renamed from: g */
    public boolean f236267g = true;

    /* renamed from: h */
    public boolean f236268h = true;

    /* renamed from: i */
    public boolean f236269i = true;

    /* renamed from: m */
    public boolean f236270m = true;

    /* renamed from: n */
    public boolean f236271n = true;

    /* renamed from: o */
    public boolean f236272o = true;

    /* renamed from: p */
    public boolean f236273p = true;

    /* renamed from: q */
    public boolean f236274q = true;

    /* renamed from: r */
    public boolean f236275r = true;

    /* renamed from: s */
    public boolean f236276s = true;

    /* renamed from: t */
    public boolean f236277t = true;

    /* renamed from: u */
    public boolean f236278u = true;

    /* renamed from: v */
    public boolean f236279v = true;

    /* renamed from: w */
    public boolean f236280w = true;

    /* renamed from: x */
    public boolean f236281x = true;

    /* renamed from: y */
    public boolean f236282y = true;

    /* renamed from: z */
    public boolean f236283z = true;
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
    public boolean f236263J = true;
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

    static {
        i0 i0Var = new i0("TextStatus");
        Z = i0Var;
        String tableName = i0Var.f300486a;
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        o.g(tableName, "tableName");
        f236249p0 = new String[]{"CREATE INDEX IF NOT EXISTS TextStatus_USERNAME_index ON TextStatus(UserName)", "CREATE INDEX IF NOT EXISTS TextStatus_ExpireTime_index ON TextStatus(ExpireTime)"};
        f236258x0 = -202022634;
        f236260y0 = 1383336109;
        f236248l1 = 525393546;
        f236250p1 = 1810971286;
        f236251q1 = -1902930339;
        f236252r1 = 325353797;
        f236253s1 = -2110195852;
        f236254t1 = -56677412;
        f236255u1 = -150535906;
        f236256v1 = -836139253;
        f236257w1 = 771019764;
        f236259x1 = -1323162723;
        f236261y1 = 254350882;
        f236262z1 = 77291717;
        A1 = 1263076309;
        B1 = 2141333903;
        C1 = -1375334260;
        D1 = -360169678;
        E1 = -932289015;
        F1 = 1158740140;
        G1 = 1814362008;
        H1 = 109757585;
        I1 = -338179351;
        J1 = -1010136971;
        K1 = 1932139586;
        L1 = -666209749;
        M1 = 485319392;
        N1 = -114416287;
        O1 = -1077949467;
        P1 = -1925973884;
        Q1 = 1729361382;
        R1 = -1880526047;
        S1 = -929154651;
        T1 = -604903948;
        U1 = 440284770;
        V1 = -1729059691;
        W1 = -880311776;
        X1 = -1102647818;
        Y1 = 933947920;
        Z1 = 2100619;
        f236241a2 = 820247961;
        f236242b2 = 69496084;
        f236243c2 = -655807311;
        f236244d2 = -397341993;
        f236245e2 = 108705909;
        f236246f2 = initAutoDBInfo(a.class);
        f236247g2 = new kt4.e();
    }

    public static e0 initAutoDBInfo(Class cls) {
        e0 e0Var = new e0();
        e0Var.f264825a = new Field[44];
        String[] strArr = new String[45];
        e0Var.f264827c = strArr;
        strArr[0] = "UserName";
        e0Var.f264828d.put("UserName", "TEXT");
        e0Var.f264827c[1] = "StatusID";
        e0Var.f264828d.put("StatusID", "TEXT");
        e0Var.f264827c[2] = "TopicId";
        e0Var.f264828d.put("TopicId", "TEXT");
        e0Var.f264827c[3] = "SourceID";
        e0Var.f264828d.put("SourceID", "TEXT");
        e0Var.f264827c[4] = "TopicInfo";
        e0Var.f264828d.put("TopicInfo", "BLOB");
        e0Var.f264827c[5] = "ClusterShowInfo";
        e0Var.f264828d.put("ClusterShowInfo", "BLOB");
        e0Var.f264827c[6] = "IconID";
        e0Var.f264828d.put("IconID", "TEXT");
        e0Var.f264827c[7] = "Description";
        e0Var.f264828d.put("Description", "TEXT");
        e0Var.f264827c[8] = "MediaType";
        e0Var.f264828d.put("MediaType", "INTEGER");
        e0Var.f264827c[9] = "MediaUrl";
        e0Var.f264828d.put("MediaUrl", "TEXT");
        e0Var.f264827c[10] = "MediaAESKey";
        e0Var.f264828d.put("MediaAESKey", "TEXT");
        e0Var.f264827c[11] = "MediaThumbUrl";
        e0Var.f264828d.put("MediaThumbUrl", "TEXT");
        e0Var.f264827c[12] = "MediaThumbAESKey";
        e0Var.f264828d.put("MediaThumbAESKey", "TEXT");
        e0Var.f264827c[13] = "PoiID";
        e0Var.f264828d.put("PoiID", "TEXT");
        e0Var.f264827c[14] = "PoiName";
        e0Var.f264828d.put("PoiName", "TEXT");
        e0Var.f264827c[15] = "Longitude";
        e0Var.f264828d.put("Longitude", "DOUBLE");
        e0Var.f264827c[16] = "Latitude";
        e0Var.f264828d.put("Latitude", "DOUBLE");
        e0Var.f264827c[17] = "Visibility";
        e0Var.f264828d.put("Visibility", "INTEGER");
        e0Var.f264827c[18] = "CreateTime";
        e0Var.f264828d.put("CreateTime", "INTEGER");
        e0Var.f264827c[19] = "ExpireTime";
        e0Var.f264828d.put("ExpireTime", "INTEGER");
        e0Var.f264827c[20] = "LikeCount";
        e0Var.f264828d.put("LikeCount", "INTEGER");
        e0Var.f264827c[21] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[22] = "backgroundId";
        e0Var.f264828d.put("backgroundId", "TEXT");
        e0Var.f264827c[23] = "option";
        e0Var.f264828d.put("option", "LONG");
        e0Var.f264827c[24] = "mediaWidth";
        e0Var.f264828d.put("mediaWidth", "INTEGER");
        e0Var.f264827c[25] = "mediaHeight";
        e0Var.f264828d.put("mediaHeight", "INTEGER");
        e0Var.f264827c[26] = "visibilityInfo";
        e0Var.f264828d.put("visibilityInfo", "TEXT");
        e0Var.f264827c[27] = "referenceUserName";
        e0Var.f264828d.put("referenceUserName", "TEXT");
        e0Var.f264827c[28] = "referenceTextStatusId";
        e0Var.f264828d.put("referenceTextStatusId", "TEXT");
        e0Var.f264827c[29] = "referenceCount";
        e0Var.f264828d.put("referenceCount", "INTEGER");
        e0Var.f264827c[30] = "sceneType";
        e0Var.f264828d.put("sceneType", "INTEGER");
        e0Var.f264827c[31] = "duplicateUserName";
        e0Var.f264828d.put("duplicateUserName", "TEXT");
        e0Var.f264827c[32] = "duplicateTextStatusId";
        e0Var.f264828d.put("duplicateTextStatusId", "TEXT");
        e0Var.f264827c[33] = "EmojiInfo";
        e0Var.f264828d.put("EmojiInfo", "BLOB");
        e0Var.f264827c[34] = "statusExtInfoOriBytes";
        e0Var.f264828d.put("statusExtInfoOriBytes", "BLOB");
        e0Var.f264827c[35] = "ClusterId";
        e0Var.f264828d.put("ClusterId", "TEXT");
        e0Var.f264827c[36] = "LikeCountVersion";
        e0Var.f264828d.put("LikeCountVersion", "INTEGER");
        e0Var.f264827c[37] = "profileSeq";
        e0Var.f264828d.put("profileSeq", "LONG");
        e0Var.f264827c[38] = "CommentCount";
        e0Var.f264828d.put("CommentCount", "INTEGER");
        e0Var.f264827c[39] = "City";
        e0Var.f264828d.put("City", "TEXT");
        e0Var.f264827c[40] = "contentScore";
        e0Var.f264828d.put("contentScore", "FLOAT");
        e0Var.f264827c[41] = "HasHb";
        e0Var.f264828d.put("HasHb", "INTEGER");
        e0Var.f264827c[42] = "PrivateInfo";
        e0Var.f264828d.put("PrivateInfo", "BLOB");
        e0Var.f264827c[43] = "PublicInfo";
        e0Var.f264828d.put("PublicInfo", "BLOB");
        e0Var.f264827c[44] = "rowid";
        e0Var.f264829e = " UserName TEXT,  StatusID TEXT,  TopicId TEXT,  SourceID TEXT,  TopicInfo BLOB,  ClusterShowInfo BLOB,  IconID TEXT,  Description TEXT,  MediaType INTEGER,  MediaUrl TEXT,  MediaAESKey TEXT,  MediaThumbUrl TEXT,  MediaThumbAESKey TEXT,  PoiID TEXT,  PoiName TEXT,  Longitude DOUBLE,  Latitude DOUBLE,  Visibility INTEGER,  CreateTime INTEGER,  ExpireTime INTEGER,  LikeCount INTEGER,  state INTEGER,  backgroundId TEXT,  option LONG,  mediaWidth INTEGER,  mediaHeight INTEGER,  visibilityInfo TEXT,  referenceUserName TEXT,  referenceTextStatusId TEXT,  referenceCount INTEGER,  sceneType INTEGER,  duplicateUserName TEXT,  duplicateTextStatusId TEXT,  EmojiInfo BLOB,  statusExtInfoOriBytes BLOB,  ClusterId TEXT,  LikeCountVersion INTEGER,  profileSeq LONG,  CommentCount INTEGER,  City TEXT,  contentScore FLOAT,  HasHb INTEGER,  PrivateInfo BLOB,  PublicInfo BLOB";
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
            if (f236258x0 == iHashCode) {
                try {
                    this.field_UserName = cursor.getString(i16);
                } catch (Throwable th6) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th6, "convertFrom %s", columnNames[i16]);
                    String str = z.f182616a;
                }
            } else if (f236260y0 == iHashCode) {
                try {
                    this.field_StatusID = cursor.getString(i16);
                } catch (Throwable th7) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = z.f182616a;
                }
            } else if (f236248l1 == iHashCode) {
                try {
                    this.field_TopicId = cursor.getString(i16);
                } catch (Throwable th8) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = z.f182616a;
                }
            } else if (f236250p1 == iHashCode) {
                try {
                    this.field_SourceID = cursor.getString(i16);
                } catch (Throwable th9) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = z.f182616a;
                }
            } else if (f236251q1 == iHashCode) {
                try {
                    this.field_TopicInfo = cursor.getBlob(i16);
                } catch (Throwable th10) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = z.f182616a;
                }
            } else if (f236252r1 == iHashCode) {
                try {
                    this.field_ClusterShowInfo = cursor.getBlob(i16);
                } catch (Throwable th11) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = z.f182616a;
                }
            } else if (f236253s1 == iHashCode) {
                try {
                    this.field_IconID = cursor.getString(i16);
                } catch (Throwable th12) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = z.f182616a;
                }
            } else if (f236254t1 == iHashCode) {
                try {
                    this.field_Description = cursor.getString(i16);
                } catch (Throwable th13) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = z.f182616a;
                }
            } else if (f236255u1 == iHashCode) {
                try {
                    this.field_MediaType = cursor.getInt(i16);
                } catch (Throwable th14) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = z.f182616a;
                }
            } else if (f236256v1 == iHashCode) {
                try {
                    this.field_MediaUrl = cursor.getString(i16);
                } catch (Throwable th15) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = z.f182616a;
                }
            } else if (f236257w1 == iHashCode) {
                try {
                    this.field_MediaAESKey = cursor.getString(i16);
                } catch (Throwable th16) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = z.f182616a;
                }
            } else if (f236259x1 == iHashCode) {
                try {
                    this.field_MediaThumbUrl = cursor.getString(i16);
                } catch (Throwable th17) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = z.f182616a;
                }
            } else if (f236261y1 == iHashCode) {
                try {
                    this.field_MediaThumbAESKey = cursor.getString(i16);
                } catch (Throwable th18) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = z.f182616a;
                }
            } else if (f236262z1 == iHashCode) {
                try {
                    this.field_PoiID = cursor.getString(i16);
                } catch (Throwable th19) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_PoiName = cursor.getString(i16);
                } catch (Throwable th20) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_Longitude = cursor.getDouble(i16);
                } catch (Throwable th21) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_Latitude = cursor.getDouble(i16);
                } catch (Throwable th22) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_Visibility = cursor.getInt(i16);
                } catch (Throwable th23) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_CreateTime = cursor.getInt(i16);
                } catch (Throwable th24) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_ExpireTime = cursor.getInt(i16);
                } catch (Throwable th25) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_LikeCount = cursor.getInt(i16);
                } catch (Throwable th26) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th27) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_backgroundId = cursor.getString(i16);
                } catch (Throwable th28) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_option = Long.valueOf(cursor.getLong(i16));
                } catch (Throwable th29) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_mediaWidth = cursor.getInt(i16);
                } catch (Throwable th30) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_mediaHeight = cursor.getInt(i16);
                } catch (Throwable th31) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_visibilityInfo = cursor.getString(i16);
                } catch (Throwable th32) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_referenceUserName = cursor.getString(i16);
                } catch (Throwable th33) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_referenceTextStatusId = cursor.getString(i16);
                } catch (Throwable th34) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_referenceCount = cursor.getInt(i16);
                } catch (Throwable th35) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_sceneType = cursor.getInt(i16);
                } catch (Throwable th36) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_duplicateUserName = cursor.getString(i16);
                } catch (Throwable th37) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_duplicateTextStatusId = cursor.getString(i16);
                } catch (Throwable th38) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_EmojiInfo = cursor.getBlob(i16);
                } catch (Throwable th39) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_statusExtInfoOriBytes = cursor.getBlob(i16);
                } catch (Throwable th40) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_ClusterId = cursor.getString(i16);
                } catch (Throwable th41) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_LikeCountVersion = cursor.getInt(i16);
                } catch (Throwable th42) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_profileSeq = cursor.getLong(i16);
                } catch (Throwable th43) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_CommentCount = cursor.getInt(i16);
                } catch (Throwable th44) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    this.field_City = cursor.getString(i16);
                } catch (Throwable th45) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = z.f182616a;
                }
            } else if (f236241a2 == iHashCode) {
                try {
                    this.field_contentScore = cursor.getFloat(i16);
                } catch (Throwable th46) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = z.f182616a;
                }
            } else if (f236242b2 == iHashCode) {
                try {
                    this.field_HasHb = cursor.getInt(i16);
                } catch (Throwable th47) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = z.f182616a;
                }
            } else if (f236243c2 == iHashCode) {
                try {
                    this.field_PrivateInfo = cursor.getBlob(i16);
                } catch (Throwable th48) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = z.f182616a;
                }
            } else if (f236244d2 == iHashCode) {
                try {
                    this.field_PublicInfo = cursor.getBlob(i16);
                } catch (Throwable th49) {
                    m2.n("MicroMsg.SDK.BaseTextStatus", th49, "convertFrom %s", columnNames[i16]);
                    String str44 = z.f182616a;
                }
            } else if (f236245e2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f236264d) {
            contentValues.put("UserName", this.field_UserName);
        }
        if (this.f236265e) {
            contentValues.put("StatusID", this.field_StatusID);
        }
        if (this.f236266f) {
            contentValues.put("TopicId", this.field_TopicId);
        }
        if (this.f236267g) {
            contentValues.put("SourceID", this.field_SourceID);
        }
        if (this.f236268h) {
            contentValues.put("TopicInfo", this.field_TopicInfo);
        }
        if (this.f236269i) {
            contentValues.put("ClusterShowInfo", this.field_ClusterShowInfo);
        }
        if (this.f236270m) {
            contentValues.put("IconID", this.field_IconID);
        }
        if (this.f236271n) {
            contentValues.put("Description", this.field_Description);
        }
        if (this.f236272o) {
            contentValues.put("MediaType", Integer.valueOf(this.field_MediaType));
        }
        if (this.f236273p) {
            contentValues.put("MediaUrl", this.field_MediaUrl);
        }
        if (this.f236274q) {
            contentValues.put("MediaAESKey", this.field_MediaAESKey);
        }
        if (this.f236275r) {
            contentValues.put("MediaThumbUrl", this.field_MediaThumbUrl);
        }
        if (this.f236276s) {
            contentValues.put("MediaThumbAESKey", this.field_MediaThumbAESKey);
        }
        if (this.f236277t) {
            contentValues.put("PoiID", this.field_PoiID);
        }
        if (this.f236278u) {
            contentValues.put("PoiName", this.field_PoiName);
        }
        if (this.f236279v) {
            contentValues.put("Longitude", Double.valueOf(this.field_Longitude));
        }
        if (this.f236280w) {
            contentValues.put("Latitude", Double.valueOf(this.field_Latitude));
        }
        if (this.f236281x) {
            contentValues.put("Visibility", Integer.valueOf(this.field_Visibility));
        }
        if (this.f236282y) {
            contentValues.put("CreateTime", Integer.valueOf(this.field_CreateTime));
        }
        if (this.f236283z) {
            contentValues.put("ExpireTime", Integer.valueOf(this.field_ExpireTime));
        }
        if (this.A) {
            contentValues.put("LikeCount", Integer.valueOf(this.field_LikeCount));
        }
        if (this.B) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.C) {
            contentValues.put("backgroundId", this.field_backgroundId);
        }
        if (this.D) {
            contentValues.put("option", this.field_option);
        }
        if (this.E) {
            contentValues.put("mediaWidth", Integer.valueOf(this.field_mediaWidth));
        }
        if (this.F) {
            contentValues.put("mediaHeight", Integer.valueOf(this.field_mediaHeight));
        }
        if (this.G) {
            contentValues.put("visibilityInfo", this.field_visibilityInfo);
        }
        if (this.H) {
            contentValues.put("referenceUserName", this.field_referenceUserName);
        }
        if (this.I) {
            contentValues.put("referenceTextStatusId", this.field_referenceTextStatusId);
        }
        if (this.f236263J) {
            contentValues.put("referenceCount", Integer.valueOf(this.field_referenceCount));
        }
        if (this.K) {
            contentValues.put("sceneType", Integer.valueOf(this.field_sceneType));
        }
        if (this.L) {
            contentValues.put("duplicateUserName", this.field_duplicateUserName);
        }
        if (this.M) {
            contentValues.put("duplicateTextStatusId", this.field_duplicateTextStatusId);
        }
        if (this.N) {
            contentValues.put("EmojiInfo", this.field_EmojiInfo);
        }
        if (this.P) {
            contentValues.put("statusExtInfoOriBytes", this.field_statusExtInfoOriBytes);
        }
        if (this.Q) {
            contentValues.put("ClusterId", this.field_ClusterId);
        }
        if (this.R) {
            contentValues.put("LikeCountVersion", Integer.valueOf(this.field_LikeCountVersion));
        }
        if (this.S) {
            contentValues.put("profileSeq", Long.valueOf(this.field_profileSeq));
        }
        if (this.T) {
            contentValues.put("CommentCount", Integer.valueOf(this.field_CommentCount));
        }
        if (this.U) {
            contentValues.put("City", this.field_City);
        }
        if (this.V) {
            contentValues.put("contentScore", Float.valueOf(this.field_contentScore));
        }
        if (this.W) {
            contentValues.put("HasHb", Integer.valueOf(this.field_HasHb));
        }
        if (this.X) {
            contentValues.put("PrivateInfo", this.field_PrivateInfo);
        }
        if (this.Y) {
            contentValues.put("PublicInfo", this.field_PublicInfo);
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
            m2.e("MicroMsg.SDK.BaseTextStatus", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS TextStatus ( ");
        e0 e0Var = f236246f2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f236249p0) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            m2.j("MicroMsg.SDK.BaseTextStatus", "createTableSql %s", str2);
            i0Var.i("TextStatus", str2);
        }
        for (String str3 : l0.getUpdateSQLs(e0Var, "TextStatus", i0Var)) {
            m2.j("MicroMsg.SDK.BaseTextStatus", "updateTableSql %s", str3);
            i0Var.i("TextStatus", str3);
        }
        m2.j("MicroMsg.SDK.BaseTextStatus", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public e0 getDBInfo() {
        return f236246f2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f236247g2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Long.valueOf(this.systemRowid);
    }

    @Override // ht4.f0
    public i0 getTable() {
        return Z;
    }

    @Override // ht4.f0
    public String getTableName() {
        return Z.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("UserName")) {
            this.field_UserName = contentValues.getAsString("UserName");
            if (z16) {
                this.f236264d = true;
            }
        }
        if (contentValues.containsKey("StatusID")) {
            this.field_StatusID = contentValues.getAsString("StatusID");
            if (z16) {
                this.f236265e = true;
            }
        }
        if (contentValues.containsKey("TopicId")) {
            this.field_TopicId = contentValues.getAsString("TopicId");
            if (z16) {
                this.f236266f = true;
            }
        }
        if (contentValues.containsKey("SourceID")) {
            this.field_SourceID = contentValues.getAsString("SourceID");
            if (z16) {
                this.f236267g = true;
            }
        }
        if (contentValues.containsKey("TopicInfo")) {
            this.field_TopicInfo = contentValues.getAsByteArray("TopicInfo");
            if (z16) {
                this.f236268h = true;
            }
        }
        if (contentValues.containsKey("ClusterShowInfo")) {
            this.field_ClusterShowInfo = contentValues.getAsByteArray("ClusterShowInfo");
            if (z16) {
                this.f236269i = true;
            }
        }
        if (contentValues.containsKey("IconID")) {
            this.field_IconID = contentValues.getAsString("IconID");
            if (z16) {
                this.f236270m = true;
            }
        }
        if (contentValues.containsKey("Description")) {
            this.field_Description = contentValues.getAsString("Description");
            if (z16) {
                this.f236271n = true;
            }
        }
        if (contentValues.containsKey("MediaType")) {
            this.field_MediaType = contentValues.getAsInteger("MediaType").intValue();
            if (z16) {
                this.f236272o = true;
            }
        }
        if (contentValues.containsKey("MediaUrl")) {
            this.field_MediaUrl = contentValues.getAsString("MediaUrl");
            if (z16) {
                this.f236273p = true;
            }
        }
        if (contentValues.containsKey("MediaAESKey")) {
            this.field_MediaAESKey = contentValues.getAsString("MediaAESKey");
            if (z16) {
                this.f236274q = true;
            }
        }
        if (contentValues.containsKey("MediaThumbUrl")) {
            this.field_MediaThumbUrl = contentValues.getAsString("MediaThumbUrl");
            if (z16) {
                this.f236275r = true;
            }
        }
        if (contentValues.containsKey("MediaThumbAESKey")) {
            this.field_MediaThumbAESKey = contentValues.getAsString("MediaThumbAESKey");
            if (z16) {
                this.f236276s = true;
            }
        }
        if (contentValues.containsKey("PoiID")) {
            this.field_PoiID = contentValues.getAsString("PoiID");
            if (z16) {
                this.f236277t = true;
            }
        }
        if (contentValues.containsKey("PoiName")) {
            this.field_PoiName = contentValues.getAsString("PoiName");
            if (z16) {
                this.f236278u = true;
            }
        }
        if (contentValues.containsKey("Longitude")) {
            this.field_Longitude = contentValues.getAsDouble("Longitude").doubleValue();
            if (z16) {
                this.f236279v = true;
            }
        }
        if (contentValues.containsKey("Latitude")) {
            this.field_Latitude = contentValues.getAsDouble("Latitude").doubleValue();
            if (z16) {
                this.f236280w = true;
            }
        }
        if (contentValues.containsKey("Visibility")) {
            this.field_Visibility = contentValues.getAsInteger("Visibility").intValue();
            if (z16) {
                this.f236281x = true;
            }
        }
        if (contentValues.containsKey("CreateTime")) {
            this.field_CreateTime = contentValues.getAsInteger("CreateTime").intValue();
            if (z16) {
                this.f236282y = true;
            }
        }
        if (contentValues.containsKey("ExpireTime")) {
            this.field_ExpireTime = contentValues.getAsInteger("ExpireTime").intValue();
            if (z16) {
                this.f236283z = true;
            }
        }
        if (contentValues.containsKey("LikeCount")) {
            this.field_LikeCount = contentValues.getAsInteger("LikeCount").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("backgroundId")) {
            this.field_backgroundId = contentValues.getAsString("backgroundId");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("option")) {
            this.field_option = contentValues.getAsLong("option");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("mediaWidth")) {
            this.field_mediaWidth = contentValues.getAsInteger("mediaWidth").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("mediaHeight")) {
            this.field_mediaHeight = contentValues.getAsInteger("mediaHeight").intValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("visibilityInfo")) {
            this.field_visibilityInfo = contentValues.getAsString("visibilityInfo");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("referenceUserName")) {
            this.field_referenceUserName = contentValues.getAsString("referenceUserName");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("referenceTextStatusId")) {
            this.field_referenceTextStatusId = contentValues.getAsString("referenceTextStatusId");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("referenceCount")) {
            this.field_referenceCount = contentValues.getAsInteger("referenceCount").intValue();
            if (z16) {
                this.f236263J = true;
            }
        }
        if (contentValues.containsKey("sceneType")) {
            this.field_sceneType = contentValues.getAsInteger("sceneType").intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("duplicateUserName")) {
            this.field_duplicateUserName = contentValues.getAsString("duplicateUserName");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("duplicateTextStatusId")) {
            this.field_duplicateTextStatusId = contentValues.getAsString("duplicateTextStatusId");
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("EmojiInfo")) {
            this.field_EmojiInfo = contentValues.getAsByteArray("EmojiInfo");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("statusExtInfoOriBytes")) {
            this.field_statusExtInfoOriBytes = contentValues.getAsByteArray("statusExtInfoOriBytes");
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("ClusterId")) {
            this.field_ClusterId = contentValues.getAsString("ClusterId");
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("LikeCountVersion")) {
            this.field_LikeCountVersion = contentValues.getAsInteger("LikeCountVersion").intValue();
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("profileSeq")) {
            this.field_profileSeq = contentValues.getAsLong("profileSeq").longValue();
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("CommentCount")) {
            this.field_CommentCount = contentValues.getAsInteger("CommentCount").intValue();
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("City")) {
            this.field_City = contentValues.getAsString("City");
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("contentScore")) {
            this.field_contentScore = contentValues.getAsFloat("contentScore").floatValue();
            if (z16) {
                this.V = true;
            }
        }
        if (contentValues.containsKey("HasHb")) {
            this.field_HasHb = contentValues.getAsInteger("HasHb").intValue();
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("PrivateInfo")) {
            this.field_PrivateInfo = contentValues.getAsByteArray("PrivateInfo");
            if (z16) {
                this.X = true;
            }
        }
        if (contentValues.containsKey("PublicInfo")) {
            this.field_PublicInfo = contentValues.getAsByteArray("PublicInfo");
            if (z16) {
                this.Y = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
