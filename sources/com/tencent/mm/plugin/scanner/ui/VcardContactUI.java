package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.URLUtil;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.KeyValuePreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tq4.rf;

/* loaded from: classes9.dex */
public class VcardContactUI extends MMPreference {

    /* renamed from: h, reason: collision with root package name */
    public static final ArrayList f150157h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public static int f150158i = 1;

    /* renamed from: m, reason: collision with root package name */
    public static int f150159m = 1;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.scanner.model.y2 f150160e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150161f;

    /* renamed from: g, reason: collision with root package name */
    public m4 f150162g;

    public static void M6(VcardContactUI vcardContactUI, Intent intent) {
        int i16;
        vcardContactUI.getClass();
        intent.setFlags(268435456);
        String strA = vcardContactUI.f150160e.f149765a.a();
        com.tencent.mm.plugin.scanner.model.v2 v2Var = null;
        if (x8.K0(strA)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.VardContactUI", "no contact user name", null);
        } else {
            intent.putExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, strA);
        }
        List list = vcardContactUI.f150160e.f149774j;
        if (list == null || ((ArrayList) list).size() <= 0) {
            i16 = 1;
        } else {
            i16 = 2;
            vcardContactUI.O6(list, intent, 2, 1);
        }
        List list2 = vcardContactUI.f150160e.f149775k;
        if (list2 != null && ((ArrayList) list2).size() > 0) {
            vcardContactUI.O6(list2, intent, 1, i16);
            i16++;
        }
        List list3 = vcardContactUI.f150160e.f149776l;
        if (list3 != null && ((ArrayList) list3).size() > 0) {
            vcardContactUI.O6(list3, intent, 3, i16);
            i16++;
        }
        List list4 = vcardContactUI.f150160e.f149778n;
        if (list4 != null && ((ArrayList) list4).size() > 0) {
            vcardContactUI.O6(list4, intent, 7, i16);
            i16++;
        }
        List list5 = vcardContactUI.f150160e.f149777m;
        if (list5 != null && ((ArrayList) list5).size() > 0) {
            vcardContactUI.O6(list5, intent, 0, i16);
        }
        if (!x8.K0(vcardContactUI.f150160e.f149785u)) {
            intent.putExtra("company", vcardContactUI.f150160e.f149785u);
        }
        if (!x8.K0(vcardContactUI.f150160e.f149783s)) {
            intent.putExtra("notes", vcardContactUI.f150160e.f149783s);
        }
        if (!x8.K0(vcardContactUI.f150160e.f149779o)) {
            intent.putExtra(Scopes.EMAIL, vcardContactUI.f150160e.f149779o);
        }
        if (!x8.K0(vcardContactUI.f150160e.f149780p)) {
            intent.putExtra("job_title", vcardContactUI.f150160e.f149780p);
        }
        com.tencent.mm.plugin.scanner.model.y2 y2Var = vcardContactUI.f150160e;
        com.tencent.mm.plugin.scanner.model.v2 v2Var2 = y2Var.f149771g;
        if (v2Var2 == null || v2Var2.a().length() <= 0) {
            com.tencent.mm.plugin.scanner.model.v2 v2Var3 = y2Var.f149772h;
            if (v2Var3 == null || v2Var3.a().length() <= 0) {
                com.tencent.mm.plugin.scanner.model.v2 v2Var4 = y2Var.f149773i;
                if (v2Var4 == null || v2Var4.a().length() <= 0) {
                    com.tencent.mm.plugin.scanner.model.v2 v2Var5 = y2Var.f149770f;
                    if (v2Var5 != null && v2Var5.a().length() > 0) {
                        v2Var = y2Var.f149770f;
                    }
                } else {
                    v2Var = y2Var.f149773i;
                }
            } else {
                v2Var = y2Var.f149772h;
            }
        } else {
            v2Var = y2Var.f149771g;
        }
        if (v2Var == null || v2Var.a().length() <= 0) {
            return;
        }
        intent.putExtra("postal", v2Var.a());
    }

    public final void N6(String str, String str2) {
        KeyValuePreference keyValuePreference = new KeyValuePreference(this);
        keyValuePreference.S(str2);
        keyValuePreference.G = R.layout.byv;
        keyValuePreference.W(false);
        keyValuePreference.P(str);
        keyValuePreference.N = false;
        keyValuePreference.S = true;
        keyValuePreference.U = 49;
        ((com.tencent.mm.ui.base.preference.h0) this.f150161f).d(keyValuePreference, f150159m);
    }

    public final void O6(List list, Intent intent, int i16, int i17) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (i17 == 1) {
                intent.putExtra("phone", str);
                intent.putExtra("phone_type", i16);
            } else if (i17 == 2) {
                intent.putExtra("secondary_phone", str);
                intent.putExtra("phone_type", i16);
            } else if (i17 == 3) {
                intent.putExtra("tertiary_phone", str);
                intent.putExtra("phone_type", i16);
            }
        }
    }

    public final void P6(List list, String str, String str2) {
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            VcardContactLinkPreference vcardContactLinkPreference = new VcardContactLinkPreference(this);
            vcardContactLinkPreference.J(str + String.valueOf(str3));
            ArrayList arrayList = f150157h;
            if (!arrayList.contains(str + String.valueOf(str3))) {
                arrayList.add(str + String.valueOf(str3));
            }
            vcardContactLinkPreference.S(str2);
            vcardContactLinkPreference.G = R.layout.byv;
            vcardContactLinkPreference.P(str3);
            vcardContactLinkPreference.W(false);
            vcardContactLinkPreference.N = true;
            vcardContactLinkPreference.S = true;
            vcardContactLinkPreference.U = 49;
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).d(vcardContactLinkPreference, f150158i);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.plugin.scanner.model.y2 y2Var;
        this.f150162g = new m4(this);
        this.f150161f = getPreferenceScreen();
        this.f150160e = com.tencent.mm.plugin.scanner.model.y2.f149764v;
        setBackBtn(new i4(this));
        setMMTitle("");
        ((com.tencent.mm.ui.base.preference.h0) this.f150161f).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f150161f).g(R.xml.f50486cw);
        VcardContactUserHeaderPreference vcardContactUserHeaderPreference = (VcardContactUserHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_header");
        if (vcardContactUserHeaderPreference != null && (y2Var = this.f150160e) != null) {
            if (!x8.K0(y2Var.f149765a.a())) {
                vcardContactUserHeaderPreference.N = y2Var.f149765a.a();
            }
            if (!x8.K0(y2Var.f149766b)) {
                vcardContactUserHeaderPreference.P = y2Var.f149766b;
            }
            if (!x8.K0(y2Var.f149781q)) {
                vcardContactUserHeaderPreference.Q = y2Var.f149781q;
            }
            if (!x8.K0(y2Var.f149780p)) {
                vcardContactUserHeaderPreference.R = y2Var.f149780p;
            }
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("c_contact_info_wx_id");
        if (x8.K0(this.f150160e.f149767c)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_photo_uri");
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_category_photo_uri");
        } else {
            VcardContactLinkPreference vcardContactLinkPreference = (VcardContactLinkPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_photo_uri");
            if (vcardContactLinkPreference != null) {
                vcardContactLinkPreference.P(this.f150160e.f149767c);
                vcardContactLinkPreference.W(false);
                vcardContactLinkPreference.N = false;
                f150158i += 2;
                f150159m += 2;
            }
        }
        com.tencent.mm.plugin.scanner.model.v2 v2Var = this.f150160e.f149772h;
        if (v2Var != null && v2Var.a().length() > 0) {
            N6(v2Var.a(), getContext().getString(R.string.k5h));
        }
        com.tencent.mm.plugin.scanner.model.v2 v2Var2 = this.f150160e.f149773i;
        if (v2Var2 != null && v2Var2.a().length() > 0) {
            N6(v2Var2.a(), getContext().getString(R.string.k5u));
        }
        com.tencent.mm.plugin.scanner.model.v2 v2Var3 = this.f150160e.f149770f;
        if (v2Var3 != null && v2Var3.a().length() > 0) {
            N6(v2Var3.a(), getContext().getString(R.string.k5c));
        }
        com.tencent.mm.plugin.scanner.model.v2 v2Var4 = this.f150160e.f149771g;
        if (v2Var4 != null && v2Var4.a().length() > 0) {
            N6(v2Var4.a(), getContext().getString(R.string.k5c));
        }
        List list = this.f150160e.f149776l;
        if (list != null && ((ArrayList) list).size() > 0) {
            P6(list, "WorkTel", getContext().getString(R.string.k5v));
        }
        List list2 = this.f150160e.f149775k;
        if (list2 != null && ((ArrayList) list2).size() > 0) {
            P6(list2, "HomeTel", getContext().getString(R.string.k5j));
        }
        List list3 = this.f150160e.f149777m;
        if (list3 != null && ((ArrayList) list3).size() > 0) {
            P6(list3, "VideoTEL", getContext().getString(R.string.k5s));
        }
        List list4 = this.f150160e.f149778n;
        if (list4 != null && ((ArrayList) list4).size() > 0) {
            P6(list4, "NormalTel", getContext().getString(R.string.k5m));
        }
        List list5 = this.f150160e.f149774j;
        if (list5 != null && ((ArrayList) list5).size() > 0) {
            P6(list5, "CellTel", getContext().getString(R.string.k5f));
        }
        if (x8.K0(this.f150160e.f149785u)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_org");
        } else {
            KeyValuePreference keyValuePreference = (KeyValuePreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_org");
            if (keyValuePreference != null) {
                keyValuePreference.P(this.f150160e.f149785u);
                keyValuePreference.W(false);
                keyValuePreference.N = true;
            }
        }
        if (x8.K0(this.f150160e.f149782r)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_agent");
        } else {
            KeyValuePreference keyValuePreference2 = (KeyValuePreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_agent");
            if (keyValuePreference2 != null) {
                keyValuePreference2.P(this.f150160e.f149782r);
                keyValuePreference2.W(false);
                keyValuePreference2.N = true;
            }
        }
        if (x8.K0(this.f150160e.f149784t)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_home_page");
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_category_home_page");
        } else {
            VcardContactLinkPreference vcardContactLinkPreference2 = (VcardContactLinkPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_home_page");
            if (vcardContactLinkPreference2 != null) {
                vcardContactLinkPreference2.P(this.f150160e.f149784t);
                vcardContactLinkPreference2.W(false);
                vcardContactLinkPreference2.N = true;
            }
        }
        if (x8.K0(this.f150160e.f149779o)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_email");
        } else {
            VcardContactLinkPreference vcardContactLinkPreference3 = (VcardContactLinkPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_email");
            if (vcardContactLinkPreference3 != null) {
                vcardContactLinkPreference3.P(this.f150160e.f149779o);
                vcardContactLinkPreference3.W(false);
                vcardContactLinkPreference3.N = true;
            }
        }
        if (x8.K0(this.f150160e.f149769e)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_birthday");
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_category_birthday");
        } else {
            KeyValuePreference keyValuePreference3 = (KeyValuePreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_birthday");
            if (keyValuePreference3 != null) {
                keyValuePreference3.P(this.f150160e.f149769e);
                keyValuePreference3.W(false);
                keyValuePreference3.N = true;
            }
        }
        if (x8.K0(this.f150160e.f149783s)) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_remark");
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_category_remark");
        } else {
            KeyValuePreference keyValuePreference4 = (KeyValuePreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_remark");
            if (keyValuePreference4 != null) {
                keyValuePreference4.P(this.f150160e.f149783s);
                keyValuePreference4.W(false);
                keyValuePreference4.N = true;
            }
        }
        com.tencent.mm.plugin.scanner.model.x2 x2Var = this.f150160e.f149768d;
        if (x2Var == null || !x2Var.f149761a.contains("uri")) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_contact_info_logo");
            ((com.tencent.mm.ui.base.preference.h0) this.f150161f).w("v_category_logo");
        } else {
            VcardContactLinkPreference vcardContactLinkPreference4 = (VcardContactLinkPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150161f).h("v_contact_info_logo");
            vcardContactLinkPreference4.P(this.f150160e.f149768d.f149762b);
            vcardContactLinkPreference4.N = false;
            vcardContactLinkPreference4.W(false);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (preference.f186190q.equals("add_vcard_contact")) {
            tw4.e1.g(this, "", new String[]{getString(R.string.k5b), getString(R.string.k5a)}, "", new j4(this));
            return true;
        }
        if (preference.f186190q.equals("v_contact_info_photo_uri") || preference.f186190q.equals("v_contact_info_home_page") || preference.f186190q.equals("v_contact_info_logo")) {
            String string = preference.y().toString();
            if (string != null && string.length() > 0 && URLUtil.isNetworkUrl(string)) {
                m4 m4Var = this.f150162g;
                com.tencent.mm.sdk.platformtools.e4 e4Var = m4Var.f150259h;
                if (!e4Var.e()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ViewMMURL", "already running, skipped", null);
                } else if (string.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.scanner.ViewMMURL", "go fail, qqNum is null", null);
                } else {
                    m4Var.f150256e = string;
                    String str = (String) rg0.j1.u().d().l(46, null);
                    if (str == null || str.length() == 0) {
                        m4Var.a(string, rf.a(), new byte[0]);
                    } else {
                        rg0.j1.d().a(233, m4Var);
                        m4Var.f150257f = ((p20.u) ((q20.j) bv4.n0.c(q20.j.class))).da(string, null, 4, 0, rf.a(), new byte[0]);
                        rg0.j1.d().g((com.tencent.mm.modelbase.n1) m4Var.f150257f);
                        e4Var.c(3000L, 3000L);
                    }
                }
                return true;
            }
        } else if (f150157h.contains(preference.f186190q) && !preference.f186190q.toLowerCase().contains("fax")) {
            String strTrim = preference.y().toString().trim();
            if (strTrim != null && strTrim.length() > 0) {
                tw4.e1.g(this, "", new String[]{getString(R.string.bd7)}, "", new g4(this, strTrim));
                return true;
            }
        } else if (preference.f186190q.equals("v_contact_info_email")) {
            tw4.e1.g(this, "", new String[]{getContext().getString(R.string.ihw), getContext().getString(R.string.ihv)}, "", new h4(this, preference.y().toString()));
        }
        return false;
    }
}
