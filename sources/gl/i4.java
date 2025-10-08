package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.LinkedList;
import wq4.b70;
import wq4.jv2;
import wq4.oo1;
import wq4.r56;
import wq4.sf4;

/* loaded from: classes6.dex */
public class i4 extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final ht4.e0 H1;
    public static final kt4.e I1;
    public static final lt4.i0 M;
    public static final String[] N;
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
    public static final int f250034l1;

    /* renamed from: p0 */
    public static final int f250035p0;

    /* renamed from: p1 */
    public static final int f250036p1;

    /* renamed from: q1 */
    public static final int f250037q1;

    /* renamed from: r1 */
    public static final int f250038r1;

    /* renamed from: s1 */
    public static final int f250039s1;

    /* renamed from: t1 */
    public static final int f250040t1;

    /* renamed from: u1 */
    public static final int f250041u1;

    /* renamed from: v1 */
    public static final int f250042v1;

    /* renamed from: w1 */
    public static final int f250043w1;

    /* renamed from: x0 */
    public static final int f250044x0;

    /* renamed from: x1 */
    public static final int f250045x1;

    /* renamed from: y0 */
    public static final int f250046y0;

    /* renamed from: y1 */
    public static final int f250047y1;

    /* renamed from: z1 */
    public static final int f250048z1;
    public String field_animationPagMd5;
    public String field_animationPagUrl;
    public oo1 field_batchConfigLive;
    public int field_businessType;
    public b70 field_customGiftInfo;
    public byte[] field_customInfo;
    public String field_description;
    public boolean field_disableCombo;
    public int field_flag;
    public jv2 field_foregroundInfo;
    public int field_freeGiftSeq;
    public int field_giftIndex;
    public int field_giftType;
    public int field_globalUnlockLevel;
    public FinderJumpInfo field_jumpInfo;
    public String field_landscapePagMd5;
    public String field_landscapePagUrl;
    public sf4 field_multiAnimationList;
    public String field_name;
    public int field_needUnlock;
    public String field_previewPagMd5;
    public String field_previewPagUrl;
    public float field_price;
    public String field_rewardProductId;
    public int field_state;
    public r56 field_switchSkinInfo;
    public String field_tagColor;
    public String field_tagText;
    public String field_thumbnailFileUrl;
    public String field_thumbnailMd5;
    public int field_unlockIntimacyLevel;
    public boolean field_use_rfx_pag;

    /* renamed from: d */
    public boolean f250050d = true;

    /* renamed from: e */
    public boolean f250051e = true;

    /* renamed from: f */
    public boolean f250052f = true;

    /* renamed from: g */
    public boolean f250053g = true;

    /* renamed from: h */
    public boolean f250054h = true;

    /* renamed from: i */
    public boolean f250055i = true;

    /* renamed from: m */
    public boolean f250056m = true;

    /* renamed from: n */
    public boolean f250057n = true;

    /* renamed from: o */
    public boolean f250058o = true;

    /* renamed from: p */
    public boolean f250059p = true;

    /* renamed from: q */
    public boolean f250060q = true;

    /* renamed from: r */
    public boolean f250061r = true;

    /* renamed from: s */
    public boolean f250062s = true;

    /* renamed from: t */
    public boolean f250063t = true;

    /* renamed from: u */
    public boolean f250064u = true;

    /* renamed from: v */
    public boolean f250065v = true;

    /* renamed from: w */
    public boolean f250066w = true;

    /* renamed from: x */
    public boolean f250067x = true;

    /* renamed from: y */
    public boolean f250068y = true;

    /* renamed from: z */
    public boolean f250069z = true;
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
    public boolean f250049J = true;
    public boolean K = true;
    public boolean L = true;

    static {
        lt4.i0 i0Var = new lt4.i0("FinderLiveGiftInfo");
        M = i0Var;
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
        N = new String[0];
        P = -592065541;
        Q = -672734438;
        R = -825279545;
        S = 259761889;
        T = 1936466333;
        U = -356768526;
        V = 259753712;
        W = 1936458156;
        X = 849368202;
        Y = 3373707;
        Z = 106934601;
        f250035p0 = 869112476;
        f250044x0 = 3145580;
        f250046y0 = 109757585;
        f250034l1 = 550112642;
        f250036p1 = 1673556884;
        f250037q1 = 1673548707;
        f250038r1 = -1582021697;
        f250039s1 = -662649091;
        f250040t1 = -789827607;
        f250041u1 = -1549001753;
        f250042v1 = 761309736;
        f250043w1 = -1724546052;
        f250045x1 = -255654404;
        f250047y1 = -1281291398;
        f250048z1 = -1011896442;
        A1 = -1118159479;
        B1 = 752181023;
        C1 = -1970923377;
        D1 = -75186941;
        E1 = -574691183;
        F1 = 409963491;
        G1 = 108705909;
        H1 = initAutoDBInfo(i4.class);
        I1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[32];
        String[] strArr = new String[33];
        e0Var.f264827c = strArr;
        strArr[0] = "rewardProductId";
        e0Var.f264828d.put("rewardProductId", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "rewardProductId";
        e0Var.f264827c[1] = "businessType";
        e0Var.f264828d.put("businessType", "INTEGER default '' ");
        e0Var.f264827c[2] = "thumbnailFileUrl";
        e0Var.f264828d.put("thumbnailFileUrl", "TEXT default '' ");
        e0Var.f264827c[3] = "previewPagUrl";
        e0Var.f264828d.put("previewPagUrl", "TEXT default '' ");
        e0Var.f264827c[4] = "animationPagUrl";
        e0Var.f264828d.put("animationPagUrl", "TEXT default '' ");
        e0Var.f264827c[5] = "thumbnailMd5";
        e0Var.f264828d.put("thumbnailMd5", "TEXT default '' ");
        e0Var.f264827c[6] = "previewPagMd5";
        e0Var.f264828d.put("previewPagMd5", "TEXT default '' ");
        e0Var.f264827c[7] = "animationPagMd5";
        e0Var.f264828d.put("animationPagMd5", "TEXT default '' ");
        e0Var.f264827c[8] = "giftType";
        e0Var.f264828d.put("giftType", "INTEGER default '' ");
        e0Var.f264827c[9] = TPReportKeys.PlayerStep.PLAYER_TRACK_NAME;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "TEXT default '' ");
        e0Var.f264827c[10] = oa.b.PRICE;
        e0Var.f264828d.put(oa.b.PRICE, "FLOAT");
        e0Var.f264827c[11] = "unlockIntimacyLevel";
        e0Var.f264828d.put("unlockIntimacyLevel", "INTEGER");
        e0Var.f264827c[12] = "flag";
        e0Var.f264828d.put("flag", "INTEGER");
        e0Var.f264827c[13] = "state";
        e0Var.f264828d.put("state", "INTEGER");
        e0Var.f264827c[14] = "giftIndex";
        e0Var.f264828d.put("giftIndex", "INTEGER");
        e0Var.f264827c[15] = "landscapePagUrl";
        e0Var.f264828d.put("landscapePagUrl", "TEXT default '' ");
        e0Var.f264827c[16] = "landscapePagMd5";
        e0Var.f264828d.put("landscapePagMd5", "TEXT default '' ");
        e0Var.f264827c[17] = "customInfo";
        e0Var.f264828d.put("customInfo", "BLOB");
        e0Var.f264827c[18] = "globalUnlockLevel";
        e0Var.f264828d.put("globalUnlockLevel", "INTEGER");
        e0Var.f264827c[19] = "tagColor";
        e0Var.f264828d.put("tagColor", "TEXT default '' ");
        e0Var.f264827c[20] = "tagText";
        e0Var.f264828d.put("tagText", "TEXT default '' ");
        e0Var.f264827c[21] = "batchConfigLive";
        e0Var.f264828d.put("batchConfigLive", "BLOB");
        e0Var.f264827c[22] = "description";
        e0Var.f264828d.put("description", "TEXT default '' ");
        e0Var.f264827c[23] = "jumpInfo";
        e0Var.f264828d.put("jumpInfo", "BLOB");
        e0Var.f264827c[24] = "needUnlock";
        e0Var.f264828d.put("needUnlock", "INTEGER");
        e0Var.f264827c[25] = "disableCombo";
        e0Var.f264828d.put("disableCombo", "INTEGER default 'false' ");
        e0Var.f264827c[26] = "multiAnimationList";
        e0Var.f264828d.put("multiAnimationList", "BLOB");
        e0Var.f264827c[27] = "switchSkinInfo";
        e0Var.f264828d.put("switchSkinInfo", "BLOB");
        e0Var.f264827c[28] = "customGiftInfo";
        e0Var.f264828d.put("customGiftInfo", "BLOB");
        e0Var.f264827c[29] = "freeGiftSeq";
        e0Var.f264828d.put("freeGiftSeq", "INTEGER");
        e0Var.f264827c[30] = "foregroundInfo";
        e0Var.f264828d.put("foregroundInfo", "BLOB");
        e0Var.f264827c[31] = "use_rfx_pag";
        e0Var.f264828d.put("use_rfx_pag", "INTEGER");
        e0Var.f264827c[32] = "rowid";
        e0Var.f264829e = " rewardProductId TEXT PRIMARY KEY ,  businessType INTEGER default '' ,  thumbnailFileUrl TEXT default '' ,  previewPagUrl TEXT default '' ,  animationPagUrl TEXT default '' ,  thumbnailMd5 TEXT default '' ,  previewPagMd5 TEXT default '' ,  animationPagMd5 TEXT default '' ,  giftType INTEGER default '' ,  name TEXT default '' ,  price FLOAT,  unlockIntimacyLevel INTEGER,  flag INTEGER,  state INTEGER,  giftIndex INTEGER,  landscapePagUrl TEXT default '' ,  landscapePagMd5 TEXT default '' ,  customInfo BLOB,  globalUnlockLevel INTEGER,  tagColor TEXT default '' ,  tagText TEXT default '' ,  batchConfigLive BLOB,  description TEXT default '' ,  jumpInfo BLOB,  needUnlock INTEGER,  disableCombo INTEGER default 'false' ,  multiAnimationList BLOB,  switchSkinInfo BLOB,  customGiftInfo BLOB,  freeGiftSeq INTEGER,  foregroundInfo BLOB,  use_rfx_pag INTEGER";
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
            if (P == iHashCode) {
                try {
                    this.field_rewardProductId = cursor.getString(i16);
                    this.f250050d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q == iHashCode) {
                try {
                    this.field_businessType = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_thumbnailFileUrl = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_previewPagUrl = cursor.getString(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_animationPagUrl = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    this.field_thumbnailMd5 = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_previewPagMd5 = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_animationPagMd5 = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_giftType = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_name = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_price = cursor.getFloat(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250035p0 == iHashCode) {
                try {
                    this.field_unlockIntimacyLevel = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250044x0 == iHashCode) {
                try {
                    this.field_flag = cursor.getInt(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250046y0 == iHashCode) {
                try {
                    this.field_state = cursor.getInt(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250034l1 == iHashCode) {
                try {
                    this.field_giftIndex = cursor.getInt(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250036p1 == iHashCode) {
                try {
                    this.field_landscapePagUrl = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250037q1 == iHashCode) {
                try {
                    this.field_landscapePagMd5 = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250038r1 == iHashCode) {
                try {
                    this.field_customInfo = cursor.getBlob(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250039s1 == iHashCode) {
                try {
                    this.field_globalUnlockLevel = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250040t1 == iHashCode) {
                try {
                    this.field_tagColor = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250041u1 == iHashCode) {
                try {
                    this.field_tagText = cursor.getString(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250042v1 == iHashCode) {
                try {
                    byte[] blob = cursor.getBlob(i16);
                    if (blob != null && blob.length > 0) {
                        this.field_batchConfigLive = (oo1) new oo1().parseFrom(blob);
                    }
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250043w1 == iHashCode) {
                try {
                    this.field_description = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250045x1 == iHashCode) {
                try {
                    byte[] blob2 = cursor.getBlob(i16);
                    if (blob2 != null && blob2.length > 0) {
                        this.field_jumpInfo = (FinderJumpInfo) new FinderJumpInfo().parseFrom(blob2);
                    }
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250047y1 == iHashCode) {
                try {
                    this.field_needUnlock = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f250048z1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_disableCombo = z16;
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    byte[] blob3 = cursor.getBlob(i16);
                    if (blob3 != null && blob3.length > 0) {
                        this.field_multiAnimationList = (sf4) new sf4().parseFrom(blob3);
                    }
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    byte[] blob4 = cursor.getBlob(i16);
                    if (blob4 != null && blob4.length > 0) {
                        this.field_switchSkinInfo = (r56) new r56().parseFrom(blob4);
                    }
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    byte[] blob5 = cursor.getBlob(i16);
                    if (blob5 != null && blob5.length > 0) {
                        this.field_customGiftInfo = (b70) new b70().parseFrom(blob5);
                    }
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_freeGiftSeq = cursor.getInt(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    byte[] blob6 = cursor.getBlob(i16);
                    if (blob6 != null && blob6.length > 0) {
                        this.field_foregroundInfo = (jv2) new jv2().parseFrom(blob6);
                    }
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_use_rfx_pag = z16;
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseFinderLiveGiftInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f250050d) {
            contentValues.put("rewardProductId", this.field_rewardProductId);
        }
        if (this.f250051e) {
            contentValues.put("businessType", Integer.valueOf(this.field_businessType));
        }
        if (this.field_thumbnailFileUrl == null) {
            this.field_thumbnailFileUrl = "";
        }
        if (this.f250052f) {
            contentValues.put("thumbnailFileUrl", this.field_thumbnailFileUrl);
        }
        if (this.field_previewPagUrl == null) {
            this.field_previewPagUrl = "";
        }
        if (this.f250053g) {
            contentValues.put("previewPagUrl", this.field_previewPagUrl);
        }
        if (this.field_animationPagUrl == null) {
            this.field_animationPagUrl = "";
        }
        if (this.f250054h) {
            contentValues.put("animationPagUrl", this.field_animationPagUrl);
        }
        if (this.field_thumbnailMd5 == null) {
            this.field_thumbnailMd5 = "";
        }
        if (this.f250055i) {
            contentValues.put("thumbnailMd5", this.field_thumbnailMd5);
        }
        if (this.field_previewPagMd5 == null) {
            this.field_previewPagMd5 = "";
        }
        if (this.f250056m) {
            contentValues.put("previewPagMd5", this.field_previewPagMd5);
        }
        if (this.field_animationPagMd5 == null) {
            this.field_animationPagMd5 = "";
        }
        if (this.f250057n) {
            contentValues.put("animationPagMd5", this.field_animationPagMd5);
        }
        if (this.f250058o) {
            contentValues.put("giftType", Integer.valueOf(this.field_giftType));
        }
        if (this.field_name == null) {
            this.field_name = "";
        }
        if (this.f250059p) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.field_name);
        }
        if (this.f250060q) {
            contentValues.put(oa.b.PRICE, Float.valueOf(this.field_price));
        }
        if (this.f250061r) {
            contentValues.put("unlockIntimacyLevel", Integer.valueOf(this.field_unlockIntimacyLevel));
        }
        if (this.f250062s) {
            contentValues.put("flag", Integer.valueOf(this.field_flag));
        }
        if (this.f250063t) {
            contentValues.put("state", Integer.valueOf(this.field_state));
        }
        if (this.f250064u) {
            contentValues.put("giftIndex", Integer.valueOf(this.field_giftIndex));
        }
        if (this.field_landscapePagUrl == null) {
            this.field_landscapePagUrl = "";
        }
        if (this.f250065v) {
            contentValues.put("landscapePagUrl", this.field_landscapePagUrl);
        }
        if (this.field_landscapePagMd5 == null) {
            this.field_landscapePagMd5 = "";
        }
        if (this.f250066w) {
            contentValues.put("landscapePagMd5", this.field_landscapePagMd5);
        }
        if (this.f250067x) {
            contentValues.put("customInfo", this.field_customInfo);
        }
        if (this.f250068y) {
            contentValues.put("globalUnlockLevel", Integer.valueOf(this.field_globalUnlockLevel));
        }
        if (this.field_tagColor == null) {
            this.field_tagColor = "";
        }
        if (this.f250069z) {
            contentValues.put("tagColor", this.field_tagColor);
        }
        if (this.field_tagText == null) {
            this.field_tagText = "";
        }
        if (this.A) {
            contentValues.put("tagText", this.field_tagText);
        }
        if (this.B) {
            oo1 oo1Var = this.field_batchConfigLive;
            if (oo1Var != null) {
                try {
                    contentValues.put("batchConfigLive", oo1Var.toByteArray());
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e16.getMessage(), null);
                }
            } else {
                contentValues.put("batchConfigLive", (byte[]) null);
            }
        }
        if (this.field_description == null) {
            this.field_description = "";
        }
        if (this.C) {
            contentValues.put("description", this.field_description);
        }
        if (this.D) {
            FinderJumpInfo finderJumpInfo = this.field_jumpInfo;
            if (finderJumpInfo != null) {
                try {
                    contentValues.put("jumpInfo", finderJumpInfo.toByteArray());
                } catch (IOException e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e17.getMessage(), null);
                }
            } else {
                contentValues.put("jumpInfo", (byte[]) null);
            }
        }
        if (this.E) {
            contentValues.put("needUnlock", Integer.valueOf(this.field_needUnlock));
        }
        if (this.F) {
            if (this.field_disableCombo) {
                contentValues.put("disableCombo", (Integer) 1);
            } else {
                contentValues.put("disableCombo", (Integer) 0);
            }
        }
        if (this.G) {
            sf4 sf4Var = this.field_multiAnimationList;
            if (sf4Var != null) {
                try {
                    contentValues.put("multiAnimationList", sf4Var.toByteArray());
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e18.getMessage(), null);
                }
            } else {
                contentValues.put("multiAnimationList", (byte[]) null);
            }
        }
        if (this.H) {
            r56 r56Var = this.field_switchSkinInfo;
            if (r56Var != null) {
                try {
                    contentValues.put("switchSkinInfo", r56Var.toByteArray());
                } catch (IOException e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e19.getMessage(), null);
                }
            } else {
                contentValues.put("switchSkinInfo", (byte[]) null);
            }
        }
        if (this.I) {
            b70 b70Var = this.field_customGiftInfo;
            if (b70Var != null) {
                try {
                    contentValues.put("customGiftInfo", b70Var.toByteArray());
                } catch (IOException e26) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e26.getMessage(), null);
                }
            } else {
                contentValues.put("customGiftInfo", (byte[]) null);
            }
        }
        if (this.f250049J) {
            contentValues.put("freeGiftSeq", Integer.valueOf(this.field_freeGiftSeq));
        }
        if (this.K) {
            jv2 jv2Var = this.field_foregroundInfo;
            if (jv2Var != null) {
                try {
                    contentValues.put("foregroundInfo", jv2Var.toByteArray());
                } catch (IOException e27) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e27.getMessage(), null);
                }
            } else {
                contentValues.put("foregroundInfo", (byte[]) null);
            }
        }
        if (this.L) {
            if (this.field_use_rfx_pag) {
                contentValues.put("use_rfx_pag", (Integer) 1);
            } else {
                contentValues.put("use_rfx_pag", (Integer) 0);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS FinderLiveGiftInfo ( ");
        ht4.e0 e0Var = H1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : N) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveGiftInfo", "createTableSql %s", str2);
            i0Var.i("FinderLiveGiftInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "FinderLiveGiftInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveGiftInfo", "updateTableSql %s", str3);
            i0Var.i("FinderLiveGiftInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseFinderLiveGiftInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return H1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return I1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_rewardProductId;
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
        if (contentValues.containsKey("rewardProductId")) {
            this.field_rewardProductId = contentValues.getAsString("rewardProductId");
            if (z16) {
                this.f250050d = true;
            }
        }
        if (contentValues.containsKey("businessType")) {
            this.field_businessType = contentValues.getAsInteger("businessType").intValue();
            if (z16) {
                this.f250051e = true;
            }
        }
        if (contentValues.containsKey("thumbnailFileUrl")) {
            this.field_thumbnailFileUrl = contentValues.getAsString("thumbnailFileUrl");
            if (z16) {
                this.f250052f = true;
            }
        }
        if (contentValues.containsKey("previewPagUrl")) {
            this.field_previewPagUrl = contentValues.getAsString("previewPagUrl");
            if (z16) {
                this.f250053g = true;
            }
        }
        if (contentValues.containsKey("animationPagUrl")) {
            this.field_animationPagUrl = contentValues.getAsString("animationPagUrl");
            if (z16) {
                this.f250054h = true;
            }
        }
        if (contentValues.containsKey("thumbnailMd5")) {
            this.field_thumbnailMd5 = contentValues.getAsString("thumbnailMd5");
            if (z16) {
                this.f250055i = true;
            }
        }
        if (contentValues.containsKey("previewPagMd5")) {
            this.field_previewPagMd5 = contentValues.getAsString("previewPagMd5");
            if (z16) {
                this.f250056m = true;
            }
        }
        if (contentValues.containsKey("animationPagMd5")) {
            this.field_animationPagMd5 = contentValues.getAsString("animationPagMd5");
            if (z16) {
                this.f250057n = true;
            }
        }
        if (contentValues.containsKey("giftType")) {
            this.field_giftType = contentValues.getAsInteger("giftType").intValue();
            if (z16) {
                this.f250058o = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME)) {
            this.field_name = contentValues.getAsString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            if (z16) {
                this.f250059p = true;
            }
        }
        if (contentValues.containsKey(oa.b.PRICE)) {
            this.field_price = contentValues.getAsFloat(oa.b.PRICE).floatValue();
            if (z16) {
                this.f250060q = true;
            }
        }
        if (contentValues.containsKey("unlockIntimacyLevel")) {
            this.field_unlockIntimacyLevel = contentValues.getAsInteger("unlockIntimacyLevel").intValue();
            if (z16) {
                this.f250061r = true;
            }
        }
        if (contentValues.containsKey("flag")) {
            this.field_flag = contentValues.getAsInteger("flag").intValue();
            if (z16) {
                this.f250062s = true;
            }
        }
        if (contentValues.containsKey("state")) {
            this.field_state = contentValues.getAsInteger("state").intValue();
            if (z16) {
                this.f250063t = true;
            }
        }
        if (contentValues.containsKey("giftIndex")) {
            this.field_giftIndex = contentValues.getAsInteger("giftIndex").intValue();
            if (z16) {
                this.f250064u = true;
            }
        }
        if (contentValues.containsKey("landscapePagUrl")) {
            this.field_landscapePagUrl = contentValues.getAsString("landscapePagUrl");
            if (z16) {
                this.f250065v = true;
            }
        }
        if (contentValues.containsKey("landscapePagMd5")) {
            this.field_landscapePagMd5 = contentValues.getAsString("landscapePagMd5");
            if (z16) {
                this.f250066w = true;
            }
        }
        if (contentValues.containsKey("customInfo")) {
            this.field_customInfo = contentValues.getAsByteArray("customInfo");
            if (z16) {
                this.f250067x = true;
            }
        }
        if (contentValues.containsKey("globalUnlockLevel")) {
            this.field_globalUnlockLevel = contentValues.getAsInteger("globalUnlockLevel").intValue();
            if (z16) {
                this.f250068y = true;
            }
        }
        if (contentValues.containsKey("tagColor")) {
            this.field_tagColor = contentValues.getAsString("tagColor");
            if (z16) {
                this.f250069z = true;
            }
        }
        if (contentValues.containsKey("tagText")) {
            this.field_tagText = contentValues.getAsString("tagText");
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("batchConfigLive")) {
            try {
                byte[] asByteArray = contentValues.getAsByteArray("batchConfigLive");
                if (asByteArray != null && asByteArray.length > 0) {
                    this.field_batchConfigLive = (oo1) new oo1().parseFrom(asByteArray);
                    if (z16) {
                        this.B = true;
                    }
                }
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e16.getMessage(), null);
            }
        }
        if (contentValues.containsKey("description")) {
            this.field_description = contentValues.getAsString("description");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("jumpInfo")) {
            try {
                byte[] asByteArray2 = contentValues.getAsByteArray("jumpInfo");
                if (asByteArray2 != null && asByteArray2.length > 0) {
                    this.field_jumpInfo = (FinderJumpInfo) new FinderJumpInfo().parseFrom(asByteArray2);
                    if (z16) {
                        this.D = true;
                    }
                }
            } catch (IOException e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e17.getMessage(), null);
            }
        }
        if (contentValues.containsKey("needUnlock")) {
            this.field_needUnlock = contentValues.getAsInteger("needUnlock").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("disableCombo")) {
            this.field_disableCombo = contentValues.getAsInteger("disableCombo").intValue() != 0;
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("multiAnimationList")) {
            try {
                byte[] asByteArray3 = contentValues.getAsByteArray("multiAnimationList");
                if (asByteArray3 != null && asByteArray3.length > 0) {
                    this.field_multiAnimationList = (sf4) new sf4().parseFrom(asByteArray3);
                    if (z16) {
                        this.G = true;
                    }
                }
            } catch (IOException e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e18.getMessage(), null);
            }
        }
        if (contentValues.containsKey("switchSkinInfo")) {
            try {
                byte[] asByteArray4 = contentValues.getAsByteArray("switchSkinInfo");
                if (asByteArray4 != null && asByteArray4.length > 0) {
                    this.field_switchSkinInfo = (r56) new r56().parseFrom(asByteArray4);
                    if (z16) {
                        this.H = true;
                    }
                }
            } catch (IOException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e19.getMessage(), null);
            }
        }
        if (contentValues.containsKey("customGiftInfo")) {
            try {
                byte[] asByteArray5 = contentValues.getAsByteArray("customGiftInfo");
                if (asByteArray5 != null && asByteArray5.length > 0) {
                    this.field_customGiftInfo = (b70) new b70().parseFrom(asByteArray5);
                    if (z16) {
                        this.I = true;
                    }
                }
            } catch (IOException e26) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e26.getMessage(), null);
            }
        }
        if (contentValues.containsKey("freeGiftSeq")) {
            this.field_freeGiftSeq = contentValues.getAsInteger("freeGiftSeq").intValue();
            if (z16) {
                this.f250049J = true;
            }
        }
        if (contentValues.containsKey("foregroundInfo")) {
            try {
                byte[] asByteArray6 = contentValues.getAsByteArray("foregroundInfo");
                if (asByteArray6 != null && asByteArray6.length > 0) {
                    this.field_foregroundInfo = (jv2) new jv2().parseFrom(asByteArray6);
                    if (z16) {
                        this.K = true;
                    }
                }
            } catch (IOException e27) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseFinderLiveGiftInfo", e27.getMessage(), null);
            }
        }
        if (contentValues.containsKey("use_rfx_pag")) {
            this.field_use_rfx_pag = contentValues.getAsInteger("use_rfx_pag").intValue() != 0;
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
