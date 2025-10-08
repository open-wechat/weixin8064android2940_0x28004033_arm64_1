package rf4;

import android.database.Cursor;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import nt0.z9;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import wq4.nm4;
import wq4.om4;

/* loaded from: classes10.dex */
public class x1 {

    /* renamed from: n */
    public nm4 f345176n;

    /* renamed from: a */
    public ArrayList f345163a = new ArrayList();

    /* renamed from: b */
    public ArrayList f345164b = new ArrayList();

    /* renamed from: c */
    public ArrayList f345165c = new ArrayList();

    /* renamed from: d */
    public ArrayList f345166d = new ArrayList();

    /* renamed from: e */
    public ArrayList f345167e = new ArrayList();

    /* renamed from: f */
    public v1 f345168f = null;

    /* renamed from: g */
    public Bankcard f345169g = null;

    /* renamed from: h */
    public Bankcard f345170h = null;

    /* renamed from: i */
    public u1 f345171i = null;

    /* renamed from: j */
    public k0 f345172j = null;

    /* renamed from: k */
    public f f345173k = null;

    /* renamed from: l */
    public List f345174l = new LinkedList();

    /* renamed from: m */
    public Bankcard f345175m = null;

    /* renamed from: o */
    public long f345177o = x8.i1();

    /* renamed from: p */
    public long f345178p = 0;

    /* renamed from: q */
    public long f345179q = -1;

    /* renamed from: r */
    public int f345180r = 10000;

    /* renamed from: s */
    public int f345181s = 0;

    /* renamed from: t */
    public String f345182t = "";

    /* renamed from: u */
    public String f345183u = "";

    public x1() {
        z();
    }

    public final void A() {
        m2.j("MicroMsg.WalletUserInfoManger", "recordDataState()", null);
        if (this.f345168f == null) {
            m2.j("MicroMsg.WalletUserInfoManger", "userInfo == null", null);
        }
        ArrayList arrayList = this.f345166d;
        if (arrayList == null) {
            m2.j("MicroMsg.WalletUserInfoManger", "bankcards == null", null);
        } else if (arrayList.size() == 0) {
            m2.j("MicroMsg.WalletUserInfoManger", "bankcards.size() == 0", null);
        } else {
            m2.j("MicroMsg.WalletUserInfoManger", "bankcards.size() == " + this.f345166d.size(), null);
        }
        ArrayList arrayList2 = this.f345167e;
        if (arrayList2 == null) {
            m2.j("MicroMsg.WalletUserInfoManger", "virtualBankcards == null", null);
        } else if (arrayList2.size() == 0) {
            m2.j("MicroMsg.WalletUserInfoManger", "virtualBankcards.size() == 0", null);
        } else {
            m2.j("MicroMsg.WalletUserInfoManger", "virtualBankcards.size() == " + this.f345167e.size(), null);
        }
        if (this.f345170h == null) {
            m2.j("MicroMsg.WalletUserInfoManger", "balance == null", null);
        } else {
            m2.j("MicroMsg.WalletUserInfoManger", "balance != null", null);
        }
        if (this.f345169g == null) {
            m2.j("MicroMsg.WalletUserInfoManger", "historyBankcard == null", null);
        } else {
            m2.j("MicroMsg.WalletUserInfoManger", "historyBankcard != null", null);
        }
        if (this.f345172j == null) {
            m2.j("MicroMsg.WalletUserInfoManger", "mLoanEntryInfo == null", null);
        } else {
            m2.j("MicroMsg.WalletUserInfoManger", "mLoanEntryInfo != null", null);
        }
    }

