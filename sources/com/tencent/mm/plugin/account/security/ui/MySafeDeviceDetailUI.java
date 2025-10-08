package com.tencent.mm.plugin.account.security.ui;

import android.app.ProgressDialog;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.ui.base.preference.ButtonPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.ic;
import d01.k;
import g01.c;
import g01.d;
import g01.e;
import g01.f;
import g01.i;
import g01.j;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kq1.a;
import lq1.v;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import ph5.c1;
import qo4.q1;
import qp4.m1;
import rg0.j1;
import tw4.e1;
import vn.w0;
import vr.v1;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/account/security/ui/MySafeDeviceDetailUI;", "Lcom/tencent/mm/ui/base/preference/MMPreference;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "account-security_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class MySafeDeviceDetailUI extends MMPreference implements u0 {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f68958n = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f68959e = "";

    /* renamed from: f, reason: collision with root package name */
    public final g f68960f = h.a(new d(this));

    /* renamed from: g, reason: collision with root package name */
    public final g f68961g = h.a(new c(this));

    /* renamed from: h, reason: collision with root package name */
    public final g f68962h = h.a(new f(this));

    /* renamed from: i, reason: collision with root package name */
    public final g f68963i = h.a(new e(this));

    /* renamed from: m, reason: collision with root package name */
    public ProgressDialog f68964m;

    public final boolean M6() {
        return vc5.h.f380943a.a((String) ((n) this.f68960f).getValue(), w0.k(), "MySafeDeviceListUI", false);
    }

    public final boolean N6() {
        return ((Boolean) ((n) this.f68963i).getValue()).booleanValue();
    }

    public final void O6() {
        ((h0) getPreferenceScreen()).h("detail_device_name").P(this.f68959e);
        Preference preferenceH = ((h0) getPreferenceScreen()).h("detail_device_type");
        preferenceH.P((String) ((n) this.f68961g).getValue());
        preferenceH.M(8);
        Preference preferenceH2 = ((h0) getPreferenceScreen()).h("detail_device_last_active_time");
        preferenceH2.P(m1.f(getContext(), ((Number) ((n) this.f68962h).getValue()).longValue() * 1000, false).toString());
        preferenceH2.M(8);
        Preference preferenceH3 = ((h0) getPreferenceScreen()).h("my_safe_device_detail_delete");
        o.e(preferenceH3, "null cannot be cast to non-null type com.tencent.mm.ui.base.preference.ButtonPreference");
        ButtonPreference buttonPreference = (ButtonPreference) preferenceH3;
        buttonPreference.W(getString(R.string.i7k), buttonPreference.f186180d.getResources().getColor(R.color.f35373ac));
        if (N6()) {
            ((h0) getPreferenceScreen()).m("detail_device_last_active_time", true);
            ((h0) getPreferenceScreen()).m("my_safe_device_detail_tip", true);
            ((h0) getPreferenceScreen()).m("small_divider2", true);
        }
        if (M6()) {
            ((h0) getPreferenceScreen()).m("detail_device_last_active_time", true);
            ((h0) getPreferenceScreen()).m("my_safe_device_detail_delete", true);
        }
        ((h0) getPreferenceScreen()).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50439bm;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.i7p);
        String stringExtra = getIntent().getStringExtra("INTENT_Device_Name");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f68959e = stringExtra;
        setBackBtn(new g01.g(this));
        O6();
        a aVar = (a) ((v) n0.c(v.class));
        aVar.Ld(this, qq1.c.MySafeDeviceDetailUI);
        aVar.Rd(this, "MySafeDeviceDetailUI");
        aVar.ae(this, 4, 28198);
        j1.d().a(361, this);
        j1.d().a(362, this);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        j1.d().s(361, this);
        j1.d().s(362, this);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) {
        String string;
        if (rVar == null || preference == null) {
            return true;
        }
        String str = preference.f186190q;
        if (o.b(str, "detail_device_name")) {
            ((a) ((v) n0.c(v.class))).hc("view_clk", preference, c1.j(new l("view_id", "change_device_name_enter"), new l("is_login", Integer.valueOf(N6() ? 1 : 0)), new l("is_main_device", Integer.valueOf(M6() ? 1 : 0))), 28198);
            e1.M(getContext(), getString(R.string.i7s), this.f68959e, getString(R.string.i7v), -1, new g01.l(this));
            return true;
        }
        if (!o.b(str, "my_safe_device_detail_delete")) {
            return false;
        }
        ((a) ((v) n0.c(v.class))).hc("view_clk", preference, c1.j(new l("view_id", "delete_device_btn"), new l("is_login", Integer.valueOf(N6() ? 1 : 0)), new l("is_main_device", Integer.valueOf(M6() ? 1 : 0))), 28198);
        AppCompatActivity context = getContext();
        if (N6()) {
            string = getContext().getString(R.string.i7h);
            o.d(string);
        } else {
            string = getContext().getString(R.string.i7g);
            o.d(string);
        }
        e1.z(context, string, "", is4.a.r(getContext(), R.string.i7i), is4.a.r(getContext(), R.string.f46319sg), new i(this), new j(this)).g(-1).setTextColor(getContext().getResources().getColor(R.color.f35373ac));
        return true;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if ((n1Var != null && n1Var.getType() == 361) && (n1Var instanceof d01.g)) {
            String str2 = str == null ? "" : str;
            d01.g gVar = (d01.g) n1Var;
            ProgressDialog progressDialog = this.f68964m;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            this.f68964m = null;
            if (i16 == 0 && i17 == 0) {
                k.aa().update(gVar.f207326f, new String[0]);
                d01.h hVar = gVar.f207326f;
                o.f(hVar, "getDeviceInfo(...)");
                String field_name = hVar.field_name;
                o.f(field_name, "field_name");
                this.f68959e = field_name;
                O6();
                e1.S(this, is4.a.r(this, R.string.i7w));
                ((a) ((v) n0.c(v.class))).hc("view_clk", gVar, c1.j(new l("view_id", "change_device_name_succ"), new l("is_login", Integer.valueOf(N6() ? 1 : 0)), new l("is_main_device", Integer.valueOf(M6() ? 1 : 0))), 28198);
            } else {
                ((f7) ((ur.d) ((v1) n0.c(v1.class))).aa()).getClass();
                ic.a(this, i16, i17, str2, 4);
            }
            O6();
        }
        if ((n1Var != null && n1Var.getType() == 362) && (n1Var instanceof d01.e)) {
            String str3 = str != null ? str : "";
            ProgressDialog progressDialog2 = this.f68964m;
            if (progressDialog2 != null) {
                progressDialog2.dismiss();
            }
            this.f68964m = null;
            if (i17 == 0 && i17 == 0) {
                k.aa().delete(new d01.h((String) ((n) this.f68960f).getValue(), this.f68959e, (String) ((n) this.f68961g).getValue(), ((Number) ((n) this.f68962h).getValue()).longValue(), N6()), new String[0]);
                finish();
                return;
            }
            q1 q1VarAa = ((ur.d) ((v1) n0.c(v1.class))).aa();
            AppCompatActivity context = getContext();
            ((f7) q1VarAa).getClass();
            if (ic.a(context, i16, i17, str3, 4)) {
                return;
            }
            co.a.makeText(getContext(), getContext().getString(R.string.i7j, Integer.valueOf(i16), Integer.valueOf(i17)), 0).show();
        }
    }
}
