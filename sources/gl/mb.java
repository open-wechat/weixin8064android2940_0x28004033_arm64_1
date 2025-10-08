package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class mb extends ht4.f0 {
    public static final int A1;
    public static final kt4.e A2;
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
    public static final int f251010a2;

    /* renamed from: b2 */
    public static final int f251011b2;

    /* renamed from: c2 */
    public static final int f251012c2;

    /* renamed from: d2 */
    public static final int f251013d2;

    /* renamed from: e2 */
    public static final int f251014e2;

    /* renamed from: f2 */
    public static final int f251015f2;

    /* renamed from: g2 */
    public static final int f251016g2;

    /* renamed from: h2 */
    public static final int f251017h2;

    /* renamed from: i2 */
    public static final int f251018i2;

    /* renamed from: j2 */
    public static final int f251019j2;

    /* renamed from: k2 */
    public static final int f251020k2;

    /* renamed from: l2 */
    public static final int f251021l2;

    /* renamed from: m2 */
    public static final int f251022m2;

    /* renamed from: n2 */
    public static final int f251023n2;

    /* renamed from: o2 */
    public static final int f251024o2;

    /* renamed from: p2 */
    public static final int f251025p2;

    /* renamed from: q2 */
    public static final int f251026q2;

    /* renamed from: r2 */
    public static final int f251027r2;

    /* renamed from: s2 */
    public static final int f251028s2;

    /* renamed from: t2 */
    public static final int f251029t2;

    /* renamed from: u1 */
    public static final lt4.i0 f251030u1;

    /* renamed from: u2 */
    public static final int f251031u2;

    /* renamed from: v1 */
    public static final String[] f251032v1;

    /* renamed from: v2 */
    public static final int f251033v2;

    /* renamed from: w1 */
    public static final int f251034w1;

    /* renamed from: w2 */
    public static final int f251035w2;

    /* renamed from: x1 */
    public static final int f251036x1;

    /* renamed from: x2 */
    public static final int f251037x2;

    /* renamed from: y1 */
    public static final int f251038y1;

    /* renamed from: y2 */
    public static final int f251039y2;

    /* renamed from: z1 */
    public static final int f251040z1;

    /* renamed from: z2 */
    public static final ht4.e0 f251041z2;
    public String field_arrive_type;
    public String field_avail_save_wording;
    public String field_bankName;
    public String field_bankPhone;
    public int field_bankcardClientType;
    public int field_bankcardState;
    public int field_bankcardTag;
    public String field_bankcardTail;
    public String field_bankcardType;
    public String field_bankcardTypeName;
    public String field_bindSerial;
    public String field_bizUsername;
    public int field_cardType;
    public String field_card_bottom_wording;
    public String field_card_state_name;
    public double field_dayQuotaKind;
    public double field_dayQuotaVirtual;
    public int field_defaultCardState;
    public String field_desc;
    public String field_ext_msg;
    public long field_fetchArriveTime;
    public String field_fetchArriveTimeWording;
    public String field_fetch_charge_info;
    public double field_fetch_charge_rate;
    public String field_forbidWord;
    public String field_forbid_title;
    public String field_forbid_url;
    public double field_full_fetch_charge_fee;
    public int field_is_hightlight_pre_arrive_time_wording;
    public long field_minimch_avail_balance;
    public String field_minimch_ext_msg;
    public String field_minimch_key;
    public int field_minimch_system_state;
    public int field_minimch_user_state;
    public String field_mobile;
    public String field_no_micro_word;
    public double field_onceQuotaKind;
    public double field_onceQuotaVirtual;
    public String field_prompt_info_jump_text;
    public String field_prompt_info_jump_url;
    public String field_prompt_info_prompt_text;
    public String field_repay_url;
    public int field_supportTag;
    public int field_support_lqt_turn_in;
    public int field_support_lqt_turn_out;
    public boolean field_support_micropay;
    public String field_tips;
    public String field_trueName;
    public int field_wxcreditState;
    public long field_yht_avail_balance;
    public String field_yht_ext_msg;
    public String field_yht_related_bank;
    public int field_yht_system_state;
    public int field_yht_user_state;

    /* renamed from: d */
    public boolean f251043d = true;

    /* renamed from: e */
    public boolean f251044e = true;

    /* renamed from: f */
    public boolean f251045f = true;

    /* renamed from: g */
    public boolean f251046g = true;

    /* renamed from: h */
    public boolean f251047h = true;

    /* renamed from: i */
    public boolean f251048i = true;

    /* renamed from: m */
    public boolean f251050m = true;

    /* renamed from: n */
    public boolean f251051n = true;

    /* renamed from: o */
    public boolean f251052o = true;

    /* renamed from: p */
    public boolean f251053p = true;

    /* renamed from: q */
    public boolean f251056q = true;

    /* renamed from: r */
    public boolean f251058r = true;

    /* renamed from: s */
    public boolean f251060s = true;

    /* renamed from: t */
    public boolean f251062t = true;

    /* renamed from: u */
    public boolean f251064u = true;

    /* renamed from: v */
    public boolean f251065v = true;

    /* renamed from: w */
    public boolean f251066w = true;

    /* renamed from: x */
    public boolean f251067x = true;

    /* renamed from: y */
    public boolean f251069y = true;

    /* renamed from: z */
    public boolean f251071z = true;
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
    public boolean f251042J = true;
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
    public boolean f251054p0 = true;

    /* renamed from: x0 */
    public boolean f251068x0 = true;

    /* renamed from: y0 */
    public boolean f251070y0 = true;

    /* renamed from: l1 */
    public boolean f251049l1 = true;

    /* renamed from: p1 */
    public boolean f251055p1 = true;

    /* renamed from: q1 */
    public boolean f251057q1 = true;

    /* renamed from: r1 */
    public boolean f251059r1 = true;

    /* renamed from: s1 */
    public boolean f251061s1 = true;

    /* renamed from: t1 */
    public boolean f251063t1 = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletBankcard");
        f251030u1 = i0Var;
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
        f251032v1 = new String[0];
        f251034w1 = 877014161;
        f251036x1 = 1555072544;
        f251038y1 = -8227222;
        f251040z1 = 1043005605;
        A1 = -634445634;
        B1 = -1859291417;
        C1 = 1280606374;
        D1 = 391949393;
        E1 = -789974866;
        F1 = 1280583100;
        G1 = -613908149;
        H1 = -1068855134;
        I1 = 1844047161;
        J1 = 3079825;
        K1 = -1801401198;
        L1 = -833837303;
        M1 = -849300309;
        N1 = 1323727508;
        O1 = 26467824;
        P1 = -594145489;
        Q1 = 1154333854;
        R1 = 1654524442;
        S1 = -748276795;
        T1 = 1735436183;
        U1 = 1392265745;
        V1 = -1305843613;
        W1 = -2022910508;
        X1 = -384106590;
        Y1 = -1463109338;
        Z1 = 796496262;
        f251010a2 = 550365648;
        f251011b2 = 796240212;
        f251012c2 = 3560248;
        f251013d2 = 416503277;
        f251014e2 = -634201532;
        f251015f2 = 1677701347;
        f251016g2 = 796742547;
        f251017h2 = -730419449;
        f251018i2 = -1168160340;
        f251019j2 = 520462124;
        f251020k2 = -1075056120;
        f251021l2 = 902532754;
        f251022m2 = -249695096;
        f251023n2 = 269041332;
        f251024o2 = 56546442;
        f251025p2 = -640957422;
        f251026q2 = -675347369;
        f251027r2 = -442578629;
        f251028s2 = 195743081;
        f251029t2 = 488633851;
        f251031u2 = -784318424;
        f251033v2 = -873730047;
        f251035w2 = -2109771163;
        f251037x2 = -488926721;
        f251039y2 = 108705909;
        f251041z2 = initAutoDBInfo(mb.class);
        A2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[54];
        String[] strArr = new String[55];
        e0Var.f264827c = strArr;
        strArr[0] = "bindSerial";
        e0Var.f264828d.put("bindSerial", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "bindSerial";
        e0Var.f264827c[1] = "defaultCardState";
        e0Var.f264828d.put("defaultCardState", "INTEGER");
        e0Var.f264827c[2] = "cardType";
        e0Var.f264828d.put("cardType", "INTEGER");
        e0Var.f264827c[3] = "bankcardState";
        e0Var.f264828d.put("bankcardState", "INTEGER");
        e0Var.f264827c[4] = "forbidWord";
        e0Var.f264828d.put("forbidWord", "TEXT");
        e0Var.f264827c[5] = "bankName";
        e0Var.f264828d.put("bankName", "TEXT");
        e0Var.f264827c[6] = "bankcardType";
        e0Var.f264828d.put("bankcardType", "TEXT");
        e0Var.f264827c[7] = "bankcardTypeName";
        e0Var.f264828d.put("bankcardTypeName", "TEXT");
        e0Var.f264827c[8] = "bankcardTag";
        e0Var.f264828d.put("bankcardTag", "INTEGER");
        e0Var.f264827c[9] = "bankcardTail";
        e0Var.f264828d.put("bankcardTail", "TEXT");
        e0Var.f264827c[10] = "supportTag";
        e0Var.f264828d.put("supportTag", "INTEGER");
        e0Var.f264827c[11] = "mobile";
        e0Var.f264828d.put("mobile", "TEXT");
        e0Var.f264827c[12] = "trueName";
        e0Var.f264828d.put("trueName", "TEXT");
        e0Var.f264827c[13] = "desc";
        e0Var.f264828d.put("desc", "TEXT");
        e0Var.f264827c[14] = "bankPhone";
        e0Var.f264828d.put("bankPhone", "TEXT");
        e0Var.f264827c[15] = "bizUsername";
        e0Var.f264828d.put("bizUsername", "TEXT");
        e0Var.f264827c[16] = "onceQuotaKind";
        e0Var.f264828d.put("onceQuotaKind", "DOUBLE");
        e0Var.f264827c[17] = "onceQuotaVirtual";
        e0Var.f264828d.put("onceQuotaVirtual", "DOUBLE");
        e0Var.f264827c[18] = "dayQuotaKind";
        e0Var.f264828d.put("dayQuotaKind", "DOUBLE");
        e0Var.f264827c[19] = "dayQuotaVirtual";
        e0Var.f264828d.put("dayQuotaVirtual", "DOUBLE");
        e0Var.f264827c[20] = "fetchArriveTime";
        e0Var.f264828d.put("fetchArriveTime", "LONG");
        e0Var.f264827c[21] = "fetchArriveTimeWording";
        e0Var.f264828d.put("fetchArriveTimeWording", "TEXT");
        e0Var.f264827c[22] = "repay_url";
        e0Var.f264828d.put("repay_url", "TEXT");
        e0Var.f264827c[23] = "wxcreditState";
        e0Var.f264828d.put("wxcreditState", "INTEGER");
        e0Var.f264827c[24] = "bankcardClientType";
        e0Var.f264828d.put("bankcardClientType", "INTEGER");
        e0Var.f264827c[25] = "ext_msg";
        e0Var.f264828d.put("ext_msg", "TEXT");
        e0Var.f264827c[26] = "support_micropay";
        e0Var.f264828d.put("support_micropay", "INTEGER");
        e0Var.f264827c[27] = "arrive_type";
        e0Var.f264828d.put("arrive_type", "TEXT");
        e0Var.f264827c[28] = "avail_save_wording";
        e0Var.f264828d.put("avail_save_wording", "TEXT");
        e0Var.f264827c[29] = "fetch_charge_rate";
        e0Var.f264828d.put("fetch_charge_rate", "DOUBLE");
        e0Var.f264827c[30] = "full_fetch_charge_fee";
        e0Var.f264828d.put("full_fetch_charge_fee", "DOUBLE");
        e0Var.f264827c[31] = "fetch_charge_info";
        e0Var.f264828d.put("fetch_charge_info", "TEXT");
        e0Var.f264827c[32] = "tips";
        e0Var.f264828d.put("tips", "TEXT");
        e0Var.f264827c[33] = "forbid_title";
        e0Var.f264828d.put("forbid_title", "TEXT");
        e0Var.f264827c[34] = "forbid_url";
        e0Var.f264828d.put("forbid_url", "TEXT");
        e0Var.f264827c[35] = "no_micro_word";
        e0Var.f264828d.put("no_micro_word", "TEXT");
        e0Var.f264827c[36] = "card_bottom_wording";
        e0Var.f264828d.put("card_bottom_wording", "TEXT");
        e0Var.f264827c[37] = "support_lqt_turn_in";
        e0Var.f264828d.put("support_lqt_turn_in", "INTEGER");
        e0Var.f264827c[38] = "support_lqt_turn_out";
        e0Var.f264828d.put("support_lqt_turn_out", "INTEGER");
        e0Var.f264827c[39] = "is_hightlight_pre_arrive_time_wording";
        e0Var.f264828d.put("is_hightlight_pre_arrive_time_wording", "INTEGER");
        e0Var.f264827c[40] = "card_state_name";
        e0Var.f264828d.put("card_state_name", "TEXT");
        e0Var.f264827c[41] = "prompt_info_prompt_text";
        e0Var.f264828d.put("prompt_info_prompt_text", "TEXT");
        e0Var.f264827c[42] = "prompt_info_jump_text";
        e0Var.f264828d.put("prompt_info_jump_text", "TEXT");
        e0Var.f264827c[43] = "prompt_info_jump_url";
        e0Var.f264828d.put("prompt_info_jump_url", "TEXT");
        e0Var.f264827c[44] = "yht_related_bank";
        e0Var.f264828d.put("yht_related_bank", "TEXT");
        e0Var.f264827c[45] = "yht_avail_balance";
        e0Var.f264828d.put("yht_avail_balance", "LONG");
        e0Var.f264827c[46] = "yht_user_state";
        e0Var.f264828d.put("yht_user_state", "INTEGER");
        e0Var.f264827c[47] = "yht_system_state";
        e0Var.f264828d.put("yht_system_state", "INTEGER");
        e0Var.f264827c[48] = "yht_ext_msg";
        e0Var.f264828d.put("yht_ext_msg", "TEXT");
        e0Var.f264827c[49] = "minimch_key";
        e0Var.f264828d.put("minimch_key", "TEXT");
        e0Var.f264827c[50] = "minimch_avail_balance";
        e0Var.f264828d.put("minimch_avail_balance", "LONG");
        e0Var.f264827c[51] = "minimch_user_state";
        e0Var.f264828d.put("minimch_user_state", "INTEGER");
        e0Var.f264827c[52] = "minimch_system_state";
        e0Var.f264828d.put("minimch_system_state", "INTEGER");
        e0Var.f264827c[53] = "minimch_ext_msg";
        e0Var.f264828d.put("minimch_ext_msg", "TEXT");
        e0Var.f264827c[54] = "rowid";
        e0Var.f264829e = " bindSerial TEXT PRIMARY KEY ,  defaultCardState INTEGER,  cardType INTEGER,  bankcardState INTEGER,  forbidWord TEXT,  bankName TEXT,  bankcardType TEXT,  bankcardTypeName TEXT,  bankcardTag INTEGER,  bankcardTail TEXT,  supportTag INTEGER,  mobile TEXT,  trueName TEXT,  desc TEXT,  bankPhone TEXT,  bizUsername TEXT,  onceQuotaKind DOUBLE,  onceQuotaVirtual DOUBLE,  dayQuotaKind DOUBLE,  dayQuotaVirtual DOUBLE,  fetchArriveTime LONG,  fetchArriveTimeWording TEXT,  repay_url TEXT,  wxcreditState INTEGER,  bankcardClientType INTEGER,  ext_msg TEXT,  support_micropay INTEGER,  arrive_type TEXT,  avail_save_wording TEXT,  fetch_charge_rate DOUBLE,  full_fetch_charge_fee DOUBLE,  fetch_charge_info TEXT,  tips TEXT,  forbid_title TEXT,  forbid_url TEXT,  no_micro_word TEXT,  card_bottom_wording TEXT,  support_lqt_turn_in INTEGER,  support_lqt_turn_out INTEGER,  is_hightlight_pre_arrive_time_wording INTEGER,  card_state_name TEXT,  prompt_info_prompt_text TEXT,  prompt_info_jump_text TEXT,  prompt_info_jump_url TEXT,  yht_related_bank TEXT,  yht_avail_balance LONG,  yht_user_state INTEGER,  yht_system_state INTEGER,  yht_ext_msg TEXT,  minimch_key TEXT,  minimch_avail_balance LONG,  minimch_user_state INTEGER,  minimch_system_state INTEGER,  minimch_ext_msg TEXT";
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
            if (f251034w1 == iHashCode) {
                try {
                    this.field_bindSerial = cursor.getString(i16);
                    this.f251043d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251036x1 == iHashCode) {
                try {
                    this.field_defaultCardState = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251038y1 == iHashCode) {
                try {
                    this.field_cardType = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251040z1 == iHashCode) {
                try {
                    this.field_bankcardState = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_forbidWord = cursor.getString(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_bankName = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_bankcardType = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_bankcardTypeName = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_bankcardTag = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_bankcardTail = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_supportTag = cursor.getInt(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_mobile = cursor.getString(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_trueName = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_bankPhone = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_bizUsername = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_onceQuotaKind = cursor.getDouble(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_onceQuotaVirtual = cursor.getDouble(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_dayQuotaKind = cursor.getDouble(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_dayQuotaVirtual = cursor.getDouble(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_fetchArriveTime = cursor.getLong(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_fetchArriveTimeWording = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_repay_url = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_wxcreditState = cursor.getInt(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_bankcardClientType = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_ext_msg = cursor.getString(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_support_micropay = z16;
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_arrive_type = cursor.getString(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_avail_save_wording = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    this.field_fetch_charge_rate = cursor.getDouble(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251010a2 == iHashCode) {
                try {
                    this.field_full_fetch_charge_fee = cursor.getDouble(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251011b2 == iHashCode) {
                try {
                    this.field_fetch_charge_info = cursor.getString(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251012c2 == iHashCode) {
                try {
                    this.field_tips = cursor.getString(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251013d2 == iHashCode) {
                try {
                    this.field_forbid_title = cursor.getString(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251014e2 == iHashCode) {
                try {
                    this.field_forbid_url = cursor.getString(i16);
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251015f2 == iHashCode) {
                try {
                    this.field_no_micro_word = cursor.getString(i16);
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251016g2 == iHashCode) {
                try {
                    this.field_card_bottom_wording = cursor.getString(i16);
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251017h2 == iHashCode) {
                try {
                    this.field_support_lqt_turn_in = cursor.getInt(i16);
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251018i2 == iHashCode) {
                try {
                    this.field_support_lqt_turn_out = cursor.getInt(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251019j2 == iHashCode) {
                try {
                    this.field_is_hightlight_pre_arrive_time_wording = cursor.getInt(i16);
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251020k2 == iHashCode) {
                try {
                    this.field_card_state_name = cursor.getString(i16);
                } catch (Throwable th46) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251021l2 == iHashCode) {
                try {
                    this.field_prompt_info_prompt_text = cursor.getString(i16);
                } catch (Throwable th47) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251022m2 == iHashCode) {
                try {
                    this.field_prompt_info_jump_text = cursor.getString(i16);
                } catch (Throwable th48) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251023n2 == iHashCode) {
                try {
                    this.field_prompt_info_jump_url = cursor.getString(i16);
                } catch (Throwable th49) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th49, "convertFrom %s", columnNames[i16]);
                    String str44 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251024o2 == iHashCode) {
                try {
                    this.field_yht_related_bank = cursor.getString(i16);
                } catch (Throwable th50) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th50, "convertFrom %s", columnNames[i16]);
                    String str45 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251025p2 == iHashCode) {
                try {
                    this.field_yht_avail_balance = cursor.getLong(i16);
                } catch (Throwable th51) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th51, "convertFrom %s", columnNames[i16]);
                    String str46 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251026q2 == iHashCode) {
                try {
                    this.field_yht_user_state = cursor.getInt(i16);
                } catch (Throwable th52) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th52, "convertFrom %s", columnNames[i16]);
                    String str47 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251027r2 == iHashCode) {
                try {
                    this.field_yht_system_state = cursor.getInt(i16);
                } catch (Throwable th53) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th53, "convertFrom %s", columnNames[i16]);
                    String str48 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251028s2 == iHashCode) {
                try {
                    this.field_yht_ext_msg = cursor.getString(i16);
                } catch (Throwable th54) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th54, "convertFrom %s", columnNames[i16]);
                    String str49 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251029t2 == iHashCode) {
                try {
                    this.field_minimch_key = cursor.getString(i16);
                } catch (Throwable th55) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th55, "convertFrom %s", columnNames[i16]);
                    String str50 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251031u2 == iHashCode) {
                try {
                    this.field_minimch_avail_balance = cursor.getLong(i16);
                } catch (Throwable th56) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th56, "convertFrom %s", columnNames[i16]);
                    String str51 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251033v2 == iHashCode) {
                try {
                    this.field_minimch_user_state = cursor.getInt(i16);
                } catch (Throwable th57) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th57, "convertFrom %s", columnNames[i16]);
                    String str52 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251035w2 == iHashCode) {
                try {
                    this.field_minimch_system_state = cursor.getInt(i16);
                } catch (Throwable th58) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th58, "convertFrom %s", columnNames[i16]);
                    String str53 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251037x2 == iHashCode) {
                try {
                    this.field_minimch_ext_msg = cursor.getString(i16);
                } catch (Throwable th59) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcard", th59, "convertFrom %s", columnNames[i16]);
                    String str54 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251039y2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251043d) {
            contentValues.put("bindSerial", this.field_bindSerial);
        }
        if (this.f251044e) {
            contentValues.put("defaultCardState", Integer.valueOf(this.field_defaultCardState));
        }
        if (this.f251045f) {
            contentValues.put("cardType", Integer.valueOf(this.field_cardType));
        }
        if (this.f251046g) {
            contentValues.put("bankcardState", Integer.valueOf(this.field_bankcardState));
        }
        if (this.f251047h) {
            contentValues.put("forbidWord", this.field_forbidWord);
        }
        if (this.f251048i) {
            contentValues.put("bankName", this.field_bankName);
        }
        if (this.f251050m) {
            contentValues.put("bankcardType", this.field_bankcardType);
        }
        if (this.f251051n) {
            contentValues.put("bankcardTypeName", this.field_bankcardTypeName);
        }
        if (this.f251052o) {
            contentValues.put("bankcardTag", Integer.valueOf(this.field_bankcardTag));
        }
        if (this.f251053p) {
            contentValues.put("bankcardTail", this.field_bankcardTail);
        }
        if (this.f251056q) {
            contentValues.put("supportTag", Integer.valueOf(this.field_supportTag));
        }
        if (this.f251058r) {
            contentValues.put("mobile", this.field_mobile);
        }
        if (this.f251060s) {
            contentValues.put("trueName", this.field_trueName);
        }
        if (this.f251062t) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.f251064u) {
            contentValues.put("bankPhone", this.field_bankPhone);
        }
        if (this.f251065v) {
            contentValues.put("bizUsername", this.field_bizUsername);
        }
        if (this.f251066w) {
            contentValues.put("onceQuotaKind", Double.valueOf(this.field_onceQuotaKind));
        }
        if (this.f251067x) {
            contentValues.put("onceQuotaVirtual", Double.valueOf(this.field_onceQuotaVirtual));
        }
        if (this.f251069y) {
            contentValues.put("dayQuotaKind", Double.valueOf(this.field_dayQuotaKind));
        }
        if (this.f251071z) {
            contentValues.put("dayQuotaVirtual", Double.valueOf(this.field_dayQuotaVirtual));
        }
        if (this.A) {
            contentValues.put("fetchArriveTime", Long.valueOf(this.field_fetchArriveTime));
        }
        if (this.B) {
            contentValues.put("fetchArriveTimeWording", this.field_fetchArriveTimeWording);
        }
        if (this.C) {
            contentValues.put("repay_url", this.field_repay_url);
        }
        if (this.D) {
            contentValues.put("wxcreditState", Integer.valueOf(this.field_wxcreditState));
        }
        if (this.E) {
            contentValues.put("bankcardClientType", Integer.valueOf(this.field_bankcardClientType));
        }
        if (this.F) {
            contentValues.put("ext_msg", this.field_ext_msg);
        }
        if (this.G) {
            if (this.field_support_micropay) {
                contentValues.put("support_micropay", (Integer) 1);
            } else {
                contentValues.put("support_micropay", (Integer) 0);
            }
        }
        if (this.H) {
            contentValues.put("arrive_type", this.field_arrive_type);
        }
        if (this.I) {
            contentValues.put("avail_save_wording", this.field_avail_save_wording);
        }
        if (this.f251042J) {
            contentValues.put("fetch_charge_rate", Double.valueOf(this.field_fetch_charge_rate));
        }
        if (this.K) {
            contentValues.put("full_fetch_charge_fee", Double.valueOf(this.field_full_fetch_charge_fee));
        }
        if (this.L) {
            contentValues.put("fetch_charge_info", this.field_fetch_charge_info);
        }
        if (this.M) {
            contentValues.put("tips", this.field_tips);
        }
        if (this.N) {
            contentValues.put("forbid_title", this.field_forbid_title);
        }
        if (this.P) {
            contentValues.put("forbid_url", this.field_forbid_url);
        }
        if (this.Q) {
            contentValues.put("no_micro_word", this.field_no_micro_word);
        }
        if (this.R) {
            contentValues.put("card_bottom_wording", this.field_card_bottom_wording);
        }
        if (this.S) {
            contentValues.put("support_lqt_turn_in", Integer.valueOf(this.field_support_lqt_turn_in));
        }
        if (this.T) {
            contentValues.put("support_lqt_turn_out", Integer.valueOf(this.field_support_lqt_turn_out));
        }
        if (this.U) {
            contentValues.put("is_hightlight_pre_arrive_time_wording", Integer.valueOf(this.field_is_hightlight_pre_arrive_time_wording));
        }
        if (this.V) {
            contentValues.put("card_state_name", this.field_card_state_name);
        }
        if (this.W) {
            contentValues.put("prompt_info_prompt_text", this.field_prompt_info_prompt_text);
        }
        if (this.X) {
            contentValues.put("prompt_info_jump_text", this.field_prompt_info_jump_text);
        }
        if (this.Y) {
            contentValues.put("prompt_info_jump_url", this.field_prompt_info_jump_url);
        }
        if (this.Z) {
            contentValues.put("yht_related_bank", this.field_yht_related_bank);
        }
        if (this.f251054p0) {
            contentValues.put("yht_avail_balance", Long.valueOf(this.field_yht_avail_balance));
        }
        if (this.f251068x0) {
            contentValues.put("yht_user_state", Integer.valueOf(this.field_yht_user_state));
        }
        if (this.f251070y0) {
            contentValues.put("yht_system_state", Integer.valueOf(this.field_yht_system_state));
        }
        if (this.f251049l1) {
            contentValues.put("yht_ext_msg", this.field_yht_ext_msg);
        }
        if (this.f251055p1) {
            contentValues.put("minimch_key", this.field_minimch_key);
        }
        if (this.f251057q1) {
            contentValues.put("minimch_avail_balance", Long.valueOf(this.field_minimch_avail_balance));
        }
        if (this.f251059r1) {
            contentValues.put("minimch_user_state", Integer.valueOf(this.field_minimch_user_state));
        }
        if (this.f251061s1) {
            contentValues.put("minimch_system_state", Integer.valueOf(this.field_minimch_system_state));
        }
        if (this.f251063t1) {
            contentValues.put("minimch_ext_msg", this.field_minimch_ext_msg);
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletBankcard", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletBankcard ( ");
        ht4.e0 e0Var = f251041z2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251032v1) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBankcard", "createTableSql %s", str2);
            i0Var.i("WalletBankcard", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletBankcard", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBankcard", "updateTableSql %s", str3);
            i0Var.i("WalletBankcard", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBankcard", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return f251041z2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return A2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_bindSerial;
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251030u1;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251030u1.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("bindSerial")) {
            this.field_bindSerial = contentValues.getAsString("bindSerial");
            if (z16) {
                this.f251043d = true;
            }
        }
        if (contentValues.containsKey("defaultCardState")) {
            this.field_defaultCardState = contentValues.getAsInteger("defaultCardState").intValue();
            if (z16) {
                this.f251044e = true;
            }
        }
        if (contentValues.containsKey("cardType")) {
            this.field_cardType = contentValues.getAsInteger("cardType").intValue();
            if (z16) {
                this.f251045f = true;
            }
        }
        if (contentValues.containsKey("bankcardState")) {
            this.field_bankcardState = contentValues.getAsInteger("bankcardState").intValue();
            if (z16) {
                this.f251046g = true;
            }
        }
        if (contentValues.containsKey("forbidWord")) {
            this.field_forbidWord = contentValues.getAsString("forbidWord");
            if (z16) {
                this.f251047h = true;
            }
        }
        if (contentValues.containsKey("bankName")) {
            this.field_bankName = contentValues.getAsString("bankName");
            if (z16) {
                this.f251048i = true;
            }
        }
        if (contentValues.containsKey("bankcardType")) {
            this.field_bankcardType = contentValues.getAsString("bankcardType");
            if (z16) {
                this.f251050m = true;
            }
        }
        if (contentValues.containsKey("bankcardTypeName")) {
            this.field_bankcardTypeName = contentValues.getAsString("bankcardTypeName");
            if (z16) {
                this.f251051n = true;
            }
        }
        if (contentValues.containsKey("bankcardTag")) {
            this.field_bankcardTag = contentValues.getAsInteger("bankcardTag").intValue();
            if (z16) {
                this.f251052o = true;
            }
        }
        if (contentValues.containsKey("bankcardTail")) {
            this.field_bankcardTail = contentValues.getAsString("bankcardTail");
            if (z16) {
                this.f251053p = true;
            }
        }
        if (contentValues.containsKey("supportTag")) {
            this.field_supportTag = contentValues.getAsInteger("supportTag").intValue();
            if (z16) {
                this.f251056q = true;
            }
        }
        if (contentValues.containsKey("mobile")) {
            this.field_mobile = contentValues.getAsString("mobile");
            if (z16) {
                this.f251058r = true;
            }
        }
        if (contentValues.containsKey("trueName")) {
            this.field_trueName = contentValues.getAsString("trueName");
            if (z16) {
                this.f251060s = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f251062t = true;
            }
        }
        if (contentValues.containsKey("bankPhone")) {
            this.field_bankPhone = contentValues.getAsString("bankPhone");
            if (z16) {
                this.f251064u = true;
            }
        }
        if (contentValues.containsKey("bizUsername")) {
            this.field_bizUsername = contentValues.getAsString("bizUsername");
            if (z16) {
                this.f251065v = true;
            }
        }
        if (contentValues.containsKey("onceQuotaKind")) {
            this.field_onceQuotaKind = contentValues.getAsDouble("onceQuotaKind").doubleValue();
            if (z16) {
                this.f251066w = true;
            }
        }
        if (contentValues.containsKey("onceQuotaVirtual")) {
            this.field_onceQuotaVirtual = contentValues.getAsDouble("onceQuotaVirtual").doubleValue();
            if (z16) {
                this.f251067x = true;
            }
        }
        if (contentValues.containsKey("dayQuotaKind")) {
            this.field_dayQuotaKind = contentValues.getAsDouble("dayQuotaKind").doubleValue();
            if (z16) {
                this.f251069y = true;
            }
        }
        if (contentValues.containsKey("dayQuotaVirtual")) {
            this.field_dayQuotaVirtual = contentValues.getAsDouble("dayQuotaVirtual").doubleValue();
            if (z16) {
                this.f251071z = true;
            }
        }
        if (contentValues.containsKey("fetchArriveTime")) {
            this.field_fetchArriveTime = contentValues.getAsLong("fetchArriveTime").longValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("fetchArriveTimeWording")) {
            this.field_fetchArriveTimeWording = contentValues.getAsString("fetchArriveTimeWording");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("repay_url")) {
            this.field_repay_url = contentValues.getAsString("repay_url");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("wxcreditState")) {
            this.field_wxcreditState = contentValues.getAsInteger("wxcreditState").intValue();
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("bankcardClientType")) {
            this.field_bankcardClientType = contentValues.getAsInteger("bankcardClientType").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("ext_msg")) {
            this.field_ext_msg = contentValues.getAsString("ext_msg");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("support_micropay")) {
            this.field_support_micropay = contentValues.getAsInteger("support_micropay").intValue() != 0;
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("arrive_type")) {
            this.field_arrive_type = contentValues.getAsString("arrive_type");
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("avail_save_wording")) {
            this.field_avail_save_wording = contentValues.getAsString("avail_save_wording");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("fetch_charge_rate")) {
            this.field_fetch_charge_rate = contentValues.getAsDouble("fetch_charge_rate").doubleValue();
            if (z16) {
                this.f251042J = true;
            }
        }
        if (contentValues.containsKey("full_fetch_charge_fee")) {
            this.field_full_fetch_charge_fee = contentValues.getAsDouble("full_fetch_charge_fee").doubleValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("fetch_charge_info")) {
            this.field_fetch_charge_info = contentValues.getAsString("fetch_charge_info");
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("tips")) {
            this.field_tips = contentValues.getAsString("tips");
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("forbid_title")) {
            this.field_forbid_title = contentValues.getAsString("forbid_title");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("forbid_url")) {
            this.field_forbid_url = contentValues.getAsString("forbid_url");
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("no_micro_word")) {
            this.field_no_micro_word = contentValues.getAsString("no_micro_word");
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("card_bottom_wording")) {
            this.field_card_bottom_wording = contentValues.getAsString("card_bottom_wording");
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("support_lqt_turn_in")) {
            this.field_support_lqt_turn_in = contentValues.getAsInteger("support_lqt_turn_in").intValue();
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("support_lqt_turn_out")) {
            this.field_support_lqt_turn_out = contentValues.getAsInteger("support_lqt_turn_out").intValue();
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("is_hightlight_pre_arrive_time_wording")) {
            this.field_is_hightlight_pre_arrive_time_wording = contentValues.getAsInteger("is_hightlight_pre_arrive_time_wording").intValue();
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("card_state_name")) {
            this.field_card_state_name = contentValues.getAsString("card_state_name");
            if (z16) {
                this.V = true;
            }
        }
        if (contentValues.containsKey("prompt_info_prompt_text")) {
            this.field_prompt_info_prompt_text = contentValues.getAsString("prompt_info_prompt_text");
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("prompt_info_jump_text")) {
            this.field_prompt_info_jump_text = contentValues.getAsString("prompt_info_jump_text");
            if (z16) {
                this.X = true;
            }
        }
        if (contentValues.containsKey("prompt_info_jump_url")) {
            this.field_prompt_info_jump_url = contentValues.getAsString("prompt_info_jump_url");
            if (z16) {
                this.Y = true;
            }
        }
        if (contentValues.containsKey("yht_related_bank")) {
            this.field_yht_related_bank = contentValues.getAsString("yht_related_bank");
            if (z16) {
                this.Z = true;
            }
        }
        if (contentValues.containsKey("yht_avail_balance")) {
            this.field_yht_avail_balance = contentValues.getAsLong("yht_avail_balance").longValue();
            if (z16) {
                this.f251054p0 = true;
            }
        }
        if (contentValues.containsKey("yht_user_state")) {
            this.field_yht_user_state = contentValues.getAsInteger("yht_user_state").intValue();
            if (z16) {
                this.f251068x0 = true;
            }
        }
        if (contentValues.containsKey("yht_system_state")) {
            this.field_yht_system_state = contentValues.getAsInteger("yht_system_state").intValue();
            if (z16) {
                this.f251070y0 = true;
            }
        }
        if (contentValues.containsKey("yht_ext_msg")) {
            this.field_yht_ext_msg = contentValues.getAsString("yht_ext_msg");
            if (z16) {
                this.f251049l1 = true;
            }
        }
        if (contentValues.containsKey("minimch_key")) {
            this.field_minimch_key = contentValues.getAsString("minimch_key");
            if (z16) {
                this.f251055p1 = true;
            }
        }
        if (contentValues.containsKey("minimch_avail_balance")) {
            this.field_minimch_avail_balance = contentValues.getAsLong("minimch_avail_balance").longValue();
            if (z16) {
                this.f251057q1 = true;
            }
        }
        if (contentValues.containsKey("minimch_user_state")) {
            this.field_minimch_user_state = contentValues.getAsInteger("minimch_user_state").intValue();
            if (z16) {
                this.f251059r1 = true;
            }
        }
        if (contentValues.containsKey("minimch_system_state")) {
            this.field_minimch_system_state = contentValues.getAsInteger("minimch_system_state").intValue();
            if (z16) {
                this.f251061s1 = true;
            }
        }
        if (contentValues.containsKey("minimch_ext_msg")) {
            this.field_minimch_ext_msg = contentValues.getAsString("minimch_ext_msg");
            if (z16) {
                this.f251063t1 = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