    public void B() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            v1Var.field_is_reg = -1;
            this.f345168f = null;
        }
        if (this.f345171i != null) {
            this.f345171i = null;
        }
        if (this.f345170h != null) {
            this.f345170h = null;
        }
        ArrayList arrayList = this.f345166d;
        if (arrayList != null) {
            arrayList.clear();
            this.f345166d = null;
        }
        ArrayList arrayList2 = this.f345167e;
        if (arrayList2 != null) {
            arrayList2.clear();
            this.f345167e = null;
        }
        if (this.f345176n != null) {
            this.f345176n = null;
        }
        this.f345178p = 0L;
        com.tencent.mm.wallet_core.ui.r1.c(new com.tencent.mm.wallet_core.ui.q1("wallet_balance_version", -1), new com.tencent.mm.wallet_core.ui.q1("wallet_balance_last_update_time", -1), new com.tencent.mm.wallet_core.ui.q1("wallet_balance", -1));
        this.f345177o = x8.i1();
    }

    public void C(v1 v1Var, ArrayList arrayList, ArrayList arrayList2, Bankcard bankcard, Bankcard bankcard2, k0 k0Var, f fVar, Bankcard bankcard3, int i16, int i17, List list) {
        m2.j("MicroMsg.WalletUserInfoManger", "setBankcards scene %d", Integer.valueOf(i17));
        if (i17 == 8) {
            this.f345163a = arrayList;
            this.f345174l = list;
        }
        if (i17 == 24 || i17 == 25) {
            this.f345164b = arrayList;
        }
        if (i17 == 12) {
            this.f345165c = arrayList;
        }
        this.f345166d = arrayList;
        this.f345167e = arrayList2;
        this.f345170h = bankcard;
        this.f345171i = new u1(v1Var.field_switchConfig, v1Var.field_wallet_entrance_balance_switch_state);
        this.f345169g = bankcard2;
        this.f345172j = k0Var;
        this.f345173k = fVar;
        this.f345175m = bankcard3;
        m2.j("MicroMsg.WalletUserInfoManger", "setBankcards()! " + v1Var.field_switchConfig, null);
        A();
        int i18 = i16 < 0 ? 600 : i16;
        this.f345177o = x8.i1() + i18;
        this.f345178p = x8.i1() + 600;
        m2.j("MicroMsg.WalletUserInfoManger", "hy: cache time: %d, dead time: %d, cacheDeadTime: %s", Integer.valueOf(i18), Long.valueOf(this.f345177o), Long.valueOf(this.f345178p));
        if (i17 == 8 || i17 == 12 || i17 == 26) {
            uf4.c cVarMa = ((a3) bv4.n0.c(a3.class)).ma();
            cVarMa.getClass();
            cVarMa.f372637d.i("WalletBankcardScene", "delete from WalletBankcardScene where scene=" + i17 + "");
        } else {
            ((a3) bv4.n0.c(a3.class)).sa().f372640d.i("WalletBankcard", "delete from WalletBankcard");
        }
        if (i17 != 24 && i17 != 25 && arrayList != null) {
            com.tencent.mm.plugin.wallet_core.utils.v0.e(arrayList, i17);
        }
        if (arrayList2 != null) {
            com.tencent.mm.plugin.wallet_core.utils.v0.e(arrayList2, i17);
        }
        if (bankcard != null) {
            com.tencent.mm.plugin.wallet_core.utils.v0.d(bankcard, i17);
        }
        if (bankcard2 != null) {
            com.tencent.mm.plugin.wallet_core.utils.v0.d(bankcard2, i17);
        }
        if (bankcard3 != null) {
            com.tencent.mm.plugin.wallet_core.utils.v0.d(bankcard3, i17);
        }
        H(v1Var);
        ((a3) bv4.n0.c(a3.class)).ya().f372633d.i("LoanEntryInfo", "delete from LoanEntryInfo");
        if (k0Var != null) {
            ((a3) bv4.n0.c(a3.class)).ya().insert(k0Var);
        }
    }

    public void D(String str) {
        if (x8.K0(str)) {
            return;
        }
        rg0.j1.i();
        rg0.j1.u().d().w(196612, str);
    }

    public void E(String str) {
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.WalletUserInfoManger", "setSelectBindSerial %s %s", str, c4.b(true));
        if (str != null) {
            rg0.j1.i();
            rg0.j1.u().d().w(196633, str);
        }
    }

    public void F(nm4 nm4Var) throws JSONException {
        String string;
        this.f345176n = nm4Var;
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.USERINFO_OFFLINE_GUIDE_BAR_CONFIG_STRING_SYNC;
        if (nm4Var == null) {
            string = "";
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("guide_type", nm4Var.f405777d);
                JSONObject jSONObject2 = new JSONObject();
                om4 om4Var = nm4Var.f405778e;
                if (om4Var != null) {
                    jSONObject2.put("bind_serial", om4Var.f406677d);
                }
                jSONObject.put("guide_data", jSONObject2.toString());
                jSONObject.put("is_show_guide", nm4Var.f405779f);
                jSONObject.put("guide_content", nm4Var.f405780g);
                jSONObject.put("guide_content_color", nm4Var.f405781h);
                jSONObject.put("guide_btn_text", nm4Var.f405782i);
                jSONObject.put("guide_btn_text_color", nm4Var.f405783m);
                jSONObject.put("guide_btn_bg_color", nm4Var.f405784n);
                jSONObject.put("guide_logo", nm4Var.f405785o);
                jSONObject.put("background_color", nm4Var.f405786p);
                jSONObject.put("attach_info_left_wording", nm4Var.f405787q);
                jSONObject.put("attach_info_right_wording", nm4Var.f405788r);
                jSONObject.put("btn_jump_mode", nm4Var.f405789s);
                jSONObject.put("btn_jump_h5", nm4Var.f405790t);
                jSONObject.put("btn_jump_tinyapp_username", nm4Var.f405791u);
                jSONObject.put("btn_jump_tinyapp_path", nm4Var.f405792v);
                jSONObject.put("dark_guide_btn_text_color", nm4Var.f405793w);
                jSONObject.put("dark_guide_btn_bg_color", nm4Var.f405794x);
                jSONObject.put("dark_background_color", nm4Var.f405795y);
                string = jSONObject.toString();
            } catch (JSONException e16) {
                m2.e("MicroMsg.WalletQueryBankcardParser", "getOfflineGuideBarJSONStr() Exception: %s", e16.getMessage());
            }
        }
        r2VarD.x(y2Var, string);
    }

    public int G() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_soter_pay_open_type;
        }
        return 0;
    }

    public void H(v1 v1Var) {
        this.f345168f = v1Var;
        ((a3) bv4.n0.c(a3.class)).Ka().f372714d.i("WalletUserInfo", "delete from WalletUserInfo");
        ((a3) bv4.n0.c(a3.class)).Ka().insert(v1Var);
    }

    public ArrayList a(boolean z16) {
        ArrayList arrayList = new ArrayList();
        if (z16) {
            if (this.f345170h != null && !y()) {
                arrayList.add(this.f345170h);
            }
            if (this.f345175m != null && !y()) {
                arrayList.add(this.f345175m);
            }
        }
        ArrayList arrayList2 = this.f345166d;
        if (arrayList2 != null && arrayList2.size() > 0) {
            Iterator it = this.f345166d.iterator();
            while (it.hasNext()) {
                arrayList.add((Bankcard) it.next());
            }
        }
        return arrayList;
    }

    public ArrayList b(boolean z16) {
        if (this.f345163a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z16) {
            if (this.f345170h != null && !y()) {
                arrayList.add(this.f345170h);
            }
            if (this.f345175m != null && !y()) {
                arrayList.add(this.f345175m);
            }
        }
        if (this.f345163a.size() > 0) {
            Iterator it = this.f345163a.iterator();
            while (it.hasNext()) {
                arrayList.add((Bankcard) it.next());
            }
        }
        return arrayList;
    }

    public ArrayList c(boolean z16) {
        ArrayList arrayList = new ArrayList();
        if (z16) {
            if (this.f345170h != null && !y()) {
                arrayList.add(this.f345170h);
            }
            if (this.f345175m != null && !y()) {
                arrayList.add(this.f345175m);
            }
        }
        ArrayList arrayList2 = this.f345163a;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            ArrayList arrayList3 = this.f345166d;
            if (arrayList3 != null && arrayList3.size() > 0) {
                Iterator it = this.f345166d.iterator();
                while (it.hasNext()) {
                    arrayList.add((Bankcard) it.next());
                }
            }
        } else {
            Iterator it5 = this.f345163a.iterator();
            while (it5.hasNext()) {
                arrayList.add((Bankcard) it5.next());
            }
        }
        return arrayList;
    }

    public String d() {
        ArrayList arrayList = this.f345166d;
        if (arrayList == null || arrayList.size() <= 0) {
            m2.e("MicroMsg.WalletUserInfoManger", "not found bankcard!", null);
            return null;
        }
        Iterator it = this.f345166d.iterator();
        if (it.hasNext()) {
            return ((Bankcard) it.next()).field_bindSerial;
        }
        return null;
    }

    public Bankcard e(String str) {
        ArrayList arrayList = this.f345166d;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.f345166d.iterator();
            while (it.hasNext()) {
                Bankcard bankcard = (Bankcard) it.next();
                if (bankcard.field_bindSerial.equals(str)) {
                    return bankcard;
                }
            }
        }
        return null;
    }

    public Bankcard f(String str) {
        ArrayList arrayListB = b(true);
        if (x8.K0(str) || arrayListB == null || arrayListB.isEmpty()) {
            return null;
        }
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            Bankcard bankcard = (Bankcard) it.next();
            if (bankcard.field_bindSerial.equals(str)) {
                return bankcard;
            }
        }
        return null;
    }

    public Bankcard g(String str, boolean z16, boolean z17) {
        Bankcard bankcard;
        Bankcard bankcard2;
        if (z16 && (bankcard2 = this.f345170h) != null && bankcard2.field_bindSerial.equals(str)) {
            return this.f345170h;
        }
        if (z17 && (bankcard = this.f345175m) != null && bankcard.field_bindSerial.equals(str)) {
            return this.f345175m;
        }
        m2.j("MicroMsg.WalletUserInfoManger", "need get bankcard is \uff1a%s ", str);
        ArrayList arrayList = this.f345163a;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it = this.f345163a.iterator();
            while (it.hasNext()) {
                Bankcard bankcard3 = (Bankcard) it.next();
                m2.j("MicroMsg.WalletUserInfoManger", "compared offline offlinebankcards:%s", bankcard3.field_bindSerial);
                if (bankcard3.field_bindSerial.equals(str)) {
                    return bankcard3;
                }
            }
        }
        ArrayList arrayList2 = this.f345166d;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return null;
        }
        Iterator it5 = this.f345166d.iterator();
        while (it5.hasNext()) {
            Bankcard bankcard4 = (Bankcard) it5.next();
            m2.j("MicroMsg.WalletUserInfoManger", "compared bankcards:%s", bankcard4.field_bindSerial);
            if (bankcard4.field_bindSerial.equals(str)) {
                return bankcard4;
            }
        }
        return null;
    }

    public ArrayList h() {
        ArrayList arrayList = this.f345166d;
        if (arrayList == null || arrayList.size() <= 0) {
            this.f345166d = ((a3) bv4.n0.c(a3.class)).sa().x0();
        }
        ArrayList arrayList2 = this.f345166d;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = this.f345166d.iterator();
        while (it.hasNext()) {
            arrayList3.add((Bankcard) it.next());
        }
        return arrayList3;
    }

    public void i(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null || arrayList2 == null) {
            m2.e("MicroMsg.WalletUserInfoManger", "error list,bankcardsClone == null || virtualBankcardsClone == null", null);
            return;
        }
        if (this.f345165c == null && this.f345166d != null) {
            m2.e("MicroMsg.WalletUserInfoManger", "listManageUIbankcards == null && bankcards != null", null);
            this.f345165c = this.f345166d;
        }
        if (this.f345165c == null) {
            m2.e("MicroMsg.WalletUserInfoManger", "error list, listManageUIbankcards == null", null);
            return;
        }
        arrayList.clear();
        arrayList2.clear();
        ArrayList arrayList3 = this.f345165c;
        if (arrayList3 != null) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList.add((Bankcard) it.next());
            }
        }
        ArrayList arrayList4 = this.f345167e;
        if (arrayList4 != null) {
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                Bankcard bankcard = (Bankcard) it5.next();
                if (bankcard.field_wxcreditState == 0) {
                    arrayList2.add(bankcard);
                } else {
                    arrayList.add(bankcard);
                }
            }
        }
    }

    public ArrayList j() {
        ArrayList arrayList = this.f345166d;
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = this.f345166d.iterator();
        while (it.hasNext()) {
            Bankcard bankcard = (Bankcard) it.next();
            if (!bankcard.F0() && !bankcard.J0()) {
                arrayList2.add(bankcard);
            }
        }
        return arrayList2;
    }

    public Bankcard k(ArrayList arrayList, String str, boolean z16, boolean z17) {
        return l(arrayList, str, z16, z17, false);
    }

    public Bankcard l(ArrayList arrayList, String str, boolean z16, boolean z17, boolean z18) {
        v1 v1Var;
        if (arrayList == null) {
            arrayList = this.f345166d;
        }
        if (x8.K0(str)) {
            m2.j("MicroMsg.WalletUserInfoManger", "bindSerial is null ", null);
            rg0.j1.i();
            str = (String) rg0.j1.u().d().l(196612, null);
        }
        m2.j("MicroMsg.WalletUserInfoManger", "getDefaultRecommendBankcard bindSerial:%s", str);
        if (z16 && this.f345170h != null) {
            if (x()) {
                return this.f345170h;
            }
            if (str != null && str.equals(this.f345170h.field_bindSerial)) {
                return this.f345170h;
            }
            Bankcard bankcard = this.f345175m;
            if (bankcard != null && (v1Var = this.f345168f) != null && v1Var.field_lqt_state == 1 && str != null && str.equals(bankcard.field_bindSerial)) {
                return this.f345175m;
            }
            if (!y() && (arrayList == null || arrayList.size() == 0)) {
                return this.f345170h;
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            m2.e("MicroMsg.WalletUserInfoManger", "return not found bankcard!", null);
            return null;
        }
        if (arrayList.size() == 1 && z17) {
            m2.e("MicroMsg.WalletUserInfoManger", "return only one bankcard\uff1a%s", ((Bankcard) arrayList.get(0)).field_bindSerial);
            return (Bankcard) arrayList.get(0);
        }
        m2.j("MicroMsg.WalletUserInfoManger", "have multiple bankcards!", null);
        if (!x8.K0(str)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Bankcard bankcard2 = (Bankcard) it.next();
                m2.j("MicroMsg.WalletUserInfoManger", "bankcard serial \uff1a%s\uff0ctitle :%s", bankcard2.field_bindSerial, bankcard2.field_forbid_title);
                if (str.equals(bankcard2.field_bindSerial)) {
                    if (!z18 || !bankcard2.J0()) {
                        m2.j("MicroMsg.WalletUserInfoManger", "return bankcard:%s", bankcard2.field_bindSerial);
                        return bankcard2;
                    }
                    m2.j("MicroMsg.WalletUserInfoManger", "default card is honeypay", null);
                    if (z16 && this.f345170h != null) {
                        m2.j("MicroMsg.WalletUserInfoManger", "return balance", null);
                        return this.f345170h;
                    }
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        Bankcard bankcard3 = (Bankcard) it5.next();
                        if (!bankcard3.J0()) {
                            m2.j("MicroMsg.WalletUserInfoManger", "return bankcard1:%s", bankcard3.field_bindSerial);
                            return bankcard3;
                        }
                    }
                }
            }
        }
        if (!z17) {
            return null;
        }
        m2.j("MicroMsg.WalletUserInfoManger", "return bankcardList.get(0):%s", ((Bankcard) arrayList.get(0)).field_bindSerial);
        return (Bankcard) arrayList.get(0);
    }

    public String m() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_LQT_ENTRY_WORDING_STRING_SYNC, null);
        if (!x8.K0(str)) {
            return str;
        }
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_lct_wording;
        }
        return null;
    }

    public ArrayList n(boolean z16) {
        ArrayList arrayList = new ArrayList();
        if (z16 && this.f345170h != null && !y()) {
            arrayList.add(this.f345170h);
        }
        ArrayList arrayList2 = this.f345164b;
        if (arrayList2 != null && this.f345166d != null && arrayList2.size() > 0) {
            Iterator it = this.f345164b.iterator();
            while (it.hasNext()) {
                Bankcard bankcard = (Bankcard) it.next();
                if (!bankcard.J0()) {
                    arrayList.add(bankcard);
                }
            }
        }
        return arrayList;
    }

    public int o() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_cre_type;
        }
        return 1;
    }

    public u1 p() {
        u1 u1Var = this.f345171i;
        return u1Var == null ? new u1() : u1Var;
    }

    public String q() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_true_name;
        }
        return null;
    }

    public v1 r() {
        if (this.f345168f == null) {
            this.f345168f = ((a3) bv4.n0.c(a3.class)).Ka().x0();
        }
        return this.f345168f;
    }

    public boolean s() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_is_reg == -1;
        }
        return true;
    }

    public boolean t() {
        v1 v1Var = this.f345168f;
        return v1Var != null && v1Var.field_isDomesticUser;
    }

    public boolean u() {
        boolean z16 = yy0.o1.f440449a;
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(y2.USERINFO_WALLET_LQT_OPEN_FLAG_INT_SYNC, -1)).intValue();
        if (iIntValue != -1) {
            return iIntValue == 1;
        }
        v1 v1Var = this.f345168f;
        return v1Var != null && v1Var.field_lqt_state == 1;
    }

    public boolean v() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_is_open_touch == 1;
        }
        return false;
    }

    public boolean w() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_is_reg == 1;
        }
        return false;
    }

    public boolean x() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_is_reg == 2;
        }
        return false;
    }

    public boolean y() {
        v1 v1Var = this.f345168f;
        if (v1Var != null) {
            return v1Var.field_is_reg == 0;
        }
        return false;
    }

    public void z() {
        Bankcard bankcard;
        Bankcard bankcard2;
        ArrayList arrayList;
        Bankcard bankcard3;
        k0 k0Var;
        nm4 nm4Var = null;
        if (!rg0.j1.b().m()) {
            m2.s("MicroMsg.WalletUserInfoManger", "Account Not Ready!", null);
            return;
        }
        v1 v1VarX0 = ((a3) bv4.n0.c(a3.class)).Ka().x0();
        this.f345168f = v1VarX0;
        this.f345171i = new u1(v1VarX0.field_switchConfig, v1VarX0.field_wallet_entrance_balance_switch_state);
        if (!x8.K0(this.f345168f.field_bank_priority)) {
            try {
                this.f345174l = r1.i(new JSONObject(this.f345168f.field_bank_priority));
            } catch (JSONException e16) {
                m2.n("MicroMsg.WalletUserInfoManger", e16, "", new Object[0]);
            }
        }
        uf4.d dVarSa = ((a3) bv4.n0.c(a3.class)).sa();
        dVarSa.getClass();
        ht4.e0 e0Var = Bankcard.f169543t3;
        Cursor cursorA = dVarSa.f372640d.a("select * from WalletBankcard where cardType & 8 != 0 ", null, 2);
        if (cursorA == null) {
            bankcard = null;
        } else {
            if (cursorA.moveToFirst()) {
                bankcard = new Bankcard();
                bankcard.convertFrom(cursorA);
            } else {
                bankcard = null;
            }
            cursorA.close();
        }
        this.f345170h = bankcard;
        uf4.d dVarSa2 = ((a3) bv4.n0.c(a3.class)).sa();
        dVarSa2.getClass();
        Cursor cursorA2 = dVarSa2.f372640d.a("select * from WalletBankcard where cardType & 64 != 0 ", null, 2);
        if (cursorA2 == null) {
            bankcard2 = null;
        } else {
            if (cursorA2.moveToFirst()) {
                bankcard2 = new Bankcard();
                bankcard2.convertFrom(cursorA2);
            } else {
                bankcard2 = null;
            }
            cursorA2.close();
        }
        this.f345175m = bankcard2;
        w1 w1Var = new w1(this);
        Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
        rg0.j1.i();
        rg0.j1.n().f345592b.g(new z9(new com.tencent.mm.wallet_core.ui.g1("wallet_balance", w1Var), null));
        this.f345166d = ((a3) bv4.n0.c(a3.class)).sa().x0();
        this.f345163a = com.tencent.mm.plugin.wallet_core.utils.v0.c(8);
        this.f345165c = com.tencent.mm.plugin.wallet_core.utils.v0.c(12);
        uf4.d dVarSa3 = ((a3) bv4.n0.c(a3.class)).sa();
        dVarSa3.getClass();
        Cursor cursorA3 = dVarSa3.f372640d.a("select * from WalletBankcard where cardType & 4 != 0 ", null, 2);
        if (cursorA3 == null) {
            arrayList = null;
        } else {
            if (cursorA3.moveToFirst()) {
                arrayList = new ArrayList();
                do {
                    Bankcard bankcard4 = new Bankcard();
                    bankcard4.convertFrom(cursorA3);
                    arrayList.add(bankcard4);
                } while (cursorA3.moveToNext());
            } else {
                arrayList = null;
            }
            cursorA3.close();
        }
        this.f345167e = arrayList;
        uf4.d dVarSa4 = ((a3) bv4.n0.c(a3.class)).sa();
        dVarSa4.getClass();
        Cursor cursorA4 = dVarSa4.f372640d.a("select * from WalletBankcard where cardType & 16 != 0 ", null, 2);
        if (cursorA4 == null) {
            bankcard3 = null;
        } else {
            if (cursorA4.moveToNext()) {
                bankcard3 = new Bankcard();
                bankcard3.convertFrom(cursorA4);
            } else {
                bankcard3 = null;
            }
            cursorA4.close();
        }
        this.f345169g = bankcard3;
        Cursor cursorA5 = ((a3) bv4.n0.c(a3.class)).ya().f372633d.a("select * from LoanEntryInfo", null, 2);
        if (cursorA5 == null) {
            k0Var = null;
        } else {
            if (cursorA5.moveToFirst()) {
                k0Var = new k0();
                k0Var.convertFrom(cursorA5);
            } else {
                k0Var = null;
            }
            cursorA5.close();
        }
        this.f345172j = k0Var;
        m2.j("MicroMsg.WalletUserInfoManger", "loadDbData!", null);
        A();
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_OFFLINE_GUIDE_BAR_CONFIG_STRING_SYNC, "");
        if (!x8.K0(str)) {
            nm4 nm4Var2 = new nm4();
            try {
                JSONObject jSONObject = new JSONObject(str);
                nm4Var2.f405777d = jSONObject.optInt("guide_type");
                String strOptString = jSONObject.optString("guide_type");
                nm4Var2.f405778e = new om4();
                if (x8.K0(strOptString)) {
                    nm4Var2.f405778e.f406677d = new JSONObject(strOptString).optString("bind_serial");
                }
                nm4Var2.f405779f = jSONObject.optInt("is_show_guide");
                nm4Var2.f405780g = jSONObject.optString("guide_content");
                nm4Var2.f405781h = jSONObject.optString("guide_content_color");
                nm4Var2.f405782i = jSONObject.optString("guide_btn_text");
                nm4Var2.f405783m = jSONObject.optString("guide_btn_text_color");
                nm4Var2.f405784n = jSONObject.optString("guide_btn_bg_color");
                nm4Var2.f405785o = jSONObject.optString("guide_logo");
                nm4Var2.f405786p = jSONObject.optString("background_color");
                nm4Var2.f405787q = jSONObject.optString("attach_info_left_wording");
                nm4Var2.f405788r = jSONObject.optString("attach_info_right_wording");
                nm4Var2.f405789s = jSONObject.optInt("btn_jump_mode");
                nm4Var2.f405790t = jSONObject.optString("btn_jump_h5");
                nm4Var2.f405791u = jSONObject.optString("btn_jump_tinyapp_username");
                nm4Var2.f405792v = jSONObject.optString("btn_jump_tinyapp_path");
                nm4Var2.f405793w = jSONObject.optString("dark_guide_btn_text_color");
                nm4Var2.f405794x = jSONObject.optString("dark_guide_btn_bg_color");
                nm4Var2.f405795y = jSONObject.optString("dark_background_color");
                nm4Var = nm4Var2;
            } catch (JSONException e17) {
                m2.e("MicroMsg.WalletQueryBankcardParser", "getOfflineGuideBarFromJSONStr() Exception:%s", e17.getMessage());
            }
        }
        this.f345176n = nm4Var;
    }
}
