package com.tencent.mm.plugin.subapp.ui.pluginapp;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;
import com.tencent.mm.plugin.account.bind.ui.MobileFriendUI;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.setting.ui.setting.ColorfulSelfQRCodeUI;
import com.tencent.mm.plugin.setting.ui.setting.SelfQRCodeUI;
import com.tencent.mm.plugin.subapp.ui.pluginapp.AddMoreFriendsUI;
import com.tencent.mm.plugin.subapp.ui.pluginapp.QRCodeFooterPreference;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.plugin.websearch.r1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.MMWizardActivity;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.base.preference.h0;
import com.tencent.mm.ui.base.preference.r;
import com.tencent.mm.ui.oj;
import d05.z;
import eo4.e;
import gp.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.o;
import l44.a0;
import lq1.v;
import mh4.b1;
import mh4.l2;
import nc0.d0;
import nt0.w1;
import o10.u;
import q10.q;
import qq1.c;
import rg0.j1;
import rz0.p0;
import sb0.e3;
import tb0.u0;
import v55.c1;
import x24.i;
import x24.k;
import x24.l;
import x24.m;
import zf3.a;

/* loaded from: classes.dex */
public class AddMoreFriendsUI extends MMPreference {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f162517f = 0;

    /* renamed from: e, reason: collision with root package name */
    public r f162518e;

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return R.xml.f50351a;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(a.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.f45807d2);
        this.f162518e = getPreferenceScreen();
        if ((x8.O(((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().d("InviteFriendsControlFlags"), 0) & 4) > 0) {
            ((h0) this.f162518e).m("find_friends_by_invite", false);
        } else {
            ((h0) this.f162518e).m("find_friends_by_invite", true);
        }
        hideActionbarLine();
        setBackBtn(new l(this));
        setListViewBackgroundColor(getContext().getResources().getColor(R.color.f35332c));
        setActionbarColor(getContext().getResources().getColor(R.color.f35332c));
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Boolean bool = Boolean.FALSE;
        setShowTopLine(bool);
        setShowBottomLine(bool);
        initView();
        ((kq1.a) ((kq1.a) ((v) n0.c(v.class))).Ld(this, c.AddMoreFriendsUI)).sd(this, qq1.a.AddFriend);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(r rVar, Preference preference) throws ClassNotFoundException {
        i iVar = (i) component(i.class);
        String prefKey = preference.f186190q;
        iVar.getClass();
        o.g(prefKey, "prefKey");
        x24.e eVar = new x24.e(prefKey, iVar);
        Bundle bundle = null;
        ah0.v.J(null, eVar);
        if ("find_friends_by_qrcode".equals(preference.f186190q)) {
            Intent intent = new Intent();
            intent.putExtra("BaseScanUI_select_scan_mode", 1);
            intent.putExtra("GetFriendQRCodeUI.INTENT_FROM_ACTIVITY", 0);
            intent.setFlags(65536);
            intent.putExtra("key_enable_multi_code", true);
            intent.putExtra("key_scan_report_enter_scene", 12);
            intent.putExtra("key_scan_goods_enable_dynamic_wording", true);
            intent.putExtra("key_enable_scan_code_product_merge", true);
            intent.putExtra("key_check_camera_using", true);
            g0.INSTANCE.c(11265, 1);
            if (!b.g(this) && !b.x(this) && !b.c(getContext(), true)) {
                oq4.l.j(this, "scanner", ".ui.BaseScanUI", intent, null);
            }
            ((zm3.e) n0.c(zm3.e.class)).getClass();
            int iJ = b.j();
            if (iJ != 0) {
                g0.INSTANCE.c(27693, Integer.valueOf(iJ), 12);
            }
            return true;
        }
        if ("find_friends_by_other_way".equals(preference.f186190q)) {
            if (p0.b() != dr.h0.SUCC) {
                Intent intent2 = new Intent(this, (Class<?>) BindMContactIntroUI.class);
                intent2.putExtra("key_upload_scene", 6);
                MMWizardActivity.O6(this, intent2);
                return true;
            }
            Intent intent3 = new Intent(this, (Class<?>) MobileFriendUI.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent3);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if ("find_friends_by_web".equals(preference.f186190q) || "find_friends_by_brand_service".equals(preference.f186190q)) {
            if (!i9.ContactNewFriendOa.k(getContext(), null)) {
                return true;
            }
            if (o1.g(0)) {
                ((r1) ((b1) n0.c(b1.class))).fa(a3.f181960a, new k(this, preference));
                preference.H(false);
            } else {
                m2.e("MicroMsg.AddMoreFriendsUI", "fts h5 template not avail", null);
            }
            return true;
        }
        if ("find_friends_by_radar".equals(preference.f186190q)) {
            ((e3) ((u0) n0.c(u0.class))).getClass();
            if (l2.l()) {
                ((a0) n0.c(a0.class)).b8(this);
                return true;
            }
            oq4.l.h(this, "radar", ".ui.RadarSearchUI");
            return true;
        }
        if ("find_friends_create_pwdgroup".equals(preference.f186190q)) {
            g0.INSTANCE.c(11140, 1);
            oq4.l.h(this, "pwdgroup", ".ui.FacingCreateChatRoomAllInOneUI");
            return true;
        }
        if ("find_friends_by_invite".equals(preference.f186190q)) {
            int intExtra = getIntent().getIntExtra("invite_friend_scene", 4);
            g0.INSTANCE.c(14034, Integer.valueOf(intExtra));
            Intent intent4 = new Intent(this, (Class<?>) InviteFriendsBy3rdUI.class);
            intent4.putExtra("Invite_friends", intExtra);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent4);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        }
        if (!"find_friends_by_ww".equals(preference.f186190q)) {
            return false;
        }
        if (!i9.ContactNewFriendWeWeCom.k(getContext(), null)) {
            return true;
        }
        Intent intentPutExtra = new Intent().putExtra("Search_Scene", 2).putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, 0).putExtra("MMActivity.OverrideExitAnimation", 0);
        if (!oj.C() && !isVASValid()) {
            bundle = ActivityOptions.makeSceneTransitionAnimation(this, new Pair[0]).toBundle();
        }
        ((u) ((q) n0.c(q.class))).da(getContext(), ".ui.FTSAddWw", intentPutExtra, bundle);
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ((e3) ((u0) n0.c(u0.class))).getClass();
        boolean zL = l2.l();
        oq4.l.g("brandservice");
        if (zL) {
            ((h0) this.f162518e).m("find_friends_by_web", true);
            ((h0) this.f162518e).m("find_friends_by_brand_service", true);
        } else {
            ((h0) this.f162518e).m("find_friends_by_web", false);
            ((h0) this.f162518e).m("find_friends_by_brand_service", false);
        }
        ((h0) this.f162518e).notifyDataSetChanged();
        AddFriendSearchPreference addFriendSearchPreference = (AddFriendSearchPreference) ((h0) this.f162518e).h("find_friends_by_input");
        addFriendSearchPreference.L = getString(R.string.bka);
        addFriendSearchPreference.M = new m(this);
        ((AddFriendItemPreference) ((h0) this.f162518e).h("find_friends_create_pwdgroup")).M = 8;
        long jK = w1.k();
        m2.j("MicroMsg.AddMoreFriendsUI", "${extStatus & ConstantsProtocal.MM_EXT_STATUS_QRCODE_VERIFY_CLOSE.toLong()},extstatus:$extStatus", null);
        if ((jK & 2) != 0) {
            m2.j("MicroMsg.AddMoreFriendsUI", "hide find_friends_bottom_qr_code_info", null);
            ((h0) this.f162518e).m("find_friends_bottom_qr_code_info", true);
        } else {
            final QRCodeFooterPreference qRCodeFooterPreference = (QRCodeFooterPreference) ((h0) this.f162518e).h("find_friends_bottom_qr_code_info");
            final com.tencent.mm.plugin.setting.ui.setting.v vVar = (com.tencent.mm.plugin.setting.ui.setting.v) z.f207384a.a(this).a(com.tencent.mm.plugin.setting.ui.setting.v.class);
            qRCodeFooterPreference.Q = new di5.a() { // from class: x24.j$$a
                @Override // di5.a
                public final Object invoke() throws Throwable {
                    int i16 = AddMoreFriendsUI.f162517f;
                    QRCodeFooterPreference qRCodeFooterPreference2 = qRCodeFooterPreference;
                    qRCodeFooterPreference2.getClass();
                    com.tencent.mm.plugin.setting.ui.setting.v uic = vVar;
                    kotlin.jvm.internal.o.g(uic, "uic");
                    m2.j("MicroMsg.QRCodeFooterPreference", "attachController to ".concat(com.tencent.mm.plugin.setting.ui.setting.v.class.getName()), null);
                    ImageView imageView = qRCodeFooterPreference2.K;
                    if (imageView != null) {
                        uic.f152086f = imageView;
                        imageView.setOnClickListener(qRCodeFooterPreference2.P);
                    }
                    View view = qRCodeFooterPreference2.M;
                    if (view != null) {
                        uic.f152091n = view;
                    }
                    FrameLayout frameLayout = qRCodeFooterPreference2.N;
                    if (frameLayout != null) {
                        uic.f152092o = frameLayout;
                    }
                    uic.f152095r = false;
                    uic.N3(false);
                    return null;
                }
            };
            m2.j("MicroMsg.AddMoreFriendsUI", "show ColorfulSelfQRCode GradientFgWhiteBgUIC in AddMoreFriendsUI", null);
            qRCodeFooterPreference.P = new View.OnClickListener() { // from class: x24.j$$b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i16 = AddMoreFriendsUI.f162517f;
                    AddMoreFriendsUI addMoreFriendsUI = this.f419546d;
                    addMoreFriendsUI.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", addMoreFriendsUI, array);
                    m2.j("MicroMsg.AddMoreFriendsUI", "QRCodeFooterPreference on click QRCode", null);
                    i iVar = (i) addMoreFriendsUI.component(i.class);
                    iVar.getClass();
                    ah0.v.J(null, new f(iVar));
                    boolean z16 = true;
                    if (c1.f378898a.i(v55.y.RepairerConfig_Global_ColorfulQRCode_Int, 0) != 1 && !(!kotlin.jvm.internal.o.b(j1.u().d().m(y2.USERINFO_QRCODE_OLD_STYLE_INT, -100), -100))) {
                        if (((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_colorful_qrcode_new_enable, 0) != 1) {
                            z16 = false;
                        }
                    }
                    if (z16) {
                        AppCompatActivity context = addMoreFriendsUI.getContext();
                        Intent intent = new Intent(addMoreFriendsUI.getContext(), (Class<?>) ColorfulSelfQRCodeUI.class);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(intent);
                        Collections.reverse(arrayList2);
                        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "lambda$updateStatus$1", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context.startActivity((Intent) arrayList2.get(0));
                        ie0.a.f(context, "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "lambda$updateStatus$1", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    } else {
                        AppCompatActivity context2 = addMoreFriendsUI.getContext();
                        Intent intent2 = new Intent(addMoreFriendsUI.getContext(), (Class<?>) SelfQRCodeUI.class);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(intent2);
                        Collections.reverse(arrayList3);
                        ie0.a.d(context2, arrayList3.toArray(), "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "lambda$updateStatus$1", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                        context2.startActivity((Intent) arrayList3.get(0));
                        ie0.a.f(context2, "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "lambda$updateStatus$1", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    }
                    ie0.a.h(addMoreFriendsUI, "com/tencent/mm/plugin/subapp/ui/pluginapp/AddMoreFriendsUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            };
        }
        ((d0) ((oc0.u) n0.c(oc0.u.class))).da();
        if (getPreferenceScreen() != null) {
            Preference preferenceH = ((h0) getPreferenceScreen()).h("find_friends_by_web");
            if (preferenceH != null) {
                preferenceH.H(true);
            }
            Preference preferenceH2 = ((h0) getPreferenceScreen()).h("find_friends_by_brand_service");
            if (preferenceH2 != null) {
                preferenceH2.H(true);
            }
        }
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(com.tencent.mm.plugin.setting.ui.setting.v.class);
        hashSet.add(i.class);
    }
}
