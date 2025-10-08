package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class a7 extends ht4.f0 {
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
    public static final int f248200a2;

    /* renamed from: b2 */
    public static final int f248201b2;

    /* renamed from: c2 */
    public static final int f248202c2;

    /* renamed from: d2 */
    public static final int f248203d2;

    /* renamed from: e2 */
    public static final int f248204e2;

    /* renamed from: f2 */
    public static final int f248205f2;

    /* renamed from: g2 */
    public static final int f248206g2;

    /* renamed from: h2 */
    public static final int f248207h2;

    /* renamed from: i2 */
    public static final int f248208i2;

    /* renamed from: j2 */
    public static final ht4.e0 f248209j2;

    /* renamed from: k2 */
    public static final kt4.e f248210k2;

    /* renamed from: l1 */
    public static final int f248211l1;

    /* renamed from: p1 */
    public static final int f248212p1;

    /* renamed from: q1 */
    public static final int f248213q1;

    /* renamed from: r1 */
    public static final int f248214r1;

    /* renamed from: s1 */
    public static final int f248215s1;

    /* renamed from: t1 */
    public static final int f248216t1;

    /* renamed from: u1 */
    public static final int f248217u1;

    /* renamed from: v1 */
    public static final int f248218v1;

    /* renamed from: w1 */
    public static final int f248219w1;

    /* renamed from: x0 */
    public static final lt4.i0 f248220x0;

    /* renamed from: x1 */
    public static final int f248221x1;

    /* renamed from: y0 */
    public static final String[] f248222y0;

    /* renamed from: y1 */
    public static final int f248223y1;

    /* renamed from: z1 */
    public static final int f248224z1;
    public int field_AllVer;
    public int field_BizType;
    public String field_Desc_cn;
    public String field_Desc_en;
    public String field_Desc_hk;
    public String field_Desc_tw;
    public String field_DetailURL;
    public String field_Icon;
    public String field_ImgUrl_android_cn;
    public String field_ImgUrl_android_en;
    public String field_ImgUrl_android_hk;
    public String field_ImgUrl_android_tw;
    public String field_ImgUrl_cn;
    public String field_ImgUrl_en;
    public String field_ImgUrl_hk;
    public String field_ImgUrl_tw;
    public String field_Introduce_cn;
    public String field_Introduce_en;
    public String field_Introduce_hk;
    public String field_Introduce_tw;
    public String field_LabsAppId;
    public int field_Pos;
    public int field_RedPoint;
    public int field_Switch;
    public String field_ThumbUrl_cn;
    public String field_ThumbUrl_en;
    public String field_ThumbUrl_hk;
    public String field_ThumbUrl_tw;
    public String field_TitleKey_android;
    public String field_Title_cn;
    public String field_Title_en;
    public String field_Title_hk;
    public String field_Title_tw;
    public int field_Type;
    public int field_WeAppDebugMode;
    public String field_WeAppPath;
    public String field_WeAppUser;
    public int field_bItemFromXExpt;
    public long field_endtime;
    public String field_expId;
    public int field_idkey;
    public int field_idkeyValue;
    public int field_prioritylevel;
    public long field_sequence;
    public long field_starttime;
    public int field_status;

    /* renamed from: d */
    public boolean f248226d = true;

    /* renamed from: e */
    public boolean f248227e = true;

    /* renamed from: f */
    public boolean f248228f = true;

    /* renamed from: g */
    public boolean f248229g = true;

    /* renamed from: h */
    public boolean f248230h = true;

    /* renamed from: i */
    public boolean f248231i = true;

    /* renamed from: m */
    public boolean f248232m = true;

    /* renamed from: n */
    public boolean f248233n = true;

    /* renamed from: o */
    public boolean f248234o = true;

    /* renamed from: p */
    public boolean f248235p = true;

    /* renamed from: q */
    public boolean f248237q = true;

    /* renamed from: r */
    public boolean f248238r = true;

    /* renamed from: s */
    public boolean f248239s = true;

    /* renamed from: t */
    public boolean f248240t = true;

    /* renamed from: u */
    public boolean f248241u = true;

    /* renamed from: v */
    public boolean f248242v = true;

    /* renamed from: w */
    public boolean f248243w = true;

    /* renamed from: x */
    public boolean f248244x = true;

    /* renamed from: y */
    public boolean f248245y = true;

    /* renamed from: z */
    public boolean f248246z = true;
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
    public boolean f248225J = true;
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
    public boolean f248236p0 = true;

    static {
        lt4.i0 i0Var = new lt4.i0("LabAppInfo");
        f248220x0 = i0Var;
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
        f248222y0 = new String[0];
        f248211l1 = 1758167574;
        f248212p1 = 96960536;
        f248213q1 = 2622298;
        f248214r1 = 1567053517;
        f248215s1 = -1805606060;
        f248216t1 = 1963938402;
        f248217u1 = 30876478;
        f248218v1 = -1828788546;
        f248219w1 = -1828954344;
        f248221x1 = 80436;
        f248223y1 = 1296174903;
        f248224z1 = -1805356078;
        A1 = -1805355926;
        B1 = -1805355542;
        C1 = -1805356016;
        D1 = -1073466183;
        E1 = -1073466031;
        F1 = -1073465647;
        G1 = -1073466121;
        H1 = 1703457707;
        I1 = 1703457859;
        J1 = 1703458243;
        K1 = 1703457769;
        L1 = -2128341457;
        M1 = -1606289880;
        N1 = 1349547969;
        O1 = 852985952;
        P1 = -892481550;
        Q1 = -290517359;
        R1 = -290517207;
        S1 = -290516823;
        T1 = -290517297;
        U1 = 314075022;
        V1 = 314075174;
        W1 = 314075558;
        X1 = 314075084;
        Y1 = -734674017;
        Z1 = 1073334147;
        f248200a2 = 100054884;
        f248201b2 = 976349293;
        f248202c2 = 2273433;
        f248203d2 = 1653245630;
        f248204e2 = 1653245782;
        f248205f2 = 1653246166;
        f248206g2 = 1653245692;
        f248207h2 = 873213424;
        f248208i2 = 108705909;
        f248209j2 = initAutoDBInfo(a7.class);
        f248210k2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[46];
        String[] strArr = new String[47];
        e0Var.f264827c = strArr;
        strArr[0] = "LabsAppId";
        e0Var.f264828d.put("LabsAppId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "LabsAppId";
        e0Var.f264827c[1] = "expId";
        e0Var.f264828d.put("expId", "TEXT default '' ");
        e0Var.f264827c[2] = "Type";
        e0Var.f264828d.put("Type", "INTEGER default '0' ");
        e0Var.f264827c[3] = "BizType";
        e0Var.f264828d.put("BizType", "INTEGER default '0' ");
        e0Var.f264827c[4] = "Switch";
        e0Var.f264828d.put("Switch", "INTEGER default '0' ");
        e0Var.f264827c[5] = "AllVer";
        e0Var.f264828d.put("AllVer", "INTEGER default '0' ");
        e0Var.f264827c[6] = "DetailURL";
        e0Var.f264828d.put("DetailURL", "TEXT");
        e0Var.f264827c[7] = "WeAppUser";
        e0Var.f264828d.put("WeAppUser", "TEXT");
        e0Var.f264827c[8] = "WeAppPath";
        e0Var.f264828d.put("WeAppPath", "TEXT");
        e0Var.f264827c[9] = "Pos";
        e0Var.f264828d.put("Pos", "INTEGER default '0' ");
        e0Var.f264827c[10] = "TitleKey_android";
        e0Var.f264828d.put("TitleKey_android", "TEXT");
        e0Var.f264827c[11] = "Title_cn";
        e0Var.f264828d.put("Title_cn", "TEXT");
        e0Var.f264827c[12] = "Title_hk";
        e0Var.f264828d.put("Title_hk", "TEXT");
        e0Var.f264827c[13] = "Title_tw";
        e0Var.f264828d.put("Title_tw", "TEXT");
        e0Var.f264827c[14] = "Title_en";
        e0Var.f264828d.put("Title_en", "TEXT");
        e0Var.f264827c[15] = "Desc_cn";
        e0Var.f264828d.put("Desc_cn", "TEXT");
        e0Var.f264827c[16] = "Desc_hk";
        e0Var.f264828d.put("Desc_hk", "TEXT");
        e0Var.f264827c[17] = "Desc_tw";
        e0Var.f264828d.put("Desc_tw", "TEXT");
        e0Var.f264827c[18] = "Desc_en";
        e0Var.f264828d.put("Desc_en", "TEXT");
        e0Var.f264827c[19] = "Introduce_cn";
        e0Var.f264828d.put("Introduce_cn", "TEXT");
        e0Var.f264827c[20] = "Introduce_hk";
        e0Var.f264828d.put("Introduce_hk", "TEXT");
        e0Var.f264827c[21] = "Introduce_tw";
        e0Var.f264828d.put("Introduce_tw", "TEXT");
        e0Var.f264827c[22] = "Introduce_en";
        e0Var.f264828d.put("Introduce_en", "TEXT");
        e0Var.f264827c[23] = "starttime";
        e0Var.f264828d.put("starttime", "LONG");
        e0Var.f264827c[24] = "endtime";
        e0Var.f264828d.put("endtime", "LONG");
        e0Var.f264827c[25] = "sequence";
        e0Var.f264828d.put("sequence", "LONG");
        e0Var.f264827c[26] = "prioritylevel";
        e0Var.f264828d.put("prioritylevel", "INTEGER");
        e0Var.f264827c[27] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[28] = "ThumbUrl_cn";
        e0Var.f264828d.put("ThumbUrl_cn", "TEXT");
        e0Var.f264827c[29] = "ThumbUrl_hk";
        e0Var.f264828d.put("ThumbUrl_hk", "TEXT");
        e0Var.f264827c[30] = "ThumbUrl_tw";
        e0Var.f264828d.put("ThumbUrl_tw", "TEXT");
        e0Var.f264827c[31] = "ThumbUrl_en";
        e0Var.f264828d.put("ThumbUrl_en", "TEXT");
        e0Var.f264827c[32] = "ImgUrl_android_cn";
        e0Var.f264828d.put("ImgUrl_android_cn", "TEXT");
        e0Var.f264827c[33] = "ImgUrl_android_hk";
        e0Var.f264828d.put("ImgUrl_android_hk", "TEXT");
        e0Var.f264827c[34] = "ImgUrl_android_tw";
        e0Var.f264828d.put("ImgUrl_android_tw", "TEXT");
        e0Var.f264827c[35] = "ImgUrl_android_en";
        e0Var.f264828d.put("ImgUrl_android_en", "TEXT");
        e0Var.f264827c[36] = "RedPoint";
        e0Var.f264828d.put("RedPoint", "INTEGER");
        e0Var.f264827c[37] = "WeAppDebugMode";
        e0Var.f264828d.put("WeAppDebugMode", "INTEGER");
        e0Var.f264827c[38] = "idkey";
        e0Var.f264828d.put("idkey", "INTEGER");
        e0Var.f264827c[39] = "idkeyValue";
        e0Var.f264828d.put("idkeyValue", "INTEGER");
        e0Var.f264827c[40] = "Icon";
        e0Var.f264828d.put("Icon", "TEXT");
        e0Var.f264827c[41] = "ImgUrl_cn";
        e0Var.f264828d.put("ImgUrl_cn", "TEXT");
        e0Var.f264827c[42] = "ImgUrl_hk";
        e0Var.f264828d.put("ImgUrl_hk", "TEXT");
        e0Var.f264827c[43] = "ImgUrl_tw";
        e0Var.f264828d.put("ImgUrl_tw", "TEXT");
        e0Var.f264827c[44] = "ImgUrl_en";
        e0Var.f264828d.put("ImgUrl_en", "TEXT");
        e0Var.f264827c[45] = "bItemFromXExpt";
        e0Var.f264828d.put("bItemFromXExpt", "INTEGER");
        e0Var.f264827c[46] = "rowid";
        e0Var.f264829e = " LabsAppId TEXT PRIMARY KEY ,  expId TEXT default '' ,  Type INTEGER default '0' ,  BizType INTEGER default '0' ,  Switch INTEGER default '0' ,  AllVer INTEGER default '0' ,  DetailURL TEXT,  WeAppUser TEXT,  WeAppPath TEXT,  Pos INTEGER default '0' ,  TitleKey_android TEXT,  Title_cn TEXT,  Title_hk TEXT,  Title_tw TEXT,  Title_en TEXT,  Desc_cn TEXT,  Desc_hk TEXT,  Desc_tw TEXT,  Desc_en TEXT,  Introduce_cn TEXT,  Introduce_hk TEXT,  Introduce_tw TEXT,  Introduce_en TEXT,  starttime LONG,  endtime LONG,  sequence LONG,  prioritylevel INTEGER,  status INTEGER,  ThumbUrl_cn TEXT,  ThumbUrl_hk TEXT,  ThumbUrl_tw TEXT,  ThumbUrl_en TEXT,  ImgUrl_android_cn TEXT,  ImgUrl_android_hk TEXT,  ImgUrl_android_tw TEXT,  ImgUrl_android_en TEXT,  RedPoint INTEGER,  WeAppDebugMode INTEGER,  idkey INTEGER,  idkeyValue INTEGER,  Icon TEXT,  ImgUrl_cn TEXT,  ImgUrl_hk TEXT,  ImgUrl_tw TEXT,  ImgUrl_en TEXT,  bItemFromXExpt INTEGER";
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
            if (f248211l1 == iHashCode) {
                try {
                    this.field_LabsAppId = cursor.getString(i16);
                    this.f248226d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248212p1 == iHashCode) {
                try {
                    this.field_expId = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248213q1 == iHashCode) {
                try {
                    this.field_Type = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248214r1 == iHashCode) {
                try {
                    this.field_BizType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248215s1 == iHashCode) {
                try {
                    this.field_Switch = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248216t1 == iHashCode) {
                try {
                    this.field_AllVer = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248217u1 == iHashCode) {
                try {
                    this.field_DetailURL = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248218v1 == iHashCode) {
                try {
                    this.field_WeAppUser = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248219w1 == iHashCode) {
                try {
                    this.field_WeAppPath = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248221x1 == iHashCode) {
                try {
                    this.field_Pos = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248223y1 == iHashCode) {
                try {
                    this.field_TitleKey_android = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248224z1 == iHashCode) {
                try {
                    this.field_Title_cn = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_Title_hk = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_Title_tw = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_Title_en = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_Desc_cn = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_Desc_hk = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_Desc_tw = cursor.getString(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_Desc_en = cursor.getString(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_Introduce_cn = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_Introduce_hk = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_Introduce_tw = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_Introduce_en = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_starttime = cursor.getLong(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_endtime = cursor.getLong(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_sequence = cursor.getLong(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_prioritylevel = cursor.getInt(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_ThumbUrl_cn = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_ThumbUrl_hk = cursor.getString(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_ThumbUrl_tw = cursor.getString(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_ThumbUrl_en = cursor.getString(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_ImgUrl_android_cn = cursor.getString(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_ImgUrl_android_hk = cursor.getString(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_ImgUrl_android_tw = cursor.getString(i16);
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_ImgUrl_android_en = cursor.getString(i16);
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_RedPoint = cursor.getInt(i16);
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    this.field_WeAppDebugMode = cursor.getInt(i16);
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248200a2 == iHashCode) {
                try {
                    this.field_idkey = cursor.getInt(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248201b2 == iHashCode) {
                try {
                    this.field_idkeyValue = cursor.getInt(i16);
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248202c2 == iHashCode) {
                try {
                    this.field_Icon = cursor.getString(i16);
                } catch (Throwable th46) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248203d2 == iHashCode) {
                try {
                    this.field_ImgUrl_cn = cursor.getString(i16);
                } catch (Throwable th47) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248204e2 == iHashCode) {
                try {
                    this.field_ImgUrl_hk = cursor.getString(i16);
                } catch (Throwable th48) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248205f2 == iHashCode) {
                try {
                    this.field_ImgUrl_tw = cursor.getString(i16);
                } catch (Throwable th49) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th49, "convertFrom %s", columnNames[i16]);
                    String str44 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248206g2 == iHashCode) {
                try {
                    this.field_ImgUrl_en = cursor.getString(i16);
                } catch (Throwable th50) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th50, "convertFrom %s", columnNames[i16]);
                    String str45 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248207h2 == iHashCode) {
                try {
                    this.field_bItemFromXExpt = cursor.getInt(i16);
                } catch (Throwable th51) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseLabAppInfo", th51, "convertFrom %s", columnNames[i16]);
                    String str46 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f248208i2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f248226d) {
            contentValues.put("LabsAppId", this.field_LabsAppId);
        }
        if (this.field_expId == null) {
            this.field_expId = "";
        }
        if (this.f248227e) {
            contentValues.put("expId", this.field_expId);
        }
        if (this.f248228f) {
            contentValues.put("Type", Integer.valueOf(this.field_Type));
        }
        if (this.f248229g) {
            contentValues.put("BizType", Integer.valueOf(this.field_BizType));
        }
        if (this.f248230h) {
            contentValues.put("Switch", Integer.valueOf(this.field_Switch));
        }
        if (this.f248231i) {
            contentValues.put("AllVer", Integer.valueOf(this.field_AllVer));
        }
        if (this.f248232m) {
            contentValues.put("DetailURL", this.field_DetailURL);
        }
        if (this.f248233n) {
            contentValues.put("WeAppUser", this.field_WeAppUser);
        }
        if (this.f248234o) {
            contentValues.put("WeAppPath", this.field_WeAppPath);
        }
        if (this.f248235p) {
            contentValues.put("Pos", Integer.valueOf(this.field_Pos));
        }
        if (this.f248237q) {
            contentValues.put("TitleKey_android", this.field_TitleKey_android);
        }
        if (this.f248238r) {
            contentValues.put("Title_cn", this.field_Title_cn);
        }
        if (this.f248239s) {
            contentValues.put("Title_hk", this.field_Title_hk);
        }
        if (this.f248240t) {
            contentValues.put("Title_tw", this.field_Title_tw);
        }
        if (this.f248241u) {
            contentValues.put("Title_en", this.field_Title_en);
        }
        if (this.f248242v) {
            contentValues.put("Desc_cn", this.field_Desc_cn);
        }
        if (this.f248243w) {
            contentValues.put("Desc_hk", this.field_Desc_hk);
        }
        if (this.f248244x) {
            contentValues.put("Desc_tw", this.field_Desc_tw);
        }
        if (this.f248245y) {
            contentValues.put("Desc_en", this.field_Desc_en);
        }
        if (this.f248246z) {
            contentValues.put("Introduce_cn", this.field_Introduce_cn);
        }
        if (this.A) {
            contentValues.put("Introduce_hk", this.field_Introduce_hk);
        }
        if (this.B) {
            contentValues.put("Introduce_tw", this.field_Introduce_tw);
        }
        if (this.C) {
            contentValues.put("Introduce_en", this.field_Introduce_en);
        }
        if (this.D) {
            contentValues.put("starttime", Long.valueOf(this.field_starttime));
        }
        if (this.E) {
            contentValues.put("endtime", Long.valueOf(this.field_endtime));
        }
        if (this.F) {
            contentValues.put("sequence", Long.valueOf(this.field_sequence));
        }
        if (this.G) {
            contentValues.put("prioritylevel", Integer.valueOf(this.field_prioritylevel));
        }
        if (this.H) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.I) {
            contentValues.put("ThumbUrl_cn", this.field_ThumbUrl_cn);
        }
        if (this.f248225J) {
            contentValues.put("ThumbUrl_hk", this.field_ThumbUrl_hk);
        }
        if (this.K) {
            contentValues.put("ThumbUrl_tw", this.field_ThumbUrl_tw);
        }
        if (this.L) {
            contentValues.put("ThumbUrl_en", this.field_ThumbUrl_en);
        }
        if (this.M) {
            contentValues.put("ImgUrl_android_cn", this.field_ImgUrl_android_cn);
        }
        if (this.N) {
            contentValues.put("ImgUrl_android_hk", this.field_ImgUrl_android_hk);
        }
        if (this.P) {
            contentValues.put("ImgUrl_android_tw", this.field_ImgUrl_android_tw);
        }
        if (this.Q) {
            contentValues.put("ImgUrl_android_en", this.field_ImgUrl_android_en);
        }
        if (this.R) {
            contentValues.put("RedPoint", Integer.valueOf(this.field_RedPoint));
        }
        if (this.S) {
            contentValues.put("WeAppDebugMode", Integer.valueOf(this.field_WeAppDebugMode));
        }
        if (this.T) {
            contentValues.put("idkey", Integer.valueOf(this.field_idkey));
        }
        if (this.U) {
            contentValues.put("idkeyValue", Integer.valueOf(this.field_idkeyValue));
        }
        if (this.V) {
            contentValues.put("Icon", this.field_Icon);
        }
        if (this.W) {
            contentValues.put("ImgUrl_cn", this.field_ImgUrl_cn);
        }
        if (this.X) {
            contentValues.put("ImgUrl_hk", this.field_ImgUrl_hk);
        }
        if (this.Y) {
            contentValues.put("ImgUrl_tw", this.field_ImgUrl_tw);
        }
        if (this.Z) {
            contentValues.put("ImgUrl_en", this.field_ImgUrl_en);
        }
        if (this.f248236p0) {
            contentValues.put("bItemFromXExpt", Integer.valueOf(this.field_bItemFromXExpt));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseLabAppInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS LabAppInfo ( ");
        ht4.e0 e0Var = f248209j2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f248222y0) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLabAppInfo", "createTableSql %s", str2);
            i0Var.i("LabAppInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "LabAppInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLabAppInfo", "updateTableSql %s", str3);
            i0Var.i("LabAppInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseLabAppInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f248209j2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return f248210k2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_LabsAppId;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f248220x0;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f248220x0.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("LabsAppId")) {
            this.field_LabsAppId = contentValues.getAsString("LabsAppId");
            if (z16) {
                this.f248226d = true;
            }
        }
        if (contentValues.containsKey("expId")) {
            this.field_expId = contentValues.getAsString("expId");
            if (z16) {
                this.f248227e = true;
            }
        }
        if (contentValues.containsKey("Type")) {
            this.field_Type = contentValues.getAsInteger("Type").intValue();
            if (z16) {
                this.f248228f = true;
            }
        }
        if (contentValues.containsKey("BizType")) {
            this.field_BizType = contentValues.getAsInteger("BizType").intValue();
            if (z16) {
                this.f248229g = true;
            }
        }
        if (contentValues.containsKey("Switch")) {
            this.field_Switch = contentValues.getAsInteger("Switch").intValue();
            if (z16) {
                this.f248230h = true;
            }
        }
        if (contentValues.containsKey("AllVer")) {
            this.field_AllVer = contentValues.getAsInteger("AllVer").intValue();
            if (z16) {
                this.f248231i = true;
            }
        }
        if (contentValues.containsKey("DetailURL")) {
            this.field_DetailURL = contentValues.getAsString("DetailURL");
            if (z16) {
                this.f248232m = true;
            }
        }
        if (contentValues.containsKey("WeAppUser")) {
            this.field_WeAppUser = contentValues.getAsString("WeAppUser");
            if (z16) {
                this.f248233n = true;
            }
        }
        if (contentValues.containsKey("WeAppPath")) {
            this.field_WeAppPath = contentValues.getAsString("WeAppPath");
            if (z16) {
                this.f248234o = true;
            }
        }
        if (contentValues.containsKey("Pos")) {
            this.field_Pos = contentValues.getAsInteger("Pos").intValue();
            if (z16) {
                this.f248235p = true;
            }
        }
        if (contentValues.containsKey("TitleKey_android")) {
            this.field_TitleKey_android = contentValues.getAsString("TitleKey_android");
            if (z16) {
                this.f248237q = true;
            }
        }
        if (contentValues.containsKey("Title_cn")) {
            this.field_Title_cn = contentValues.getAsString("Title_cn");
            if (z16) {
                this.f248238r = true;
            }
        }
        if (contentValues.containsKey("Title_hk")) {
            this.field_Title_hk = contentValues.getAsString("Title_hk");
            if (z16) {
                this.f248239s = true;
            }
        }
        if (contentValues.containsKey("Title_tw")) {
            this.field_Title_tw = contentValues.getAsString("Title_tw");
            if (z16) {
                this.f248240t = true;
            }
        }
        if (contentValues.containsKey("Title_en")) {
            this.field_Title_en = contentValues.getAsString("Title_en");
            if (z16) {
                this.f248241u = true;
            }
        }
        if (contentValues.containsKey("Desc_cn")) {
            this.field_Desc_cn = contentValues.getAsString("Desc_cn");
            if (z16) {
                this.f248242v = true;
            }
        }
        if (contentValues.containsKey("Desc_hk")) {
            this.field_Desc_hk = contentValues.getAsString("Desc_hk");
            if (z16) {
                this.f248243w = true;
            }
        }
        if (contentValues.containsKey("Desc_tw")) {
            this.field_Desc_tw = contentValues.getAsString("Desc_tw");
            if (z16) {
                this.f248244x = true;
            }
        }
        if (contentValues.containsKey("Desc_en")) {
            this.field_Desc_en = contentValues.getAsString("Desc_en");
            if (z16) {
                this.f248245y = true;
            }
        }
        if (contentValues.containsKey("Introduce_cn")) {
            this.field_Introduce_cn = contentValues.getAsString("Introduce_cn");
            if (z16) {
                this.f248246z = true;
            }
        }
        if (contentValues.containsKey("Introduce_hk")) {
            this.field_Introduce_hk = contentValues.getAsString("Introduce_hk");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("Introduce_tw")) {
            this.field_Introduce_tw = contentValues.getAsString("Introduce_tw");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("Introduce_en")) {
            this.field_Introduce_en = contentValues.getAsString("Introduce_en");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("starttime")) {
            this.field_starttime = contentValues.getAsLong("starttime").longValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("endtime")) {
            this.field_endtime = contentValues.getAsLong("endtime").longValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("sequence")) {
            this.field_sequence = contentValues.getAsLong("sequence").longValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("prioritylevel")) {
            this.field_prioritylevel = contentValues.getAsInteger("prioritylevel").intValue();
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("ThumbUrl_cn")) {
            this.field_ThumbUrl_cn = contentValues.getAsString("ThumbUrl_cn");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("ThumbUrl_hk")) {
            this.field_ThumbUrl_hk = contentValues.getAsString("ThumbUrl_hk");
            if (z16) {
                this.f248225J = true;
            }
        }
        if (contentValues.containsKey("ThumbUrl_tw")) {
            this.field_ThumbUrl_tw = contentValues.getAsString("ThumbUrl_tw");
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("ThumbUrl_en")) {
            this.field_ThumbUrl_en = contentValues.getAsString("ThumbUrl_en");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_android_cn")) {
            this.field_ImgUrl_android_cn = contentValues.getAsString("ImgUrl_android_cn");
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_android_hk")) {
            this.field_ImgUrl_android_hk = contentValues.getAsString("ImgUrl_android_hk");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_android_tw")) {
            this.field_ImgUrl_android_tw = contentValues.getAsString("ImgUrl_android_tw");
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_android_en")) {
            this.field_ImgUrl_android_en = contentValues.getAsString("ImgUrl_android_en");
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("RedPoint")) {
            this.field_RedPoint = contentValues.getAsInteger("RedPoint").intValue();
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("WeAppDebugMode")) {
            this.field_WeAppDebugMode = contentValues.getAsInteger("WeAppDebugMode").intValue();
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("idkey")) {
            this.field_idkey = contentValues.getAsInteger("idkey").intValue();
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("idkeyValue")) {
            this.field_idkeyValue = contentValues.getAsInteger("idkeyValue").intValue();
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("Icon")) {
            this.field_Icon = contentValues.getAsString("Icon");
            if (z16) {
                this.V = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_cn")) {
            this.field_ImgUrl_cn = contentValues.getAsString("ImgUrl_cn");
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_hk")) {
            this.field_ImgUrl_hk = contentValues.getAsString("ImgUrl_hk");
            if (z16) {
                this.X = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_tw")) {
            this.field_ImgUrl_tw = contentValues.getAsString("ImgUrl_tw");
            if (z16) {
                this.Y = true;
            }
        }
        if (contentValues.containsKey("ImgUrl_en")) {
            this.field_ImgUrl_en = contentValues.getAsString("ImgUrl_en");
            if (z16) {
                this.Z = true;
            }
        }
        if (contentValues.containsKey("bItemFromXExpt")) {
            this.field_bItemFromXExpt = contentValues.getAsInteger("bItemFromXExpt").intValue();
            if (z16) {
                this.f248236p0 = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
