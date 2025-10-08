package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class p2 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final ht4.e0 D1;
    public static final kt4.e E1;
    public static final lt4.i0 K;
    public static final String[] L;
    public static final int M;
    public static final int N;
    public static final int P;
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
    public static final int f251681l1;

    /* renamed from: p0 */
    public static final int f251682p0;

    /* renamed from: p1 */
    public static final int f251683p1;

    /* renamed from: q1 */
    public static final int f251684q1;

    /* renamed from: r1 */
    public static final int f251685r1;

    /* renamed from: s1 */
    public static final int f251686s1;

    /* renamed from: t1 */
    public static final int f251687t1;

    /* renamed from: u1 */
    public static final int f251688u1;

    /* renamed from: v1 */
    public static final int f251689v1;

    /* renamed from: w1 */
    public static final int f251690w1;

    /* renamed from: x0 */
    public static final int f251691x0;

    /* renamed from: x1 */
    public static final int f251692x1;

    /* renamed from: y0 */
    public static final int f251693y0;

    /* renamed from: y1 */
    public static final int f251694y1;

    /* renamed from: z1 */
    public static final int f251695z1;
    public String field_BigIconUrl;
    public String field_MutiLanName;
    public int field_buttonType;
    public int field_count;
    public int field_flag;
    public int field_idx;
    public String field_ipKey;
    public String field_lang;
    public long field_lastUseTime;
    public String field_packAuthInfo;
    public String field_packCopyright;
    public String field_packCoverUrl;
    public String field_packDesc;
    public long field_packExpire;
    public int field_packFlag;
    public String field_packGrayIconUrl;
    public String field_packIconUrl;
    public String field_packName;
    public String field_packPrice;
    public int field_packStatus;
    public long field_packTimeStamp;
    public int field_packType;
    public String field_productID;
    public int field_recommand;
    public int field_recommandType;
    public String field_recommandWord;
    public int field_sort;
    public int field_status;
    public int field_sync;
    public int field_type;

    /* renamed from: d */
    public boolean f251697d = true;

    /* renamed from: e */
    public boolean f251698e = true;

    /* renamed from: f */
    public boolean f251699f = true;

    /* renamed from: g */
    public boolean f251700g = true;

    /* renamed from: h */
    public boolean f251701h = true;

    /* renamed from: i */
    public boolean f251702i = true;

    /* renamed from: m */
    public boolean f251703m = true;

    /* renamed from: n */
    public boolean f251704n = true;

    /* renamed from: o */
    public boolean f251705o = true;

    /* renamed from: p */
    public boolean f251706p = true;

    /* renamed from: q */
    public boolean f251707q = true;

    /* renamed from: r */
    public boolean f251708r = true;

    /* renamed from: s */
    public boolean f251709s = true;

    /* renamed from: t */
    public boolean f251710t = true;

    /* renamed from: u */
    public boolean f251711u = true;

    /* renamed from: v */
    public boolean f251712v = true;

    /* renamed from: w */
    public boolean f251713w = true;

    /* renamed from: x */
    public boolean f251714x = true;

    /* renamed from: y */
    public boolean f251715y = true;

    /* renamed from: z */
    public boolean f251716z = true;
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
    public boolean f251696J = true;

    static {
        lt4.i0 i0Var = new lt4.i0("EmojiGroupInfo");
        K = i0Var;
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
        L = new String[0];
        M = -1051830710;
        N = 979167709;
        P = 2035803770;
        Q = 675538801;
        R = 750296132;
        S = 750002250;
        T = -1835712593;
        U = 1786693296;
        V = 750498035;
        W = 750068005;
        X = -756247400;
        Y = 1807631069;
        Z = -990020178;
        f251682p0 = 3575610;
        f251691x0 = -892481550;
        f251693y0 = 3536286;
        f251681l1 = 1736147326;
        f251683p1 = -359569557;
        f251684q1 = 3145580;
        f251685r1 = 989200824;
        f251686s1 = 3545755;
        f251687t1 = 104125;
        f251688u1 = 1535109430;
        f251689v1 = -1731535161;
        f251690w1 = -396990190;
        f251692x1 = 3314158;
        f251694y1 = -396910366;
        f251695z1 = 358564236;
        A1 = 94851343;
        B1 = 100381624;
        C1 = 108705909;
        D1 = initAutoDBInfo(p2.class);
        E1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[30];
        String[] strArr = new String[31];
        e0Var.f264827c = strArr;
        strArr[0] = "productID";
        e0Var.f264828d.put("productID", "TEXT PRIMARY KEY  COLLATE NOCASE ");
        e0Var.f264826b = "productID";
        e0Var.f264827c[1] = "packIconUrl";
        e0Var.f264828d.put("packIconUrl", "TEXT");
        e0Var.f264827c[2] = "packGrayIconUrl";
        e0Var.f264828d.put("packGrayIconUrl", "TEXT");
        e0Var.f264827c[3] = "packCoverUrl";
        e0Var.f264828d.put("packCoverUrl", "TEXT");
        e0Var.f264827c[4] = "packName";
        e0Var.f264828d.put("packName", "TEXT");
        e0Var.f264827c[5] = "packDesc";
        e0Var.f264828d.put("packDesc", "TEXT");
        e0Var.f264827c[6] = "packAuthInfo";
        e0Var.f264828d.put("packAuthInfo", "TEXT");
        e0Var.f264827c[7] = "packPrice";
        e0Var.f264828d.put("packPrice", "TEXT");
        e0Var.f264827c[8] = "packType";
        e0Var.f264828d.put("packType", "INTEGER");
        e0Var.f264827c[9] = "packFlag";
        e0Var.f264828d.put("packFlag", "INTEGER");
        e0Var.f264827c[10] = "packExpire";
        e0Var.f264828d.put("packExpire", "LONG");
        e0Var.f264827c[11] = "packTimeStamp";
        e0Var.f264828d.put("packTimeStamp", "LONG");
        e0Var.f264827c[12] = "packCopyright";
        e0Var.f264828d.put("packCopyright", "TEXT");
        e0Var.f264827c[13] = "type";
        e0Var.f264828d.put("type", "INTEGER");
        e0Var.f264827c[14] = "status";
        e0Var.f264828d.put("status", "INTEGER");
        e0Var.f264827c[15] = "sort";
        e0Var.f264828d.put("sort", "INTEGER default '1' ");
        e0Var.f264827c[16] = "lastUseTime";
        e0Var.f264828d.put("lastUseTime", "LONG");
        e0Var.f264827c[17] = "packStatus";
        e0Var.f264828d.put("packStatus", "INTEGER default '0' ");
        e0Var.f264827c[18] = "flag";
        e0Var.f264828d.put("flag", "INTEGER default '0' ");
        e0Var.f264827c[19] = "recommand";
        e0Var.f264828d.put("recommand", "INTEGER default '0' ");
        e0Var.f264827c[20] = "sync";
        e0Var.f264828d.put("sync", "INTEGER default '0' ");
        e0Var.f264827c[21] = "idx";
        e0Var.f264828d.put("idx", "INTEGER default '0' ");
        e0Var.f264827c[22] = "BigIconUrl";
        e0Var.f264828d.put("BigIconUrl", "TEXT");
        e0Var.f264827c[23] = "MutiLanName";
        e0Var.f264828d.put("MutiLanName", "TEXT");
        e0Var.f264827c[24] = "recommandType";
        e0Var.f264828d.put("recommandType", "INTEGER default '-1' ");
        e0Var.f264827c[25] = "lang";
        e0Var.f264828d.put("lang", "TEXT");
        e0Var.f264827c[26] = "recommandWord";
        e0Var.f264828d.put("recommandWord", "TEXT");
        e0Var.f264827c[27] = "buttonType";
        e0Var.f264828d.put("buttonType", "INTEGER");
        e0Var.f264827c[28] = "count";
        e0Var.f264828d.put("count", "INTEGER");
        e0Var.f264827c[29] = "ipKey";
        e0Var.f264828d.put("ipKey", "TEXT");
        e0Var.f264827c[30] = "rowid";
        e0Var.f264829e = " productID TEXT PRIMARY KEY  COLLATE NOCASE ,  packIconUrl TEXT,  packGrayIconUrl TEXT,  packCoverUrl TEXT,  packName TEXT,  packDesc TEXT,  packAuthInfo TEXT,  packPrice TEXT,  packType INTEGER,  packFlag INTEGER,  packExpire LONG,  packTimeStamp LONG,  packCopyright TEXT,  type INTEGER,  status INTEGER,  sort INTEGER default '1' ,  lastUseTime LONG,  packStatus INTEGER default '0' ,  flag INTEGER default '0' ,  recommand INTEGER default '0' ,  sync INTEGER default '0' ,  idx INTEGER default '0' ,  BigIconUrl TEXT,  MutiLanName TEXT,  recommandType INTEGER default '-1' ,  lang TEXT,  recommandWord TEXT,  buttonType INTEGER,  count INTEGER,  ipKey TEXT";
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
            if (M == iHashCode) {
                try {
                    this.field_productID = cursor.getString(i16);
                    this.f251697d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N == iHashCode) {
                try {
                    this.field_packIconUrl = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P == iHashCode) {
                try {
                    this.field_packGrayIconUrl = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_packCoverUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_packName = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_packDesc = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_packAuthInfo = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_packPrice = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_packType = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_packFlag = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_packExpire = cursor.getLong(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_packTimeStamp = cursor.getLong(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_packCopyright = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251682p0 == iHashCode) {
                try {
                    this.field_type = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251691x0 == iHashCode) {
                try {
                    this.field_status = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251693y0 == iHashCode) {
                try {
                    this.field_sort = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251681l1 == iHashCode) {
                try {
                    this.field_lastUseTime = cursor.getLong(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251683p1 == iHashCode) {
                try {
                    this.field_packStatus = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251684q1 == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251685r1 == iHashCode) {
                try {
                    this.field_recommand = cursor.getInt(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251686s1 == iHashCode) {
                try {
                    this.field_sync = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251687t1 == iHashCode) {
                try {
                    this.field_idx = cursor.getInt(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251688u1 == iHashCode) {
                try {
                    this.field_BigIconUrl = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251689v1 == iHashCode) {
                try {
                    this.field_MutiLanName = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251690w1 == iHashCode) {
                try {
                    this.field_recommandType = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251692x1 == iHashCode) {
                try {
                    this.field_lang = cursor.getString(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251694y1 == iHashCode) {
                try {
                    this.field_recommandWord = cursor.getString(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251695z1 == iHashCode) {
                try {
                    this.field_buttonType = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_count = cursor.getInt(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_ipKey = cursor.getString(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseEmojiGroupInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251697d) {
            contentValues.put("productID", this.field_productID);
        }
        if (this.f251698e) {
            contentValues.put("packIconUrl", this.field_packIconUrl);
        }
        if (this.f251699f) {
            contentValues.put("packGrayIconUrl", this.field_packGrayIconUrl);
        }
        if (this.f251700g) {
            contentValues.put("packCoverUrl", this.field_packCoverUrl);
        }
        if (this.f251701h) {
            contentValues.put("packName", this.field_packName);
        }
        if (this.f251702i) {
            contentValues.put("packDesc", this.field_packDesc);
        }
        if (this.f251703m) {
            contentValues.put("packAuthInfo", this.field_packAuthInfo);
        }
        if (this.f251704n) {
            contentValues.put("packPrice", this.field_packPrice);
        }
        if (this.f251705o) {
            contentValues.put("packType", Integer.valueOf(this.field_packType));
        }
        if (this.f251706p) {
            contentValues.put("packFlag", Integer.valueOf(this.field_packFlag));
        }
        if (this.f251707q) {
            contentValues.put("packExpire", Long.valueOf(this.field_packExpire));
        }
        if (this.f251708r) {
            contentValues.put("packTimeStamp", Long.valueOf(this.field_packTimeStamp));
        }
        if (this.f251709s) {
            contentValues.put("packCopyright", this.field_packCopyright);
        }
        if (this.f251710t) {
            contentValues.put("type", Integer.valueOf(this.field_type));
        }
        if (this.f251711u) {
            contentValues.put("status", Integer.valueOf(this.field_status));
        }
        if (this.f251712v) {
            contentValues.put("sort", Integer.valueOf(this.field_sort));
        }
        if (this.f251713w) {
            contentValues.put("lastUseTime", Long.valueOf(this.field_lastUseTime));
        }
        if (this.f251714x) {
            contentValues.put("packStatus", Integer.valueOf(this.field_packStatus));
        }
        if (this.f251715y) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
        }
        if (this.f251716z) {
            contentValues.put("recommand", Integer.valueOf(this.field_recommand));
        }
        if (this.A) {
            contentValues.put("sync", Integer.valueOf(this.field_sync));
        }
        if (this.B) {
            contentValues.put("idx", Integer.valueOf(this.field_idx));
        }
        if (this.C) {
            contentValues.put("BigIconUrl", this.field_BigIconUrl);
        }
        if (this.D) {
            contentValues.put("MutiLanName", this.field_MutiLanName);
        }
        if (this.E) {
            contentValues.put("recommandType", Integer.valueOf(this.field_recommandType));
        }
        if (this.F) {
            contentValues.put("lang", this.field_lang);
        }
        if (this.G) {
            contentValues.put("recommandWord", this.field_recommandWord);
        }
        if (this.H) {
            contentValues.put("buttonType", Integer.valueOf(this.field_buttonType));
        }
        if (this.I) {
            contentValues.put("count", Integer.valueOf(this.field_count));
        }
        if (this.f251696J) {
            contentValues.put("ipKey", this.field_ipKey);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseEmojiGroupInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS EmojiGroupInfo ( ");
        ht4.e0 e0Var = D1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : L) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiGroupInfo", "createTableSql %s", str2);
            i0Var.i("EmojiGroupInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "EmojiGroupInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiGroupInfo", "updateTableSql %s", str3);
            i0Var.i("EmojiGroupInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseEmojiGroupInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return D1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return E1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_productID;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return K;
    }

    @Override // ht4.f0
    public String getTableName() {
        return K.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("productID")) {
            this.field_productID = contentValues.getAsString("productID");
            if (z16) {
                this.f251697d = true;
            }
        }
        if (contentValues.containsKey("packIconUrl")) {
            this.field_packIconUrl = contentValues.getAsString("packIconUrl");
            if (z16) {
                this.f251698e = true;
            }
        }
        if (contentValues.containsKey("packGrayIconUrl")) {
            this.field_packGrayIconUrl = contentValues.getAsString("packGrayIconUrl");
            if (z16) {
                this.f251699f = true;
            }
        }
        if (contentValues.containsKey("packCoverUrl")) {
            this.field_packCoverUrl = contentValues.getAsString("packCoverUrl");
            if (z16) {
                this.f251700g = true;
            }
        }
        if (contentValues.containsKey("packName")) {
            this.field_packName = contentValues.getAsString("packName");
            if (z16) {
                this.f251701h = true;
            }
        }
        if (contentValues.containsKey("packDesc")) {
            this.field_packDesc = contentValues.getAsString("packDesc");
            if (z16) {
                this.f251702i = true;
            }
        }
        if (contentValues.containsKey("packAuthInfo")) {
            this.field_packAuthInfo = contentValues.getAsString("packAuthInfo");
            if (z16) {
                this.f251703m = true;
            }
        }
        if (contentValues.containsKey("packPrice")) {
            this.field_packPrice = contentValues.getAsString("packPrice");
            if (z16) {
                this.f251704n = true;
            }
        }
        if (contentValues.containsKey("packType")) {
            this.field_packType = contentValues.getAsInteger("packType").intValue();
            if (z16) {
                this.f251705o = true;
            }
        }
        if (contentValues.containsKey("packFlag")) {
            this.field_packFlag = contentValues.getAsInteger("packFlag").intValue();
            if (z16) {
                this.f251706p = true;
            }
        }
        if (contentValues.containsKey("packExpire")) {
            this.field_packExpire = contentValues.getAsLong("packExpire").longValue();
            if (z16) {
                this.f251707q = true;
            }
        }
        if (contentValues.containsKey("packTimeStamp")) {
            this.field_packTimeStamp = contentValues.getAsLong("packTimeStamp").longValue();
            if (z16) {
                this.f251708r = true;
            }
        }
        if (contentValues.containsKey("packCopyright")) {
            this.field_packCopyright = contentValues.getAsString("packCopyright");
            if (z16) {
                this.f251709s = true;
            }
        }
        if (contentValues.containsKey("type")) {
            this.field_type = contentValues.getAsInteger("type").intValue();
            if (z16) {
                this.f251710t = true;
            }
        }
        if (contentValues.containsKey("status")) {
            this.field_status = contentValues.getAsInteger("status").intValue();
            if (z16) {
                this.f251711u = true;
            }
        }
        if (contentValues.containsKey("sort")) {
            this.field_sort = contentValues.getAsInteger("sort").intValue();
            if (z16) {
                this.f251712v = true;
            }
        }
        if (contentValues.containsKey("lastUseTime")) {
            this.field_lastUseTime = contentValues.getAsLong("lastUseTime").longValue();
            if (z16) {
                this.f251713w = true;
            }
        }
        if (contentValues.containsKey("packStatus")) {
            this.field_packStatus = contentValues.getAsInteger("packStatus").intValue();
            if (z16) {
                this.f251714x = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f251715y = true;
            }
        }
        if (contentValues.containsKey("recommand")) {
            this.field_recommand = contentValues.getAsInteger("recommand").intValue();
            if (z16) {
                this.f251716z = true;
            }
        }
        if (contentValues.containsKey("sync")) {
            this.field_sync = contentValues.getAsInteger("sync").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("idx")) {
            this.field_idx = contentValues.getAsInteger("idx").intValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("BigIconUrl")) {
            this.field_BigIconUrl = contentValues.getAsString("BigIconUrl");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("MutiLanName")) {
            this.field_MutiLanName = contentValues.getAsString("MutiLanName");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("recommandType")) {
            this.field_recommandType = contentValues.getAsInteger("recommandType").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("lang")) {
            this.field_lang = contentValues.getAsString("lang");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("recommandWord")) {
            this.field_recommandWord = contentValues.getAsString("recommandWord");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("buttonType")) {
            this.field_buttonType = contentValues.getAsInteger("buttonType").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("count")) {
            this.field_count = contentValues.getAsInteger("count").intValue();
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("ipKey")) {
            this.field_ipKey = contentValues.getAsString("ipKey");
            if (z16) {
                this.f251696J = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
