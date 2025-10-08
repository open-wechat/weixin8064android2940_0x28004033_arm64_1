package gl;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class nb extends ht4.f0 {
    public static final int A1;
    public static final int A2;
    public static final int B1;
    public static final int B2;
    public static final int C1;
    public static final int C2;
    public static final int D1;
    public static final ht4.e0 D2;
    public static final int E1;
    public static final kt4.e E2;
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
    public static final int f251299a2;

    /* renamed from: b2 */
    public static final int f251300b2;

    /* renamed from: c2 */
    public static final int f251301c2;

    /* renamed from: d2 */
    public static final int f251302d2;

    /* renamed from: e2 */
    public static final int f251303e2;

    /* renamed from: f2 */
    public static final int f251304f2;

    /* renamed from: g2 */
    public static final int f251305g2;

    /* renamed from: h2 */
    public static final int f251306h2;

    /* renamed from: i2 */
    public static final int f251307i2;

    /* renamed from: j2 */
    public static final int f251308j2;

    /* renamed from: k2 */
    public static final int f251309k2;

    /* renamed from: l2 */
    public static final int f251310l2;

    /* renamed from: m2 */
    public static final int f251311m2;

    /* renamed from: n2 */
    public static final int f251312n2;

    /* renamed from: o2 */
    public static final int f251313o2;

    /* renamed from: p2 */
    public static final int f251314p2;

    /* renamed from: q2 */
    public static final int f251315q2;

    /* renamed from: r2 */
    public static final int f251316r2;

    /* renamed from: s2 */
    public static final int f251317s2;

    /* renamed from: t2 */
    public static final int f251318t2;

    /* renamed from: u2 */
    public static final int f251319u2;

    /* renamed from: v2 */
    public static final int f251320v2;

    /* renamed from: w1 */
    public static final lt4.i0 f251321w1;

    /* renamed from: w2 */
    public static final int f251322w2;

    /* renamed from: x1 */
    public static final String[] f251323x1;

    /* renamed from: x2 */
    public static final int f251324x2;

    /* renamed from: y1 */
    public static final int f251325y1;

    /* renamed from: y2 */
    public static final int f251326y2;

    /* renamed from: z1 */
    public static final int f251327z1;

    /* renamed from: z2 */
    public static final int f251328z2;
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
    public int field_fakePk;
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
    public int field_scene;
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
    public boolean f251330d = true;

    /* renamed from: e */
    public boolean f251331e = true;

    /* renamed from: f */
    public boolean f251332f = true;

    /* renamed from: g */
    public boolean f251333g = true;

    /* renamed from: h */
    public boolean f251334h = true;

    /* renamed from: i */
    public boolean f251335i = true;

    /* renamed from: m */
    public boolean f251337m = true;

    /* renamed from: n */
    public boolean f251338n = true;

    /* renamed from: o */
    public boolean f251339o = true;

    /* renamed from: p */
    public boolean f251340p = true;

    /* renamed from: q */
    public boolean f251343q = true;

    /* renamed from: r */
    public boolean f251345r = true;

    /* renamed from: s */
    public boolean f251347s = true;

    /* renamed from: t */
    public boolean f251349t = true;

    /* renamed from: u */
    public boolean f251351u = true;

    /* renamed from: v */
    public boolean f251353v = true;

    /* renamed from: w */
    public boolean f251355w = true;

    /* renamed from: x */
    public boolean f251356x = true;

    /* renamed from: y */
    public boolean f251358y = true;

    /* renamed from: z */
    public boolean f251360z = true;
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
    public boolean f251329J = true;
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
    public boolean f251341p0 = true;

    /* renamed from: x0 */
    public boolean f251357x0 = true;

    /* renamed from: y0 */
    public boolean f251359y0 = true;

    /* renamed from: l1 */
    public boolean f251336l1 = true;

    /* renamed from: p1 */
    public boolean f251342p1 = true;

    /* renamed from: q1 */
    public boolean f251344q1 = true;

    /* renamed from: r1 */
    public boolean f251346r1 = true;

    /* renamed from: s1 */
    public boolean f251348s1 = true;

    /* renamed from: t1 */
    public boolean f251350t1 = true;

    /* renamed from: u1 */
    public boolean f251352u1 = true;

    /* renamed from: v1 */
    public boolean f251354v1 = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletBankcardScene");
        f251321w1 = i0Var;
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
        f251323x1 = new String[]{"CREATE INDEX IF NOT EXISTS bankcard_scene_index ON WalletBankcardScene(scene)"};
        f251325y1 = -1281925072;
        f251327z1 = 877014161;
        A1 = 1555072544;
        B1 = -8227222;
        C1 = 1043005605;
        D1 = -634445634;
        E1 = -1859291417;
        F1 = 1280606374;
        G1 = 391949393;
        H1 = -789974866;
        I1 = 1280583100;
        J1 = -613908149;
        K1 = -1068855134;
        L1 = 1844047161;
        M1 = 3079825;
        N1 = -1801401198;
        O1 = -833837303;
        P1 = -849300309;
        Q1 = 1323727508;
        R1 = 26467824;
        S1 = -594145489;
        T1 = 1154333854;
        U1 = 1654524442;
        V1 = -748276795;
        W1 = 1735436183;
        X1 = 1392265745;
        Y1 = -1305843613;
        Z1 = -2022910508;
        f251299a2 = -384106590;
        f251300b2 = -1463109338;
        f251301c2 = 796496262;
        f251302d2 = 550365648;
        f251303e2 = 796240212;
        f251304f2 = 3560248;
        f251305g2 = 416503277;
        f251306h2 = -634201532;
        f251307i2 = 1677701347;
        f251308j2 = 796742547;
        f251309k2 = -730419449;
        f251310l2 = -1168160340;
        f251311m2 = 520462124;
        f251312n2 = -1075056120;
        f251313o2 = 902532754;
        f251314p2 = -249695096;
        f251315q2 = 269041332;
        f251316r2 = 56546442;
        f251317s2 = -640957422;
        f251318t2 = -675347369;
        f251319u2 = -442578629;
        f251320v2 = 195743081;
        f251322w2 = 488633851;
        f251324x2 = -784318424;
        f251326y2 = -873730047;
        f251328z2 = -2109771163;
        A2 = -488926721;
        B2 = 109254796;
        C2 = 108705909;
        D2 = initAutoDBInfo(nb.class);
        E2 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[56];
        String[] strArr = new String[57];
        e0Var.f264827c = strArr;
        strArr[0] = "fakePk";
        e0Var.f264828d.put("fakePk", "INTEGER PRIMARY KEY ");
        e0Var.f264826b = "fakePk";
        e0Var.f264827c[1] = "bindSerial";
        e0Var.f264828d.put("bindSerial", "TEXT");
        e0Var.f264827c[2] = "defaultCardState";
        e0Var.f264828d.put("defaultCardState", "INTEGER");
        e0Var.f264827c[3] = "cardType";
        e0Var.f264828d.put("cardType", "INTEGER");
        e0Var.f264827c[4] = "bankcardState";
        e0Var.f264828d.put("bankcardState", "INTEGER");
        e0Var.f264827c[5] = "forbidWord";
        e0Var.f264828d.put("forbidWord", "TEXT");
        e0Var.f264827c[6] = "bankName";
        e0Var.f264828d.put("bankName", "TEXT");
        e0Var.f264827c[7] = "bankcardType";
        e0Var.f264828d.put("bankcardType", "TEXT");
        e0Var.f264827c[8] = "bankcardTypeName";
        e0Var.f264828d.put("bankcardTypeName", "TEXT");
        e0Var.f264827c[9] = "bankcardTag";
        e0Var.f264828d.put("bankcardTag", "INTEGER");
        e0Var.f264827c[10] = "bankcardTail";
        e0Var.f264828d.put("bankcardTail", "TEXT");
        e0Var.f264827c[11] = "supportTag";
        e0Var.f264828d.put("supportTag", "INTEGER");
        e0Var.f264827c[12] = "mobile";
        e0Var.f264828d.put("mobile", "TEXT");
        e0Var.f264827c[13] = "trueName";
        e0Var.f264828d.put("trueName", "TEXT");
        e0Var.f264827c[14] = "desc";
        e0Var.f264828d.put("desc", "TEXT");
        e0Var.f264827c[15] = "bankPhone";
        e0Var.f264828d.put("bankPhone", "TEXT");
        e0Var.f264827c[16] = "bizUsername";
        e0Var.f264828d.put("bizUsername", "TEXT");
        e0Var.f264827c[17] = "onceQuotaKind";
        e0Var.f264828d.put("onceQuotaKind", "DOUBLE");
        e0Var.f264827c[18] = "onceQuotaVirtual";
        e0Var.f264828d.put("onceQuotaVirtual", "DOUBLE");
        e0Var.f264827c[19] = "dayQuotaKind";
        e0Var.f264828d.put("dayQuotaKind", "DOUBLE");
        e0Var.f264827c[20] = "dayQuotaVirtual";
        e0Var.f264828d.put("dayQuotaVirtual", "DOUBLE");
        e0Var.f264827c[21] = "fetchArriveTime";
        e0Var.f264828d.put("fetchArriveTime", "LONG");
        e0Var.f264827c[22] = "fetchArriveTimeWording";
        e0Var.f264828d.put("fetchArriveTimeWording", "TEXT");
        e0Var.f264827c[23] = "repay_url";
        e0Var.f264828d.put("repay_url", "TEXT");
        e0Var.f264827c[24] = "wxcreditState";
        e0Var.f264828d.put("wxcreditState", "INTEGER");
        e0Var.f264827c[25] = "bankcardClientType";
        e0Var.f264828d.put("bankcardClientType", "INTEGER");
        e0Var.f264827c[26] = "ext_msg";
        e0Var.f264828d.put("ext_msg", "TEXT");
        e0Var.f264827c[27] = "support_micropay";
        e0Var.f264828d.put("support_micropay", "INTEGER");
        e0Var.f264827c[28] = "arrive_type";
        e0Var.f264828d.put("arrive_type", "TEXT");
        e0Var.f264827c[29] = "avail_save_wording";
        e0Var.f264828d.put("avail_save_wording", "TEXT");
        e0Var.f264827c[30] = "fetch_charge_rate";
        e0Var.f264828d.put("fetch_charge_rate", "DOUBLE");
        e0Var.f264827c[31] = "full_fetch_charge_fee";
        e0Var.f264828d.put("full_fetch_charge_fee", "DOUBLE");
        e0Var.f264827c[32] = "fetch_charge_info";
        e0Var.f264828d.put("fetch_charge_info", "TEXT");
        e0Var.f264827c[33] = "tips";
        e0Var.f264828d.put("tips", "TEXT");
        e0Var.f264827c[34] = "forbid_title";
        e0Var.f264828d.put("forbid_title", "TEXT");
        e0Var.f264827c[35] = "forbid_url";
        e0Var.f264828d.put("forbid_url", "TEXT");
        e0Var.f264827c[36] = "no_micro_word";
        e0Var.f264828d.put("no_micro_word", "TEXT");
        e0Var.f264827c[37] = "card_bottom_wording";
        e0Var.f264828d.put("card_bottom_wording", "TEXT");
        e0Var.f264827c[38] = "support_lqt_turn_in";
        e0Var.f264828d.put("support_lqt_turn_in", "INTEGER");
        e0Var.f264827c[39] = "support_lqt_turn_out";
        e0Var.f264828d.put("support_lqt_turn_out", "INTEGER");
        e0Var.f264827c[40] = "is_hightlight_pre_arrive_time_wording";
        e0Var.f264828d.put("is_hightlight_pre_arrive_time_wording", "INTEGER");
        e0Var.f264827c[41] = "card_state_name";
        e0Var.f264828d.put("card_state_name", "TEXT");
        e0Var.f264827c[42] = "prompt_info_prompt_text";
        e0Var.f264828d.put("prompt_info_prompt_text", "TEXT");
        e0Var.f264827c[43] = "prompt_info_jump_text";
        e0Var.f264828d.put("prompt_info_jump_text", "TEXT");
        e0Var.f264827c[44] = "prompt_info_jump_url";
        e0Var.f264828d.put("prompt_info_jump_url", "TEXT");
        e0Var.f264827c[45] = "yht_related_bank";
        e0Var.f264828d.put("yht_related_bank", "TEXT");
        e0Var.f264827c[46] = "yht_avail_balance";
        e0Var.f264828d.put("yht_avail_balance", "LONG");
        e0Var.f264827c[47] = "yht_user_state";
        e0Var.f264828d.put("yht_user_state", "INTEGER");
        e0Var.f264827c[48] = "yht_system_state";
        e0Var.f264828d.put("yht_system_state", "INTEGER");
        e0Var.f264827c[49] = "yht_ext_msg";
        e0Var.f264828d.put("yht_ext_msg", "TEXT");
        e0Var.f264827c[50] = "minimch_key";
        e0Var.f264828d.put("minimch_key", "TEXT");
        e0Var.f264827c[51] = "minimch_avail_balance";
        e0Var.f264828d.put("minimch_avail_balance", "LONG");
        e0Var.f264827c[52] = "minimch_user_state";
        e0Var.f264828d.put("minimch_user_state", "INTEGER");
        e0Var.f264827c[53] = "minimch_system_state";
        e0Var.f264828d.put("minimch_system_state", "INTEGER");
        e0Var.f264827c[54] = "minimch_ext_msg";
        e0Var.f264828d.put("minimch_ext_msg", "TEXT");
        e0Var.f264827c[55] = TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE;
        e0Var.f264828d.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "INTEGER default '0' ");
        e0Var.f264827c[56] = "rowid";
        e0Var.f264829e = " fakePk INTEGER PRIMARY KEY ,  bindSerial TEXT,  defaultCardState INTEGER,  cardType INTEGER,  bankcardState INTEGER,  forbidWord TEXT,  bankName TEXT,  bankcardType TEXT,  bankcardTypeName TEXT,  bankcardTag INTEGER,  bankcardTail TEXT,  supportTag INTEGER,  mobile TEXT,  trueName TEXT,  desc TEXT,  bankPhone TEXT,  bizUsername TEXT,  onceQuotaKind DOUBLE,  onceQuotaVirtual DOUBLE,  dayQuotaKind DOUBLE,  dayQuotaVirtual DOUBLE,  fetchArriveTime LONG,  fetchArriveTimeWording TEXT,  repay_url TEXT,  wxcreditState INTEGER,  bankcardClientType INTEGER,  ext_msg TEXT,  support_micropay INTEGER,  arrive_type TEXT,  avail_save_wording TEXT,  fetch_charge_rate DOUBLE,  full_fetch_charge_fee DOUBLE,  fetch_charge_info TEXT,  tips TEXT,  forbid_title TEXT,  forbid_url TEXT,  no_micro_word TEXT,  card_bottom_wording TEXT,  support_lqt_turn_in INTEGER,  support_lqt_turn_out INTEGER,  is_hightlight_pre_arrive_time_wording INTEGER,  card_state_name TEXT,  prompt_info_prompt_text TEXT,  prompt_info_jump_text TEXT,  prompt_info_jump_url TEXT,  yht_related_bank TEXT,  yht_avail_balance LONG,  yht_user_state INTEGER,  yht_system_state INTEGER,  yht_ext_msg TEXT,  minimch_key TEXT,  minimch_avail_balance LONG,  minimch_user_state INTEGER,  minimch_system_state INTEGER,  minimch_ext_msg TEXT,  scene INTEGER default '0' ";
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
            if (f251325y1 == iHashCode) {
                try {
                    this.field_fakePk = cursor.getInt(i16);
                    this.f251330d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251327z1 == iHashCode) {
                try {
                    this.field_bindSerial = cursor.getString(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_defaultCardState = cursor.getInt(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_cardType = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_bankcardState = cursor.getInt(i16);
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_forbidWord = cursor.getString(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_bankName = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_bankcardType = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_bankcardTypeName = cursor.getString(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_bankcardTag = cursor.getInt(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                try {
                    this.field_bankcardTail = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (J1 == iHashCode) {
                try {
                    this.field_supportTag = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (K1 == iHashCode) {
                try {
                    this.field_mobile = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (L1 == iHashCode) {
                try {
                    this.field_trueName = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (M1 == iHashCode) {
                try {
                    this.field_desc = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (N1 == iHashCode) {
                try {
                    this.field_bankPhone = cursor.getString(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (O1 == iHashCode) {
                try {
                    this.field_bizUsername = cursor.getString(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (P1 == iHashCode) {
                try {
                    this.field_onceQuotaKind = cursor.getDouble(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Q1 == iHashCode) {
                try {
                    this.field_onceQuotaVirtual = cursor.getDouble(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R1 == iHashCode) {
                try {
                    this.field_dayQuotaKind = cursor.getDouble(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S1 == iHashCode) {
                try {
                    this.field_dayQuotaVirtual = cursor.getDouble(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T1 == iHashCode) {
                try {
                    this.field_fetchArriveTime = cursor.getLong(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U1 == iHashCode) {
                try {
                    this.field_fetchArriveTimeWording = cursor.getString(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V1 == iHashCode) {
                try {
                    this.field_repay_url = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W1 == iHashCode) {
                try {
                    this.field_wxcreditState = cursor.getInt(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X1 == iHashCode) {
                try {
                    this.field_bankcardClientType = cursor.getInt(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y1 == iHashCode) {
                try {
                    this.field_ext_msg = cursor.getString(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z1 == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_support_micropay = z16;
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251299a2 == iHashCode) {
                try {
                    this.field_arrive_type = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251300b2 == iHashCode) {
                try {
                    this.field_avail_save_wording = cursor.getString(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251301c2 == iHashCode) {
                try {
                    this.field_fetch_charge_rate = cursor.getDouble(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251302d2 == iHashCode) {
                try {
                    this.field_full_fetch_charge_fee = cursor.getDouble(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251303e2 == iHashCode) {
                try {
                    this.field_fetch_charge_info = cursor.getString(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251304f2 == iHashCode) {
                try {
                    this.field_tips = cursor.getString(i16);
                } catch (Throwable th39) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th39, "convertFrom %s", columnNames[i16]);
                    String str34 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251305g2 == iHashCode) {
                try {
                    this.field_forbid_title = cursor.getString(i16);
                } catch (Throwable th40) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th40, "convertFrom %s", columnNames[i16]);
                    String str35 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251306h2 == iHashCode) {
                try {
                    this.field_forbid_url = cursor.getString(i16);
                } catch (Throwable th41) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th41, "convertFrom %s", columnNames[i16]);
                    String str36 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251307i2 == iHashCode) {
                try {
                    this.field_no_micro_word = cursor.getString(i16);
                } catch (Throwable th42) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th42, "convertFrom %s", columnNames[i16]);
                    String str37 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251308j2 == iHashCode) {
                try {
                    this.field_card_bottom_wording = cursor.getString(i16);
                } catch (Throwable th43) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th43, "convertFrom %s", columnNames[i16]);
                    String str38 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251309k2 == iHashCode) {
                try {
                    this.field_support_lqt_turn_in = cursor.getInt(i16);
                } catch (Throwable th44) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th44, "convertFrom %s", columnNames[i16]);
                    String str39 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251310l2 == iHashCode) {
                try {
                    this.field_support_lqt_turn_out = cursor.getInt(i16);
                } catch (Throwable th45) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th45, "convertFrom %s", columnNames[i16]);
                    String str40 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251311m2 == iHashCode) {
                try {
                    this.field_is_hightlight_pre_arrive_time_wording = cursor.getInt(i16);
                } catch (Throwable th46) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th46, "convertFrom %s", columnNames[i16]);
                    String str41 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251312n2 == iHashCode) {
                try {
                    this.field_card_state_name = cursor.getString(i16);
                } catch (Throwable th47) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th47, "convertFrom %s", columnNames[i16]);
                    String str42 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251313o2 == iHashCode) {
                try {
                    this.field_prompt_info_prompt_text = cursor.getString(i16);
                } catch (Throwable th48) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th48, "convertFrom %s", columnNames[i16]);
                    String str43 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251314p2 == iHashCode) {
                try {
                    this.field_prompt_info_jump_text = cursor.getString(i16);
                } catch (Throwable th49) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th49, "convertFrom %s", columnNames[i16]);
                    String str44 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251315q2 == iHashCode) {
                try {
                    this.field_prompt_info_jump_url = cursor.getString(i16);
                } catch (Throwable th50) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th50, "convertFrom %s", columnNames[i16]);
                    String str45 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251316r2 == iHashCode) {
                try {
                    this.field_yht_related_bank = cursor.getString(i16);
                } catch (Throwable th51) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th51, "convertFrom %s", columnNames[i16]);
                    String str46 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251317s2 == iHashCode) {
                try {
                    this.field_yht_avail_balance = cursor.getLong(i16);
                } catch (Throwable th52) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th52, "convertFrom %s", columnNames[i16]);
                    String str47 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251318t2 == iHashCode) {
                try {
                    this.field_yht_user_state = cursor.getInt(i16);
                } catch (Throwable th53) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th53, "convertFrom %s", columnNames[i16]);
                    String str48 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251319u2 == iHashCode) {
                try {
                    this.field_yht_system_state = cursor.getInt(i16);
                } catch (Throwable th54) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th54, "convertFrom %s", columnNames[i16]);
                    String str49 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251320v2 == iHashCode) {
                try {
                    this.field_yht_ext_msg = cursor.getString(i16);
                } catch (Throwable th55) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th55, "convertFrom %s", columnNames[i16]);
                    String str50 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251322w2 == iHashCode) {
                try {
                    this.field_minimch_key = cursor.getString(i16);
                } catch (Throwable th56) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th56, "convertFrom %s", columnNames[i16]);
                    String str51 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251324x2 == iHashCode) {
                try {
                    this.field_minimch_avail_balance = cursor.getLong(i16);
                } catch (Throwable th57) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th57, "convertFrom %s", columnNames[i16]);
                    String str52 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251326y2 == iHashCode) {
                try {
                    this.field_minimch_user_state = cursor.getInt(i16);
                } catch (Throwable th58) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th58, "convertFrom %s", columnNames[i16]);
                    String str53 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f251328z2 == iHashCode) {
                try {
                    this.field_minimch_system_state = cursor.getInt(i16);
                } catch (Throwable th59) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th59, "convertFrom %s", columnNames[i16]);
                    String str54 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A2 == iHashCode) {
                try {
                    this.field_minimch_ext_msg = cursor.getString(i16);
                } catch (Throwable th60) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th60, "convertFrom %s", columnNames[i16]);
                    String str55 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B2 == iHashCode) {
                try {
                    this.field_scene = cursor.getInt(i16);
                } catch (Throwable th61) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletBankcardScene", th61, "convertFrom %s", columnNames[i16]);
                    String str56 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C2 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f251330d) {
            contentValues.put("fakePk", Integer.valueOf(this.field_fakePk));
        }
        if (this.f251331e) {
            contentValues.put("bindSerial", this.field_bindSerial);
        }
        if (this.f251332f) {
            contentValues.put("defaultCardState", Integer.valueOf(this.field_defaultCardState));
        }
        if (this.f251333g) {
            contentValues.put("cardType", Integer.valueOf(this.field_cardType));
        }
        if (this.f251334h) {
            contentValues.put("bankcardState", Integer.valueOf(this.field_bankcardState));
        }
        if (this.f251335i) {
            contentValues.put("forbidWord", this.field_forbidWord);
        }
        if (this.f251337m) {
            contentValues.put("bankName", this.field_bankName);
        }
        if (this.f251338n) {
            contentValues.put("bankcardType", this.field_bankcardType);
        }
        if (this.f251339o) {
            contentValues.put("bankcardTypeName", this.field_bankcardTypeName);
        }
        if (this.f251340p) {
            contentValues.put("bankcardTag", Integer.valueOf(this.field_bankcardTag));
        }
        if (this.f251343q) {
            contentValues.put("bankcardTail", this.field_bankcardTail);
        }
        if (this.f251345r) {
            contentValues.put("supportTag", Integer.valueOf(this.field_supportTag));
        }
        if (this.f251347s) {
            contentValues.put("mobile", this.field_mobile);
        }
        if (this.f251349t) {
            contentValues.put("trueName", this.field_trueName);
        }
        if (this.f251351u) {
            contentValues.put("desc", this.field_desc);
        }
        if (this.f251353v) {
            contentValues.put("bankPhone", this.field_bankPhone);
        }
        if (this.f251355w) {
            contentValues.put("bizUsername", this.field_bizUsername);
        }
        if (this.f251356x) {
            contentValues.put("onceQuotaKind", Double.valueOf(this.field_onceQuotaKind));
        }
        if (this.f251358y) {
            contentValues.put("onceQuotaVirtual", Double.valueOf(this.field_onceQuotaVirtual));
        }
        if (this.f251360z) {
            contentValues.put("dayQuotaKind", Double.valueOf(this.field_dayQuotaKind));
        }
        if (this.A) {
            contentValues.put("dayQuotaVirtual", Double.valueOf(this.field_dayQuotaVirtual));
        }
        if (this.B) {
            contentValues.put("fetchArriveTime", Long.valueOf(this.field_fetchArriveTime));
        }
        if (this.C) {
            contentValues.put("fetchArriveTimeWording", this.field_fetchArriveTimeWording);
        }
        if (this.D) {
            contentValues.put("repay_url", this.field_repay_url);
        }
        if (this.E) {
            contentValues.put("wxcreditState", Integer.valueOf(this.field_wxcreditState));
        }
        if (this.F) {
            contentValues.put("bankcardClientType", Integer.valueOf(this.field_bankcardClientType));
        }
        if (this.G) {
            contentValues.put("ext_msg", this.field_ext_msg);
        }
        if (this.H) {
            if (this.field_support_micropay) {
                contentValues.put("support_micropay", (Integer) 1);
            } else {
                contentValues.put("support_micropay", (Integer) 0);
            }
        }
        if (this.I) {
            contentValues.put("arrive_type", this.field_arrive_type);
        }
        if (this.f251329J) {
            contentValues.put("avail_save_wording", this.field_avail_save_wording);
        }
        if (this.K) {
            contentValues.put("fetch_charge_rate", Double.valueOf(this.field_fetch_charge_rate));
        }
        if (this.L) {
            contentValues.put("full_fetch_charge_fee", Double.valueOf(this.field_full_fetch_charge_fee));
        }
        if (this.M) {
            contentValues.put("fetch_charge_info", this.field_fetch_charge_info);
        }
        if (this.N) {
            contentValues.put("tips", this.field_tips);
        }
        if (this.P) {
            contentValues.put("forbid_title", this.field_forbid_title);
        }
        if (this.Q) {
            contentValues.put("forbid_url", this.field_forbid_url);
        }
        if (this.R) {
            contentValues.put("no_micro_word", this.field_no_micro_word);
        }
        if (this.S) {
            contentValues.put("card_bottom_wording", this.field_card_bottom_wording);
        }
        if (this.T) {
            contentValues.put("support_lqt_turn_in", Integer.valueOf(this.field_support_lqt_turn_in));
        }
        if (this.U) {
            contentValues.put("support_lqt_turn_out", Integer.valueOf(this.field_support_lqt_turn_out));
        }
        if (this.V) {
            contentValues.put("is_hightlight_pre_arrive_time_wording", Integer.valueOf(this.field_is_hightlight_pre_arrive_time_wording));
        }
        if (this.W) {
            contentValues.put("card_state_name", this.field_card_state_name);
        }
        if (this.X) {
            contentValues.put("prompt_info_prompt_text", this.field_prompt_info_prompt_text);
        }
        if (this.Y) {
            contentValues.put("prompt_info_jump_text", this.field_prompt_info_jump_text);
        }
        if (this.Z) {
            contentValues.put("prompt_info_jump_url", this.field_prompt_info_jump_url);
        }
        if (this.f251341p0) {
            contentValues.put("yht_related_bank", this.field_yht_related_bank);
        }
        if (this.f251357x0) {
            contentValues.put("yht_avail_balance", Long.valueOf(this.field_yht_avail_balance));
        }
        if (this.f251359y0) {
            contentValues.put("yht_user_state", Integer.valueOf(this.field_yht_user_state));
        }
        if (this.f251336l1) {
            contentValues.put("yht_system_state", Integer.valueOf(this.field_yht_system_state));
        }
        if (this.f251342p1) {
            contentValues.put("yht_ext_msg", this.field_yht_ext_msg);
        }
        if (this.f251344q1) {
            contentValues.put("minimch_key", this.field_minimch_key);
        }
        if (this.f251346r1) {
            contentValues.put("minimch_avail_balance", Long.valueOf(this.field_minimch_avail_balance));
        }
        if (this.f251348s1) {
            contentValues.put("minimch_user_state", Integer.valueOf(this.field_minimch_user_state));
        }
        if (this.f251350t1) {
            contentValues.put("minimch_system_state", Integer.valueOf(this.field_minimch_system_state));
        }
        if (this.f251352u1) {
            contentValues.put("minimch_ext_msg", this.field_minimch_ext_msg);
        }
        if (this.f251354v1) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.field_scene));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletBankcardScene", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletBankcardScene ( ");
        ht4.e0 e0Var = D2;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : f251323x1) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBankcardScene", "createTableSql %s", str2);
            i0Var.i("WalletBankcardScene", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletBankcardScene", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBankcardScene", "updateTableSql %s", str3);
            i0Var.i("WalletBankcardScene", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletBankcardScene", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return D2;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return E2;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return Integer.valueOf(this.field_fakePk);
    }

    @Override // ht4.f0
    public lt4.i0 getTable() {
        return f251321w1;
    }

    @Override // ht4.f0
    public String getTableName() {
        return f251321w1.f300486a;
    }

    @Override // ht4.f0
    public void convertFrom(ContentValues contentValues, boolean z16) {
        if (contentValues.containsKey("fakePk")) {
            this.field_fakePk = contentValues.getAsInteger("fakePk").intValue();
            if (z16) {
                this.f251330d = true;
            }
        }
        if (contentValues.containsKey("bindSerial")) {
            this.field_bindSerial = contentValues.getAsString("bindSerial");
            if (z16) {
                this.f251331e = true;
            }
        }
        if (contentValues.containsKey("defaultCardState")) {
            this.field_defaultCardState = contentValues.getAsInteger("defaultCardState").intValue();
            if (z16) {
                this.f251332f = true;
            }
        }
        if (contentValues.containsKey("cardType")) {
            this.field_cardType = contentValues.getAsInteger("cardType").intValue();
            if (z16) {
                this.f251333g = true;
            }
        }
        if (contentValues.containsKey("bankcardState")) {
            this.field_bankcardState = contentValues.getAsInteger("bankcardState").intValue();
            if (z16) {
                this.f251334h = true;
            }
        }
        if (contentValues.containsKey("forbidWord")) {
            this.field_forbidWord = contentValues.getAsString("forbidWord");
            if (z16) {
                this.f251335i = true;
            }
        }
        if (contentValues.containsKey("bankName")) {
            this.field_bankName = contentValues.getAsString("bankName");
            if (z16) {
                this.f251337m = true;
            }
        }
        if (contentValues.containsKey("bankcardType")) {
            this.field_bankcardType = contentValues.getAsString("bankcardType");
            if (z16) {
                this.f251338n = true;
            }
        }
        if (contentValues.containsKey("bankcardTypeName")) {
            this.field_bankcardTypeName = contentValues.getAsString("bankcardTypeName");
            if (z16) {
                this.f251339o = true;
            }
        }
        if (contentValues.containsKey("bankcardTag")) {
            this.field_bankcardTag = contentValues.getAsInteger("bankcardTag").intValue();
            if (z16) {
                this.f251340p = true;
            }
        }
        if (contentValues.containsKey("bankcardTail")) {
            this.field_bankcardTail = contentValues.getAsString("bankcardTail");
            if (z16) {
                this.f251343q = true;
            }
        }
        if (contentValues.containsKey("supportTag")) {
            this.field_supportTag = contentValues.getAsInteger("supportTag").intValue();
            if (z16) {
                this.f251345r = true;
            }
        }
        if (contentValues.containsKey("mobile")) {
            this.field_mobile = contentValues.getAsString("mobile");
            if (z16) {
                this.f251347s = true;
            }
        }
        if (contentValues.containsKey("trueName")) {
            this.field_trueName = contentValues.getAsString("trueName");
            if (z16) {
                this.f251349t = true;
            }
        }
        if (contentValues.containsKey("desc")) {
            this.field_desc = contentValues.getAsString("desc");
            if (z16) {
                this.f251351u = true;
            }
        }
        if (contentValues.containsKey("bankPhone")) {
            this.field_bankPhone = contentValues.getAsString("bankPhone");
            if (z16) {
                this.f251353v = true;
            }
        }
        if (contentValues.containsKey("bizUsername")) {
            this.field_bizUsername = contentValues.getAsString("bizUsername");
            if (z16) {
                this.f251355w = true;
            }
        }
        if (contentValues.containsKey("onceQuotaKind")) {
            this.field_onceQuotaKind = contentValues.getAsDouble("onceQuotaKind").doubleValue();
            if (z16) {
                this.f251356x = true;
            }
        }
        if (contentValues.containsKey("onceQuotaVirtual")) {
            this.field_onceQuotaVirtual = contentValues.getAsDouble("onceQuotaVirtual").doubleValue();
            if (z16) {
                this.f251358y = true;
            }
        }
        if (contentValues.containsKey("dayQuotaKind")) {
            this.field_dayQuotaKind = contentValues.getAsDouble("dayQuotaKind").doubleValue();
            if (z16) {
                this.f251360z = true;
            }
        }
        if (contentValues.containsKey("dayQuotaVirtual")) {
            this.field_dayQuotaVirtual = contentValues.getAsDouble("dayQuotaVirtual").doubleValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("fetchArriveTime")) {
            this.field_fetchArriveTime = contentValues.getAsLong("fetchArriveTime").longValue();
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("fetchArriveTimeWording")) {
            this.field_fetchArriveTimeWording = contentValues.getAsString("fetchArriveTimeWording");
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("repay_url")) {
            this.field_repay_url = contentValues.getAsString("repay_url");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("wxcreditState")) {
            this.field_wxcreditState = contentValues.getAsInteger("wxcreditState").intValue();
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("bankcardClientType")) {
            this.field_bankcardClientType = contentValues.getAsInteger("bankcardClientType").intValue();
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("ext_msg")) {
            this.field_ext_msg = contentValues.getAsString("ext_msg");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("support_micropay")) {
            this.field_support_micropay = contentValues.getAsInteger("support_micropay").intValue() != 0;
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("arrive_type")) {
            this.field_arrive_type = contentValues.getAsString("arrive_type");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("avail_save_wording")) {
            this.field_avail_save_wording = contentValues.getAsString("avail_save_wording");
            if (z16) {
                this.f251329J = true;
            }
        }
        if (contentValues.containsKey("fetch_charge_rate")) {
            this.field_fetch_charge_rate = contentValues.getAsDouble("fetch_charge_rate").doubleValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("full_fetch_charge_fee")) {
            this.field_full_fetch_charge_fee = contentValues.getAsDouble("full_fetch_charge_fee").doubleValue();
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("fetch_charge_info")) {
            this.field_fetch_charge_info = contentValues.getAsString("fetch_charge_info");
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("tips")) {
            this.field_tips = contentValues.getAsString("tips");
            if (z16) {
                this.N = true;
            }
        }
        if (contentValues.containsKey("forbid_title")) {
            this.field_forbid_title = contentValues.getAsString("forbid_title");
            if (z16) {
                this.P = true;
            }
        }
        if (contentValues.containsKey("forbid_url")) {
            this.field_forbid_url = contentValues.getAsString("forbid_url");
            if (z16) {
                this.Q = true;
            }
        }
        if (contentValues.containsKey("no_micro_word")) {
            this.field_no_micro_word = contentValues.getAsString("no_micro_word");
            if (z16) {
                this.R = true;
            }
        }
        if (contentValues.containsKey("card_bottom_wording")) {
            this.field_card_bottom_wording = contentValues.getAsString("card_bottom_wording");
            if (z16) {
                this.S = true;
            }
        }
        if (contentValues.containsKey("support_lqt_turn_in")) {
            this.field_support_lqt_turn_in = contentValues.getAsInteger("support_lqt_turn_in").intValue();
            if (z16) {
                this.T = true;
            }
        }
        if (contentValues.containsKey("support_lqt_turn_out")) {
            this.field_support_lqt_turn_out = contentValues.getAsInteger("support_lqt_turn_out").intValue();
            if (z16) {
                this.U = true;
            }
        }
        if (contentValues.containsKey("is_hightlight_pre_arrive_time_wording")) {
            this.field_is_hightlight_pre_arrive_time_wording = contentValues.getAsInteger("is_hightlight_pre_arrive_time_wording").intValue();
            if (z16) {
                this.V = true;
            }
        }
        if (contentValues.containsKey("card_state_name")) {
            this.field_card_state_name = contentValues.getAsString("card_state_name");
            if (z16) {
                this.W = true;
            }
        }
        if (contentValues.containsKey("prompt_info_prompt_text")) {
            this.field_prompt_info_prompt_text = contentValues.getAsString("prompt_info_prompt_text");
            if (z16) {
                this.X = true;
            }
        }
        if (contentValues.containsKey("prompt_info_jump_text")) {
            this.field_prompt_info_jump_text = contentValues.getAsString("prompt_info_jump_text");
            if (z16) {
                this.Y = true;
            }
        }
        if (contentValues.containsKey("prompt_info_jump_url")) {
            this.field_prompt_info_jump_url = contentValues.getAsString("prompt_info_jump_url");
            if (z16) {
                this.Z = true;
            }
        }
        if (contentValues.containsKey("yht_related_bank")) {
            this.field_yht_related_bank = contentValues.getAsString("yht_related_bank");
            if (z16) {
                this.f251341p0 = true;
            }
        }
        if (contentValues.containsKey("yht_avail_balance")) {
            this.field_yht_avail_balance = contentValues.getAsLong("yht_avail_balance").longValue();
            if (z16) {
                this.f251357x0 = true;
            }
        }
        if (contentValues.containsKey("yht_user_state")) {
            this.field_yht_user_state = contentValues.getAsInteger("yht_user_state").intValue();
            if (z16) {
                this.f251359y0 = true;
            }
        }
        if (contentValues.containsKey("yht_system_state")) {
            this.field_yht_system_state = contentValues.getAsInteger("yht_system_state").intValue();
            if (z16) {
                this.f251336l1 = true;
            }
        }
        if (contentValues.containsKey("yht_ext_msg")) {
            this.field_yht_ext_msg = contentValues.getAsString("yht_ext_msg");
            if (z16) {
                this.f251342p1 = true;
            }
        }
        if (contentValues.containsKey("minimch_key")) {
            this.field_minimch_key = contentValues.getAsString("minimch_key");
            if (z16) {
                this.f251344q1 = true;
            }
        }
        if (contentValues.containsKey("minimch_avail_balance")) {
            this.field_minimch_avail_balance = contentValues.getAsLong("minimch_avail_balance").longValue();
            if (z16) {
                this.f251346r1 = true;
            }
        }
        if (contentValues.containsKey("minimch_user_state")) {
            this.field_minimch_user_state = contentValues.getAsInteger("minimch_user_state").intValue();
            if (z16) {
                this.f251348s1 = true;
            }
        }
        if (contentValues.containsKey("minimch_system_state")) {
            this.field_minimch_system_state = contentValues.getAsInteger("minimch_system_state").intValue();
            if (z16) {
                this.f251350t1 = true;
            }
        }
        if (contentValues.containsKey("minimch_ext_msg")) {
            this.field_minimch_ext_msg = contentValues.getAsString("minimch_ext_msg");
            if (z16) {
                this.f251352u1 = true;
            }
        }
        if (contentValues.containsKey(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)) {
            this.field_scene = contentValues.getAsInteger(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE).intValue();
            if (z16) {
                this.f251354v1 = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
