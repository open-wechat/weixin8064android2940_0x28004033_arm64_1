package com.tencent.mm.plugin.shake.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.base.preference.CheckBoxPreference;
import com.tencent.mm.ui.base.preference.MMPreference;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import pa0.z2;
import tw4.g4;
import tw4.o4;
import tw4.t4;
import tw4.u7;
import vj.q8;
import vr.v1;
import vz0.s$$a;

/* loaded from: classes7.dex */
public class ShakePersonalInfoUI extends MMPreference {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f152360f = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.base.preference.r f152361e;

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public int getResourceId() {
        return ((z2) ((q8) bv4.n0.c(q8.class))).Ca() ? R.xml.f50475db : R.xml.f50474cm;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.j2r);
        com.tencent.mm.ui.base.preference.r preferenceScreen = getPreferenceScreen();
        this.f152361e = preferenceScreen;
        CheckBoxPreference checkBoxPreference = (CheckBoxPreference) ((com.tencent.mm.ui.base.preference.h0) preferenceScreen).h("shake_item_sound");
        if (n8.b().q().l(4112, null) == null) {
            n8.b().q().w(4112, Boolean.TRUE);
        }
        checkBoxPreference.W(x8.t1((Boolean) n8.b().q().l(4112, null)));
        setBackBtn(new j0(this));
        if (iv0.q.c()) {
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f152361e).w("shake_item_shake_music_list");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 1) {
            if (i16 == 2 && intent != null) {
                String stringExtra = intent.getStringExtra("CropImage_OutputPath");
                n8.b().q().w(4110, Boolean.FALSE);
                n8.b().q().w(4111, stringExtra);
                u7.i(this, is4.a.r(getContext(), R.string.j3e), R.raw.icons_filled_done);
                return;
            }
            return;
        }
        if (intent == null) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("CropImageMode", 4);
        intent2.putExtra("CropImage_Filter", true);
        intent2.putExtra("CropImage_DirectlyIntoFilter", true);
        intent2.putExtra("CropImage_OutputPath", py2.a.a() + "custom_shake_img_filename.jpg");
        ((ur.d) ((v1) bv4.n0.c(v1.class))).f375172d.o(intent2, 2, this, intent);
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).Ca();
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        finish();
        return true;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference
    public boolean onPreferenceTreeClick(com.tencent.mm.ui.base.preference.r rVar, Preference preference) {
        String str = preference.f186190q;
        if ("shake_item_change_bgimg".equals(str)) {
            r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_SHAKE_FIRST_CHANGE_BG_IMG_BOOLEAN_SYNC;
            if (!r2VarD.o(y2Var, false)) {
                View viewInflate = ad.b(getContext()).inflate(R.layout.cmh, (ViewGroup) null);
                o3 o3Var = new o3(getContext(), 2, 0);
                o3Var.w(is4.a.r(getContext(), R.string.jzb));
                o3Var.v(1);
                o3Var.F = new s$$a(o3Var);
                o3Var.j(viewInflate);
                o3Var.A();
                n8.b().q().x(y2Var, Boolean.TRUE);
            } else if (x8.t1((Boolean) n8.b().q().l(4110, null))) {
                ((i70.e) ((j70.o) bv4.n0.c(j70.o.class))).getClass();
                g7.g(this, 1, null);
                overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
                rd5.u0 u0Var = rd5.t0.f344539d;
                aq3.a aVar = new aq3.a(null, 53);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                t0Var.w(aVar, 100L, null);
            } else {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) getContext(), 1, true);
                i1Var.r(ad.b(getContext()).inflate(R.layout.cmi, (ViewGroup) null), false);
                i1Var.Q1 = true;
                i1Var.f198461i = new o4() { // from class: com.tencent.mm.plugin.shake.ui.ShakePersonalInfoUI$$a
                    @Override // tw4.o4
                    public final void onCreateMMMenu(g4 g4Var) {
                        int i16 = ShakePersonalInfoUI.f152360f;
                        ShakePersonalInfoUI shakePersonalInfoUI = this.f152362d;
                        g4Var.d(1, is4.a.d(shakePersonalInfoUI.getContext(), R.color.f35373ac), is4.a.r(shakePersonalInfoUI.getContext(), R.string.f48885j21));
                    }
                };
                i1Var.f198469q = new t4() { // from class: com.tencent.mm.plugin.shake.ui.ShakePersonalInfoUI$$b
                    @Override // tw4.t4
                    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
                        int i17 = ShakePersonalInfoUI.f152360f;
                        final ShakePersonalInfoUI shakePersonalInfoUI = this.f152363d;
                        shakePersonalInfoUI.getClass();
                        if (menuItem.getItemId() == 1) {
                            com.tencent.mm.ui.widget.dialog.i1 i1Var2 = new com.tencent.mm.ui.widget.dialog.i1((Context) shakePersonalInfoUI.getContext(), 1, true);
                            TextView textView = new TextView(shakePersonalInfoUI.getContext());
                            textView.setGravity(17);
                            textView.setHeight(is4.a.f(shakePersonalInfoUI.getContext(), R.dimen.f36539dj));
                            textView.setTextSize(0, is4.a.f(shakePersonalInfoUI.getContext(), R.dimen.f36736j4));
                            textView.setTextColor(is4.a.d(shakePersonalInfoUI.getContext(), R.color.BW_0_Alpha_0_5));
                            textView.setText(is4.a.r(shakePersonalInfoUI.getContext(), R.string.f48884j20));
                            i1Var2.r(textView, false);
                            i1Var2.Q1 = true;
                            i1Var2.f198461i = new o4() { // from class: com.tencent.mm.plugin.shake.ui.ShakePersonalInfoUI$$c
                                @Override // tw4.o4
                                public final void onCreateMMMenu(g4 g4Var) {
                                    int i18 = ShakePersonalInfoUI.f152360f;
                                    ShakePersonalInfoUI shakePersonalInfoUI2 = shakePersonalInfoUI;
                                    g4Var.d(2, is4.a.d(shakePersonalInfoUI2.getContext(), R.color.f35373ac), is4.a.r(shakePersonalInfoUI2.getContext(), R.string.j1z));
                                }
                            };
                            i1Var2.f198469q = new t4() { // from class: com.tencent.mm.plugin.shake.ui.ShakePersonalInfoUI$$d
                                @Override // tw4.t4
                                public final void onMMMenuItemSelected(MenuItem menuItem2, int i18) {
                                    int i19 = ShakePersonalInfoUI.f152360f;
                                    ShakePersonalInfoUI shakePersonalInfoUI2 = shakePersonalInfoUI;
                                    shakePersonalInfoUI2.getClass();
                                    if (menuItem2.getItemId() == 2) {
                                        n8.b().q().w(4110, Boolean.TRUE);
                                        u7.i(shakePersonalInfoUI2, is4.a.r(shakePersonalInfoUI2.getContext(), R.string.j3d), R.raw.icons_filled_done);
                                    }
                                }
                            };
                            i1Var2.u();
                        }
                    }
                };
                i1Var.u();
            }
        }
        if ("shake_item_sound".equals(str)) {
            boolean zT1 = x8.t1((Boolean) n8.b().q().l(4112, null));
            n8.b().q().w(4112, Boolean.valueOf(!zT1));
            int i16 = zT1 ? 55 : 54;
            rd5.u0 u0Var2 = rd5.t0.f344539d;
            aq3.a aVar2 = new aq3.a(null, i16);
            rd5.t0 t0Var2 = (rd5.t0) u0Var2;
            t0Var2.getClass();
            t0Var2.w(aVar2, 100L, null);
        }
        if ("say_hi_list_shake_title".equals(str)) {
            Intent intent = new Intent(this, (Class<?>) ShakeSayHiListUI.class);
            intent.putExtra("IntentSayHiType", 1);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakePersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/shake/ui/ShakePersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            rd5.u0 u0Var3 = rd5.t0.f344539d;
            aq3.a aVar3 = new aq3.a(null, 56);
            rd5.t0 t0Var3 = (rd5.t0) u0Var3;
            t0Var3.getClass();
            t0Var3.w(aVar3, 100L, null);
        }
        if ("shake_item_histoty_list".equals(str)) {
            Intent intent2 = new Intent(this, (Class<?>) ShakeItemListUI.class);
            intent2.putExtra("_key_show_type_", 100);
            intent2.putExtra("_key_title_", getString(R.string.j2q));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakePersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/shake/ui/ShakePersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            rd5.u0 u0Var4 = rd5.t0.f344539d;
            aq3.a aVar4 = new aq3.a(null, 57);
            rd5.t0 t0Var4 = (rd5.t0) u0Var4;
            t0Var4.getClass();
            t0Var4.w(aVar4, 100L, null);
        }
        if ("shake_msg_list".equals(str)) {
            Intent intent3 = new Intent(this, (Class<?>) ShakeMsgListUI.class);
            intent3.putExtra("shake_msg_from", 2);
            intent3.putExtra("shake_msg_list_title", getString(R.string.j3o));
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(intent3);
            Collections.reverse(arrayList3);
            ie0.a.d(this, arrayList3.toArray(), "com/tencent/mm/plugin/shake/ui/ShakePersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList3.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/shake/ui/ShakePersonalInfoUI", "onPreferenceTreeClick", "(Lcom/tencent/mm/ui/base/preference/IPreferenceScreen;Lcom/tencent/mm/ui/base/preference/Preference;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            rd5.u0 u0Var5 = rd5.t0.f344539d;
            aq3.a aVar5 = new aq3.a(null, 58);
            rd5.t0 t0Var5 = (rd5.t0) u0Var5;
            t0Var5.getClass();
            t0Var5.w(aVar5, 100L, null);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.base.preference.MMPreference, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (rg0.j1.a()) {
            ((f7) ((ur.d) ((v1) bv4.n0.c(v1.class))).aa()).Ca();
        }
        if (((com.tencent.mm.ui.base.preference.h0) this.f152361e).h("shake_item_shake_tv_list") == null) {
            m2.e(MMPreference.TAG, "shake_tv_list preference is null", null);
            return;
        }
        if ((x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a().b(1, "ShowConfig", "showShakeTV"), 0) == 1) || yy0.o1.f440461k) {
            return;
        }
        ((com.tencent.mm.ui.base.preference.h0) this.f152361e).m("shake_item_shake_tv_list", true);
    }
}
