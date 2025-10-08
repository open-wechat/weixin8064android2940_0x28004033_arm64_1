package gl;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class wb extends ht4.f0 {
    public static final int A1;
    public static final int B1;
    public static final int C1;
    public static final int D1;
    public static final int E1;
    public static final int F1;
    public static final int G1;
    public static final int H1;
    public static final int I1;
    public static final ht4.e0 J1;
    public static final kt4.e K1;
    public static final lt4.i0 N;
    public static final String[] P;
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
    public static final int f253392l1;

    /* renamed from: p0 */
    public static final int f253393p0;

    /* renamed from: p1 */
    public static final int f253394p1;

    /* renamed from: q1 */
    public static final int f253395q1;

    /* renamed from: r1 */
    public static final int f253396r1;

    /* renamed from: s1 */
    public static final int f253397s1;

    /* renamed from: t1 */
    public static final int f253398t1;

    /* renamed from: u1 */
    public static final int f253399u1;

    /* renamed from: v1 */
    public static final int f253400v1;

    /* renamed from: w1 */
    public static final int f253401w1;

    /* renamed from: x0 */
    public static final int f253402x0;

    /* renamed from: x1 */
    public static final int f253403x1;

    /* renamed from: y0 */
    public static final int f253404y0;

    /* renamed from: y1 */
    public static final int f253405y1;

    /* renamed from: z1 */
    public static final int f253406z1;
    public int field_authen_account_type;
    public String field_bank_priority;
    public int field_card_num;
    public String field_cre_name;
    public int field_cre_type;
    public String field_find_passwd_url;
    public String field_forget_passwd_url;
    public String field_ftf_pay_url;
    public boolean field_isDomesticUser;
    public int field_is_open_lqb;
    public int field_is_open_touch;
    public int field_is_reg;
    public int field_is_show_lqb;
    public String field_lct_url;
    public String field_lct_wording;
    public String field_lqb_open_url;
    public String field_lqt_cell_icon;
    public int field_lqt_cell_is_open_lqt;
    public int field_lqt_cell_is_show;
    public String field_lqt_cell_lqt_open_url;
    public String field_lqt_cell_lqt_title;
    public String field_lqt_cell_lqt_wording;
    public int field_lqt_state;
    public String field_main_card_bind_serialno;
    public int field_paymenu_use_new;
    public String field_reset_passwd_flag;
    public int field_soter_pay_open_type;
    public int field_switchConfig;
    public String field_true_name;
    public String field_uin;
    public int field_unipay_order_state;
    public long field_wallet_balance;
    public int field_wallet_entrance_balance_switch_state;

    /* renamed from: d */
    public boolean f253408d = true;

    /* renamed from: e */
    public boolean f253409e = true;

    /* renamed from: f */
    public boolean f253410f = true;

    /* renamed from: g */
    public boolean f253411g = true;

    /* renamed from: h */
    public boolean f253412h = true;

    /* renamed from: i */
    public boolean f253413i = true;

    /* renamed from: m */
    public boolean f253414m = true;

    /* renamed from: n */
    public boolean f253415n = true;

    /* renamed from: o */
    public boolean f253416o = true;

    /* renamed from: p */
    public boolean f253417p = true;

    /* renamed from: q */
    public boolean f253418q = true;

    /* renamed from: r */
    public boolean f253419r = true;

    /* renamed from: s */
    public boolean f253420s = true;

    /* renamed from: t */
    public boolean f253421t = true;

    /* renamed from: u */
    public boolean f253422u = true;

    /* renamed from: v */
    public boolean f253423v = true;

    /* renamed from: w */
    public boolean f253424w = true;

    /* renamed from: x */
    public boolean f253425x = true;

    /* renamed from: y */
    public boolean f253426y = true;

    /* renamed from: z */
    public boolean f253427z = true;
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
    public boolean f253407J = true;
    public boolean K = true;
    public boolean L = true;
    public boolean M = true;

    static {
        lt4.i0 i0Var = new lt4.i0("WalletUserInfo");
        N = i0Var;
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
        P = new String[0];
        Q = 115802;
        R = -1179758593;
        S = 1346963100;
        T = -7909929;
        U = 1085559891;
        V = 1818590211;
        W = -1159422514;
        X = 1968205169;
        Y = 780070806;
        Z = -1838549635;
        f253393p0 = 2086005396;
        f253402x0 = -1297525953;
        f253404y0 = 1599674422;
        f253392l1 = 10510349;
        f253394p1 = 1818388308;
        f253395q1 = 138257377;
        f253396r1 = -462723920;
        f253397s1 = -1073530192;
        f253398t1 = -1239345283;
        f253399u1 = 1666715772;
        f253400v1 = 183903685;
        f253401w1 = -2068270970;
        f253403x1 = -1434555678;
        f253405y1 = 667884471;
        f253406z1 = 1215761851;
        A1 = -1346725061;
        B1 = -112192032;
        C1 = -167932839;
        D1 = 224192583;
        E1 = 1971282070;
        F1 = 2040508524;
        G1 = -1501908290;
        H1 = 956376890;
        I1 = 108705909;
        J1 = initAutoDBInfo(wb.class);
        K1 = new kt4.e();
    }

    public static ht4.e0 initAutoDBInfo(Class cls) {
        ht4.e0 e0Var = new ht4.e0();
        e0Var.f264825a = new Field[33];
        String[] strArr = new String[34];
        e0Var.f264827c = strArr;
        strArr[0] = "uin";
        e0Var.f264828d.put("uin", "TEXT PRIMARY KEY ");
        e0Var.f264826b = "uin";
        e0Var.f264827c[1] = "is_reg";
        e0Var.f264828d.put("is_reg", "INTEGER");
        e0Var.f264827c[2] = "true_name";
        e0Var.f264828d.put("true_name", "TEXT");
        e0Var.f264827c[3] = "card_num";
        e0Var.f264828d.put("card_num", "INTEGER");
        e0Var.f264827c[4] = "isDomesticUser";
        e0Var.f264828d.put("isDomesticUser", "INTEGER");
        e0Var.f264827c[5] = "cre_type";
        e0Var.f264828d.put("cre_type", "INTEGER");
        e0Var.f264827c[6] = "main_card_bind_serialno";
        e0Var.f264828d.put("main_card_bind_serialno", "TEXT");
        e0Var.f264827c[7] = "ftf_pay_url";
        e0Var.f264828d.put("ftf_pay_url", "TEXT");
        e0Var.f264827c[8] = "switchConfig";
        e0Var.f264828d.put("switchConfig", "INTEGER");
        e0Var.f264827c[9] = "reset_passwd_flag";
        e0Var.f264828d.put("reset_passwd_flag", "TEXT");
        e0Var.f264827c[10] = "find_passwd_url";
        e0Var.f264828d.put("find_passwd_url", "TEXT");
        e0Var.f264827c[11] = "is_open_touch";
        e0Var.f264828d.put("is_open_touch", "INTEGER");
        e0Var.f264827c[12] = "lct_wording";
        e0Var.f264828d.put("lct_wording", "TEXT");
        e0Var.f264827c[13] = "lct_url";
        e0Var.f264828d.put("lct_url", "TEXT");
        e0Var.f264827c[14] = "cre_name";
        e0Var.f264828d.put("cre_name", "TEXT");
        e0Var.f264827c[15] = "lqt_state";
        e0Var.f264828d.put("lqt_state", "INTEGER");
        e0Var.f264827c[16] = "paymenu_use_new";
        e0Var.f264828d.put("paymenu_use_new", "INTEGER");
        e0Var.f264827c[17] = "is_show_lqb";
        e0Var.f264828d.put("is_show_lqb", "INTEGER");
        e0Var.f264827c[18] = "is_open_lqb";
        e0Var.f264828d.put("is_open_lqb", "INTEGER");
        e0Var.f264827c[19] = "lqb_open_url";
        e0Var.f264828d.put("lqb_open_url", "TEXT");
        e0Var.f264827c[20] = "lqt_cell_is_show";
        e0Var.f264828d.put("lqt_cell_is_show", "INTEGER");
        e0Var.f264827c[21] = "lqt_cell_icon";
        e0Var.f264828d.put("lqt_cell_icon", "TEXT");
        e0Var.f264827c[22] = "lqt_cell_is_open_lqt";
        e0Var.f264828d.put("lqt_cell_is_open_lqt", "INTEGER");
        e0Var.f264827c[23] = "lqt_cell_lqt_open_url";
        e0Var.f264828d.put("lqt_cell_lqt_open_url", "TEXT");
        e0Var.f264827c[24] = "lqt_cell_lqt_title";
        e0Var.f264828d.put("lqt_cell_lqt_title", "TEXT");
        e0Var.f264827c[25] = "lqt_cell_lqt_wording";
        e0Var.f264828d.put("lqt_cell_lqt_wording", "TEXT");
        e0Var.f264827c[26] = "forget_passwd_url";
        e0Var.f264828d.put("forget_passwd_url", "TEXT");
        e0Var.f264827c[27] = "unipay_order_state";
        e0Var.f264828d.put("unipay_order_state", "INTEGER");
        e0Var.f264827c[28] = "bank_priority";
        e0Var.f264828d.put("bank_priority", "TEXT");
        e0Var.f264827c[29] = "wallet_balance";
        e0Var.f264828d.put("wallet_balance", "LONG");
        e0Var.f264827c[30] = "wallet_entrance_balance_switch_state";
        e0Var.f264828d.put("wallet_entrance_balance_switch_state", "INTEGER");
        e0Var.f264827c[31] = "soter_pay_open_type";
        e0Var.f264828d.put("soter_pay_open_type", "INTEGER");
        e0Var.f264827c[32] = "authen_account_type";
        e0Var.f264828d.put("authen_account_type", "INTEGER default '-1' ");
        e0Var.f264827c[33] = "rowid";
        e0Var.f264829e = " uin TEXT PRIMARY KEY ,  is_reg INTEGER,  true_name TEXT,  card_num INTEGER,  isDomesticUser INTEGER,  cre_type INTEGER,  main_card_bind_serialno TEXT,  ftf_pay_url TEXT,  switchConfig INTEGER,  reset_passwd_flag TEXT,  find_passwd_url TEXT,  is_open_touch INTEGER,  lct_wording TEXT,  lct_url TEXT,  cre_name TEXT,  lqt_state INTEGER,  paymenu_use_new INTEGER,  is_show_lqb INTEGER,  is_open_lqb INTEGER,  lqb_open_url TEXT,  lqt_cell_is_show INTEGER,  lqt_cell_icon TEXT,  lqt_cell_is_open_lqt INTEGER,  lqt_cell_lqt_open_url TEXT,  lqt_cell_lqt_title TEXT,  lqt_cell_lqt_wording TEXT,  forget_passwd_url TEXT,  unipay_order_state INTEGER,  bank_priority TEXT,  wallet_balance LONG,  wallet_entrance_balance_switch_state INTEGER,  soter_pay_open_type INTEGER,  authen_account_type INTEGER default '-1' ";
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
            if (Q == iHashCode) {
                try {
                    this.field_uin = cursor.getString(i16);
                    this.f253408d = true;
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th6, "convertFrom %s", columnNames[i16]);
                    String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (R == iHashCode) {
                try {
                    this.field_is_reg = cursor.getInt(i16);
                } catch (Throwable th7) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th7, "convertFrom %s", columnNames[i16]);
                    String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (S == iHashCode) {
                try {
                    this.field_true_name = cursor.getString(i16);
                } catch (Throwable th8) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th8, "convertFrom %s", columnNames[i16]);
                    String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (T == iHashCode) {
                try {
                    this.field_card_num = cursor.getInt(i16);
                } catch (Throwable th9) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th9, "convertFrom %s", columnNames[i16]);
                    String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (U == iHashCode) {
                try {
                    if (cursor.getInt(i16) == 0) {
                        z16 = false;
                    }
                    this.field_isDomesticUser = z16;
                } catch (Throwable th10) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th10, "convertFrom %s", columnNames[i16]);
                    String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (V == iHashCode) {
                try {
                    this.field_cre_type = cursor.getInt(i16);
                } catch (Throwable th11) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th11, "convertFrom %s", columnNames[i16]);
                    String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (W == iHashCode) {
                try {
                    this.field_main_card_bind_serialno = cursor.getString(i16);
                } catch (Throwable th12) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th12, "convertFrom %s", columnNames[i16]);
                    String str7 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (X == iHashCode) {
                try {
                    this.field_ftf_pay_url = cursor.getString(i16);
                } catch (Throwable th13) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th13, "convertFrom %s", columnNames[i16]);
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Y == iHashCode) {
                try {
                    this.field_switchConfig = cursor.getInt(i16);
                } catch (Throwable th14) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th14, "convertFrom %s", columnNames[i16]);
                    String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (Z == iHashCode) {
                try {
                    this.field_reset_passwd_flag = cursor.getString(i16);
                } catch (Throwable th15) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th15, "convertFrom %s", columnNames[i16]);
                    String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253393p0 == iHashCode) {
                try {
                    this.field_find_passwd_url = cursor.getString(i16);
                } catch (Throwable th16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th16, "convertFrom %s", columnNames[i16]);
                    String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253402x0 == iHashCode) {
                try {
                    this.field_is_open_touch = cursor.getInt(i16);
                } catch (Throwable th17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th17, "convertFrom %s", columnNames[i16]);
                    String str12 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253404y0 == iHashCode) {
                try {
                    this.field_lct_wording = cursor.getString(i16);
                } catch (Throwable th18) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th18, "convertFrom %s", columnNames[i16]);
                    String str13 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253392l1 == iHashCode) {
                try {
                    this.field_lct_url = cursor.getString(i16);
                } catch (Throwable th19) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th19, "convertFrom %s", columnNames[i16]);
                    String str14 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253394p1 == iHashCode) {
                try {
                    this.field_cre_name = cursor.getString(i16);
                } catch (Throwable th20) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th20, "convertFrom %s", columnNames[i16]);
                    String str15 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253395q1 == iHashCode) {
                try {
                    this.field_lqt_state = cursor.getInt(i16);
                } catch (Throwable th21) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th21, "convertFrom %s", columnNames[i16]);
                    String str16 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253396r1 == iHashCode) {
                try {
                    this.field_paymenu_use_new = cursor.getInt(i16);
                } catch (Throwable th22) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th22, "convertFrom %s", columnNames[i16]);
                    String str17 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253397s1 == iHashCode) {
                try {
                    this.field_is_show_lqb = cursor.getInt(i16);
                } catch (Throwable th23) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th23, "convertFrom %s", columnNames[i16]);
                    String str18 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253398t1 == iHashCode) {
                try {
                    this.field_is_open_lqb = cursor.getInt(i16);
                } catch (Throwable th24) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th24, "convertFrom %s", columnNames[i16]);
                    String str19 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253399u1 == iHashCode) {
                try {
                    this.field_lqb_open_url = cursor.getString(i16);
                } catch (Throwable th25) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th25, "convertFrom %s", columnNames[i16]);
                    String str20 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253400v1 == iHashCode) {
                try {
                    this.field_lqt_cell_is_show = cursor.getInt(i16);
                } catch (Throwable th26) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th26, "convertFrom %s", columnNames[i16]);
                    String str21 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253401w1 == iHashCode) {
                try {
                    this.field_lqt_cell_icon = cursor.getString(i16);
                } catch (Throwable th27) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th27, "convertFrom %s", columnNames[i16]);
                    String str22 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253403x1 == iHashCode) {
                try {
                    this.field_lqt_cell_is_open_lqt = cursor.getInt(i16);
                } catch (Throwable th28) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th28, "convertFrom %s", columnNames[i16]);
                    String str23 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253405y1 == iHashCode) {
                try {
                    this.field_lqt_cell_lqt_open_url = cursor.getString(i16);
                } catch (Throwable th29) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th29, "convertFrom %s", columnNames[i16]);
                    String str24 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (f253406z1 == iHashCode) {
                try {
                    this.field_lqt_cell_lqt_title = cursor.getString(i16);
                } catch (Throwable th30) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th30, "convertFrom %s", columnNames[i16]);
                    String str25 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (A1 == iHashCode) {
                try {
                    this.field_lqt_cell_lqt_wording = cursor.getString(i16);
                } catch (Throwable th31) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th31, "convertFrom %s", columnNames[i16]);
                    String str26 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (B1 == iHashCode) {
                try {
                    this.field_forget_passwd_url = cursor.getString(i16);
                } catch (Throwable th32) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th32, "convertFrom %s", columnNames[i16]);
                    String str27 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (C1 == iHashCode) {
                try {
                    this.field_unipay_order_state = cursor.getInt(i16);
                } catch (Throwable th33) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th33, "convertFrom %s", columnNames[i16]);
                    String str28 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (D1 == iHashCode) {
                try {
                    this.field_bank_priority = cursor.getString(i16);
                } catch (Throwable th34) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th34, "convertFrom %s", columnNames[i16]);
                    String str29 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (E1 == iHashCode) {
                try {
                    this.field_wallet_balance = cursor.getLong(i16);
                } catch (Throwable th35) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th35, "convertFrom %s", columnNames[i16]);
                    String str30 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (F1 == iHashCode) {
                try {
                    this.field_wallet_entrance_balance_switch_state = cursor.getInt(i16);
                } catch (Throwable th36) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th36, "convertFrom %s", columnNames[i16]);
                    String str31 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (G1 == iHashCode) {
                try {
                    this.field_soter_pay_open_type = cursor.getInt(i16);
                } catch (Throwable th37) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th37, "convertFrom %s", columnNames[i16]);
                    String str32 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (H1 == iHashCode) {
                try {
                    this.field_authen_account_type = cursor.getInt(i16);
                } catch (Throwable th38) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SDK.BaseWalletUserInfo", th38, "convertFrom %s", columnNames[i16]);
                    String str33 = com.tencent.mm.sdk.platformtools.z.f182616a;
                }
            } else if (I1 == iHashCode) {
                this.systemRowid = cursor.getLong(i16);
            }
        }
    }

    @Override // ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValues = new ContentValues();
        if (this.f253408d) {
            contentValues.put("uin", this.field_uin);
        }
        if (this.f253409e) {
            contentValues.put("is_reg", Integer.valueOf(this.field_is_reg));
        }
        if (this.f253410f) {
            contentValues.put("true_name", this.field_true_name);
        }
        if (this.f253411g) {
            contentValues.put("card_num", Integer.valueOf(this.field_card_num));
        }
        if (this.f253412h) {
            if (this.field_isDomesticUser) {
                contentValues.put("isDomesticUser", (Integer) 1);
            } else {
                contentValues.put("isDomesticUser", (Integer) 0);
            }
        }
        if (this.f253413i) {
            contentValues.put("cre_type", Integer.valueOf(this.field_cre_type));
        }
        if (this.f253414m) {
            contentValues.put("main_card_bind_serialno", this.field_main_card_bind_serialno);
        }
        if (this.f253415n) {
            contentValues.put("ftf_pay_url", this.field_ftf_pay_url);
        }
        if (this.f253416o) {
            contentValues.put("switchConfig", Integer.valueOf(this.field_switchConfig));
        }
        if (this.f253417p) {
            contentValues.put("reset_passwd_flag", this.field_reset_passwd_flag);
        }
        if (this.f253418q) {
            contentValues.put("find_passwd_url", this.field_find_passwd_url);
        }
        if (this.f253419r) {
            contentValues.put("is_open_touch", Integer.valueOf(this.field_is_open_touch));
        }
        if (this.f253420s) {
            contentValues.put("lct_wording", this.field_lct_wording);
        }
        if (this.f253421t) {
            contentValues.put("lct_url", this.field_lct_url);
        }
        if (this.f253422u) {
            contentValues.put("cre_name", this.field_cre_name);
        }
        if (this.f253423v) {
            contentValues.put("lqt_state", Integer.valueOf(this.field_lqt_state));
        }
        if (this.f253424w) {
            contentValues.put("paymenu_use_new", Integer.valueOf(this.field_paymenu_use_new));
        }
        if (this.f253425x) {
            contentValues.put("is_show_lqb", Integer.valueOf(this.field_is_show_lqb));
        }
        if (this.f253426y) {
            contentValues.put("is_open_lqb", Integer.valueOf(this.field_is_open_lqb));
        }
        if (this.f253427z) {
            contentValues.put("lqb_open_url", this.field_lqb_open_url);
        }
        if (this.A) {
            contentValues.put("lqt_cell_is_show", Integer.valueOf(this.field_lqt_cell_is_show));
        }
        if (this.B) {
            contentValues.put("lqt_cell_icon", this.field_lqt_cell_icon);
        }
        if (this.C) {
            contentValues.put("lqt_cell_is_open_lqt", Integer.valueOf(this.field_lqt_cell_is_open_lqt));
        }
        if (this.D) {
            contentValues.put("lqt_cell_lqt_open_url", this.field_lqt_cell_lqt_open_url);
        }
        if (this.E) {
            contentValues.put("lqt_cell_lqt_title", this.field_lqt_cell_lqt_title);
        }
        if (this.F) {
            contentValues.put("lqt_cell_lqt_wording", this.field_lqt_cell_lqt_wording);
        }
        if (this.G) {
            contentValues.put("forget_passwd_url", this.field_forget_passwd_url);
        }
        if (this.H) {
            contentValues.put("unipay_order_state", Integer.valueOf(this.field_unipay_order_state));
        }
        if (this.I) {
            contentValues.put("bank_priority", this.field_bank_priority);
        }
        if (this.f253407J) {
            contentValues.put("wallet_balance", Long.valueOf(this.field_wallet_balance));
        }
        if (this.K) {
            contentValues.put("wallet_entrance_balance_switch_state", Integer.valueOf(this.field_wallet_entrance_balance_switch_state));
        }
        if (this.L) {
            contentValues.put("soter_pay_open_type", Integer.valueOf(this.field_soter_pay_open_type));
        }
        if (this.M) {
            contentValues.put("authen_account_type", Integer.valueOf(this.field_authen_account_type));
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
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SDK.BaseWalletUserInfo", "createTable db is null", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkedList<String> linkedList = new LinkedList();
        StringBuilder sb6 = new StringBuilder("CREATE TABLE IF NOT EXISTS WalletUserInfo ( ");
        ht4.e0 e0Var = J1;
        sb6.append(e0Var.f264829e);
        sb6.append(");");
        linkedList.add(sb6.toString());
        for (String str : P) {
            linkedList.add(str);
        }
        for (String str2 : linkedList) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletUserInfo", "createTableSql %s", str2);
            i0Var.i("WalletUserInfo", str2);
        }
        for (String str3 : ht4.l0.getUpdateSQLs(e0Var, "WalletUserInfo", i0Var)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletUserInfo", "updateTableSql %s", str3);
            i0Var.i("WalletUserInfo", str3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SDK.BaseWalletUserInfo", "createTable cost:%s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ht4.f0
    public ht4.e0 getDBInfo() {
        return J1;
    }

    @Override // ht4.f0
    public kt4.e getObserverOwner() {
        return K1;
    }

    @Override // ht4.f0
    public Object getPrimaryKeyValue() {
        return this.field_uin;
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
        if (contentValues.containsKey("uin")) {
            this.field_uin = contentValues.getAsString("uin");
            if (z16) {
                this.f253408d = true;
            }
        }
        if (contentValues.containsKey("is_reg")) {
            this.field_is_reg = contentValues.getAsInteger("is_reg").intValue();
            if (z16) {
                this.f253409e = true;
            }
        }
        if (contentValues.containsKey("true_name")) {
            this.field_true_name = contentValues.getAsString("true_name");
            if (z16) {
                this.f253410f = true;
            }
        }
        if (contentValues.containsKey("card_num")) {
            this.field_card_num = contentValues.getAsInteger("card_num").intValue();
            if (z16) {
                this.f253411g = true;
            }
        }
        if (contentValues.containsKey("isDomesticUser")) {
            this.field_isDomesticUser = contentValues.getAsInteger("isDomesticUser").intValue() != 0;
            if (z16) {
                this.f253412h = true;
            }
        }
        if (contentValues.containsKey("cre_type")) {
            this.field_cre_type = contentValues.getAsInteger("cre_type").intValue();
            if (z16) {
                this.f253413i = true;
            }
        }
        if (contentValues.containsKey("main_card_bind_serialno")) {
            this.field_main_card_bind_serialno = contentValues.getAsString("main_card_bind_serialno");
            if (z16) {
                this.f253414m = true;
            }
        }
        if (contentValues.containsKey("ftf_pay_url")) {
            this.field_ftf_pay_url = contentValues.getAsString("ftf_pay_url");
            if (z16) {
                this.f253415n = true;
            }
        }
        if (contentValues.containsKey("switchConfig")) {
            this.field_switchConfig = contentValues.getAsInteger("switchConfig").intValue();
            if (z16) {
                this.f253416o = true;
            }
        }
        if (contentValues.containsKey("reset_passwd_flag")) {
            this.field_reset_passwd_flag = contentValues.getAsString("reset_passwd_flag");
            if (z16) {
                this.f253417p = true;
            }
        }
        if (contentValues.containsKey("find_passwd_url")) {
            this.field_find_passwd_url = contentValues.getAsString("find_passwd_url");
            if (z16) {
                this.f253418q = true;
            }
        }
        if (contentValues.containsKey("is_open_touch")) {
            this.field_is_open_touch = contentValues.getAsInteger("is_open_touch").intValue();
            if (z16) {
                this.f253419r = true;
            }
        }
        if (contentValues.containsKey("lct_wording")) {
            this.field_lct_wording = contentValues.getAsString("lct_wording");
            if (z16) {
                this.f253420s = true;
            }
        }
        if (contentValues.containsKey("lct_url")) {
            this.field_lct_url = contentValues.getAsString("lct_url");
            if (z16) {
                this.f253421t = true;
            }
        }
        if (contentValues.containsKey("cre_name")) {
            this.field_cre_name = contentValues.getAsString("cre_name");
            if (z16) {
                this.f253422u = true;
            }
        }
        if (contentValues.containsKey("lqt_state")) {
            this.field_lqt_state = contentValues.getAsInteger("lqt_state").intValue();
            if (z16) {
                this.f253423v = true;
            }
        }
        if (contentValues.containsKey("paymenu_use_new")) {
            this.field_paymenu_use_new = contentValues.getAsInteger("paymenu_use_new").intValue();
            if (z16) {
                this.f253424w = true;
            }
        }
        if (contentValues.containsKey("is_show_lqb")) {
            this.field_is_show_lqb = contentValues.getAsInteger("is_show_lqb").intValue();
            if (z16) {
                this.f253425x = true;
            }
        }
        if (contentValues.containsKey("is_open_lqb")) {
            this.field_is_open_lqb = contentValues.getAsInteger("is_open_lqb").intValue();
            if (z16) {
                this.f253426y = true;
            }
        }
        if (contentValues.containsKey("lqb_open_url")) {
            this.field_lqb_open_url = contentValues.getAsString("lqb_open_url");
            if (z16) {
                this.f253427z = true;
            }
        }
        if (contentValues.containsKey("lqt_cell_is_show")) {
            this.field_lqt_cell_is_show = contentValues.getAsInteger("lqt_cell_is_show").intValue();
            if (z16) {
                this.A = true;
            }
        }
        if (contentValues.containsKey("lqt_cell_icon")) {
            this.field_lqt_cell_icon = contentValues.getAsString("lqt_cell_icon");
            if (z16) {
                this.B = true;
            }
        }
        if (contentValues.containsKey("lqt_cell_is_open_lqt")) {
            this.field_lqt_cell_is_open_lqt = contentValues.getAsInteger("lqt_cell_is_open_lqt").intValue();
            if (z16) {
                this.C = true;
            }
        }
        if (contentValues.containsKey("lqt_cell_lqt_open_url")) {
            this.field_lqt_cell_lqt_open_url = contentValues.getAsString("lqt_cell_lqt_open_url");
            if (z16) {
                this.D = true;
            }
        }
        if (contentValues.containsKey("lqt_cell_lqt_title")) {
            this.field_lqt_cell_lqt_title = contentValues.getAsString("lqt_cell_lqt_title");
            if (z16) {
                this.E = true;
            }
        }
        if (contentValues.containsKey("lqt_cell_lqt_wording")) {
            this.field_lqt_cell_lqt_wording = contentValues.getAsString("lqt_cell_lqt_wording");
            if (z16) {
                this.F = true;
            }
        }
        if (contentValues.containsKey("forget_passwd_url")) {
            this.field_forget_passwd_url = contentValues.getAsString("forget_passwd_url");
            if (z16) {
                this.G = true;
            }
        }
        if (contentValues.containsKey("unipay_order_state")) {
            this.field_unipay_order_state = contentValues.getAsInteger("unipay_order_state").intValue();
            if (z16) {
                this.H = true;
            }
        }
        if (contentValues.containsKey("bank_priority")) {
            this.field_bank_priority = contentValues.getAsString("bank_priority");
            if (z16) {
                this.I = true;
            }
        }
        if (contentValues.containsKey("wallet_balance")) {
            this.field_wallet_balance = contentValues.getAsLong("wallet_balance").longValue();
            if (z16) {
                this.f253407J = true;
            }
        }
        if (contentValues.containsKey("wallet_entrance_balance_switch_state")) {
            this.field_wallet_entrance_balance_switch_state = contentValues.getAsInteger("wallet_entrance_balance_switch_state").intValue();
            if (z16) {
                this.K = true;
            }
        }
        if (contentValues.containsKey("soter_pay_open_type")) {
            this.field_soter_pay_open_type = contentValues.getAsInteger("soter_pay_open_type").intValue();
            if (z16) {
                this.L = true;
            }
        }
        if (contentValues.containsKey("authen_account_type")) {
            this.field_authen_account_type = contentValues.getAsInteger("authen_account_type").intValue();
            if (z16) {
                this.M = true;
            }
        }
        if (contentValues.containsKey("rowid")) {
            this.systemRowid = contentValues.getAsLong("rowid").longValue();
        }
    }
}
