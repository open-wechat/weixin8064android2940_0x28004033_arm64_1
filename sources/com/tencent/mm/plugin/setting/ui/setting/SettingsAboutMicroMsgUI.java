package com.tencent.mm.plugin.setting.ui.setting;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.text.InputFilter;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.newtips.NormalIconNewTipPreference;
import com.tencent.mm.plugin.setting.ui.widget.PrivacyUpdatePreference;
import com.tencent.mm.ui.base.preference.IconPreference;
import com.tencent.mm.ui.base.preference.IconSummaryPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.tav.coremedia.TimeUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.mr4;

@rg0.a2
/* loaded from: classes9.dex */
public class SettingsAboutMicroMsgUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f150870x = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f150871e;

    /* renamed from: f, reason: collision with root package name */
    public String f150872f;

    /* renamed from: m, reason: collision with root package name */
    public hj1.n f150876m;

    /* renamed from: q, reason: collision with root package name */
    public ProgressDialog f150880q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f150881r;

    /* renamed from: g, reason: collision with root package name */
    public boolean f150873g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f150874h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f150875i = false;

    /* renamed from: n, reason: collision with root package name */
    public long f150877n = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f150878o = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f150879p = false;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f150882s = null;

    /* renamed from: t, reason: collision with root package name */
    public final ma4.f f150883t = new x5(this);

    /* renamed from: u, reason: collision with root package name */
    public boolean f150884u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f150885v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f150886w = false;

    public static void M6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        settingsAboutMicroMsgUI.getClass();
        com.tencent.mm.modelbase.s1 s1VarD = rg0.j1.d();
        l6 l6Var = new l6(settingsAboutMicroMsgUI);
        settingsAboutMicroMsgUI.f150882s = l6Var;
        s1VarD.a(255, l6Var);
        com.tencent.mm.modelsimple.w0 w0Var = new com.tencent.mm.modelsimple.w0(2);
        w0Var.f67298f = 1;
        rg0.j1.d().g(w0Var);
        com.tencent.mm.sdk.platformtools.e4 e4Var = new com.tencent.mm.sdk.platformtools.e4(Looper.getMainLooper(), (com.tencent.mm.sdk.platformtools.d4) new m6(settingsAboutMicroMsgUI, w0Var), false);
        settingsAboutMicroMsgUI.f150881r = e4Var;
        e4Var.c(3000L, 3000L);
        settingsAboutMicroMsgUI.f150880q = tw4.e1.P(settingsAboutMicroMsgUI.getContext(), settingsAboutMicroMsgUI.getString(R.string.f46545yv), settingsAboutMicroMsgUI.getString(R.string.lbd), true, false, new n6(settingsAboutMicroMsgUI, w0Var));
    }

    public static void N6(SettingsAboutMicroMsgUI settingsAboutMicroMsgUI) {
        settingsAboutMicroMsgUI.getClass();
        com.tencent.mm.sdk.platformtools.f3.b("welcome_page_show");
        rg0.k2.a(settingsAboutMicroMsgUI, true);
        ((com.tencent.mm.app.f7) hp3.g.a()).getClass();
        com.tencent.mm.ui.nb.e();
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).h();
        qp4.o oVar = qp4.p.f338844a;
        AppCompatActivity context = settingsAboutMicroMsgUI.getContext();
        ((ur.b1) oVar).getClass();
        com.tencent.mm.ui.nb.c(context);
        settingsAboutMicroMsgUI.finish();
    }

    public final void O6(boolean z16) {
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f150871e = preferenceScreen;
        ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).t();
        ((com.tencent.mm.ui.base.preference.h0) this.f150871e).g(R.xml.f50452c1);
        SettingsAboutMMHeaderPreference settingsAboutMMHeaderPreference = (SettingsAboutMMHeaderPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150871e).h("settings_about_mm_header");
        int i16 = tq4.lf.f366626g;
        String strA = (i16 < 671088896 || i16 > 671089151) ? com.tencent.mm.sdk.platformtools.a0.a(getContext(), tq4.lf.f366626g) : "8.0.1";
        if (tq4.lf.f366630k) {
            strA = strA + " " + js4.r.b(this);
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        settingsAboutMMHeaderPreference.K = strA;
        if (com.tencent.mm.sdk.platformtools.k2.l()) {
            NormalIconNewTipPreference normalIconNewTipPreference = (NormalIconNewTipPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150871e).h("settings_update");
            jc3.i.ga().k(normalIconNewTipPreference);
            normalIconNewTipPreference.r0(this.f150871e);
            normalIconNewTipPreference.m0();
            if (!normalIconNewTipPreference.j(false)) {
                normalIconNewTipPreference.g0(8);
                normalIconNewTipPreference.U = "";
                normalIconNewTipPreference.V = -1;
            }
        }
        jc3.i.ga().k((PrivacyUpdatePreference) ((com.tencent.mm.ui.base.preference.h0) this.f150871e).h("privacy_update"));
        if (z16) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150871e).w("funtion_update");
        } else if (((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Pa()) {
            IconPreference iconPreference = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150871e).h("funtion_check_update");
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
            String strA2 = com.tencent.mm.sdk.platformtools.a0.a(null, sharedPreferences.getInt("KeyTinkerPatchVersion", 0));
            SharedPreferences sharedPreferences2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            kotlin.jvm.internal.o.f(sharedPreferences2, "getSharedPreferences(...)");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "updateUpdate\uff0cversionTmp = %s, version = %s\uff0c UpdaterConfig.INSTANCE.getUpdaterSharePreference().getInt(ConstantsUpdater.KeyTinkerPatchVersion, 0) = %s, ConstantsProtocal.CLIENT_VERSION = %s", strA2, strA, Integer.valueOf(sharedPreferences2.getInt("KeyTinkerPatchVersion", 0)), Integer.valueOf(tq4.lf.f366626g));
            if (com.tencent.mm.sdk.platformtools.x8.K0(strA2) || com.tencent.mm.sdk.platformtools.x8.K0(strA) || strA2.equals(strA) || strA2.equals("0.0")) {
                iconPreference.P("");
            } else {
                hj1.n nVar = this.f150876m;
                if (nVar == null || ((TinkerSyncResponse) nVar).e() != 2) {
                    iconPreference.P(strA2);
                } else {
                    iconPreference.P("");
                }
            }
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_update_patch_force_noshow_new_flag, 0) == 1) {
                iconPreference.g0(8);
                iconPreference.P("");
            } else {
                hj1.n nVar2 = this.f150876m;
                if (nVar2 == null || ((TinkerSyncResponse) nVar2).e() != 2) {
                    iconPreference.g0(0);
                    iconPreference.U = getString(R.string.f46472wv);
                    iconPreference.V = R.drawable.asx;
                } else {
                    iconPreference.g0(8);
                }
            }
            hj1.n nVar3 = this.f150876m;
            if (nVar3 != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "updateUpdate response= %s", nVar3);
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f150871e).w("funtion_update");
        } else if (((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ra()) {
            IconSummaryPreference iconSummaryPreference = (IconSummaryPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150871e).h("funtion_update");
            ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
            SharedPreferences sharedPreferences3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            kotlin.jvm.internal.o.f(sharedPreferences3, "getSharedPreferences(...)");
            if (sharedPreferences3.getInt("RedDotCheckUpdateTab", 0) == 1) {
                iconSummaryPreference.M = 0;
                iconSummaryPreference.K = getString(R.string.f46472wv);
                iconSummaryPreference.L = R.drawable.asx;
                iconSummaryPreference.R = 0;
                TextView textView = iconSummaryPreference.V;
                if (textView != null) {
                    textView.setVisibility(0);
                }
            }
            ((com.tencent.mm.ui.base.preference.h0) this.f150871e).w("funtion_check_update");
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f150871e).w("funtion_update");
        }
        if (!com.tencent.mm.sdk.platformtools.k2.l()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150871e).m("settings_report", true);
        }
        qp4.p.f338844a.getClass();
        ((com.tencent.mm.ui.base.preference.h0) this.f150871e).m("funtion_about_wechat", true);
        if (com.tencent.mm.sdk.platformtools.x8.K0((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CROWDTEST_APPLY_LINK_STRING, null))) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150871e).w("funtion_crowdtest_update");
        } else {
            IconPreference iconPreference2 = (IconPreference) ((com.tencent.mm.ui.base.preference.h0) this.f150871e).h("funtion_crowdtest_update");
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            if (ke0.a.g().b(262157, 266263)) {
                iconPreference2.i0(0);
            }
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        ((com.tencent.mm.ui.base.preference.h0) this.f150871e).m("funtion_about_flavor_blue", true);
        ((com.tencent.mm.ui.base.preference.h0) this.f150871e).m("funtion_invite_flavor_blue", true);
        if (com.tencent.mm.sdk.platformtools.i9.MeSetAboutIntros.h()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f150871e).w("settings_update");
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f150871e).notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public View getBottomView() throws ParseException {
        LinearLayout linearLayout;
        String str;
        int i16;
        int i17;
        LinearLayout linearLayout2 = (LinearLayout) com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.ckz, (ViewGroup) null);
        TextView textView = (TextView) linearLayout2.findViewById(R.id.o2s);
        TextView textView2 = (TextView) linearLayout2.findViewById(R.id.o2q);
        TextView textView3 = (TextView) linearLayout2.findViewById(R.id.o2r);
        TextView textView4 = (TextView) linearLayout2.findViewById(R.id.h1s);
        TextView textView5 = (TextView) linearLayout2.findViewById(R.id.a_w);
        TextView textView6 = (TextView) linearLayout2.findViewById(R.id.f39533a22);
        TextView textView7 = (TextView) linearLayout2.findViewById(R.id.o2p);
        TextView textView8 = (TextView) linearLayout2.findViewById(R.id.cj8);
        float f16 = is4.a.f(getContext(), R.dimen.f36742ja) * is4.a.m(getContext());
        textView.setTextSize(0, f16);
        textView2.setTextSize(0, f16);
        textView3.setTextSize(0, f16);
        textView4.setTextSize(0, f16);
        textView5.setTextSize(0, f16);
        textView6.setTextSize(0, f16);
        textView7.setTextSize(0, f16);
        textView8.setTextSize(0, f16);
        String string = rg0.j1.u().d().l(274436, "").toString();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            string = com.tencent.mm.sdk.platformtools.k2.e();
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(string) && !com.tencent.mm.sdk.platformtools.x8.w0(string)) {
            string = "";
        }
        if (string.equalsIgnoreCase("cn")) {
            textView3.setVisibility(0);
            int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_about_mm_kf_phone_num_config, 1);
            if (iSa == 1) {
                i16 = 0;
                this.f150884u = true;
                this.f150885v = false;
                this.f150886w = false;
            } else if (iSa == 2) {
                i16 = 0;
                this.f150884u = true;
                this.f150885v = true;
                this.f150886w = false;
            } else if (iSa != 3) {
                i16 = 0;
                this.f150884u = false;
                this.f150885v = false;
                this.f150886w = false;
            } else {
                i16 = 0;
                this.f150884u = true;
                this.f150885v = true;
                this.f150886w = true;
            }
            if (this.f150884u) {
                textView4.setVisibility(i16);
                textView4.setText(R.string.fyz);
                if (this.f150885v || this.f150886w) {
                    SpannableString spannableString = new SpannableString(textView4.getText());
                    linearLayout = linearLayout2;
                    str = "";
                    i17 = 0;
                    spannableString.setSpan(new y5(this, 1, null), 0, getString(R.string.fyz).length(), 17);
                    textView4.setText(spannableString);
                    ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
                    com.tencent.mm.pluginsdk.ui.span.a0.g(textView4, spannableString);
                } else {
                    linearLayout = linearLayout2;
                    str = "";
                    i17 = 0;
                }
            } else {
                linearLayout = linearLayout2;
                str = "";
                i17 = i16;
            }
            textView5.setVisibility(i17);
            textView6.setVisibility(i17);
            textView5.setOnClickListener(new b6(this));
            textView5.setOnLongClickListener(new c6(this));
            textView6.setOnClickListener(new d6(this));
        } else {
            linearLayout = linearLayout2;
            str = "";
        }
        String string2 = getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.d(), string, "setting", 0, 0);
        String string3 = getString(R.string.gba, "aboutpage", string);
        String string4 = getString(R.string.k4f, com.tencent.mm.sdk.platformtools.k2.d(), string);
        String string5 = getString(R.string.gb6, com.tencent.mm.sdk.platformtools.k2.d(), string);
        textView.setText(String.format("<a href='%s'>%s</a>", string4, getString(R.string.gb8)));
        textView2.setText(String.format("<a href='%s'>%s</a>", string2, getString(R.string.hln)));
        textView3.setText(String.format("<a href='%s'>%s</a>", string3, getString(R.string.hlo)));
        textView7.setText(String.format("<a href='%s'>%s</a>", string5, getString(R.string.f48220gb5)));
        textView5.setText(R.string.csd);
        textView6.setText(R.string.b5o);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(textView, 1);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(textView2, 1);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(textView7, 1);
        ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ta(textView3, 1);
        if (string.equalsIgnoreCase("KR")) {
            textView7.setVisibility(0);
        }
        if (z05.d.f441000a != null) {
            com.tencent.mm.smiley.w1.ga().getClass();
            InputFilter[] filters = textView8.getFilters();
            ArrayList arrayList = new ArrayList();
            for (InputFilter inputFilter : filters) {
                if (!(inputFilter instanceof u05.a)) {
                    arrayList.add(inputFilter);
                }
            }
            textView8.setFilters((InputFilter[]) arrayList.toArray(new InputFilter[0]));
        }
        int i18 = 2022;
        try {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(com.tencent.mm.sdk.platformtools.z.f182618c) && !com.tencent.mm.sdk.platformtools.z.f182618c.equals("null")) {
                Date date = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS).parse(com.tencent.mm.sdk.platformtools.z.f182618c);
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(date);
                i18 = calendar.get(1);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SettingsAboutMicroMsgUI", e16, str, new Object[0]);
        }
        textView8.setText(linearLayout.getResources().getString(R.string.f46333su, Integer.valueOf(i18)));
        return linearLayout;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50452c1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setMMTitle("");
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
        setNavigationbarColor(getContext().getResources().getColor(R.color.f35332c));
        setBackGroundColorResource(R.color.aaw);
        setBackBtn(new e6(this));
        if (getListView() != null) {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36518cz);
            getListView().setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            getListView().setBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
        }
        if (((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Pa()) {
            this.f150873g = true;
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException, NumberFormatException {
        super.onCreate(bundle);
        hideActionbarLine();
        initView();
        rg0.j1.d().a(3899, this);
        ma4.e eVar = (ma4.e) bv4.n0.c(ma4.e.class);
        ((la4.o) eVar).f297040g.add(this.f150883t);
        String strYa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ya(2);
        this.f150872f = strYa;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strYa)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 32L, 1L, false);
        }
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).ma(false, true, true);
        if (getIntent().getBooleanExtra("mmdiff_udpate_maunal_cgi", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "start. manualCheckUpdate", null);
            ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
            ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ta(0, this);
        }
        O6(true);
        this.f150877n = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "", null);
        ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
        String strMa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ma();
        String strNa = ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Na();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "NetSceneManualCheckWxUpdate\uff0cbasePatchId = %s, tinkerPatchId = %s.", strMa, strNa);
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).getClass();
        LinkedList linkedListC = iy2.f.c();
        Iterator it = linkedListC.iterator();
        while (it.hasNext()) {
            mr4 mr4Var = (mr4) it.next();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "NetSceneManualCheckWxUpdate\uff0citem.key = %s, item.value = %s, item.op = %s, item.values = %s.", mr4Var.f405113d, mr4Var.f405114e, mr4Var.f405115f, mr4Var.f405116g);
        }
        ((bb0.q) ((cb0.o) bv4.n0.c(cb0.o.class))).getClass();
        rg0.j1.d().g(new oa4.y(strMa, strNa, linkedListC, 4));
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ma4.e eVar = (ma4.e) bv4.n0.c(ma4.e.class);
        ((la4.o) eVar).f297040g.remove(this.f150883t);
        rg0.j1.d().s(3899, this);
        if (this.f150875i) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAboutMicroMsgUI", "clear red dot for maunal when it has clicked.", null);
            ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ia(true);
        }
        ((PrivacyUpdatePreference) ((com.tencent.mm.ui.base.preference.h0) this.f150871e).h("privacy_update")).getClass();
        if (PrivacyUpdatePreference.Q) {
            PrivacyUpdatePreference.Q = false;
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, fw4.b
    public void onPageEnterAnimEnd() {
        if (this.f150878o) {
            O6(false);
        } else {
            this.f150878o = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x038f  */
    @Override // com.tencent.mm.ui.base.preference.MMPreference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r r27, com.tencent.mm.ui.base.preference.Preference r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1549
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMicroMsgUI.onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r, com.tencent.mm.ui.base.preference.Preference):boolean");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.f150879p) {
            O6(false);
        } else {
            this.f150879p = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f8  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r18, int r19, java.lang.String r20, com.tencent.mm.modelbase.n1 r21) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.SettingsAboutMicroMsgUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public Boolean showBottomMask() {
        return Boolean.TRUE;
    }
}
