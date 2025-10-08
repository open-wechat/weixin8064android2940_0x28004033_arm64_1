package com.tencent.mm.plugin.topstory.ui.home;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.xa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import r53.i3;
import wq4.k20;

@tw4.a(3)
/* loaded from: classes7.dex */
public class TopStorySettingVisibilityDetailUI extends MMPreference implements com.tencent.mm.modelbase.u0 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f164919u = 0;

    /* renamed from: e, reason: collision with root package name */
    public ContactListExpandPreference f164920e;

    /* renamed from: f, reason: collision with root package name */
    public Preference f164921f;

    /* renamed from: g, reason: collision with root package name */
    public Preference f164922g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f164923h;

    /* renamed from: o, reason: collision with root package name */
    public long f164927o;

    /* renamed from: i, reason: collision with root package name */
    public final List f164924i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public List f164925m = new ArrayList();

    /* renamed from: n, reason: collision with root package name */
    public final List f164926n = new ArrayList();

    /* renamed from: p, reason: collision with root package name */
    public CharSequence f164928p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f164929q = "";

    /* renamed from: r, reason: collision with root package name */
    public r3 f164930r = null;

    /* renamed from: s, reason: collision with root package name */
    public final xp4.c2 f164931s = new o1(this);

    /* renamed from: t, reason: collision with root package name */
    public final Set f164932t = new HashSet();

    public final boolean M6() {
        if ((((Object) this.f164928p) + " " + x8.c1(this.f164924i, ",")).equals(this.f164929q)) {
            finish();
            return true;
        }
        tw4.e1.z(this, getString(this.f164930r != null ? R.string.k0q : R.string.k0o), "", getString(R.string.k0t), getString(R.string.f46319sg), new m1(this), null);
        return false;
    }

    public void N6(List list, boolean z16) {
        List list2;
        d3 d3VarN;
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(list == null ? -1 : list.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "dealOnAddContact %s", objArr);
        rg0.j1.i();
        o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa();
        String strS = nt0.w1.s();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            list2 = this.f164924i;
            if (!zHasNext) {
                break;
            }
            String str = (String) it.next();
            if (!((ArrayList) list2).contains(str) && strS != null && !strS.equals(str) && (d3VarN = o3VarFa.n(str, true)) != null && (d3VarN.u2() || !z16)) {
                ((ArrayList) list2).add(str);
                ((ArrayList) this.f164926n).add(str);
            }
        }
        ContactListExpandPreference contactListExpandPreference = this.f164920e;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.Z(list2);
            this.f164920e.E();
        }
        if (((ArrayList) list2).size() > 0) {
            ContactListExpandPreference contactListExpandPreference2 = this.f164920e;
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(true);
        } else {
            ContactListExpandPreference contactListExpandPreference3 = this.f164920e;
            contactListExpandPreference3.a0(true);
            contactListExpandPreference3.b0(false);
        }
        O6();
        P6();
    }

    public final void O6() {
        List list = this.f164926n;
        if (((ArrayList) list).isEmpty()) {
            ((com.tencent.mm.ui.base.preference.h0) this.f164923h).m("revert_pref", true);
        } else {
            ((com.tencent.mm.ui.base.preference.h0) this.f164923h).m("revert_pref", false);
            this.f164922g.S(getString(R.string.k0r, Integer.valueOf(((ArrayList) list).size())));
        }
    }

    public void P6() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(this.f164928p);
        spannableStringBuilder.append((CharSequence) ("(" + ((ArrayList) this.f164924i).size() + ")"));
        setMMTitle(spannableStringBuilder);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        M6();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50484cu;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f164923h = preferenceScreen;
        ContactListExpandPreference contactListExpandPreference = (ContactListExpandPreference) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("roominfo_contact_anchor");
        this.f164920e = contactListExpandPreference;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.Y(this.f164923h, contactListExpandPreference.f186190q);
            ContactListExpandPreference contactListExpandPreference2 = this.f164920e;
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(true);
            this.f164920e.X(this.f164924i);
            ContactListExpandPreference contactListExpandPreference3 = this.f164920e;
            n1 n1Var = new n1(this);
            zw.f fVar = contactListExpandPreference3.L;
            if (fVar != null) {
                ((xp4.t1) fVar).f426120g = n1Var;
            }
            contactListExpandPreference3.f0(this.f164931s);
        }
        this.f164921f = ((com.tencent.mm.ui.base.preference.h0) this.f164923h).h("desc");
        this.f164922g = ((com.tencent.mm.ui.base.preference.h0) this.f164923h).h("revert_pref");
        ((com.tencent.mm.ui.base.preference.h0) this.f164923h).m("revert_pref", true);
        getIntent().getIntExtra("k_sns_from_settings_about_sns", 0);
        setBackBtn(new k1(this));
        addTextOptionMenu(0, getString(R.string.f46412v5), new l1(this), null, xa.GREEN);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean z16;
        super.onActivityResult(i16, i17, intent);
        if (i17 == -1 && i16 == 1 && intent != null) {
            String stringExtra = intent.getStringExtra("Select_Contact");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onActivityResult %s", stringExtra);
            String strS = nt0.w1.s();
            boolean z17 = x8.f182599a;
            if (strS == null) {
                strS = "";
            }
            boolean zEquals = strS.equals(stringExtra);
            List list = this.f164924i;
            if (zEquals) {
                z16 = true;
            } else if (list == null) {
                z16 = false;
            } else {
                Iterator it = ((ArrayList) list).iterator();
                z16 = false;
                while (it.hasNext()) {
                    if (((String) it.next()).equals(stringExtra)) {
                        z16 = true;
                    }
                }
            }
            if (z16) {
                tw4.e1.r(this, getString(R.string.f45813d8), "");
                return;
            }
            ArrayList arrayListP1 = x8.P1(stringExtra.split(","));
            if (arrayListP1 == null) {
                return;
            }
            String stringExtra2 = intent.getStringExtra("App_MsgId");
            if (x8.K0(stringExtra2) || !stringExtra2.equals("fromSns")) {
                N6(arrayListP1, true);
            } else {
                N6(arrayListP1, false);
            }
            if (!(((Object) this.f164928p) + " " + x8.c1(list, ",")).equals(this.f164929q) || this.f164927o == 0) {
                enableOptionMenu(true);
            } else {
                enableOptionMenu(false);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        ((m70.e) ((n70.z) bv4.n0.c(n70.z.class))).getClass();
        List listA = qp4.c.a();
        String stringExtra = getIntent().getStringExtra("k_topstory_user_list");
        boolean zK0 = x8.K0(stringExtra);
        List list = this.f164924i;
        if (!zK0) {
            List<String> listAsList = Arrays.asList(stringExtra.split(","));
            this.f164925m = listAsList;
            for (String str : listAsList) {
                if (!x8.K0(str) && !((ArrayList) listA).contains(str)) {
                    ((ArrayList) list).add(str);
                }
            }
        }
        initView();
        this.f164927o = getIntent().getIntExtra("k_topstory_type", 0);
        xa0.g0 g0Var = (xa0.g0) bv4.n0.c(xa0.g0.class);
        long j16 = this.f164927o;
        xa0.f0 f0Var = xa0.f0.Medium;
        if (j16 == 1) {
            this.f164928p = getString(R.string.k0x);
            wa0.h0 h0Var = (wa0.h0) g0Var;
            if (h0Var.da()) {
                this.f164921f.S(h0Var.aa(this, getString(R.string.oai), "#", getResources().getDimensionPixelSize(R.dimen.f36665h2), f0Var, getColor(R.color.f36041sz)));
                this.f164928p = h0Var.aa(this, getString(R.string.oaj), "#", (int) getMMTitleView().getTextSize(), f0Var, getMMTitleView().getCurrentTextColor());
            } else {
                this.f164921f.R(R.string.k0y);
            }
        } else {
            this.f164928p = getString(R.string.k0m);
            wa0.h0 h0Var2 = (wa0.h0) g0Var;
            if (h0Var2.da()) {
                this.f164921f.S(h0Var2.aa(this, getString(R.string.oag), "#", getResources().getDimensionPixelSize(R.dimen.f36665h2), f0Var, getColor(R.color.f36041sz)));
                this.f164928p = h0Var2.aa(this, getString(R.string.oah), "#", (int) getMMTitleView().getTextSize(), f0Var, getMMTitleView().getCurrentTextColor());
            } else {
                this.f164921f.R(R.string.k0n);
            }
        }
        rg0.j1.d().a(2859, this);
        enableOptionMenu(false);
        P6();
        this.f164929q = ((Object) this.f164928p) + " " + x8.c1(list, ",");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ContactListExpandPreference contactListExpandPreference = this.f164920e;
        if (contactListExpandPreference != null) {
            contactListExpandPreference.getClass();
        }
        r3 r3Var = this.f164930r;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        rg0.j1.d().s(2859, this);
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        if (!"revert_pref".equals(preference.f186190q)) {
            return false;
        }
        tw4.e1.z(this, getString(R.string.k0o), "", getString(R.string.k0t), getString(R.string.f46319sg), new j1(this), null);
        return false;
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        int i18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var instanceof k94.i) {
            k94.i iVar = (k94.i) n1Var;
            boolean z16 = false;
            boolean z17 = i16 == 0 && i17 == 0;
            if (!z17 || (i18 = ((k20) iVar.f287863f.f66621b.f66604a).BaseResponse.f403044d) == 0) {
                z16 = z17;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd ret:%s", Integer.valueOf(i18));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd succ:%s", Boolean.valueOf(z16));
            Set set = this.f164932t;
            if (!z16) {
                int i19 = iVar.f287866i + 1;
                iVar.f287866i = i19;
                if (i19 < 2) {
                    k94.i iVar2 = new k94.i(iVar);
                    rg0.j1.n().f345592b.g(iVar2);
                    ((HashSet) set).add(iVar2);
                }
            }
            HashSet hashSet = (HashSet) set;
            if (hashSet.contains(n1Var)) {
                hashSet.remove(n1Var);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStorySettingVisibilityDetailUI", "onSceneEnd netSceneSet remove, size:%s", Integer.valueOf(hashSet.size()));
                if (hashSet.isEmpty()) {
                    r3 r3Var = this.f164930r;
                    if (r3Var != null) {
                        r3Var.dismiss();
                        this.f164930r = null;
                    }
                    finish();
                }
            }
        }
    }
}
